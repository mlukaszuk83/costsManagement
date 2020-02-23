package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import com.jml.cm.dao.MessagesDao;
import com.jml.cm.model.utils.Messages;

public interface MessagesBusiness extends BaseBusiness<Long, Messages, MessagesDao>, Resources {

	/**
	 * Fetches properties (key -> value) for given Locale's language
	 * @param locale
	 * @return
	 */
	@Override
	Properties fetchAllFor(Locale locale);
}
