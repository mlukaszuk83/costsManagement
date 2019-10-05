package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.base.BaseBusiness;
import com.jml.cm.dao.IMessagesDao;
import com.jml.cm.model.utils.Messages;

@Service
@Transactional
public class MessagesBusiness extends BaseBusiness<Long, Messages, IMessagesDao> implements IMessagesBusiness {

	private static final long serialVersionUID = 3233278629745386727L;

	@Autowired
	public MessagesBusiness(IMessagesDao dao) {
		super(dao);
	}

	@Override
	public Properties getResourceBundlePropertiesFor(Locale locale) {
		return dao.getResourceBundlePropertiesFor(locale);
	}
}
