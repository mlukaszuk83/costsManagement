package com.jml.cm.tools;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import com.jml.cm.base.Identifier;

public class CollectionTools {
	
	private CollectionTools() {}

	public static boolean isEmpty(Collection<?> collection) {
		return collection == null || collection.isEmpty();
	}
	
	public static boolean isNotEmpty(Collection<?> collection) {
		return !isEmpty(collection);
	}
	
	public static List<Long> getIds(Collection<? extends Identifier<Long>> collection) {
		return collection
				.stream()
				.map(Identifier::getId)
				.collect(Collectors.toList());
	}
}
