package com.jml.cm.managedbeans;

import javax.inject.Inject;
import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.business.FinanceDocumentBusiness;
import com.jml.cm.managedbeans.common.FinancesBase;
import com.jml.cm.managedbeans.common.UserFinance;
import com.jml.cm.model.enums.RoleCode;
import com.jml.cm.model.finance.ext.FinanceDocumentFactory;

@Named
@Scope("view")
public class FarmFinances extends FinancesBase {

	private static final long serialVersionUID = 8093843570508820915L;

	@Inject
	public FarmFinances(UserSession userSession, FinanceDocumentBusiness financeDocumentBusiness, FinanceDocumentFactory financeDocumentFactory, 
			UserFinance userFinance) {
		super(userSession, financeDocumentBusiness, RoleCode.FM, financeDocumentFactory, userFinance);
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
