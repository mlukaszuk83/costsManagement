package com.jml.cm.managedbeans;

import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.business.IFinanceDocumentBusiness;
import com.jml.cm.managedbeans.common.FinancesBase;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

@Named
@Scope("view")
public class JarFinances extends FinancesBase {

	private static final long serialVersionUID = 6955260874893386833L;
	
	public JarFinances(UserSession userSession, IFinanceDocumentBusiness iFinanceDocumentBusiness) {
		super(userSession, iFinanceDocumentBusiness);
		setQuery(FinanceDocumentQuery.createForJAR());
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
