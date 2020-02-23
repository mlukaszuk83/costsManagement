package com.jml.cm.model.enums;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.Label;
import com.jml.cm.tools.Messages;

public enum FinanceDocumentStatus implements Label {

	FOR_SETTLE, SETTLED, VALID, CANCELED;

	private final String labelKey;
	
	FinanceDocumentStatus() {
		labelKey = "financeDocument.status." + this;
	}

	@Override
	public String getLabel() {
		return Messages.getLabel(labelKey);
	}
	
	public boolean in(FinanceDocumentStatus enum1, FinanceDocumentStatus enum2) {
		return this == enum1 || this == enum2;
	}

	public boolean in(FinanceDocumentStatus... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(FinanceDocumentStatus enum1, FinanceDocumentStatus enum2) {
		return this != enum1 && this != enum2;
	}
	
	public boolean notIn(FinanceDocumentStatus... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
