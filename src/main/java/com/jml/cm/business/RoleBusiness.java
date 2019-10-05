package com.jml.cm.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.base.BaseBusiness;
import com.jml.cm.dao.IRoleDao;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;

@Service
@Transactional
public class RoleBusiness extends BaseBusiness<Long, Role, IRoleDao> implements IRoleBusiness {

	private static final long serialVersionUID = -2895519510960640014L;

	@Autowired
	public RoleBusiness(IRoleDao dao) {
		super(dao);
	}

	@Override
	public List<Role> fetchAll(UserContext userContext) {
		return dao.fetchAll(userContext);
	}
}
