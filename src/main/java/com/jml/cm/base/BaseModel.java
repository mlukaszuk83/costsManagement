package com.jml.cm.base;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class BaseModel<UniqueIdentifier extends Serializable> extends JmlLogger implements Identifier {

	private static final long serialVersionUID = -8190711866723561530L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
	protected long id;
	
	
	public BaseModel() {}
	
	public BaseModel(long id) {
		this.id = id;
	}
	
	
	@Override
	public long getId() {
		return this.id;
	}
	
	public void setId(long id) {
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Long.hashCode(this.id);
	}

	@Override
	public boolean equals(Object obj) {
		
		if (obj == null || obj.getClass() != this.getClass())
		{
			return false;
		}
		
		return this.id == ((Identifier)obj).getId();
	}
}
