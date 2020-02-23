package com.jml.cm.dao;

import java.io.Serializable;

import org.hibernate.SessionFactory;

@FunctionalInterface
public interface SessionFactoryBuilder extends Serializable {

	SessionFactory getSessionFactory();
}
