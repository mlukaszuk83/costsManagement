package com.jml.cm.business;

import java.util.List;

import com.jml.cm.base.IBaseBusiness;
import com.jml.cm.dao.IFinanceDocumentDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

public interface IFinanceDocumentBusiness extends IBaseBusiness<Long, FinanceDocument, IFinanceDocumentDao> {

	/**
	 * Gets all financesDocuments for given query criteria.
	 * 
	 * @param query
	 * @param userContext
	 * @return
	 */
	List<FinanceDocument> fetch(FinanceDocumentQuery query, UserContext userContext);
}
