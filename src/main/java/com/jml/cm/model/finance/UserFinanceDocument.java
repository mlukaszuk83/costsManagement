package com.jml.cm.model.finance;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.jml.cm.base.BaseModel;
import com.jml.cm.model.authentication.User;

@Entity
@Table
public class UserFinanceDocument extends BaseModel<Long> {

	private static final long serialVersionUID = 3654086781736907043L;

	@ManyToOne
	@JoinColumn(name = "userId", referencedColumnName = "id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "financeDocumentId", referencedColumnName = "id")
	private FinanceDocument financeDocument;
	
	@Column(name = "sharePercent")
	private BigDecimal sharePercent;
	
	@ManyToOne
	@JoinColumn(name = "createdById", referencedColumnName = "id")
	private User createdBy;
	
	@Column(name = "createdOn")
	private LocalDateTime createdOn;
	
	
	public UserFinanceDocument() {}
	
	public UserFinanceDocument(Long id) {
		super(id);
	}

	
	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public FinanceDocument getFinanceDocument() {
		return financeDocument;
	}

	public void setFinanceDocument(FinanceDocument financeDocument) {
		this.financeDocument = financeDocument;
	}

	public BigDecimal getSharePercent() {
		return sharePercent;
	}

	public void setSharePercent(BigDecimal sharePercent) {
		this.sharePercent = sharePercent;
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
	
	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof UserFinanceDocument && super.equals(obj);
	}
	
	public BigDecimal getSharePercentInput() {
		return sharePercent == null
				? null
				: sharePercent.multiply(BigDecimal.valueOf(100));
	}
	
	public void setSharePercentInput(BigDecimal value) {
		sharePercent = value == null
				? null
				: value.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
	}
}
