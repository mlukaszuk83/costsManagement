package com.jml.cm.model.user.ext;

import java.util.Date;

import com.jml.cm.base.Filter;

public class UserQuery implements Filter {

	private static final long serialVersionUID = 2032055939451589001L;
	
	private String keyword;
	
	private Date createdOnFrom;

	
	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public Date getCreatedOnFrom() {
		return createdOnFrom;
	}

	public void setCreatedOnFrom(Date createdOnFrom) {
		this.createdOnFrom = createdOnFrom;
	}

	@Override
	public void clearFilters() {
		keyword = null;
		createdOnFrom = null;
	}
}
