package com.jml.cm.dao;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;

abstract class BaseDaoImpl<ModelId extends Serializable, DataModel> extends SessionFactoryBuilderImpl implements BaseDao<ModelId, DataModel> {

	private static final long serialVersionUID = -5201817120476641588L;
	
	private final Class<DataModel> type;
	
	
	public BaseDaoImpl(SessionFactory sessionFactory, Class<DataModel> type) {
		super(sessionFactory);
		this.type = type;
	}

	
	@Override
	public DataModel get(ModelId id) {
		return getSession().get(type, id);
	}

	@Override
	public void delete(DataModel model) {
		getSession().delete(model);	
	}

	@Override
	public void saveOrUpdate(DataModel model) {
		getSession().saveOrUpdate(model);
	}

	@Override
	public void update(DataModel model) {
		getSession().update(model);
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public DataModel merge(DataModel model) {
		return (DataModel) getSession().merge(model);
	}

	@Override
	public void refresh(DataModel model) {
		getSession().refresh(model);
	}

	@Override
	public void initialize(Set<DataModel> set) {
		Hibernate.initialize(set);
	}

	@Override
	public void initilizeIfNot(Set<DataModel> set) {
		
		if (!Hibernate.isInitialized(set))
		{
			initialize(set);
		}
	}

	@Override
	public void clear() {
		getSession().clear();
	}

	@Override
	public void evict(DataModel object) {
		getSession().evict(object);
	}

	@Override
	public void flush() {
		getSession().flush();
	}

	@Override
	@SuppressWarnings({ "deprecation", "unchecked" })
	public List<Map<String, Object>> executeQuery(String query) {
		return getSession()
				.createSQLQuery(query)
				.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP)
				.list();
	}

	@Override
	@SuppressWarnings("deprecation")
	public Query<?> prepareQuery(String query) {
		return getSession()
				.createSQLQuery(query)
				.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
	}

	@Override
	public void executeUpdate(String statement) {
		getSession()
			.createSQLQuery(statement)
			.executeUpdate();
	}
	
	@Override
	public Query<DataModel> createQuery(CriteriaQuery<DataModel> criteria) {
		return getSession().createQuery(criteria);
	}
	
	protected <T> Query<T> createNonModelQuery(CriteriaQuery<T> criteria) {
		return getSession().createQuery(criteria);
	}
	
	protected Session getSession() {
		return getSessionFactory().getCurrentSession();
	}
	
	protected CriteriaBuilder getCriteriaBuilder() {
		return getSession().getCriteriaBuilder();
	}
	
	protected CriteriaQuery<DataModel> getRootCriteria(CriteriaBuilder cb) {
		return cb.createQuery(type);
	}
	
	protected Root<DataModel> getRoot(CriteriaQuery<DataModel> criteriaQuery) {
		return criteriaQuery.from(type);
	}
	
	protected <T> T singleNonModelResult(CriteriaQuery<T> criteriaQuery) {
		return createNonModelQuery(criteriaQuery).getSingleResult();
	}
	
	protected DataModel singleResult(CriteriaQuery<DataModel> criteriaQuery) {
		return createQuery(criteriaQuery).getSingleResult();
	}
	
	protected DataModel singleResult(CriteriaQuery<DataModel> criteriaQuery, Root<DataModel> root, Predicate whereClause) {
		
		criteriaQuery
    		.select(root)
    		.where(whereClause);
    
		return singleResult(criteriaQuery);
	}
	
	protected List<DataModel> manyResults(CriteriaQuery<DataModel> criteriaQuery) {
		return createQuery(criteriaQuery).getResultList();
	}
	
	protected <T> List<T> manyNonModelResults(CriteriaQuery<T> criteriaQuery) {
		return createNonModelQuery(criteriaQuery).getResultList();
	}
	
	public ProjectionList prepareProjectionList(String[]... fields) {	
		return prepareProjections(Projections::property, fields);
	}
	
	public ProjectionList prepareProjectionListGroupBy(String[]... fields) {
		return prepareProjections(Projections::groupProperty, fields);
	}
	
	private ProjectionList prepareProjections(Function<String, PropertyProjection> projection, String[]... fields) {
		
		ProjectionList projList = Projections.projectionList();
		for (String[] array : fields)
		{
			for (String f : array)
			{
				projList.add(projection.apply(f), f);
			}
		}
		
		return projList;
	}
}
