package com.jml.cm.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.base.BaseBusiness;
import com.jml.cm.dao.IUserFinanceDocumentDao;
import com.jml.cm.model.finance.UserFinanceDocument;

@Service
@Transactional
public class UserFinanceDocumentBusiness extends BaseBusiness<Long, UserFinanceDocument, IUserFinanceDocumentDao> implements IUserFinanceDocumentBusiness {

	private static final long serialVersionUID = 3569709421402074431L;

	@Autowired
	public UserFinanceDocumentBusiness(IUserFinanceDocumentDao dao) {
		super(dao);
	}
}
