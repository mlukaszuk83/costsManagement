package com.jml.cm.managedbeans;

import java.util.List;

import javax.inject.Named;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.IQueryBean;
import com.jml.cm.business.IUserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.user.ext.UserQuery;

@Named
@Scope("view")
public class Users extends BaseSessionBean implements IQueryBean {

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
			list = iUserBusiness.fetch(query, getUserContext());
		}
		return list;
	}

	@Override
	public UserQuery getQuery() {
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
}
