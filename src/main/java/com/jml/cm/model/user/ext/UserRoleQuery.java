package com.jml.cm.model.user.ext;

import java.util.List;

import com.jml.cm.base.IFilter;
import com.jml.cm.model.authentication.Role;

public class UserRoleQuery implements IFilter {

	private static final long serialVersionUID = -6887932992874925299L;
	
	private String userName;
	private String userSurname;
	
	private List<Role> roles;
	
	
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserSurname() {
		return userSurname;
	}

	public void setUserSurname(String userSurname) {
		this.userSurname = userSurname;
	}

	public List<Role> getRoles() {
		return roles;
	}

	public void setRoles(List<Role> roles) {
		this.roles = roles;
	}

	@Override
	public void clearFilters() {	
		userName = null;
		userSurname = null;
		roles = null;
	}
}
