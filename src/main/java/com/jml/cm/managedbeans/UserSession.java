package com.jml.cm.managedbeans;

import java.io.IOException;

import javax.inject.Named;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseBean;
import com.jml.cm.business.IUserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.tools.Messages;
import com.jml.cm.tools.PFTools;

@Named
@Scope("session")
public class UserSession extends BaseBean {

	private static final long serialVersionUID = -4749749876127501945L;
	
	@Autowired
	private IUserBusiness iUserBusiness;
	
	@Autowired
	private Menu menu;
	
	private String login;
	private String password;
	
	private UserContext userContext;
	
	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true);
			Messages.getInstance(PFTools.getLocale());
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
			User user = iUserBusiness.authenticateUser(login, password);
			userContext = new UserContext(user);
			menu.setInitialized(true);
			PFTools.addCallbackParam("notLoggedIn", false);
			redirect("page.start");
		} 
		catch (Exception e) 
		{
			menu.setInitialized(false);
			PFTools.addCallbackParam("notLoggedIn", true);
		}
		
		login = null;
		password = null;
	}
	
	public void onLogOut() {
		
		userContext = null;
		menu.setInitialized(false);
		redirect("page.default");
	}
	
	public void reloadLabels() {
		Messages.reloadLabels();
	}
	
	private void redirect(String page) {
		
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
