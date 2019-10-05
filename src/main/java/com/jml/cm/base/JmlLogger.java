package com.jml.cm.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.jml.cm.model.authentication.UserContext;

public abstract class JmlLogger {

	protected Logger log = LogManager.getLogger(this.getClass());

	protected void logError(Exception e, UserContext context, Object... params) {
		log.error(e.getMessage()); //TODO:
	}
	
	protected void logError(Exception e, Object... params) {
		log.error(e.getMessage()); //TODO:
	}
}
