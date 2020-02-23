package com.jml.cm.model.enums;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.Description;
import com.jml.cm.base.Label;
import com.jml.cm.tools.Messages;

public enum RoleCode implements Label, Description {

	ADMIN, FM, JML, JAR;
	
	private final String labelKey;
	private final String descriptionKey;
	
	RoleCode() {
		this.labelKey = "role.code." + this;
		this.descriptionKey = labelKey + MessagesFeature.DESC.symbol();
	}
	
	
	@Override
	public String getLabel() {
		return Messages.getLabel(labelKey);
	}
	
	@Override
	public String getDescription() {
		return Messages.getLabel(descriptionKey);
	}
	
	public boolean in(RoleCode enum1, RoleCode enum2) {
		return this == enum1 || this == enum2;
	}

	public boolean in(RoleCode... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(RoleCode enum1, RoleCode enum2) {
		return this != enum1 && this != enum2;
	}
	
	public boolean notIn(RoleCode... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
