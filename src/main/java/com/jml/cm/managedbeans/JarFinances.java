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
public class JarFinances extends FinancesBase {

	private static final long serialVersionUID = 6955260874893386833L;

	@Inject
	public JarFinances(UserSession userSession, FinanceDocumentBusiness financeDocumentBusiness, FinanceDocumentFactory financeDocumentFactory,
			UserFinance userFinance) {
		super(userSession, financeDocumentBusiness, RoleCode.JAR, financeDocumentFactory, userFinance);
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
