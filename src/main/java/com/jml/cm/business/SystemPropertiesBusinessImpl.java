package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.dao.SystemPropertiesDao;
import com.jml.cm.model.utils.SystemProperties;

@Service
@Transactional
class SystemPropertiesBusinessImpl extends BaseBusinessImpl<Long, SystemProperties, SystemPropertiesDao> implements SystemPropertiesBusiness {

	private static final long serialVersionUID = -5988820932552783455L;
	
	public SystemPropertiesBusinessImpl(SystemPropertiesDao dao) {
		super(dao);
	}

	@Override
	public Properties fetchAllFor(Locale locale) {
		return dao.fetchAll();
	}
}
