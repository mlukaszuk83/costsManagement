package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.base.BaseBusiness;
import com.jml.cm.dao.ISystemPropertiesDao;
import com.jml.cm.model.utils.SystemProperties;

@Service
@Transactional
public class SystemPropertiesBusiness extends BaseBusiness<Long, SystemProperties, ISystemPropertiesDao> implements ISystemPropertiesBusiness {

	private static final long serialVersionUID = -5988820932552783455L;
	
	@Autowired
	public SystemPropertiesBusiness(ISystemPropertiesDao dao) {
		super(dao);
	}

	@Override
	public Properties fetchAllFor(Locale locale) {
		return dao.fetchAll();
	}
}
