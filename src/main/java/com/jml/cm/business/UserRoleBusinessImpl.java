package com.jml.cm.business;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.dao.UserRoleDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

@Service
@Transactional
class UserRoleBusinessImpl extends BaseBusinessImpl<Long, UserRole, UserRoleDao> implements UserRoleBusiness {

	private static final long serialVersionUID = -474923357743355439L;

	public UserRoleBusinessImpl(UserRoleDao dao) {
		super(dao);
	}

	@Override
	public List<UserRole> fetch(UserRoleQuery query, UserContext userContext) {
		return dao.fetch(query, userContext);
	}
}
