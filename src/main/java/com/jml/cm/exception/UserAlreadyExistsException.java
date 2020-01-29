package com.jml.cm.exception;

import com.jml.cm.tools.Messages;

public class UserAlreadyExistsException extends Exception {

	private static final long serialVersionUID = 2032406665162661096L;
	
	public UserAlreadyExistsException() {
		super(Messages.getLabel("error.login.exists"));
	}
}
