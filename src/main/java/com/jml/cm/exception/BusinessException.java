package com.jml.cm.exception;

public class BusinessException extends RuntimeException {

	private static final long serialVersionUID = -4202597401334646098L;

	public BusinessException(String message) {
		super(message);
	}
}
