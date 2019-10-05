package com.jml.cm.managedbeans;

import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseBean;

@Named
@Scope("session")
public class Menu extends BaseBean {

	private static final long serialVersionUID = 2389939835287386631L;
	
	@Override
	public boolean isInitialized() {
		return initialized;
	}

	public void setInitialized(boolean initialized) {
		super.setInitialized(initialized);
	}
}
