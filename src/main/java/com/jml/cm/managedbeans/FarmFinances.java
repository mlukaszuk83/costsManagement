package com.jml.cm.managedbeans;

import java.util.List;

import javax.inject.Named;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.IQueryBean;
import com.jml.cm.business.IFinanceDocumentBusiness;
import com.jml.cm.model.enums.FinanceDocumentKind;
import com.jml.cm.model.enums.FinanceDocumentStatus;
import com.jml.cm.model.enums.FinanceDocumentType;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

@Named
@Scope("view")
public class FarmFinances extends BaseSessionBean implements IQueryBean {

	private static final long serialVersionUID = 8093843570508820915L;
	
	@Autowired
	private IFinanceDocumentBusiness iFinanceDocumentBusiness;

	private List<FinanceDocument> list;
	
	private FinanceDocumentQuery query;
	
	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			query = FinanceDocumentQuery.createForFM();
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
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
}
