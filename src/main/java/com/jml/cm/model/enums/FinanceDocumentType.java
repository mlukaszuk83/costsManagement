package com.jml.cm.model.enums;

import java.util.Set;

import org.apache.commons.lang3.ArrayUtils;

import com.jml.cm.base.Label;
import com.jml.cm.tools.Messages;

public enum FinanceDocumentType implements Label {

	SALE, SUBSIDY, PURCHASE, PAYCHECK, SERVICE, OTHER;
	
	public static final Set<FinanceDocumentType> POSSIBLE_INCOME_TYPES = Set.of(SALE, SUBSIDY, SERVICE, OTHER);
	public static final Set<FinanceDocumentType> POSSIBLE_COST_TYPES = Set.of(PURCHASE, PAYCHECK, SERVICE, OTHER);
	
	private final String labelKey;
	
	FinanceDocumentType() {
		labelKey = "financeDocument.type." + this;
	}

	@Override
	public String getLabel() {
		return Messages.getLabel(labelKey);
	}
	
	public boolean in(FinanceDocumentType enum1, FinanceDocumentType enum2) {
		return this == enum1 || this == enum2;
	}

	public boolean in(FinanceDocumentType... enums) {
		return ArrayUtils.indexOf(enums, this) != ArrayUtils.INDEX_NOT_FOUND;
	}
	
	public boolean notIn(FinanceDocumentType enum1, FinanceDocumentType enum2) {
		return this != enum1 && this != enum2;
	}
	
	public boolean notIn(FinanceDocumentType... enums) {
		return ArrayUtils.indexOf(enums, this) == ArrayUtils.INDEX_NOT_FOUND;
	}
}
