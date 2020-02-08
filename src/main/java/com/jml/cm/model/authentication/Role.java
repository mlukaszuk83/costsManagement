package com.jml.cm.model.authentication;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import com.jml.cm.base.BaseModel;
import com.jml.cm.model.enums.RoleCode;

@Entity
@Table
public class Role extends BaseModel<Long> {

	private static final long serialVersionUID = -1493162609548664054L;

	@Enumerated(EnumType.STRING)
	@Column(name = "code")
	private RoleCode code;
	
	
	public Role() {}
	
	public Role(Long id) {
		super(id);
	}

	
	public RoleCode getCode() {
		return code;
	}

	public void setCode(RoleCode code) {
		this.code = code;
	}
	
	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Role && super.equals(obj);
	}
}
