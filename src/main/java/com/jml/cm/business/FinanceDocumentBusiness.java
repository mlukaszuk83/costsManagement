package com.jml.cm.business;

import java.util.List;

import com.jml.cm.dao.FinanceDocumentDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.UserFinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

public interface FinanceDocumentBusiness extends BaseBusiness<Long, FinanceDocument, FinanceDocumentDao> {

	/**
	 * Gets all financesDocuments for given query criteria.
	 * 
	 * @param query
	 * @param userContext
	 * @return
	 */
	List<FinanceDocument> fetch(FinanceDocumentQuery query, UserContext userContext);
	
	/**
	 * Saves or updates {@link FinanceDocument} and all linked {@link UserFinanceDocument}
	 * 
	 * @param fd
	 * @param userContext
	 */
	void saveOrUpdateWithUserFinanceDocuments(FinanceDocument fd, UserContext userContext);
}
