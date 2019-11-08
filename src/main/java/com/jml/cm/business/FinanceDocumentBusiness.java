package com.jml.cm.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.base.BaseBusiness;
import com.jml.cm.dao.IFinanceDocumentDao;
import com.jml.cm.model.finance.FinanceDocument;

@Service
@Transactional
public class FinanceDocumentBusiness extends BaseBusiness<Long, FinanceDocument, IFinanceDocumentDao> implements IFinanceDocumentBusiness {

	private static final long serialVersionUID = -1030728198020591969L;

	@Autowired
	public FinanceDocumentBusiness(IFinanceDocumentDao dao) {
		super(dao);
	}
}
