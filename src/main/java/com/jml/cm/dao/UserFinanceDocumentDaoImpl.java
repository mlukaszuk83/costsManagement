package com.jml.cm.dao;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.model.finance.UserFinanceDocument;

@Repository
class UserFinanceDocumentDaoImpl extends BaseDaoImpl<Long, UserFinanceDocument> implements UserFinanceDocumentDao {

	private static final long serialVersionUID = 4128883294133488096L;

	public UserFinanceDocumentDaoImpl(SessionFactory sessionFactory) {
		super(sessionFactory, UserFinanceDocument.class);
	}
}
