package com.jml.cm.dao;

import java.util.Locale;
import java.util.Properties;

import com.jml.cm.model.utils.Messages;

public interface MessagesDao extends BaseDao<Long, Messages> {

	/**
	 * Fetches properties (key -> value) for given Locale's language
	 * @param locale
	 * @return
	 */
	Properties fetchAllFor(Locale locale);
}
