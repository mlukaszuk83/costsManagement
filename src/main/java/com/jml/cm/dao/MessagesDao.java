package com.jml.cm.dao;

import java.util.List;
import java.util.Locale;
import java.util.Properties;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.utils.Messages;

@Repository
public class MessagesDao extends BaseDao<Long, Messages> implements IMessagesDao {

	private static final long serialVersionUID = 7603350555068824761L;

	public MessagesDao() {
		super(Messages.class);
	}

	@Override
	public Properties getResourceBundlePropertiesFor(Locale locale) {
		
		if (locale == null || StringUtils.isBlank(locale.getLanguage()) || StringUtils.isBlank(locale.getCountry()))
		{
			return null;
		}

		CriteriaBuilder cb = getCriteriaBuilder();
		CriteriaQuery<Object[]> criteriaQuery = cb.createQuery(Object[].class);
		Root<Messages> message = criteriaQuery.from(Messages.class);
		criteriaQuery
			.select(cb.array(message.get("key"), message.get("value")))
			.where(cb.equal(message.get("language"), locale.getLanguage()), 
					cb.equal(message.get("country"), locale.getCountry()));
		
		Properties properties = new Properties();
		List<Object[]> results = getSession().createQuery(criteriaQuery).getResultList();
		results.forEach(array -> {
			properties.put(array[0], array[1]);
		});		
		
		return properties;
	}
}
