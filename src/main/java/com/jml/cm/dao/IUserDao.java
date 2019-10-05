package com.jml.cm.dao;

import java.util.List;

import com.jml.cm.base.IBaseDao;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.user.ext.UserQuery;

public interface IUserDao extends IBaseDao<Long, User> {

	boolean exists(String login);
	
	User getByLogin(String login);
	
	/**
	 * Gets users for given query
	 * 
	 * @param query
	 * @param userContext
	 * @return
	 */
	List<User> fetch(UserQuery query, UserContext userContext);
	
	/**
	 * Gets all users.
	 * 
	 * @param userContext
	 * @return
	 */
	List<User> fetchAll(UserContext userContext);
}
