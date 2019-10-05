package com.jml.cm.model.authentication;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.jml.cm.base.BaseModel;
import com.jml.cm.model.enums.RoleCode;

@Entity
@Table
public class Role extends BaseModel<Long> {

	private static final long serialVersionUID = -1493162609548664054L;

	@Column(name = "code", columnDefinition = "enum")
	private RoleCode code;
	
	
	public Role() {}
	
	public Role(long id) {
		super(id);
	}

	
	public RoleCode getCode() {
		return code;
	}

	public void setCode(RoleCode code) {
		this.code = code;
	}
}
