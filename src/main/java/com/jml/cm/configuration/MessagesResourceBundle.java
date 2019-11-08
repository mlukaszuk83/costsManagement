package com.jml.cm.configuration;

import java.io.IOException;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;

import com.jml.cm.business.IMessagesBusiness;

public class MessagesResourceBundle extends DBResourceBundle {

	public MessagesResourceBundle() {
        super("messages");
    }

	public MessagesResourceBundle(Properties properties) {
		this();
        this.properties = properties;
    }

	public void reload() {
		
		IMessagesBusiness business = context.getBean(IMessagesBusiness.class);
		properties = business.getResourceBundlePropertiesFor(getLocale());
	}

	protected static class DBControl extends Control {

		@Override
        public ResourceBundle newBundle(String baseName, Locale locale, String format, ClassLoader loader, boolean reload)
                throws IllegalAccessException, InstantiationException, IOException
        {
			IMessagesBusiness business = context.getBean(IMessagesBusiness.class);
            Properties properties = business.getResourceBundlePropertiesFor(locale);
            return new MessagesResourceBundle(properties);
        }
    }
}
