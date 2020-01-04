package com.jml.cm.business;

import java.util.List;

import com.jml.cm.base.IBaseBusiness;
import com.jml.cm.dao.IUserRoleDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

public interface IUserRoleBusiness extends IBaseBusiness<Long, UserRole, IUserRoleDao> {

	/**
	 * Gets all users roles for given query criteria.
	 * 
	 * @param query
	 * @param userContext
	 * @return
	 */
	List<UserRole> fetch(UserRoleQuery query, UserContext userContext);
}
