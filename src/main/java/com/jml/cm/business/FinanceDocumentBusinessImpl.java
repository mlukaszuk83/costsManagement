package com.jml.cm.business;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.dao.FinanceDocumentDao;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;

@Service
@Transactional
class FinanceDocumentBusinessImpl extends BaseBusinessImpl<Long, FinanceDocument, FinanceDocumentDao> implements FinanceDocumentBusiness {

	private static final long serialVersionUID = -1030728198020591969L;

	public FinanceDocumentBusinessImpl(FinanceDocumentDao dao) {
		super(dao);
	}

	@Override
	public List<FinanceDocument> fetch(FinanceDocumentQuery query, UserContext userContext) {
		return dao.fetch(query, userContext);
	}
}
