package com.jml.cm.model.authentication;

public class Password {

	private byte[] password;
	private byte[] salt;
	
	
	public Password() {}

	public Password(byte[] password, byte[] salt) {
		super();
		this.password = password;
		this.salt = salt;
	}

	
	public byte[] getPassword() {
		return password;
	}

	public void setPassword(byte[] password) {
		this.password = password;
	}

	public byte[] getSalt() {
		return salt;
	}

	public void setSalt(byte[] salt) {
		this.salt = salt;
	}
}
