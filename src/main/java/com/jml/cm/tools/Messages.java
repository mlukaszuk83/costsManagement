package com.jml.cm.tools;

import java.util.Locale;
import java.util.ResourceBundle;

import javax.inject.Singleton;

import com.jml.cm.base.JmlLogger;
import com.jml.cm.configuration.DBResourceBundle;

@Singleton
public class Messages extends JmlLogger {

	private static Messages instance;
	private static ResourceBundle messages;
	private static Locale locale;
	
	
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
			messages = ResourceBundle.getBundle("messages", locale, DBResourceBundle.DB_CONTROL);
		}
		catch (Exception e) 
		{
			logError(e, "locale: " + locale);
		}
	}
	
	public static String getLabel(String key) {
		
		try
		{
			return messages.getString(key);
		}
		catch (Exception ex)
		{
			return key;
		}
	}
	
	public static void reload() {
		((DBResourceBundle) messages).reload();
	}
}
