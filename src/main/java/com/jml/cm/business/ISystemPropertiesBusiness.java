package com.jml.cm.business;

import java.util.Locale;
import java.util.Properties;

import com.jml.cm.base.IBaseBusiness;
import com.jml.cm.dao.ISystemPropertiesDao;
import com.jml.cm.model.utils.SystemProperties;

public interface ISystemPropertiesBusiness extends IBaseBusiness<Long, SystemProperties, ISystemPropertiesDao>, IResources {

	Properties fetchAllFor(Locale locale);
}
