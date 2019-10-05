package com.jml.cm.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.base.BaseBusiness;
import com.jml.cm.dao.IUserRoleDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

@Service
@Transactional
public class UserRoleBusiness extends BaseBusiness<Long, UserRole, IUserRoleDao> implements IUserRoleBusiness {

	private static final long serialVersionUID = -474923357743355439L;

	@Autowired
	public UserRoleBusiness(IUserRoleDao dao) {
		super(dao);
	}

	@Override
	public List<UserRole> fetch(UserRoleQuery query, UserContext userContext) {
		return dao.fetch(query, userContext);
	}
}
