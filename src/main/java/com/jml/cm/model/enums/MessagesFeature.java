package com.jml.cm.model.enums;

public enum MessagesFeature {

	DESC("._desc");
	
	private final String symbol;

	private MessagesFeature(String symbol) {
		this.symbol = symbol;
	}

	public String getSymbol() {
		return symbol;
	}
}
