package com.jml.cm.base;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class BaseModel<ModelId extends Comparable<ModelId> & Serializable> extends JmlLogger implements Identifier<ModelId> {

	private static final long serialVersionUID = -8190711866723561530L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
	protected ModelId id;
	
	
	public BaseModel() {}
	
	public BaseModel(ModelId id) {
		this.id = id;
	}
	
	
	@Override
	public ModelId getId() {
		return this.id;
	}
	
	public void setId(ModelId id) {
		this.id = id;
	}

	@Override
	public int hashCode() {
		return this.id.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return this.id == Identifier.class.cast(obj).getId();
	}
	
	public boolean isNew(ModelId value) {
		return id == null || id.compareTo(value) == 0;
	}
}
