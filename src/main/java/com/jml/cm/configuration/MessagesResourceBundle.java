package com.jml.cm.configuration;

import java.util.ResourceBundle;

import com.jml.cm.business.MessagesBusiness;
import com.jml.cm.business.Resources;
import com.jml.cm.tools.PFTools;

public class MessagesResourceBundle extends DBResourceBundle {

	public MessagesResourceBundle() {
		this(MessagesBusiness.class);
		setParent(ResourceBundle.getBundle("messages", PFTools.getLocale(), DB_CONTROL));
    }

	public MessagesResourceBundle(Class<? extends Resources> _class) {
		this._class = _class;
    }
}
