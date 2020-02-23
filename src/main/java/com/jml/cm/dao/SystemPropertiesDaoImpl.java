package com.jml.cm.dao;

import java.util.List;
import java.util.Properties;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.model.utils.SystemProperties;

@Repository
class SystemPropertiesDaoImpl extends BaseDaoImpl<Long, SystemProperties> implements SystemPropertiesDao {

	private static final long serialVersionUID = 128878620226383607L;

	public SystemPropertiesDaoImpl(SessionFactory sessionFactory) {
		super(sessionFactory, SystemProperties.class);
	}

	@Override
	public Properties fetchAll() {
		
		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<Object[]> criteriaQuery = cb.createQuery(Object[].class);
		Root<SystemProperties> message = criteriaQuery.from(SystemProperties.class);
		criteriaQuery
			.select(cb.array(message.get("key"), message.get("value")));
		
		List<Object[]> results = manyNonModelResults(criteriaQuery);
		Properties properties = new Properties();
		results.forEach(array -> properties.put(array[0], array[1]));		
		
		return properties;
	}
}
