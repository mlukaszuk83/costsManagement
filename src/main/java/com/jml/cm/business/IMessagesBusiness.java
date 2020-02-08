package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import com.jml.cm.dao.IMessagesDao;
import com.jml.cm.model.utils.Messages;

public interface IMessagesBusiness extends IBaseBusiness<Long, Messages, IMessagesDao>, IResources {

	/**
	 * Fetches properties (key -> value) for given Locale's language
	 * @param locale
	 * @return
	 */
	@Override
	Properties fetchAllFor(Locale locale);
}
