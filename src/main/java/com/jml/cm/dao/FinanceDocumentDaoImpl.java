package com.jml.cm.dao;

import static com.jml.cm.tools.CollectionTools.isNotEmpty;
import static com.jml.cm.tools.StringTools.prepareLikeExpression;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;
import com.jml.cm.tools.StringTools.MATCH_MODE;

@Repository
class FinanceDocumentDaoImpl extends BaseDaoImpl<Long, FinanceDocument> implements FinanceDocumentDao {

	private static final long serialVersionUID = 5314519054606776502L;

	public FinanceDocumentDaoImpl(SessionFactory sessionFactory) {
		super(sessionFactory, FinanceDocument.class);
	}

	@Override
	public List<FinanceDocument> fetch(FinanceDocumentQuery query, UserContext userContext) {

		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<FinanceDocument> criteriaQuery = getRootCriteria(cb);
		Root<FinanceDocument> root = getRoot(criteriaQuery);
		
		List<Predicate> predicates = new ArrayList<>();
		predicates.add(cb.equal(root.join("role").get("code"), query.getRoleCode()));
		
		if (StringUtils.isNotBlank(query.getName()))
		{
			predicates.add(cb.like(root.get("name"), prepareLikeExpression(query.getName(), MATCH_MODE.ANY)));
		}
		
		if (query.getDateFrom() != null)
		{
			predicates.add(cb.greaterThanOrEqualTo(root.get("date"), query.getDateFrom()));
		}
		
		if (query.getDateTo() != null)
		{
			predicates.add(cb.lessThanOrEqualTo(root.get("date"), query.getDateTo()));
		}
		
		if (query.getNetUnitAmountFrom() != null) 
		{
			predicates.add(cb.greaterThanOrEqualTo(root.get("systemCurrencyNetUnitAmount"), query.getNetUnitAmountFrom()));
		}
		
		if (query.getNetUnitAmountTo() != null)
		{
			predicates.add(cb.lessThanOrEqualTo(root.get("systemCurrencyNetUnitAmount"), query.getNetUnitAmountTo()));
		}
		
		if (isNotEmpty(query.getKinds()))
		{
			predicates.add(cb.equal(root.get("kind"), query.getKinds()));
		}
		
		if (isNotEmpty(query.getStatuses()))
		{
			predicates.add(cb.equal(root.get("status"), query.getStatuses()));
		}
		
		if (isNotEmpty(query.getTypes()))
		{
			predicates.add(cb.equal(root.get("type"), query.getTypes()));
		}
		
		if (isNotEmpty(predicates))
		{
			criteriaQuery.where(predicates.toArray(Predicate[]::new));
		}
		
        return manyResults(criteriaQuery);
	}
}
