package com.jml.cm.model.utils;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.jml.cm.base.BaseModel;

@Entity
@Table
public class SystemProperties extends BaseModel<Long> {

	private static final long serialVersionUID = 260696365936518309L;

	@Column(name = "propertyKey")
	private String key;
	
	@Column(name = "propertyValue")
	private String value;
	
	
	public SystemProperties() {}
	
	public SystemProperties(Long id) {
		super(id);
	}

	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
	
	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof SystemProperties && super.equals(obj);
	}
}
