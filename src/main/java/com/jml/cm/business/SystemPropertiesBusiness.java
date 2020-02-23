package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import com.jml.cm.dao.SystemPropertiesDao;
import com.jml.cm.model.utils.SystemProperties;

public interface SystemPropertiesBusiness extends BaseBusiness<Long, SystemProperties, SystemPropertiesDao>, Resources {

	@Override
	Properties fetchAllFor(Locale locale);
}
