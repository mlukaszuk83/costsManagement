package com.jml.cm.base;

import java.io.Serializable;

public interface Identifier<ModelId extends Comparable<ModelId>> extends Serializable {

	ModelId getId();

	default boolean isJustCreated() {
		return getId() == null;
	}

	default boolean isExisting() {
		return getId() != null;
	}
}
