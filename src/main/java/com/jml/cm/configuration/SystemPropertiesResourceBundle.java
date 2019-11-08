package com.jml.cm.configuration;

import java.io.IOException;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;

import com.jml.cm.business.ISystemPropertiesBusiness;

public class SystemPropertiesResourceBundle extends DBResourceBundle {

	public SystemPropertiesResourceBundle() {
        super("systemProperties");
    }

	public SystemPropertiesResourceBundle(Properties properties) {
		this();
        this.properties = properties;
    }
	
	
	@Override
	public void reload() {
		
		ISystemPropertiesBusiness business = context.getBean(ISystemPropertiesBusiness.class);
		properties = business.fetchAll();
	}

	protected static class DBControl extends Control {

		@Override
        public ResourceBundle newBundle(String baseName, Locale locale, String format, ClassLoader loader, boolean reload)
                throws IllegalAccessException, InstantiationException, IOException
        {
			ISystemPropertiesBusiness business = context.getBean(ISystemPropertiesBusiness.class);
            Properties properties = business.fetchAll();
            return new MessagesResourceBundle(properties);
        }
    }
}
