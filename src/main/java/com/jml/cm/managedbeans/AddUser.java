package com.jml.cm.managedbeans;

import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.business.IUserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.tools.Messages;
import com.jml.cm.tools.PFTools;

@Named
@Scope("view")
public class AddUser extends BaseSessionBean {

	private static final long serialVersionUID = -8866370983198810647L;

	private final IUserBusiness iUserBusiness;
	
	private User user;
	
	public AddUser(UserSession userSession, IUserBusiness iUserBusiness) {
		super(userSession);
		this.iUserBusiness = iUserBusiness;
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
			iUserBusiness.create(user, getUserContext());
			user = new User();
			PFTools.throwInfo(Messages.getLabel("addUser.save.success"));
		}
		catch (Exception e) 
		{
			PFTools.throwError(e.getMessage());
		}
	}
}
