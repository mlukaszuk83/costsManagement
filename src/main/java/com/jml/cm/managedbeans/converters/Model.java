package com.jml.cm.managedbeans.converters;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.inject.Inject;
import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.Identifier;

@Named
@Scope("request")
public class Model implements Converter<Identifier<Long>> {

	private final Cache cache;

	@Inject
	public Model(Cache cache) {
		this.cache = cache;
	}

	@Override
	public Identifier<Long> getAsObject(FacesContext fc, UIComponent uic, String string) {
		return cache.getValue(string);
	}

	@Override
	public String getAsString(FacesContext fc, UIComponent uic, Identifier<Long> value) {
		return cache.getKey(value);
	}
}
