package com.jml.cm.model.finance.ext;

import static com.jml.cm.tools.Messages.getSystemProperty;
import static java.math.BigDecimal.ONE;
import static java.math.BigDecimal.ZERO;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.jml.cm.business.RoleBusiness;
import com.jml.cm.model.authentication.User;
import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.enums.RoleCode;
import com.jml.cm.model.finance.FinanceDocument;

@Component
public class FinanceDocumentFactory implements Serializable {

	private static final long serialVersionUID = 3165129641862810831L;
	
	
	private final RoleBusiness roleBusiness;

	public FinanceDocumentFactory(RoleBusiness roleBusiness) {
		this.roleBusiness = roleBusiness;
	}
	
	
	public FinanceDocument createFor(RoleCode roleCode, UserContext context) {
		
		User u = context.getUser();
		LocalDateTime current = LocalDateTime.now();
		
		FinanceDocument fd = new FinanceDocument();
		fd.setRole(roleBusiness.getFor(roleCode));
		fd.setQuantity(ONE);
		fd.setExchangeRate(ONE);
		fd.setVatPercent(ZERO);
		fd.setCurrency(getSystemProperty("currency"));
		fd.setCreatedBy(u);
		fd.setStatusSetBy(u);
		fd.setCreatedOn(current);
		fd.setStatusSetOn(current);
		return fd;
	}
}
