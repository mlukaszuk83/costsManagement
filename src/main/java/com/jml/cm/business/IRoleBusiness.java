package com.jml.cm.business;

import java.util.List;

import com.jml.cm.base.IBaseBusiness;
import com.jml.cm.dao.IRoleDao;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;

public interface IRoleBusiness extends IBaseBusiness<Long, Role, IRoleDao> {

	/**
	 * Gets all roles.
	 * 
	 * @param userContext
	 * @return
	 */
	List<Role> fetchAll(UserContext userContext);
}
