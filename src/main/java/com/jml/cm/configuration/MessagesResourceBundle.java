package com.jml.cm.configuration;

import java.util.ResourceBundle;

import com.jml.cm.business.IMessagesBusiness;
import com.jml.cm.business.IResources;
import com.jml.cm.tools.PFTools;

public class MessagesResourceBundle extends DBResourceBundle {

	public MessagesResourceBundle() {
		this(IMessagesBusiness.class);
		setParent(ResourceBundle.getBundle("messages", PFTools.getLocale(), DB_CONTROL));
    }

	public MessagesResourceBundle(Class<? extends IResources> _class) {
		this._class = _class;
    }
}
