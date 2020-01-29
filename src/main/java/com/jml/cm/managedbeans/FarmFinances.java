package com.jml.cm.managedbeans;

import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.business.IFinanceDocumentBusiness;
import com.jml.cm.managedbeans.common.FinancesBase;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

@Named
@Scope("view")
public class FarmFinances extends FinancesBase {

	private static final long serialVersionUID = 8093843570508820915L;
	
	public FarmFinances(UserSession userSession, IFinanceDocumentBusiness iFinanceDocumentBusiness) {
		super(userSession, iFinanceDocumentBusiness);
		setQuery(FinanceDocumentQuery.createForFM());
	}

	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}
}
