package com.jml.cm.managedbeans;

import javax.inject.Inject;
import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseBean;
import com.jml.cm.business.UserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.tools.Messages;
import com.jml.cm.tools.PFTools;

@Named
@Scope("session")
public class UserSession extends BaseBean {

	private static final long serialVersionUID = -4749749876127501945L;
	
	private final UserBusiness userBusiness;
	private final Menu menu;
	
	private String login;
	private String password;
	
	private UserContext userContext;

	@Inject
	public UserSession(UserBusiness userBusiness, Menu menu) {
		this.userBusiness = userBusiness;
		this.menu = menu;
		Messages.getInstance(PFTools.getLocale());
	}
	
	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true);
		}
		
		return initialized;
	}
	
	public String getLogin() {
		return login;
	}
	
	public void setLogin(String login) {
		this.login = login;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public UserContext getUserContext() {
		return userContext;
	}

	public void onLogIn() {
		
		try 
		{
			User user = userBusiness.authenticateUser(login, password);
			userContext = new UserContext(user);
			menu.setInitialized(true);
			PFTools.addCallbackParam("notLoggedIn", Boolean.FALSE);
			redirectTo("page.start");
		} 
		catch (Exception e) 
		{
			menu.setInitialized(false);
			PFTools.addCallbackParam("notLoggedIn", Boolean.TRUE);
		}
		
		login = null;
		password = null;
	}
	
	public void onLogOut() {
		userContext = null;
		menu.setInitialized(false);
		redirectTo("page.default");
	}
	
	public void reloadLabels() {
		Messages.reloadLabels();
	}
}
