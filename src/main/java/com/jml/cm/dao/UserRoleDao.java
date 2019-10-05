package com.jml.cm.dao;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;

import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;

@Repository
public class UserRoleDao extends BaseDao<Long, UserRole> implements IUserRoleDao {

	private static final long serialVersionUID = -5659701639947976147L;

	public UserRoleDao() {
		super(UserRole.class);
	}

	@Override
	public List<UserRole> fetch(UserRoleQuery query, UserContext userContext) {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<UserRole> criteriaQuery = getRootCriteria(cb);
        
        return createQuery(criteriaQuery)
        		.getResultList();
	}
}
