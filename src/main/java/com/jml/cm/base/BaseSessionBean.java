package com.jml.cm.base;

import org.springframework.beans.factory.annotation.Autowired;

import com.jml.cm.managedbeans.UserSession;
import com.jml.cm.model.authentication.UserContext;

public abstract class BaseSessionBean extends BaseBean {

	private static final long serialVersionUID = 847301926102145824L;

	@Autowired
	protected UserSession userSession;
	
	protected UserContext getUserContext() {
		return userSession.getUserContext();
	}
}
