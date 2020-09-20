package com.jml.cm.managedbeans.common;

import static com.jml.cm.tools.PFTools.addCallbackParam;
import static java.util.stream.Collectors.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import javax.inject.Inject;
import javax.inject.Named;

import org.springframework.context.annotation.Scope;

import com.jml.cm.base.BaseSessionBean;
import com.jml.cm.business.UserBusiness;
import com.jml.cm.managedbeans.UserSession;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.UserFinanceDocument;
import com.jml.cm.model.finance.ext.UserFinanceDocumentFactory;

@Named
@Scope("view")
public class UserFinance extends BaseSessionBean {

	private static final long serialVersionUID = -6581014005448517476L;
	
	private final UserBusiness userBusiness;
	private final UserFinanceDocumentFactory factory;
	
	private FinanceDocument financeDocument;
	private List<User> users;
	private UserFinanceDocument selected;

	@Inject
	protected UserFinance(UserSession userSession, UserBusiness userBusiness, UserFinanceDocumentFactory userFinanceDocumentFactory) {
		super(userSession);
		this.userBusiness = userBusiness;
		this.factory = userFinanceDocumentFactory;
	}
	
	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}

	private List<User> getUsers() {
		
		if (users == null)
		{
			users = userBusiness.fetchAll(getUserContext());
			users.removeIf(u -> u.getLogin().equals("cmAdek")); //TODO: tymczasowo zanim dorobię mechanizm
		}
		return users;
	}

	public List<User> getAvailableUsers() {
		return getUsers().stream()
				.filter(availableUsersFilter())
				.collect(toList());
	}

	private Predicate<User> availableUsersFilter() {
		return u -> !alreadySelectedUsers().contains(u);
	}

	public void clearUsers() {
		users = null;
	}

	public UserFinanceDocument getSelected() {
		return selected;
	}
	
	public String getCurrency() {
		return financeDocument.getCurrency();
	}

	public void setSelected(UserFinanceDocument selected) {
		this.selected = selected;
	}

	public void onAdd(FinanceDocument fd) {
		financeDocument = fd;
		selected = factory.create(fd, getUserContext());
	}
	
	public void onEdit(UserFinanceDocument ufd) {
		financeDocument = ufd.getFinanceDocument();
		selected = ufd;
		selected.setOriginalShareAmount(financeDocument.getNetAmount());
	}
	
	public void onCancel() {
		clear();
	}
	
	public void add() {
		addSelected();
		clear();
		addCallbackParam("added", Boolean.TRUE);
	}
	
	public boolean isAddButtonDisabled() {
		return selected.getOriginalShareAmount() == null
			|| selected.getOriginalShareAmount().compareTo(BigDecimal.ZERO) == 0;
	}
	
	private void clear() {
		selected = null;
	}
	
	private void addSelected() {
		if (userDocumentDoesntExist()) {
			financeDocument.getUserFinanceDocuments().add(selected);
		}
	}

	private boolean userDocumentDoesntExist() {
		return financeDocument.getUserFinanceDocuments().stream()
				.noneMatch(ufd -> ufd.getUser().equals(selected.getUser()));
	}

	private List<User> alreadySelectedUsers() {
		return financeDocument.getUserFinanceDocuments()
				.stream()
				.filter(otherThanSelected())
				.map(UserFinanceDocument::getUser)
				.collect(toList());
	}

	private Predicate<UserFinanceDocument> otherThanSelected() {
		return ufd -> !ufd.getUser().equals(selected.getUser());
	}
}
