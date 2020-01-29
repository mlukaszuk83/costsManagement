package com.jml.cm.managedbeans;

import java.util.List;

import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.IQueryBean;
import com.jml.cm.business.IRoleBusiness;
import com.jml.cm.business.IUserBusiness;
import com.jml.cm.business.IUserRoleBusiness;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

@Named
@Scope("view")
public class UserRoles extends BaseSessionBean implements IQueryBean {

	private static final long serialVersionUID = 8632199179908669127L;
	
	private final IRoleBusiness iRoleBusiness;
	private final IUserRoleBusiness iUserRoleBusiness;
	private final IUserBusiness iUserBusiness;
	
	private List<Role> roles;
	private List<UserRole> list;
	private List<User> users;
	
	private UserRole selectedUserRole;
	private UserRoleQuery query;
	
	public UserRoles(UserSession userSession, IRoleBusiness iRoleBusiness, IUserRoleBusiness iUserRoleBusiness, IUserBusiness iUserBusiness) {
		super(userSession);
		this.iRoleBusiness = iRoleBusiness;
		this.iUserRoleBusiness = iUserRoleBusiness;
		this.iUserBusiness = iUserBusiness;
		this.query = new UserRoleQuery();
	}

	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}

	public List<Role> getRoles() {
		
		if (roles == null)
		{
			roles = iRoleBusiness.fetchAll(getUserContext());
		}
		return roles;
	}

	public List<UserRole> getList() {
		
		if (list == null) 
		{
			list = iUserRoleBusiness.fetch(query, getUserContext());
		}
		return list;
	}

	public List<User> getUsers() {
		
		if (users == null)
		{
			users = iUserBusiness.fetchAll(getUserContext());
		}
		return users;
	}

	public UserRole getSelectedUserRole() {
		return selectedUserRole;
	}

	public void setSelectedUserRole(UserRole selectedUserRole) {
		this.selectedUserRole = selectedUserRole;
	}

	@Override
	public UserRoleQuery getQuery() {
		return query;
	}
	
	@Override
	public void search() {
		list = null;
	}
	
	@Override
	public void clear() {
		query.clearFilters();
		search();
	}
	
	public void onEdit(UserRole ur) {
		selectedUserRole = ur;
	}
	
	public void delete(UserRole ur) {
		//TODO
	}
}
