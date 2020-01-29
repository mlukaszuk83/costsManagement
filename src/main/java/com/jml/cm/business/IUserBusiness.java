package com.jml.cm.business;

import java.util.List;

import com.jml.cm.base.IBaseBusiness;
import com.jml.cm.dao.IUserDao;
import com.jml.cm.exception.BusinessException;
import com.jml.cm.exception.IncorrectLoginException;
import com.jml.cm.exception.UserAlreadyExistsException;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.user.ext.UserQuery;

public interface IUserBusiness extends IBaseBusiness<Long, User, IUserDao> {

	/**
	 * Adds new user do database.
	 * Generates salt and hashses given password.
	 * 
	 * @param login
	 * @param password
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
	void save(User user, UserContext context) throws Exception;
	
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
