package com.jml.cm.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.authentication.UserRole;
import com.jml.cm.model.user.ext.UserRoleQuery;
import com.jml.cm.tools.CollectionTools;

@Repository
public class UserRoleDao extends BaseDao<Long, UserRole> implements IUserRoleDao {

	private static final long serialVersionUID = -5659701639947976147L;

	public UserRoleDao(SessionFactory sessionFactory) {
		super(sessionFactory, UserRole.class);
	}

	@Override
	public List<UserRole> fetch(UserRoleQuery query, UserContext userContext) {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<UserRole> criteriaQuery = getRootCriteria(cb);
		Root<UserRole> root = getRoot(criteriaQuery);
		Join<UserRole, User> joinUser = root.join("user");
		
		List<Predicate> predicates = new ArrayList<>();
		if (StringUtils.isNotBlank(query.getUserName()))
		{
			predicates.add(cb.equal(joinUser.get("name"), query.getUserName()));
		}
		
		if (StringUtils.isNotBlank(query.getUserSurname()))
		{
			predicates.add(cb.equal(joinUser.get("surname"), query.getUserSurname()));
		}
		
		if (CollectionTools.isNotEmpty(query.getRoles()))
		{
			predicates.add(cb.equal(root.get("roleId"), CollectionTools.getIds(query.getRoles())));
		}
		
		if (CollectionTools.isNotEmpty(predicates))
		{
			criteriaQuery.where(predicates.toArray(Predicate[]::new));
		}
		
        return createQuery(criteriaQuery)
        		.getResultList();
	}
}
