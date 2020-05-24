package com.jml.cm.tools;

import static java.math.BigDecimal.ONE;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DecimalTools {

	private DecimalTools() {}
	
	public static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);
	
	public static BigDecimal parse(BigDecimal val) {
		return val == null
				? ONE
				: val;
	}
	
	public static BigDecimal multiply(BigDecimal val1, BigDecimal val2) {
		return parse(val1)
				.multiply(parse(val2))
				.setScale(2, RoundingMode.HALF_UP);
	}
	
	public static BigDecimal divide(BigDecimal val1, BigDecimal val2) {
		return parse(val1)
				.divide(parse(val2), 4, RoundingMode.HALF_UP);
	}
}
