package com.jml.cm.managedbeans;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.QueryBean;
import com.jml.cm.business.UserBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.user.ext.UserQuery;

@Named
@Scope("view")
public class Users extends BaseSessionBean implements QueryBean {

	private static final long serialVersionUID = 2355906413954158492L;
	
	private final UserBusiness userBusiness;
	private final UserQuery query;
	
	private List<User> list;

	@Inject
	public Users(UserSession userSession, UserBusiness userBusiness) {
		super(userSession);
		this.userBusiness = userBusiness;
		this.query = new UserQuery();
	}

	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}

	public List<User> getList() {
		
		if (list == null)
		{
			list = userBusiness.fetch(query, getUserContext());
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
