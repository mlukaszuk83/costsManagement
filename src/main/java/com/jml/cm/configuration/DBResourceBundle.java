package com.jml.cm.configuration;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.jml.cm.business.IMessagesBusiness;
import com.jml.cm.tools.PFTools;

public class DBResourceBundle extends ResourceBundle {

	private static ApplicationContext context = new ClassPathXmlApplicationContext(new String[] {"ApplicationContext.xml"});
	public static ResourceBundle.Control DB_CONTROL = new DBControl();
	
	private Properties properties;
	
	
	public DBResourceBundle() {
        setParent(ResourceBundle.getBundle("messages", PFTools.getLocale(), DB_CONTROL));
    }
	
	public DBResourceBundle(Properties properties) {
        this.properties = properties;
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
	
	public void reload() {
		
		IMessagesBusiness iMessagesBusiness = context.getBean(IMessagesBusiness.class);
		properties = iMessagesBusiness.getResourceBundlePropertiesFor(getLocale());
	}
	
	private boolean emptyProperties() {
		return properties == null;
	}

	protected static class DBControl extends Control {

		@Override
        public ResourceBundle newBundle(String baseName, Locale locale, String format, ClassLoader loader, boolean reload)
                throws IllegalAccessException, InstantiationException, IOException
        {
			IMessagesBusiness iMessagesBusiness = context.getBean(IMessagesBusiness.class);
            Properties properties = iMessagesBusiness.getResourceBundlePropertiesFor(locale);
            return new DBResourceBundle(properties);
        }
    }
}
