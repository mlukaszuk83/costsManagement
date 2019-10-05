package com.jml.cm.model.user.ext;

import com.jml.cm.base.IFilter;

public class UserQuery implements IFilter {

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
