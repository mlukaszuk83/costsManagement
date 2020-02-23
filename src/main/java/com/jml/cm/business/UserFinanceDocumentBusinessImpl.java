package com.jml.cm.business;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.dao.UserFinanceDocumentDao;
import com.jml.cm.model.finance.UserFinanceDocument;

@Service
@Transactional
class UserFinanceDocumentBusinessImpl extends BaseBusinessImpl<Long, UserFinanceDocument, UserFinanceDocumentDao> implements UserFinanceDocumentBusiness {

	private static final long serialVersionUID = 3569709421402074431L;

	public UserFinanceDocumentBusinessImpl(UserFinanceDocumentDao dao) {
		super(dao);
	}
}
