package com.jml.cm.model.finance;

import static com.jml.cm.tools.DecimalTools.ONE_HUNDRED;
import static com.jml.cm.tools.DecimalTools.divide;
import static com.jml.cm.tools.DecimalTools.multiply;
import static java.math.BigDecimal.ONE;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.jml.cm.base.BaseModel;
import com.jml.cm.model.authentication.Role;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.enums.FinanceDocumentKind;
import com.jml.cm.model.enums.FinanceDocumentStatus;
import com.jml.cm.model.enums.FinanceDocumentType;

@Entity
@Table
public class FinanceDocument extends BaseModel<Long> {

	private static final long serialVersionUID = 831271252152162424L;

	@ManyToOne
	@JoinColumn(name = "roleId", referencedColumnName = "id")
	private Role role;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "date")
	private LocalDate date;
	
	@Column(name = "quantity")
	private BigDecimal quantity;
	
	@Column(name = "netUnitAmount")
	private BigDecimal netUnitAmount;
	
	@Column(name = "currency")
	private String currency;
	
	@Column(name = "systemCurrencyNetUnitAmount")
	private BigDecimal systemCurrencyNetUnitAmount;
	
	@Column(name = "exchangeRate")
	private BigDecimal exchangeRate;
	
	@Column(name = "vatPercent")
	private BigDecimal vatPercent;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "kind")
	private FinanceDocumentKind kind;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "type")
	private FinanceDocumentType type;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private FinanceDocumentStatus status;
	
	@ManyToOne
	@JoinColumn(name = "statusSetById", referencedColumnName = "id")
	private User statusSetBy;
	
	@Column(name = "statusSetOn")
	private LocalDateTime statusSetOn;
	
	@ManyToOne
	@JoinColumn(name = "createdById", referencedColumnName = "id")
	private User createdBy;
	
	@Column(name = "createdOn")
	private LocalDateTime createdOn;
	
	@OneToMany(mappedBy = "financeDocument", fetch = FetchType.EAGER)
	private List<UserFinanceDocument> userFinanceDocuments;
	
	
	public FinanceDocument() {}
	
	public FinanceDocument(Long id) {
		super(id);
	}

	
	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getNetUnitAmount() {
		return netUnitAmount;
	}

	public void setNetUnitAmount(BigDecimal netUnitAmount) {
		this.netUnitAmount = netUnitAmount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public BigDecimal getSystemCurrencyNetUnitAmount() {
		return systemCurrencyNetUnitAmount;
	}

	public void setSystemCurrencyNetUnitAmount(BigDecimal systemCurrencyNetUnitAmount) {
		this.systemCurrencyNetUnitAmount = systemCurrencyNetUnitAmount;
	}

	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(BigDecimal exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public BigDecimal getVatPercent() {
		return vatPercent;
	}

	public void setVatPercent(BigDecimal vatPercent) {
		this.vatPercent = vatPercent;
	}

	public FinanceDocumentKind getKind() {
		return kind;
	}

	public void setKind(FinanceDocumentKind kind) {
		this.kind = kind;
	}

	public FinanceDocumentType getType() {
		return type;
	}

	public void setType(FinanceDocumentType type) {
		this.type = type;
	}

	public FinanceDocumentStatus getStatus() {
		return status;
	}

	public void setStatus(FinanceDocumentStatus status) {
		this.status = status;
	}

	public User getStatusSetBy() {
		return statusSetBy;
	}

	public void setStatusSetBy(User statusSetBy) {
		this.statusSetBy = statusSetBy;
	}

	public LocalDateTime getStatusSetOn() {
		return statusSetOn;
	}

	public void setStatusSetOn(LocalDateTime statusSetOn) {
		this.statusSetOn = statusSetOn;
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

	public List<UserFinanceDocument> getUserFinanceDocuments() {
		
		if (userFinanceDocuments == null)
		{
			userFinanceDocuments = new ArrayList<>();
		}
		return userFinanceDocuments;
	}

	public void setUserFinanceDocuments(List<UserFinanceDocument> userFinanceDocuments) {
		this.userFinanceDocuments = userFinanceDocuments;
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof FinanceDocument && super.equals(obj);
	}
	
	public boolean isNew() {
		return super.isNew(Long.valueOf(0));
	}
	
	public void updateSystemCurrencyNetAmount() {
		systemCurrencyNetUnitAmount = multiply(netUnitAmount, exchangeRate);
	}
	
	public BigDecimal getVatPercentInput() {
		return multiply(vatPercent, ONE_HUNDRED);
	}
	
	public void setVatPercentInput(BigDecimal value) {
		vatPercent = value == null
				? BigDecimal.ZERO
				: divide(value, ONE_HUNDRED);
	}
	
	public BigDecimal getNetAmount() {
		return multiply(quantity, netUnitAmount);
	}
	
	public BigDecimal calculateSharePercent() {
		return getUserFinanceDocuments().isEmpty()
				? ONE_HUNDRED
				: getUserFinanceDocuments()
					.stream()
					.map(UserFinanceDocument::getSharePercent)
					.reduce(ONE, BigDecimal::subtract);
	}
	
	public BigDecimal calculateShareAmount() {
		return getUserFinanceDocuments().isEmpty()
				? getNetAmount()
				: getUserFinanceDocuments()
					.stream()
					.map(UserFinanceDocument::getShareAmount)
					.reduce(getNetAmount(), BigDecimal::subtract);
	}
}
