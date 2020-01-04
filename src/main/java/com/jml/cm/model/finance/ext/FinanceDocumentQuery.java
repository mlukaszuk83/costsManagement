package com.jml.cm.model.finance.ext;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.jml.cm.base.IFilter;
import com.jml.cm.model.enums.FinanceDocumentKind;
import com.jml.cm.model.enums.FinanceDocumentStatus;
import com.jml.cm.model.enums.FinanceDocumentType;
import com.jml.cm.model.enums.RoleCode;

public class FinanceDocumentQuery implements IFilter {

	private static final long serialVersionUID = -8097793783449168678L;

	private RoleCode roleCode;
	
	private String name;
	
	private LocalDate dateFrom;
	private LocalDate dateTo;
	
	private BigDecimal netUnitAmountFrom;
	private BigDecimal netUnitAmountTo;
	
	private List<FinanceDocumentKind> kinds;
	private List<FinanceDocumentType> types;
	private List<FinanceDocumentStatus> statuses;
	
	
	private FinanceDocumentQuery() {}
	
	private FinanceDocumentQuery(RoleCode roleCode) {
		this.roleCode = roleCode;
	}
	

	public RoleCode getRoleCode() {
		return roleCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(LocalDate dateFrom) {
		this.dateFrom = dateFrom;
	}

	public LocalDate getDateTo() {
		return dateTo;
	}

	public void setDateTo(LocalDate dateTo) {
		this.dateTo = dateTo;
	}

	public BigDecimal getNetUnitAmountFrom() {
		return netUnitAmountFrom;
	}

	public void setNetUnitAmountFrom(BigDecimal netUnitAmountFrom) {
		this.netUnitAmountFrom = netUnitAmountFrom;
	}

	public BigDecimal getNetUnitAmountTo() {
		return netUnitAmountTo;
	}

	public void setNetUnitAmountTo(BigDecimal netUnitAmountTo) {
		this.netUnitAmountTo = netUnitAmountTo;
	}

	public List<FinanceDocumentKind> getKinds() {
		return kinds;
	}

	public void setKinds(List<FinanceDocumentKind> kinds) {
		this.kinds = kinds;
	}

	public List<FinanceDocumentType> getTypes() {
		return types;
	}

	public void setTypes(List<FinanceDocumentType> types) {
		this.types = types;
	}

	public List<FinanceDocumentStatus> getStatuses() {
		return statuses;
	}

	public void setStatuses(List<FinanceDocumentStatus> statuses) {
		this.statuses = statuses;
	}

	@Override
	public void clearFilters() {
		name = null;
		dateFrom = null;
		dateTo = null;
		netUnitAmountFrom = null;
		netUnitAmountTo = null;
		kinds = null;
		types = null;
		statuses = null;	
	}
	
	public static FinanceDocumentQuery createForFM() {
		return new FinanceDocumentQuery(RoleCode.FM);
	}
	
	public static FinanceDocumentQuery createForJAR() {
		return new FinanceDocumentQuery(RoleCode.JAR);
	}
	
	public static FinanceDocumentQuery createForJML() {
		return new FinanceDocumentQuery(RoleCode.JML);
	}
}
