package com.jml.cm.dao;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.model.finance.UserFinanceDocument;

@Repository
class UserFinanceDocumentDao extends BaseDao<Long, UserFinanceDocument> implements IUserFinanceDocumentDao {

	private static final long serialVersionUID = 4128883294133488096L;

	public UserFinanceDocumentDao(SessionFactory sessionFactory) {
		super(sessionFactory, UserFinanceDocument.class);
	}
}
