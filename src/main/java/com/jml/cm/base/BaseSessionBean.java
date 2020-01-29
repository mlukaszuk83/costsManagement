package com.jml.cm.base;

import java.util.Locale;

import com.jml.cm.managedbeans.UserSession;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.tools.PFTools;

public abstract class BaseSessionBean extends BaseBean {

	private static final long serialVersionUID = 847301926102145824L;

	protected final UserSession userSession;
	
	protected BaseSessionBean(UserSession userSession) {
		this.userSession = userSession;
	}
	
	protected UserContext getUserContext() {
		return userSession.getUserContext();
	}
	
	public Locale getCurrentLocale() {
		return PFTools.getLocale();
	}
}
