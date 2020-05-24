package com.jml.cm.model.finance.ext;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.jml.cm.model.authentication.UserContext;
import com.jml.cm.model.finance.FinanceDocument;
import com.jml.cm.model.finance.UserFinanceDocument;

@Component
public class UserFinanceDocumentFactory implements Serializable {

	private static final long serialVersionUID = 7670232732068343750L;

	public UserFinanceDocument create(FinanceDocument financeDocument, UserContext context) {
		
		UserFinanceDocument ufd = new UserFinanceDocument();
		ufd.setCreatedBy(context.getUser());
		ufd.setCreatedOn(LocalDateTime.now());
		ufd.setFinanceDocument(financeDocument);
		ufd.setOriginalShareAmount(financeDocument.getNetAmount());
		ufd.setShareAmount(financeDocument.calculateShareAmount());
		ufd.setSharePercent(financeDocument.calculateSharePercent());
		
		return ufd;
	}
}
