package com.jml.cm.business;

import java.util.List;

import com.jml.cm.dao.RoleDao;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.enums.RoleCode;

public interface RoleBusiness extends BaseBusiness<Long, Role, RoleDao> {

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
