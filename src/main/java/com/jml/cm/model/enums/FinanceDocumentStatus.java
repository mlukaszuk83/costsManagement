package com.jml.cm.model.enums;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.ILabel;
import com.jml.cm.tools.Messages;

public enum FinanceDocumentStatus implements ILabel {

	FOR_SETTLE, SETTLED, VALID, CANCELED;

	@Override
	public String getLabel() {
		return Messages.getLabel("FinanceDocument.status." + this);
	}
	
	public boolean in(FinanceDocumentStatus... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(FinanceDocumentStatus... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
