package com.jml.cm.managedbeans.converters;

import java.util.concurrent.ConcurrentHashMap;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.inject.Named;

import org.apache.commons.lang3.StringUtils;

@Named
public class Enums implements Converter<Enum<?>>{

	public static final String CACHE_KEY = "JSF_ENUMS_CONVERTER_OBJECT_CACHE";

	@Override
	public Enum<?> getAsObject(FacesContext fc, UIComponent uic, String key) {
		return getValueFor(key, fc);
	}

	@Override
	public String getAsString(FacesContext fc, UIComponent uic, Enum<?> value) {
		return getKeyFor(value, fc);
	}
	
	private Enum<?> getValueFor(String key, FacesContext fc) {
		return StringUtils.isBlank(key) ? null : getCache(fc).get(key);
	}

	private String getKeyFor(Enum<?> value, FacesContext fc) {
		String key = createKey(value);
		computeIfAbsent(key, value, fc);
		return key;
	}
	
	@SuppressWarnings("unchecked")
	private ConcurrentHashMap<String, Enum<?>> getCache(FacesContext fc) {
		return (ConcurrentHashMap<String, Enum<?>>) fc.getExternalContext()
				.getApplicationMap()
				.computeIfAbsent(CACHE_KEY, key -> new ConcurrentHashMap<String, Enum<?>>());
	}
	
	private String createKey(Enum<?> value) {
		return value == null
				? StringUtils.EMPTY
				: value.getClass().getSimpleName() + "_" + value.ordinal();
	}
	
	private void computeIfAbsent(String key, Enum<?> value, FacesContext fc) {
		getCache(fc).computeIfAbsent(key, k -> value);
	}
}
