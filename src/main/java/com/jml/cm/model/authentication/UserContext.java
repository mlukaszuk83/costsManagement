package com.jml.cm.model.authentication;

import java.io.Serializable;

public class UserContext implements Serializable {

	private static final long serialVersionUID = 3490178006981830274L;

	private User user;

	
	public UserContext() {}

	public UserContext(User user) {
		this.user = user;
	}

	
	public User getUser() {
		return user;
	}
}
