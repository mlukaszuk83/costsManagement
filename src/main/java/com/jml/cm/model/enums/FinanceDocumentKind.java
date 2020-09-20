package com.jml.cm.model.enums;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.Label;
import com.jml.cm.tools.Messages;

public enum FinanceDocumentKind implements Label {

	INCOME, COST, INTERNAL_SETTLEMENT;

	private final String labelKey;
	
	FinanceDocumentKind() {
		labelKey = "financeDocument.kind." + this;
	}

	@Override
	public String getLabel() {
		return Messages.getLabel(labelKey);
	}
	
	public boolean in(FinanceDocumentKind enum1, FinanceDocumentKind enum2) {
		return this == enum1 || this == enum2;
	}

	public boolean in(FinanceDocumentKind... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(FinanceDocumentKind enum1, FinanceDocumentKind enum2) {
		return this != enum1 && this != enum2;
	}
	
	public boolean notIn(FinanceDocumentKind... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
