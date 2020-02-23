package com.jml.cm.configuration;

import java.util.ResourceBundle;

import com.jml.cm.business.Resources;
import com.jml.cm.business.SystemPropertiesBusiness;
import com.jml.cm.tools.PFTools;

public class SystemPropertiesResourceBundle extends DBResourceBundle {

	public SystemPropertiesResourceBundle() {
		this(SystemPropertiesBusiness.class);
		setParent(ResourceBundle.getBundle("systemProperties", PFTools.getLocale(), DB_CONTROL));
    }

	public SystemPropertiesResourceBundle(Class<? extends Resources> _class) {
		this._class = _class;
    }
}
