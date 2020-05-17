package com.jml.cm.configuration;

import java.io.IOException;
import java.util.Optional;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;

import com.jml.cm.managedbeans.UserSession;
import com.jml.cm.model.authentication.UserContext;


public class AuthenticationFilter implements Filter {

	private FilterConfig filterConfig;

	@Override
	public void init(FilterConfig fc) {
		this.filterConfig = fc;
	}

	@Override
	public void destroy() {
		filterConfig = null;
	}
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		String contextPath = httpRequest.getContextPath();
		String uriWithoutContextPath = httpRequest.getRequestURI().replaceFirst(contextPath, StringUtils.EMPTY);
		
		if (isUriAResource(uriWithoutContextPath))
		{
			chain.doFilter(request, response);
		}
		else
		{
			processPageAccess(httpRequest, response, chain, contextPath, uriWithoutContextPath);
		}
	}
	
	private void processPageAccess(HttpServletRequest httpRequest, ServletResponse response, FilterChain chain, String contextPath, String uriWithoutContextPath) throws IOException {
		
		HttpServletResponse httpResponse = (HttpServletResponse) response;
		String pageDefault = getUri("page.default");
		String redirectPage = null;
		boolean sendRedirect = false;
		
		if (isUserNotLoggedIn(httpRequest) && !uriWithoutContextPath.equals(getUri("page.login")))
		{
			if (!uriWithoutContextPath.equals(pageDefault))
			{
				sendRedirect = true;
				redirectPage = pageDefault;
			}
		}
		else if (sendRedirectToStartPage(uriWithoutContextPath, pageDefault))
		{
			sendRedirect = true;
			redirectPage = getUri("page.start");
		}
				
		if (sendRedirect)
		{
			httpResponse.sendRedirect(contextPath.concat(redirectPage));
		}
		else
		{
			doFilter(httpRequest, response, chain, httpResponse, contextPath);
		}
	}
	
	private String getUri(String paramName) {
		return filterConfig.getInitParameter(paramName);
	}
	
	private boolean isUserNotLoggedIn(HttpServletRequest httpRequest) {
		Optional<HttpSession> session = Optional.ofNullable(httpRequest.getSession(false));
		return session.isEmpty() || getUserContext(session.get()).isEmpty();	
	}
	
	private Optional<UserContext> getUserContext(HttpSession session) {
		Optional<Object> userSession = getUserSession(session);
		return userSession.isEmpty()
				? Optional.empty()
				: Optional.ofNullable(UserSession.class.cast(userSession.get()).getUserContext());
	}
	
	private Optional<Object> getUserSession(HttpSession session) {
		return Optional.ofNullable(session.getAttribute("userSession"));
	}
	
	private boolean sendRedirectToStartPage(String uri, String pageDefault) {
		return uri.equals(pageDefault) 
				|| uri.isEmpty() 
				|| uri.equals("/")
				|| !uri.endsWith(".xhtml");
	}
	
	private boolean isUriAResource(String uri) {
		
		String facesResources = getUri("path.facesResources");
		String resources = getUri("path.resources");
		
		return uri.startsWith(facesResources) || uri.startsWith(resources);
	}
	
	private void doFilter(ServletRequest request, ServletResponse response, FilterChain chain, HttpServletResponse httpResponse, String contextPath) throws IOException {
		
		try
		{
			chain.doFilter(request, response);
		}
		catch (Exception e) 
		{
			httpResponse.sendRedirect(contextPath.concat(getUri("page.start"))); //TODO: page does not exists view
		}
	}
}
