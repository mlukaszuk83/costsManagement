package com.jml.cm.dao;

import java.util.List;

import com.jml.cm.base.IBaseDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

public interface IUserRoleDao extends IBaseDao<Long, UserRole> {

	/**
	 * Gets all users roles for given query criteria.
	 * 
	 * @param userContext
	 * @return
	 */
	List<UserRole> fetch(UserRoleQuery query, UserContext userContext);
}
