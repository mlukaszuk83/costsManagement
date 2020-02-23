package com.jml.cm.dao;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;

import com.jml.cm.base.JmlLogger;

@Service
abstract class SessionFactoryBuilderImpl extends JmlLogger implements SessionFactoryBuilder {

	private static final long serialVersionUID = 7474900643832194609L;

	private final SessionFactory sessionFactory;
	
	protected SessionFactoryBuilderImpl(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	@Override
	public SessionFactory getSessionFactory() {
		return this.sessionFactory;
	}
}
