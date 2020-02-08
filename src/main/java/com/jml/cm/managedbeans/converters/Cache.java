package com.jml.cm.managedbeans.converters;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

import javax.inject.Named;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.jml.cm.base.Identifier;

@Named
@Component
@Scope("view")
public class Cache implements Serializable {

	private static final long serialVersionUID = 936249799560207364L;
	
	private ConcurrentHashMap<String, Identifier<Long>> instance = new ConcurrentHashMap<>();
	
	public Identifier<Long> getValue(String key) {
		return StringUtils.isBlank(key) ? null : instance.get(key);
	}
	
	public String getKey(Identifier<Long> value) {
		return value == null ? StringUtils.EMPTY : computeKeyIfAbsent(value);
	}
	
	private String computeKeyIfAbsent(Identifier<Long> value) {	
		String key = createKey(value);
		computeIfAbsent(key, value);
		return key;
	}
	
	private String createKey(Identifier<Long> value) {
		return value.getClass().getSimpleName() + "_" + value.getId();
	}
	
	private void computeIfAbsent(String key, Identifier<Long> value) {
		instance.computeIfAbsent(key, k -> value);
	}
}
