package com.jml.cm.model.user.ext;

import com.jml.cm.base.IFilter;

public class UserQuery implements IFilter {

	private static final long serialVersionUID = 2032055939451589001L;
	
	private String keyword;

	
	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	@Override
	public void clearFilters() {
		keyword = null;
	}
}
