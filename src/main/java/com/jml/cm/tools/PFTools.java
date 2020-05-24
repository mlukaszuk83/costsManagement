package com.jml.cm.tools;

import static com.jml.cm.tools.Messages.getLabel;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.primefaces.PrimeFaces;
import org.primefaces.PrimeFaces.Ajax;

public class PFTools {
	
	private PFTools() {}

	public static FacesContext getCurrentFC() {
		return FacesContext.getCurrentInstance();
	}
	
	public static PrimeFaces getCurrentPF() {
		return PrimeFaces.current();
	}
	
	public static Ajax getAjax() {
		return getCurrentPF().ajax();
	}
	
	public static void addCallbackParam(String param, Object value) {
		getAjax().addCallbackParam(param, value);
	}

	public static ExternalContext getExternalContext() {
		return getCurrentFC().getExternalContext();
	}
	
	public static void update(String... expressions) {
		getAjax().update(expressions);
	}
	
	public static void redirectTo(String page) throws IOException {
		ExternalContext context = PFTools.getExternalContext();
		context.redirect(context.getRequestContextPath() + context.getInitParameter(page));
	}
	
	public static Locale getLocale() {
		return getCurrentFC().getViewRoot().getLocale();
	}
	
	public static void showErrorMessage(String message) {
		addMessage(getMessage(FacesMessage.SEVERITY_ERROR, "label.error", message));
	}
	
	public static void showInfoMessage(String message) {
		addMessage(getMessage(FacesMessage.SEVERITY_INFO, "label.success", message));
	}
	
	public static FacesMessage getMessage(FacesMessage.Severity severity, String summary, String detail) {
		return new FacesMessage(severity, getLabel(summary), getLabel(detail));
	}
	
	public static void addMessage(FacesMessage message) {
		getCurrentFC().addMessage(null, message);
	}
	
	public static String getRequestParameter(String name) {
		return getExternalContext().getRequestParameterMap().get(name);
	}
	
	public static Map<String, Object> getViewMap() {
		return getCurrentFC().getViewRoot().getViewMap();
	}
}
