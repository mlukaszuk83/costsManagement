package com.jml.cm.model.enums;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.ILabel;
import com.jml.cm.tools.Messages;

public enum FinanceDocumentKind implements ILabel {

	INCOME, COST;

	@Override
	public String getLabel() {
		return Messages.getLabel("FinanceDocument.kind." + this);
	}
	
	public boolean in(FinanceDocumentKind... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(FinanceDocumentKind... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
