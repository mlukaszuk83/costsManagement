package com.jml.cm.dao;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

@Repository
public class FinanceDocumentDao extends BaseDao<Long, FinanceDocument> implements IFinanceDocumentDao {

	private static final long serialVersionUID = 5314519054606776502L;

	public FinanceDocumentDao() {
		super(FinanceDocument.class);
	}

	@Override
	public List<FinanceDocument> fetch(FinanceDocumentQuery query, UserContext userContext) {

		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<FinanceDocument> criteriaQuery = getRootCriteria(cb);
		Root<FinanceDocument> root = getRoot(criteriaQuery);
//		Join<UserRole, User> joinUser = root.join("user");
//		
//		List<Predicate> predicates = new ArrayList<>();
//		if (StringUtils.isNotBlank(query.getUserName()))
//		{
//			predicates.add(cb.equal(joinUser.get("name"), query.getUserName()));
//		}
//		
//		if (StringUtils.isNotBlank(query.getUserSurname()))
//		{
//			predicates.add(cb.equal(joinUser.get("surname"), query.getUserSurname()));
//		}
//		
//		if (CollectionTools.isNotEmpty(query.getRoles()))
//		{
//			predicates.add(cb.equal(root.get("roleId"), CollectionTools.getIds(query.getRoles())));
//		}
//		
//		if (CollectionTools.isNotEmpty(predicates))
//		{
//			criteriaQuery.where(predicates.toArray(Predicate[]::new));
//		}
		
        return createQuery(criteriaQuery)
        		.getResultList();
	}
}
