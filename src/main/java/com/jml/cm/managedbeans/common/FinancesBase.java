package com.jml.cm.managedbeans.common;

import static com.jml.cm.tools.PFTools.addCallbackParam;
import static com.jml.cm.tools.PFTools.showErrorMessage;
import static com.jml.cm.tools.PFTools.showInfoMessage;

import java.util.List;

import org.primefaces.event.SelectEvent;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.base.QueryBean;
import com.jml.cm.business.FinanceDocumentBusiness;
import com.jml.cm.managedbeans.UserSession;
import com.jml.cm.model.enums.FinanceDocumentKind;
import com.jml.cm.model.enums.FinanceDocumentStatus;
import com.jml.cm.model.enums.FinanceDocumentType;
import com.jml.cm.model.enums.RoleCode;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.UserFinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentFactory;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

public abstract class FinancesBase extends BaseSessionBean implements QueryBean {

	private static final long serialVersionUID = 8093843570508820915L;
	
	private final FinanceDocumentBusiness financeDocumentBusiness;
	private final FinanceDocumentQuery query;
	private final FinanceDocumentFactory factory;
	private final UserFinance userFinance;
	private final RoleCode type;

	private FinanceDocument selected;
	private List<FinanceDocument> list;
	
	protected FinancesBase(UserSession userSession, FinanceDocumentBusiness financeDocumentBusiness, RoleCode type, 
			FinanceDocumentFactory financeDocumentFactory, UserFinance userFinance) {
		
		super(userSession);
		this.financeDocumentBusiness = financeDocumentBusiness;
		this.type = type;
		this.query = FinanceDocumentQuery.create(this);
		this.factory = financeDocumentFactory;
		this.userFinance = userFinance;
	}
	

	public List<FinanceDocument> getList() {
		
		if (list == null)
		{
			list = financeDocumentBusiness.fetch(query, getUserContext());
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
		selected = factory.createFor(type, getUserContext());
		userFinance.clearUsers();
	}
	
	public void onEdit(SelectEvent<FinanceDocument> event) {
		selected = event.getObject();
	}

	public void onCancel() {
		selected = null;
	}
	
	public void onNetUnitAmountChange() {
		selected.updateSystemCurrencyNetAmount();
	}
	
	public void onExchangeRateChange() {
		selected.updateSystemCurrencyNetAmount();
	}
	
	public void onAddUserFinanceDocument() {
		userFinance.onAdd(selected);
	}
	
	public void onEditUserFinanceDocument(UserFinanceDocument ufd) {
		userFinance.onEdit(ufd);
	}
	
	public void save() {
		
		boolean isNew = selected.isJustCreated();
		
		try
		{
			financeDocumentBusiness.saveOrUpdateWithUserFinanceDocuments(selected, getUserContext());
			addSelectedIfNew(isNew);
			showInfoMessage(saveSuccessKey(isNew));
			addCallbackParam("saved", Boolean.TRUE);
		}
		catch (Exception e) 
		{
			logError(e, selected);
			showErrorMessage(e.getMessage());
			addCallbackParam("saved", Boolean.FALSE);
		}
	}
	
	private void addSelectedIfNew(boolean isNew) {
		if(isNew)
		{
			list.add(selected);
		}
	}
	
	private String saveSuccessKey(boolean isNew) {
		return isNew
				? "label.create.financeDocument.info"
				: "label.update.financeDocument.info";
	}
}
