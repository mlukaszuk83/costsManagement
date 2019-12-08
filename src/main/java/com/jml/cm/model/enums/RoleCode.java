package com.jml.cm.model.enums;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.IDescription;
import com.jml.cm.base.ILabel;
import com.jml.cm.tools.Messages;

public enum RoleCode implements ILabel, IDescription {

	ADMIN, FM, JML, JAR;
	
	@Override
	public String getLabel() {
		return Messages.getLabel("role.code." + this);
	}
	
	@Override
	public String getDescription() {
		return Messages.getLabel("role.code." + this + MessagesFeature.DESC.getSymbol());
	}

	public boolean in(RoleCode... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(RoleCode... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
