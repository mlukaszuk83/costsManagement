package com.jml.cm.dao;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.jml.cm.base.BaseDao;
import com.jml.cm.model.finance.UserFinanceDocument;

@Repository
public class UserFinanceDocumentDao extends BaseDao<Long, UserFinanceDocument> implements IUserFinanceDocumentDao {

	private static final long serialVersionUID = 4128883294133488096L;

	public UserFinanceDocumentDao(SessionFactory sessionFactory) {
		super(sessionFactory, UserFinanceDocument.class);
	}
}
