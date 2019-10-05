package com.jml.cm.managedbeans;

import java.util.List;

import javax.inject.Named;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.business.IUserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.user.ext.UserQuery;

@Named
@Scope("view")
public class Users extends BaseSessionBean {

	private static final long serialVersionUID = 2355906413954158492L;
	
	@Autowired
	private IUserBusiness iUserBusiness;
	
	private List<User> list;
	private UserQuery query;

	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			query = new UserQuery();
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}

	public List<User> getList() {
		
		if (list == null)
		{
			list = iUserBusiness.fetchUsers(query, getUserContext());
		}
		return list;
	}

	public UserQuery getQuery() {
		return query;
	}
	
	public void search() {
		list = null;
	}
	
	public void clear() {
		query.clearFilters();
		search();
	}
}
