package com.jml.cm.base;

import java.io.Serializable;

public interface Identifier<ModelId> extends Serializable {

	ModelId getId();
}
