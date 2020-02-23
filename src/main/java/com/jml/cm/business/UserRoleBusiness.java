package com.jml.cm.business;

import java.util.List;

import com.jml.cm.dao.UserRoleDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

public interface UserRoleBusiness extends BaseBusiness<Long, UserRole, UserRoleDao> {

	/**
	 * Gets all users roles for given query criteria.
	 * 
	 * @param query
	 * @param userContext
	 * @return
	 */
	List<UserRole> fetch(UserRoleQuery query, UserContext userContext);
}
