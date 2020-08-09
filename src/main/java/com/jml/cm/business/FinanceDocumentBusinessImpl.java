package com.jml.cm.business;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jml.cm.dao.FinanceDocumentDao;
import com.jml.cm.exception.BusinessException;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.UserFinanceDocument;
import com.jml.cm.model.finance.ext.FinanceDocumentQuery;
import com.jml.cm.tools.Messages;
import org.springframework.transaction.annotation.Transactional;

@Service
class FinanceDocumentBusinessImpl extends BaseBusinessImpl<Long, FinanceDocument, FinanceDocumentDao> implements FinanceDocumentBusiness {

	private static final long serialVersionUID = -1030728198020591969L;
	
	private UserFinanceDocumentBusiness userFinanceDocumentBusiness;

	public FinanceDocumentBusinessImpl(FinanceDocumentDao dao, UserFinanceDocumentBusiness userFinanceDocumentBusiness) {
		super(dao);
		this.userFinanceDocumentBusiness = userFinanceDocumentBusiness;
	}

	@Override
	public List<FinanceDocument> fetch(FinanceDocumentQuery query, UserContext userContext) {
		return dao.fetch(query, userContext);
	}

	@Override
	@Transactional
	public void saveOrUpdateWithUserFinanceDocuments(FinanceDocument fd, UserContext userContext) {
		
		try
		{
			saveOrUpdate(fd);
			for (UserFinanceDocument ufd : fd.getUserFinanceDocuments())
			{
				userFinanceDocumentBusiness.saveOrUpdate(ufd);
			}
		}
		catch (Exception e) 
		{
			logError(e, userContext, fd);
			throw new BusinessException(Messages.getLabel("error")); //TODO wyjątki i komunikaty
		}
	}
}
