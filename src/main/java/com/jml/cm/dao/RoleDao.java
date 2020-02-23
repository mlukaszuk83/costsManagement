package com.jml.cm.dao;

import java.util.List;

import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;

public interface RoleDao extends BaseDao<Long, Role> {

	/**
	 * Gets all roles.
	 * 
	 * @param userContext
	 * @return
	 */
	List<Role> fetchAll(UserContext userContext);
}
