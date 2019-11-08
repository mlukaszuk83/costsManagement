package com.jml.cm.dao;

import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.finance.FinanceDocument;

@Repository
public class FinanceDocumentDao extends BaseDao<Long, FinanceDocument> implements IFinanceDocumentDao {

	private static final long serialVersionUID = 5314519054606776502L;

	public FinanceDocumentDao() {
		super(FinanceDocument.class);
	}
}
