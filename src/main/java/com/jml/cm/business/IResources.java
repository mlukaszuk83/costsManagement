package com.jml.cm.business;

import java.io.Serializable;
import java.util.Locale;
import java.util.Properties;

public interface IResources extends Serializable {

	Properties fetchAllFor(Locale locale);
}
