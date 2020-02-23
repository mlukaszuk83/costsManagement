package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.dao.MessagesDao;
import com.jml.cm.model.utils.Messages;

@Service
@Transactional
class MessagesBusinessImpl extends BaseBusinessImpl<Long, Messages, MessagesDao> implements MessagesBusiness {

	private static final long serialVersionUID = 3233278629745386727L;

	public MessagesBusinessImpl(MessagesDao dao) {
		super(dao);
	}

	@Override
	public Properties fetchAllFor(Locale locale) {
		return dao.fetchAllFor(locale);
	}
}
