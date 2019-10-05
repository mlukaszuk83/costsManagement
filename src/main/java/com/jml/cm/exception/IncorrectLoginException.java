package com.jml.cm.exception;

public class IncorrectLoginException extends RuntimeException {

	private static final long serialVersionUID = -5501789824728709871L;

	public IncorrectLoginException() {
		super("error.invalidCredentials");
	}
	
	public IncorrectLoginException(String message) {
		super(message);
	}
}
