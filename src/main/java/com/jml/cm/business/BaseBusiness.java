package com.jml.cm.business;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.query.Query;

import com.jml.cm.base.JmlLogger;
import com.jml.cm.dao.IBaseDao;

abstract class BaseBusiness<UniqueIdentifier extends Serializable, DataModel, DataAccessObject extends IBaseDao<UniqueIdentifier, DataModel>> 
	extends JmlLogger implements IBaseBusiness<UniqueIdentifier, DataModel, DataAccessObject> {

	private static final long serialVersionUID = -664526350799266588L;

	protected final DataAccessObject dao;

	
	public BaseBusiness(DataAccessObject dao) {
		this.dao = dao;
	}


	@Override
	public DataModel get(UniqueIdentifier id) {
		return dao.get(id);
	}

	@Override
	public void delete(DataModel model) {
		dao.delete(model);
	}

	@Override
	public void saveOrUpdate(DataModel model) {
		dao.saveOrUpdate(model);
	}

	@Override
	public void refresh(DataModel model) {
		dao.refresh(model);
	}
	
	@Override
	public DataModel merge(DataModel model) {
		return dao.merge(model);
	}
	
	@Override
	public void initialize(Set<DataModel> set) {
		dao.initialize(set);
	}

	@Override
	public void initilizeIfNot(Set<DataModel> set) {
		dao.initilizeIfNot(set);
	}
	
	@Override
	public void clear(){
		dao.clear();
	}
	
	@Override
	public void update(DataModel model) {
		dao.update(model);
	}
	
	@Override
	public void flush() {
		dao.flush();
	}
	
	@Override
	public void evict(DataModel model) {
		dao.evict(model);
	}
	
	@Override
	public List<Map<String, Object>> executeQuery(String query) {
		return dao.executeQuery(query);
	}
	
	@Override
	public Query<?> prepareQuery(String query) {
		return dao.prepareQuery(query);
	}
	
	@Override
	public void executeUpdate(String query) {
		dao.executeUpdate(query);
	}
}
