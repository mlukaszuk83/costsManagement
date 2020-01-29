package com.jml.cm.base;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;

@Service
public abstract class SessionFactoryBuilder extends JmlLogger implements ISessionFactoryBuilder {

	private static final long serialVersionUID = 7474900643832194609L;

	private final SessionFactory sessionFactory;
	
	protected SessionFactoryBuilder(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	@Override
	public SessionFactory getSessionFactory() {
		return this.sessionFactory;
	}
}
