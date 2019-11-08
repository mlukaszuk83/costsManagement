package com.jml.cm.configuration;

import java.util.Enumeration;
import java.util.Properties;
import java.util.ResourceBundle;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.ContextLoader;

import com.jml.cm.configuration.MessagesResourceBundle.DBControl;
import com.jml.cm.tools.PFTools;

public abstract class DBResourceBundle extends ResourceBundle {

	protected static ApplicationContext context = ContextLoader.getCurrentWebApplicationContext();
	public static ResourceBundle.Control DB_CONTROL = new DBControl();
	
	protected Properties properties;
	
	
	public DBResourceBundle() {
		this("default");
	}
	
	public DBResourceBundle(String name) {
        setParent(ResourceBundle.getBundle(name, PFTools.getLocale(), DB_CONTROL));
    }
	
	
	@Override
	protected Object handleGetObject(String key) {
		return emptyProperties() ? null : properties.getProperty(key);
	}

	@SuppressWarnings("unchecked")
	@Override
	public Enumeration<String> getKeys() {
		return emptyProperties() ? null : (Enumeration<String>) properties.propertyNames();
	}
	
	public abstract void reload();
	
	private boolean emptyProperties() {
		return properties == null;
	}
}
