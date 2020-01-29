package com.jml.cm.managedbeans.common;

import java.util.List;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.IQueryBean;
import com.jml.cm.business.IFinanceDocumentBusiness;
import com.jml.cm.managedbeans.UserSession;
import com.jml.cm.model.enums.FinanceDocumentKind;
import com.jml.cm.model.enums.FinanceDocumentStatus;
import com.jml.cm.model.enums.FinanceDocumentType;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

public abstract class FinancesBase extends BaseSessionBean implements IQueryBean {

	private static final long serialVersionUID = 8093843570508820915L;
	
	private final IFinanceDocumentBusiness iFinanceDocumentBusiness;

	private List<FinanceDocument> list;
	
	private FinanceDocumentQuery query;
	
	protected FinancesBase(UserSession userSession, IFinanceDocumentBusiness iFinanceDocumentBusiness) {
		super(userSession);
		this.iFinanceDocumentBusiness = iFinanceDocumentBusiness;
	}
	

	public List<FinanceDocument> getList() {
		
		if (list == null)
		{
			list = iFinanceDocumentBusiness.fetch(query, getUserContext());
		}
		return list;
	}
	
	protected void setQuery(FinanceDocumentQuery query) {
		this.query = query;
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
}
