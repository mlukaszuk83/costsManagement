package com.jml.cm.dao;

import java.util.Properties;

import com.jml.cm.model.utils.SystemProperties;

public interface SystemPropertiesDao extends BaseDao<Long, SystemProperties> {

	Properties fetchAll();
}
