package com.jml.cm.managedbeans;

import javax.inject.Named;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseBean;
import com.jml.cm.business.IUserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.tools.Messages;
import com.jml.cm.tools.PFTools;

@Named
@Scope("view")
public class AddUser extends BaseBean {

	private static final long serialVersionUID = -8866370983198810647L;
	
	@Autowired
	private UserSession userSession;
	
	@Autowired
	private IUserBusiness iUserBusiness;
	
	private User user;

	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true); //TODO: uprawnienia
			user = new User();
		}
		return initialized;
	}

	public User getUser() {
		return user;
	}

	public void save() {
		
		try
		{
			iUserBusiness.create(user, userSession.getUserContext());
			user = new User();
			PFTools.throwInfo(Messages.getLabel("addUser.save.success"));
		}
		catch (Exception e) 
		{
			PFTools.throwError(e.getMessage());
		}
	}
}
