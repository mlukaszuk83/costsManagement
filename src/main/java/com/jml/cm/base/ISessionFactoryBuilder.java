package com.jml.cm.base;

import java.io.Serializable;

import org.hibernate.SessionFactory;

@FunctionalInterface
public interface ISessionFactoryBuilder extends Serializable {

	SessionFactory getSessionFactory();
}
