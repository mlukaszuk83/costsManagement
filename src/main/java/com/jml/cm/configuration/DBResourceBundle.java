package com.jml.cm.configuration;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.ContextLoader;

import com.jml.cm.business.IMessagesBusiness;
import com.jml.cm.business.IResources;
import com.jml.cm.business.ISystemPropertiesBusiness;
import com.jml.cm.tools.PFTools;

public abstract class DBResourceBundle extends ResourceBundle {

	private static ApplicationContext context = ContextLoader.getCurrentWebApplicationContext();
	public static final ResourceBundle.Control DB_CONTROL = new DBControl();
	protected Class<? extends IResources> _class;
	
	private Properties properties;
	
	
	@Override
	protected Object handleGetObject(String key) {
		return emptyProperties() ? null : properties.getProperty(key);
	}

	@SuppressWarnings("unchecked")
	@Override
	public Enumeration<String> getKeys() {
		return emptyProperties() ? null : (Enumeration<String>) properties.propertyNames();
	}
	
	protected boolean emptyProperties() {
		return properties == null;
	}
	
	protected static class DBControl extends Control {

		@Override
        public ResourceBundle newBundle(String baseName, Locale locale, String format, ClassLoader loader, boolean reload)
                throws IllegalAccessException, InstantiationException, IOException
        {
			DBResourceBundle bundle = null;
			
			if (locale != null 
					&& StringUtils.isNotBlank(locale.getLanguage()) 
					&& StringUtils.isNotBlank(locale.getCountry()))
			{
				if (baseName.equals("messages"))
				{
		            bundle = new MessagesResourceBundle(IMessagesBusiness.class);
		            bundle.loadProperties(locale);
				}
				else if (baseName.equals("systemProperties"))
				{
		            bundle = new SystemPropertiesResourceBundle(ISystemPropertiesBusiness.class);
		            bundle.loadProperties(locale);
				}
			}
			
			return bundle;
        }
    }

	protected void loadProperties(Locale locale) {
		this.properties = getProperties(locale);
	}
	
	private Properties getProperties(Locale locale) {
		return context.getBean(_class).fetchAllFor(locale);
	}

	public void reload() {
		properties = getProperties(PFTools.getLocale());
	}
}
