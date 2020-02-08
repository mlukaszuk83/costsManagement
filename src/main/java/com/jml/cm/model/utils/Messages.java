package com.jml.cm.model.utils;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.jml.cm.base.BaseModel;

@Entity
@Table
public class Messages extends BaseModel<Long> {

	private static final long serialVersionUID = 3881905915720404184L;

	@Column(name = "language")
	private String language;
	
	@Column(name = "country")
	private String country;
	
	@Column(name = "keyProperty")
	private String key;
	
	@Column(name = "valueProperty")
	private String value;
	
	
	public Messages() {}
	
	public Messages(Long id) {
		super(id);
	}

	
	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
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
		return obj instanceof Messages && super.equals(obj);
	}
}
