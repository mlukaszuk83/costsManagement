package com.jml.cm.dao;

import java.util.List;
import java.util.Properties;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.utils.SystemProperties;

@Repository
public class SystemPropertiesDao extends BaseDao<Long, SystemProperties> implements ISystemPropertiesDao {

	private static final long serialVersionUID = 128878620226383607L;

	public SystemPropertiesDao(SessionFactory sessionFactory) {
		super(sessionFactory, SystemProperties.class);
	}

	@Override
	public Properties fetchAll() {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<Object[]> criteriaQuery = cb.createQuery(Object[].class);
		Root<SystemProperties> message = criteriaQuery.from(SystemProperties.class);
		criteriaQuery
			.select(cb.array(message.get("key"), message.get("value")));
		
		Properties properties = new Properties();
		List<Object[]> results = getSession().createQuery(criteriaQuery).getResultList();
		results.forEach(array -> {
			properties.put(array[0], array[1]);
		});		
		
		return properties;
	}
}
