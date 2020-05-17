package com.jml.cm.dao;

import java.util.List;

import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.enums.RoleCode;

public interface RoleDao extends BaseDao<Long, Role> {

	/**
	 * Gets all roles.
	 * 
	 * @param userContext
	 * @return
	 */
	List<Role> fetchAll(UserContext userContext);
	
	/**
	 * Gets Role for given RoleCode.
	 * 
	 * @param code
	 * @return
	 */
	Role getFor(RoleCode code);
}
