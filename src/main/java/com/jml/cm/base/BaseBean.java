package com.jml.cm.base;

import java.io.IOException;
import java.io.Serializable;

import com.jml.cm.tools.PFTools;

public abstract class BaseBean extends JmlLogger implements Serializable {

	private static final long serialVersionUID = -4166831281468494542L;

	protected boolean initialized;
	private boolean firstInit = true;
	
	public abstract boolean isInitialized();
	
	protected void setInitialized(boolean initialized) {
		this.initialized = initialized;
		this.firstInit = false;
	}

	public boolean isFirstInit() {
		return firstInit;
	}
	
	public void redirectTo(String page) {
		
		try 
		{
			PFTools.redirectTo(page);
		} 
		catch (IOException e) 
		{
			logError(e, "page: " + page);
		}
	}
}
