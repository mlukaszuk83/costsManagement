package com.jml.cm.managedbeans.converters;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.inject.Named;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;

import com.jml.cm.base.Identifier;

@Named
@Scope("request")
public class Model implements Converter<Identifier> {

	@Autowired
	private Cache cache;

	@Override
	public Identifier getAsObject(FacesContext fc, UIComponent uic, String string) {
		return cache.getValue(string);
	}

	@Override
	public String getAsString(FacesContext fc, UIComponent uic, Identifier value) {
		return cache.getKey(value);
	}
}
