package com.jml.cm.dao;

import java.util.Properties;

import com.jml.cm.base.IBaseDao;
import com.jml.cm.model.utils.SystemProperties;

public interface ISystemPropertiesDao extends IBaseDao<Long, SystemProperties> {

	Properties fetchAll();
}
