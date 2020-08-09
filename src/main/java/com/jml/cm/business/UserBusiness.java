package com.jml.cm.business;

import java.util.List;

import com.jml.cm.dao.UserDao;
import com.jml.cm.exception.BusinessException;
import com.jml.cm.exception.IncorrectLoginException;
import com.jml.cm.exception.UserAlreadyExistsException;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.user.ext.UserQuery;

public interface UserBusiness extends BaseBusiness<Long, User, UserDao> {

	/**
	 * Adds new user do database.
	 * Generates salt and hashes given password.
	 * 
	 * @param user new user
	 * @param context user context
	 * @throws BusinessException, RuntimeException
	 */
	void create(User user, UserContext context) throws BusinessException, UserAlreadyExistsException, RuntimeException;
	
	/**
	 * Gets User for given login and checks if given password is valid.
	 * If password and login matches returns User.
	 * 
	 * @param login
	 * @param password
	 * @return
	 * @throws IncorrectLoginException
	 */
	User authenticateUser(String login, String password) throws IncorrectLoginException;
	
	/**
	 * Saves user and logs and throws errors.
	 * 
	 * @param user
	 * @param context
	 * @throws Exception
	 */
	void save(User user, UserContext context);
	
	/**
	 * Gets users for given query.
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
