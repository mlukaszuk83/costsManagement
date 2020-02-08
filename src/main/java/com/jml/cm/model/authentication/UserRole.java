package com.jml.cm.model.authentication;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.jml.cm.base.BaseModel;

@Entity
@Table
public class UserRole extends BaseModel<Long> {

	private static final long serialVersionUID = 8263855294310650649L;

	@ManyToOne
	@JoinColumn(name = "userId", referencedColumnName = "id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "roleId", referencedColumnName = "id")
	private Role role;
	
	@ManyToOne
	@JoinColumn(name = "createdById", referencedColumnName = "id")
	private User createdBy;
	
	@Column(name = "createdOn")
	private LocalDateTime createdOn;
	
	@ManyToOne
	@JoinColumn(name = "modifiedById", referencedColumnName = "id")
	private User modifiedBy;
	
	@Column(name = "modifiedOn")
	private LocalDateTime modifiedOn;
	
	
	public UserRole() {}
	
	public UserRole(Long id) {
		super(id);
	}

	
	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public User getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(User createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDateTime getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(LocalDateTime createdOn) {
		this.createdOn = createdOn;
	}

	public User getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(User modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public LocalDateTime getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(LocalDateTime modifiedOn) {
		this.modifiedOn = modifiedOn;
	}
	
	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof UserRole && super.equals(obj);
	}
}
