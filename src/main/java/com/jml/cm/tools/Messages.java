package com.jml.cm.tools;

import java.util.Locale;
import java.util.ResourceBundle;

import javax.inject.Singleton;

import com.jml.cm.base.JmlLogger;
import com.jml.cm.configuration.MessagesResourceBundle;
import com.jml.cm.configuration.SystemPropertiesResourceBundle;

@Singleton
public class Messages extends JmlLogger {

	private static Messages instance;
	private ResourceBundle messages, systemProperties;
	private Locale locale;
	
	
	private Messages(Locale l) {
		
		locale = l;
		init();
	}
	
	
	public static Messages getInstance(Locale locale) {
		
		if (instance == null) 
		{
			instance = new Messages(locale);
		}
		return instance;
	}
	
	private void init() {
		
		try
		{
			messages = new MessagesResourceBundle();
			systemProperties = new SystemPropertiesResourceBundle();
		}
		catch (Exception e) 
		{
			logError(e, "locale: " + locale);
		}
	}
	
	public static String getLabel(String key) {
		
		try
		{
			return instance.getMessages().getString(key);
		}
		catch (Exception ex)
		{
			return key;
		}
	}
	
	public static String getSystemProperty(String key) {
		
		try
		{
			return instance.getSystemProperties().getString(key);
		}
		catch (Exception ex)
		{
			return key;
		}
	}
	
	public static void reloadLabels() {
		((MessagesResourceBundle) instance.getMessages()).reload();
	}
	
	public static void reloadSystemProperties() {
		((SystemPropertiesResourceBundle) instance.getSystemProperties()).reload();
	}

	private ResourceBundle getMessages() {
		return messages;
	}

	private ResourceBundle getSystemProperties() {
		return systemProperties;
	}
}
