package com.jml.cm.dao;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.user.ext.UserQuery;
import com.jml.cm.tools.StringTools;
import com.jml.cm.tools.StringTools.MATCH_MODE;

@Repository
public class UserDao extends BaseDao<Long, User> implements IUserDao {

	private static final long serialVersionUID = 3082803212691202377L;

	public UserDao(SessionFactory sessionFactory) {
		super(sessionFactory, User.class);
	}
	
	@Override
	public boolean exists(String login) {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<Long> criteriaQuery = cb.createQuery(Long.class);
		Root<User> root = criteriaQuery.from(User.class);
		criteriaQuery
			.select(cb.count(root.get("id")))
			.where(cb.equal(root.get("login"), login));
		
		Long count = getSession().createQuery(criteriaQuery).getSingleResult();
		
		return count > 0L;
	}

	@Override
	public User getByLogin(String login) {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<User> criteriaQuery = getRootCriteria(cb);
        Root<User> root = getRoot(criteriaQuery);
        Predicate whereClause = cb.equal(root.get("login"), login);
        
        return getSingleResult(criteriaQuery, root, whereClause);
	}
	
	@Override
	public List<User> fetch(UserQuery query, UserContext userContext) {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<User> criteriaQuery = getRootCriteria(cb);
        Root<User> root = getRoot(criteriaQuery);
        
        if (StringUtils.isNotBlank(query.getKeyword()))
        {
	        String keyword = StringTools.prepareLikeExpression(query.getKeyword(), MATCH_MODE.ANY);
	        Predicate whereClause = cb.or(cb.like(root.get("login"), keyword), 
	        		cb.like(root.get("name"), keyword),
	        		cb.like(root.get("surname"), keyword),
	        		cb.like(root.get("email"), keyword));
	        
	        criteriaQuery.where(whereClause);
        }
        
        return createQuery(criteriaQuery)
        		.getResultList();
	}

	@Override
	public List<User> fetchAll(UserContext userContext) {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<User> criteriaQuery = getRootCriteria(cb);
		getRoot(criteriaQuery);
        
        return createQuery(criteriaQuery)
        		.getResultList();
	}
}
