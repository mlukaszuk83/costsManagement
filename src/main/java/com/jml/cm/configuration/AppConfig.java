package com.jml.cm.configuration;

import java.util.Properties;

import org.apache.commons.dbcp2.BasicDataSource;
import org.hibernate.SessionFactory;
import org.springframework.batch.support.SystemPropertyInitializer;
import org.springframework.beans.factory.config.CustomScopeConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.annotation.PersistenceExceptionTranslationPostProcessor;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBuilder;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.TransactionManagementConfigurer;

import com.jml.cm.model.authentication.PasswordDecoder;
import com.jml.cm.model.authentication.PasswordEncoder;
import com.jml.cm.viewScope.ViewScope;

@Configuration
@EnableTransactionManagement
public class AppConfig implements TransactionManagementConfigurer {

	@Bean
    PasswordEncoder passwordEncoder() {
        return new PasswordEncoder();
    }
	
	@Bean
    PasswordDecoder passwordDecoder() {
        return new PasswordDecoder();
    }
	
	@Bean
	BasicDataSource dataSource() {
		BasicDataSource bds = new BasicDataSource();
		bds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		bds.setUrl("jdbc:mysql://localhost:3306/cm_dev?characterEncoding=UTF-8&serverTimezone=UTC");
		bds.setUsername("jmlCM");
		bds.setPassword("jml$2019CM");
		bds.setValidationQuery("SELECT 1");
		bds.setMaxTotal(20);
		bds.setMinIdle(1);
		bds.setMaxIdle(5);
		return bds;
	}
	
	@Bean
	SessionFactory sessionFactory() {
		LocalSessionFactoryBuilder sfb = new LocalSessionFactoryBuilder(dataSource());
		sfb.addProperties(mySqlHibernateProperties());
		sfb.scanPackages("com.jml.cm.model");
		return sfb.buildSessionFactory();
	}
	
	private Properties mySqlHibernateProperties() {
		Properties p = new Properties();
		p.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
		p.put("hibernate.show_sql", true);
		p.put("hibernate.format_sql", false);
		p.put("hibernate.hbm2ddl.auto", "validate");
		p.put("hibernate.default_schema", "cm_dev");
		return p;
	}
	
	@Bean
	HibernateTransactionManager transactionManager() {
		return new HibernateTransactionManager(sessionFactory());
	}
	

	@Override
	public PlatformTransactionManager annotationDrivenTransactionManager() {
		return transactionManager();
	}
	
	@Bean
	PersistenceExceptionTranslationPostProcessor persistenceExceptionTranslationPostProcessor() {
		return new PersistenceExceptionTranslationPostProcessor();
	}
	
	@Bean
	ViewScope viewScope() {
		return new ViewScope();
	}
	
	@Bean
	CustomScopeConfigurer customScopeConfigurer() {
		CustomScopeConfigurer csc = new CustomScopeConfigurer();
		csc.addScope("view", viewScope());
		return csc;
	}
	
	@Bean
	SystemPropertyInitializer systemPropertyInitializer() {
		SystemPropertyInitializer spi = new SystemPropertyInitializer();
		spi.setKeyName("org.apache.el.parser.COERCE_TO_ZERO");
		spi.setDefaultValue("false");
		return spi;
	}
}
