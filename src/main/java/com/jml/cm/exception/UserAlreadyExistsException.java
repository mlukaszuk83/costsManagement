package com.jml.cm.exception;

public class UserAlreadyExistsException extends Exception {

	private static final long serialVersionUID = 2032406665162661096L;
	
	public UserAlreadyExistsException() {
		super("error.login.exists");
	}
}
