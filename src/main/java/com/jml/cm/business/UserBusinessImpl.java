package com.jml.cm.business;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jml.cm.dao.UserDao;
import com.jml.cm.exception.BusinessException;
import com.jml.cm.exception.IncorrectLoginException;
import com.jml.cm.exception.UserAlreadyExistsException;
import com.jml.cm.model.authentication.Password;
import com.jml.cm.model.authentication.PasswordDecoder;
import com.jml.cm.model.authentication.PasswordEncoder;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.user.ext.UserQuery;

@Service
class UserBusinessImpl extends BaseBusinessImpl<Long, User, UserDao> implements UserBusiness {

	private static final long serialVersionUID = -6803514018732047125L;
	
	private final transient PasswordEncoder passwordEncoder;
	private final transient PasswordDecoder passwordDecoder;

	public UserBusinessImpl(UserDao dao, PasswordEncoder passwordEncoder, PasswordDecoder passwordDecoder) {
		super(dao);
		this.passwordEncoder = passwordEncoder;
		this.passwordDecoder = passwordDecoder;
	}
	
	@Override
	@Transactional
	public void create(User user, UserContext context) throws BusinessException, UserAlreadyExistsException, RuntimeException {
		
		if (dao.exists(user.getLogin()))
		{
			throw new UserAlreadyExistsException();
		}
		
		try 
		{
			Password encryptedPassword = passwordEncoder.processPassword(user.getPasswordInput());
			user.setPassword(encryptedPassword.getPassword());
			user.setSalt(encryptedPassword.getSalt());
			user.setCreatedOn(LocalDateTime.now());
			user.setCreatedBy(context.getUser());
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
	@Transactional
	public User authenticateUser(String login, String password) throws IncorrectLoginException {
		
		User u = Optional.ofNullable(dao.getByLogin(login))
					.orElseThrow(IncorrectLoginException::new);
		
		try 
		{
			passwordDecoder.validate(password, new Password(u.getPassword(), u.getSalt()));
		} 
		catch (NoSuchAlgorithmException | InvalidKeySpecException e) 
		{
			logError(e);
			throw new IncorrectLoginException();
		}
		
		return u;
	}
	
	@Override
	@Transactional
	public void save(User user, UserContext context) {
		dao.saveOrUpdate(user);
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
