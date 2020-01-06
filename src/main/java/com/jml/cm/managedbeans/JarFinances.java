package com.jml.cm.managedbeans;

import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.managedbeans.common.FinancesBase;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

@Named
@Scope("view")
public class JarFinances extends FinancesBase {

	private static final long serialVersionUID = 6955260874893386833L;

	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setQuery(FinanceDocumentQuery.createForJAR());
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}
}
