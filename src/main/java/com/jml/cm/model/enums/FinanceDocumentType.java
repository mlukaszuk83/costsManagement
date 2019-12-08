package com.jml.cm.model.enums;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.ILabel;
import com.jml.cm.tools.Messages;

public enum FinanceDocumentType implements ILabel {

	SALE, SUBSIDY, PURCHASE, PAYCHECK, SERVICE, OTHER;
	
	public static final FinanceDocumentType[] POSSIBLE_INCOME_TYPES = {SALE, SUBSIDY, SERVICE, OTHER};
	public static final FinanceDocumentType[] POSSIBLE_COST_TYPES = {PURCHASE, PAYCHECK, SERVICE, OTHER};

	@Override
	public String getLabel() {
		return Messages.getLabel("financeDocument.type." + this);
	}
	
	public boolean in(FinanceDocumentType... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(FinanceDocumentType... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
