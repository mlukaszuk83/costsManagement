package com.jml.cm.dao;

import java.util.List;

import com.jml.cm.base.IBaseDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

public interface IFinanceDocumentDao extends IBaseDao<Long, FinanceDocument> {

	/**
	 * Gets all financesDocuments for given query criteria.
	 * 
	 * @param query
	 * @param userContext
	 * @return
	 */
	List<FinanceDocument> fetch(FinanceDocumentQuery query, UserContext userContext);
}
