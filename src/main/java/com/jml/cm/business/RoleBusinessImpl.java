package com.jml.cm.business;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.dao.RoleDao;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;

@Service
@Transactional
class RoleBusinessImpl extends BaseBusinessImpl<Long, Role, RoleDao> implements RoleBusiness {

	private static final long serialVersionUID = -2895519510960640014L;

	public RoleBusinessImpl(RoleDao dao) {
		super(dao);
	}

	@Override
	public List<Role> fetchAll(UserContext userContext) {
		return dao.fetchAll(userContext);
	}
}
