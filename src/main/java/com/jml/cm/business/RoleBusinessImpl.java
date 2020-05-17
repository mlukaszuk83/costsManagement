package com.jml.cm.business;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jml.cm.dao.RoleDao;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.enums.RoleCode;

@Service
class RoleBusinessImpl extends BaseBusinessImpl<Long, Role, RoleDao> implements RoleBusiness {

	private static final long serialVersionUID = -2895519510960640014L;

	public RoleBusinessImpl(RoleDao dao) {
		super(dao);
	}

	@Override
	public List<Role> fetchAll(UserContext userContext) {
		return dao.fetchAll(userContext);
	}
	
	@Override
	public Role getFor(RoleCode code) {
		return dao.getFor(code);
	}
}
