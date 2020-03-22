package com.jml.cm.managedbeans.common;

import java.util.List;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.QueryBean;
import com.jml.cm.business.FinanceDocumentBusiness;
import com.jml.cm.managedbeans.UserSession;
import com.jml.cm.model.enums.FinanceDocumentKind;
import com.jml.cm.model.enums.FinanceDocumentStatus;
import com.jml.cm.model.enums.FinanceDocumentType;
import com.jml.cm.model.enums.RoleCode;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

public abstract class FinancesBase extends BaseSessionBean implements QueryBean {

	private static final long serialVersionUID = 8093843570508820915L;
	
	private final FinanceDocumentBusiness iFinanceDocumentBusiness;

	private FinanceDocument selected;
	private List<FinanceDocument> list;
	
	private FinanceDocumentQuery query;
	
	private RoleCode type;
	
	protected FinancesBase(UserSession userSession, FinanceDocumentBusiness iFinanceDocumentBusiness, RoleCode type) {
		super(userSession);
		this.iFinanceDocumentBusiness = iFinanceDocumentBusiness;
		this.type = type;
		this.query = FinanceDocumentQuery.create(this);
	}
	

	public List<FinanceDocument> getList() {
		
		if (list == null)
		{
			list = iFinanceDocumentBusiness.fetch(query, getUserContext());
		}
		return list;
	}

	@Override
	public FinanceDocumentQuery getQuery() {
		return query;
	}
	
	@Override
	public void search() {
		list = null;
	}
	
	@Override
	public void clear() {
		query.clearFilters();
		search();
	}
	
	public FinanceDocumentKind[] getKinds() {
		return FinanceDocumentKind.values();
	}
	
	public FinanceDocumentType[] getTypes() {
		return FinanceDocumentType.values();
	}
	
	public FinanceDocumentStatus[] getStatuses() {
		return FinanceDocumentStatus.values();
	}

	public RoleCode getType() {
		return type;
	}

	public FinanceDocument getSelected() {
		return selected;
	}

	public void setSelected(FinanceDocument selected) {
		this.selected = selected;
	}
	
	public void onAdd() {
		selected = new FinanceDocument();
	}
}
