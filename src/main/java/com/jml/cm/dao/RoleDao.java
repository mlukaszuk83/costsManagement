package com.jml.cm.dao;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.UserContext;

@Repository
public class RoleDao extends BaseDao<Long, Role> implements IRoleDao {

	private static final long serialVersionUID = 8510894675806584423L;

	public RoleDao(SessionFactory sessionFactory) {
		super(sessionFactory, Role.class);
	}

	@Override
	public List<Role> fetchAll(UserContext userContext) {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<Role> criteriaQuery = getRootCriteria(cb);
		getRoot(criteriaQuery);
        
        return createQuery(criteriaQuery)
        		.getResultList();
	}
}
