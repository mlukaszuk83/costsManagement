package com.jml.cm.managedbeans.common;

import static com.jml.cm.tools.PFTools.addCallbackParam;

import java.util.List;
import java.util.stream.Collectors;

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
	
	private UserBusiness userBusiness;
	
	private UserFinanceDocumentFactory factory;
	
	private FinanceDocument financeDocument;
	
	private List<User> users;
	
	private UserFinanceDocument selected;

	protected UserFinance(UserSession userSession, UserBusiness userBusiness, UserFinanceDocumentFactory factory) {
		
		super(userSession);
		this.userBusiness = userBusiness;
		this.factory = factory;
	}
	
	@Override
	public boolean isInitialized() {
		
		if (isFirstInit() && !initialized)
		{
			setInitialized(true); //TODO: uprawnienia
		}
		return initialized;
	}
	
	public void setFinanceDocument(FinanceDocument financeDocument) {
		this.financeDocument = financeDocument;
	}

	public List<User> getUsers() {
		
		if (users == null)
		{
			users = userBusiness.fetchAll(getUserContext());
			removeNotSelectableUsers();
		}
		return users;
	}

	public UserFinanceDocument getSelected() {
		return selected;
	}

	public void setSelected(UserFinanceDocument selected) {
		this.selected = selected;
	}

	public void onAdd() {
		selected = factory.create(financeDocument, getUserContext());
	}
	
	public void onCancel() {
		clear();
	}
	
	public void add() {
		addSelected();
		clear();
		addCallbackParam("added", Boolean.TRUE);
	}
	
	private void clear() {
		selected = null;
	}
	
	private void addSelected() {
		financeDocument.getUserFinanceDocuments().add(selected);
	}
	
	private void removeNotSelectableUsers() {
		users.removeIf(alreadySelectedUsers()::contains);
	}
	
	private List<User> alreadySelectedUsers() {
		return financeDocument.getUserFinanceDocuments()
				.stream()
				.map(UserFinanceDocument::getUser)
				.collect(Collectors.toList());
	}
}
