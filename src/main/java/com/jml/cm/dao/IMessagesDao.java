package com.jml.cm.dao;

import java.util.Locale;
import java.util.Properties;

import com.jml.cm.base.IBaseDao;
import com.jml.cm.model.utils.Messages;

public interface IMessagesDao extends IBaseDao<Long, Messages> {

	/**
	 * Fetches properties (key -> value) for given Locale's language
	 * @param locale
	 * @return
	 */
	Properties getResourceBundlePropertiesFor(Locale locale);
}
