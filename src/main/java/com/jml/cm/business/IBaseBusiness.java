package com.jml.cm.business;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.query.Query;

import com.jml.cm.dao.IBaseDao;

public interface IBaseBusiness<UniqueIdentifier extends Serializable, DataModel, DataAccessObject extends IBaseDao<UniqueIdentifier, DataModel>> extends Serializable {

	/**
	 * Get DataModel by id (without projections)
	 * 
	 * @param id
	 * @return
	 */
	DataModel get(UniqueIdentifier id);

	/**
	 * Delete DataModel from database
	 * 
	 * @param model
	 */
	void delete(DataModel model);

	/**
	 * Save new DataModel or update existing
	 * 
	 * @param model
	 */
	void saveOrUpdate(DataModel model);
	
	/**
	 * Update existing DataModel
	 * 
	 * @param model
	 */
	void update(DataModel model);
	
	/**
	 * Update DataModel
	 * 
	 * @param model
	 * @return
	 */
	DataModel merge(DataModel model);

	/**
	 * Update DataModel with values from database
	 * 
	 * @param model
	 */
	void refresh(DataModel model);
	
	/**
	 * Initialize collection of DataModel's
	 * 
	 * @param set
	 */
	void initialize(Set<DataModel> set);
	
	/**
	 * Initialize collection of DataModel's if not already initialized
	 * 
	 * @param set
	 */
	void initilizeIfNot(Set<DataModel> set);
	
	/**
	 * Completely clears the session. 
	 * Evicts all loaded instances and cancels all pending saves, updates and deletions.
	 */
	void clear();
	
	/**
	 * Remove this instance from the session cache. 
	 * Changes to the instance will not be synchronized with the database.
	 * 
	 * @param object
	 */
	void evict(DataModel object);
	
	/**
	 * Force this session to flush.
	 * Synchronizes the underlying persistent store with persistable state held in memory.
	 */
	void flush();
	
	/**
	 * Executes given SQL query and returns List of mappings <alias> - <Object>.
	 * Uses Transformers.ALIAS_TO_ENTITY_MAP.
	 * 
	 * @param query
	 * @return
	 */
	List<Map<String, Object>> executeQuery(String query);
	
	/**
	 * Prepares given SQL query to be executed.
	 * After preparing you can set parameters.
	 * Uses Transformers.ALIAS_TO_ENTITY_MAP.
	 * 
	 * @param query
	 * @return
	 */
	Query<?> prepareQuery(String query);
	
	/**
	 * Executes given SQL INSERT/UPDATE/DELETE statement.
	 * 
	 * @param statement
	 */
	void executeUpdate(String statement);
}
