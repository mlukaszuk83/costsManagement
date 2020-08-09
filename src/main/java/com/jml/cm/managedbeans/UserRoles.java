package com.jml.cm.managedbeans;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.QueryBean;
import com.jml.cm.business.RoleBusiness;
import com.jml.cm.business.UserBusiness;
import com.jml.cm.business.UserRoleBusiness;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

@Named
@Scope("view")
public class UserRoles extends BaseSessionBean implements QueryBean {

	private static final long serialVersionUID = 8632199179908669127L;
	
	private final RoleBusiness roleBusiness;
	private final UserRoleBusiness userRoleBusiness;
	private final UserBusiness userBusiness;
	private final UserRoleQuery query;
	
	private List<Role> roles;
	private List<UserRole> list;
	private List<User> users;
	
	private UserRole selectedUserRole;


	@Inject
	public UserRoles(UserSession userSession, RoleBusiness roleBusiness, UserRoleBusiness userRoleBusiness, UserBusiness userBusiness) {
		super(userSession);
		this.roleBusiness = roleBusiness;
		this.userRoleBusiness = userRoleBusiness;
		this.userBusiness = userBusiness;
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
			roles = roleBusiness.fetchAll(getUserContext());
		}
		return roles;
	}

	public List<UserRole> getList() {
		
		if (list == null) 
		{
			list = userRoleBusiness.fetch(query, getUserContext());
		}
		return list;
	}

	public List<User> getUsers() {
		
		if (users == null)
		{
			users = userBusiness.fetchAll(getUserContext());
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
