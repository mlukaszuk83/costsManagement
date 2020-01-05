package com.jml.cm.tools;

public class StringTools {
	
	private StringTools() {}
	
	public enum MATCH_MODE {ANY, STARTS_WITH, ENDS_WITH}

	public static String prepareLikeExpression(String value, MATCH_MODE mode) {
		
		String pattern;
		switch(mode) 
		{
			case ANY:
				pattern = "%%%s%%";
				break;
			case STARTS_WITH:
				pattern = "%%%s";
				break;
			case ENDS_WITH:
				pattern = "%s%%";
				break;
			default:
				pattern = "%s";
				break;
		}
		
		return String.format(pattern, value.strip());
	}
}
