package com.jml.cm.managedbeans;

import javax.inject.Inject;
import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.business.UserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.tools.PFTools;

@Named
@Scope("view")
public class AddUser extends BaseSessionBean {

	private static final long serialVersionUID = -8866370983198810647L;

	private final UserBusiness userBusiness;
	
	private User user;

	@Inject
	public AddUser(UserSession userSession, UserBusiness userBusiness) {
		super(userSession);
		this.userBusiness = userBusiness;
		this.user = new User();
	}

	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}

	public User getUser() {
		return user;
	}

	public void save() {
		
		try
		{
			userBusiness.create(user, getUserContext());
			user = new User();
			PFTools.showInfoMessage("addUser.save.success");
		}
		catch (Exception e) 
		{
			PFTools.showErrorMessage(e.getMessage());
		}
	}
}
