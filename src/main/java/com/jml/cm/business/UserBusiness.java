package com.jml.cm.business;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.base.BaseBusiness;
import com.jml.cm.dao.IUserDao;
import com.jml.cm.exception.BusinessException;
import com.jml.cm.exception.IncorrectLoginException;
import com.jml.cm.model.authentication.Password;
import com.jml.cm.model.authentication.PasswordDecoder;
import com.jml.cm.model.authentication.PasswordEncoder;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.user.ext.UserQuery;

@Service
@Transactional
public class UserBusiness extends BaseBusiness<Long, User, IUserDao> implements IUserBusiness {

	private static final long serialVersionUID = -6803514018732047125L;

	@Autowired
	public UserBusiness(IUserDao dao) {
		super(dao);
	}
	
	@Override
	public void create(User user, UserContext context) throws BusinessException, RuntimeException {
		
		boolean loginExists = dao.exists(user.getLogin());
		if (loginExists)
		{
			throw new BusinessException("error.login.exists");
		}
		
		try 
		{
			Password encryptedPassword = PasswordEncoder.processPassword(user.getPasswordInput());
			user.setPassword(encryptedPassword.getPassword());
			user.setSalt(encryptedPassword.getSalt());
			user.setCreatedOn(LocalDateTime.now());
			user.setPasswordInput(null);
			
			dao.saveOrUpdate(user);
		} 
		catch (NoSuchAlgorithmException | InvalidKeySpecException e) 
		{
			logError(e);
			throw new BusinessException("error.passwordEncryption");
		}
		catch (Exception e) 
		{
			logError(e);
			throw new RuntimeException("error.unknown");
		}
	}

	@Override
	public User authenticateUser(String login, String password) throws IncorrectLoginException {
		
		User u = dao.getByLogin(login);
		if (u == null) 
		{
			throw new IncorrectLoginException();
		}
		
		try 
		{
			PasswordDecoder.validate(password, new Password(u.getPassword(), u.getSalt()));
		} 
		catch (NoSuchAlgorithmException | InvalidKeySpecException e) 
		{
			logError(e);
			throw new IncorrectLoginException();
		}
		
		return u;
	}
	
	@Override
	public void save(User user, UserContext context) throws Exception {
		
		try
		{
			user.setCreatedOn(LocalDateTime.now());
			dao.saveOrUpdate(user);
		}
		catch (Exception e) 
		{
			logError(e);
			throw new RuntimeException("error.unknown");
		}
	}
	
	@Override
	public List<User> fetch(UserQuery query, UserContext userContext) {
		return dao.fetch(query, userContext);
	}

	@Override
	public List<User> fetchAll(UserContext userContext) {
		return dao.fetchAll(userContext);
	}
}
