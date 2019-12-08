package com.jml.cm.configuration;

import java.util.ResourceBundle;

import com.jml.cm.business.IResources;
import com.jml.cm.business.ISystemPropertiesBusiness;
import com.jml.cm.tools.PFTools;

public class SystemPropertiesResourceBundle extends DBResourceBundle {

	public SystemPropertiesResourceBundle() {
		this(ISystemPropertiesBusiness.class);
		setParent(ResourceBundle.getBundle("systemProperties", PFTools.getLocale(), DB_CONTROL));
    }

	public SystemPropertiesResourceBundle(Class<? extends IResources> _class) {
		this._class = _class;
    }
}
