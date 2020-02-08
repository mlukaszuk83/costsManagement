package com.jml.cm.configuration;

import java.io.IOException;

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
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpServletResponse httpResponse = (HttpServletResponse) response;
		HttpSession session = httpRequest.getSession(false);

		UserSession loginBean = session == null
				? null
				: (UserSession) session.getAttribute("userSession");
				
		UserContext userContext = loginBean == null
				? null
				: loginBean.getUserContext();

		String pageDefault = filterConfig.getInitParameter("page.default");
		String contextPath = httpRequest.getContextPath();
		String uriWithoutContextPath = httpRequest.getRequestURI().replaceFirst(contextPath, StringUtils.EMPTY);
		String redirectPage = null;
		boolean sendRedirect = false;
		
		if (isUriAResource(uriWithoutContextPath))
		{
			chain.doFilter(request, response);
		}
		else
		{
			if (userContext == null && !uriWithoutContextPath.equals(filterConfig.getInitParameter("page.login")))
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
				redirectPage = filterConfig.getInitParameter("page.start");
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
	}
	
	private boolean sendRedirectToStartPage(String uri, String pageDefault) {
		return uri.equals(pageDefault) 
				|| uri.isEmpty() 
				|| uri.equals("/")
				|| !uri.endsWith(".xhtml");
	}
	
	private boolean isUriAResource(String uri) {
		
		String facesResources = filterConfig.getInitParameter("path.facesResources");
		String resources = filterConfig.getInitParameter("path.resources");
		
		return uri.startsWith(facesResources) || uri.startsWith(resources);
	}
	
	private void doFilter(ServletRequest request, ServletResponse response, FilterChain chain, HttpServletResponse httpResponse, String contextPath) throws IOException {
		
		try
		{
			chain.doFilter(request, response);
		}
		catch (Exception e) 
		{
			httpResponse.sendRedirect(contextPath.concat(filterConfig.getInitParameter("page.start"))); //TODO: page does not exists view
		}
	}
}
