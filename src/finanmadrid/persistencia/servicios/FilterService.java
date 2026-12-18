package finanmadrid.persistencia.servicios;

import java.util.Collection;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.dml.Inserter;
import finanmadrid.persistencia.dml.Updater;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.NQFilter;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 * 
 * @author amarroqu
 * @version 1.0.0 19-04-2010
 */
public interface FilterService {

	/**
	 * 
	 * @param filter
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findByFilter(final Filter filter) throws FinanMadridException;
	
	/**
	 * Regresa una colección de entidades definida en el CriteriaFilter delimitadas por index y maxRows
	 * 
	 * @param filter
	 * @param index
	 * @param maxRows
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findByCriteriaFilter(final CriteriaFilter filter, final int index, final int maxRows) throws FinanMadridException;
		
	
	/**
	 * Regresa una colección de entidades definida en el CriteriaFilter
	 * 
	 * @param filter
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findByCriteriaFilter(final CriteriaFilter filter) throws FinanMadridException;
	
	/**
	 * Regresa un único registro definido en la proyceción del CriteriaFilter
	 * 
	 * @param filter
	 * @return
	 * @throws FinanMadridException
	 */
	public Object getUniqueResultByCriteriaFilter(final CriteriaFilter filter) throws FinanMadridException;
	
	/**
	 * Regresa una coleccion de entidades definida en el HqlFilter 
	 * 
	 * @param hqlFilter
	 * @param index
	 * @param maxRows
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findByHqlFilter(final HqlFilter hqlfilter) throws FinanMadridException;
	
	/**
	 * Regresa una coleccion de entidades definida en el HqlFilter delimitadas por index y maxRows
	 * 
	 * @param hqlFilter
	 * @param index
	 * @param maxRows
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findByHqlFilter(final HqlFilter hqlfilter, final int index, final int maxRows) throws FinanMadridException;
		
	/**
	 * Regresa un único registro definido en la proyceción del HqlFilter
	 * 
	 * @param hqlFilter
	 * @return
	 * @throws FinanMadridException
	 */
	public Object getUniqueResultByHqlFilter(final HqlFilter hqlfilter) throws FinanMadridException;	
	
	/**
	 * Regresa una coleccion de entidades definida en el SqlFilter
	 * 
	 * @param sqlFilter
	 * @param index
	 * @param maxRows
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findBySqlFilter(final SqlFilter sqlfilter) throws FinanMadridException;
	
	/**
	 * Regresa una coleccion de entidades definida en el SqlFilter delimitadas por index y maxRows
	 * 
	 * @param sqlFilter
	 * @param index
	 * @param maxRows
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findBySqlFilter(final SqlFilter sqlfilter, final int index, final int maxRows) throws FinanMadridException;	
	
	/**
	 * Regresa un único registro definido en la proyceción del SqlFilter
	 * 
	 * @param sqlfilter
	 * @return
	 * @throws FinanMadridException
	 */
	public Object getUniqueResultBySqlFilter(final SqlFilter sqlfilter) throws FinanMadridException;

	/**
	 * Ejecuta sentencia Sql
	 * 
	 * @param sqlfilter
	 */
	public Object executeBySqlFilter(SqlFilter sqlfilter) throws FinanMadridException;
	
	/**
	 * Estructurado para ejecutar la sentencia update
	 * 
	 * @param updater
	 * @return
	 * @throws FinanMadridException
	 */
	public Object executeBySqlFilter(final Updater updater) throws FinanMadridException;

	/**
	 * 
	 * @param inserter
	 * @return
	 * 
	 */
	public Object executeBySqlFilter(final Inserter inserter) throws FinanMadridException;
	
	
	/**
	 * Regresa una colección de entidades desinida en un namedQuery
	 * 
	 * @param nqFilter
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findByNQFilter(final NQFilter nqFilter) throws FinanMadridException;
}