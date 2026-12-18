package finanmadrid.persistencia.servicios;

import java.util.Collection;
import java.util.List;

import org.fmm.dao.SiafaDAO;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.hibernate.Query;
import org.hibernate.criterion.DetachedCriteria;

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
 * @version 1.0.0 28-06-2010
 */
@SuppressWarnings("unchecked")
public class FilterServiceImpl implements FilterService {
	private final Log log = LogFactory.getInstance(FilterServiceImpl.class);
	
	
	private SiafaDAO siafaDAO;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findByFilter(finanmadrid.persistencia.filters.Filter)
	 */
	@Override
	public Collection<?> findByFilter(final Filter filter) throws FinanMadridException {
		try {
			Collection<?> collection = null;
			if (filter instanceof CriteriaFilter) {
				CriteriaFilter criteriaFilter = (CriteriaFilter) filter;
				collection = findByCriteriaFilter(criteriaFilter);
			} else if (filter instanceof HqlFilter) {
				
				HqlFilter hqlfilter = (HqlFilter) filter;
				collection = findByHqlFilter(hqlfilter);
			
			} else if (filter instanceof SqlFilter) {
				SqlFilter sqlfilter = (SqlFilter) filter;
				collection = findBySqlFilter(sqlfilter);
			}
			
			return collection;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por CriteriaFilter");
		}
		
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findByCriteriaFilter(finanmadrid.persistencia.filters.CriteriaFilter, int, int)
	 */
	@Override
	public Collection<?> findByCriteriaFilter(final CriteriaFilter filter,final int index,final int maxRows) throws FinanMadridException {
		try {
			DetachedCriteria dc = filter.construirCriteriaQuery();
			return siafaDAO.findByCriteria(dc, index, maxRows);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por CriteriaFilter");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findByCriteriaFilter(finanmadrid.persistencia.filters.CriteriaFilter)
	 */
	@Override
	public Collection<?> findByCriteriaFilter(final CriteriaFilter filter) throws FinanMadridException {
		try {
			DetachedCriteria dc = filter.construirCriteriaQuery();
			return siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por CriteriaFilter");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#getUniqueResultByCriteriaFilter(finanmadrid.persistencia.filters.CriteriaFilter)
	 */
	@Override
	public Object getUniqueResultByCriteriaFilter(final CriteriaFilter filter) throws FinanMadridException {
		try {
			DetachedCriteria dc = filter.construirUniqueResultCriteriaQuery();
			List<Object> objectList = (List<Object>) siafaDAO.findByCriteria(dc);
			if (!objectList.isEmpty()){
				return objectList.get(0); 
			} else {
				return null;	
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por HqlFilter");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findByHqlFilter(finanmadrid.persistencia.filters.HqlFilter, int, int)
	 */
	@Override
	public Collection<?> findByHqlFilter(final HqlFilter hqlfilter, final int index, final int maxRows) throws FinanMadridException {
		try {
			Query query = hqlfilter.construirHqlQuery(siafaDAO.getSesion());
			query.setFirstResult(index);
			if (maxRows != 0){
				query.setMaxResults(maxRows);
			}
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return  query.list();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por HqlFilter");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findByHqlFilter(finanmadrid.persistencia.filters.HqlFilter)
	 */
	@Override
	public Collection<?> findByHqlFilter(final HqlFilter hqlfilter) throws FinanMadridException {
		try {
			Query query = hqlfilter.construirHqlQuery(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return  query.list();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por HqlFilter");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#getUniqueResultByHqlFilter(finanmadrid.persistencia.filters.HqlFilter)
	 */
	@Override
	public Object getUniqueResultByHqlFilter(final HqlFilter hqlfilter) throws FinanMadridException {
		try {
			Query query = hqlfilter.construirUniqueHqlQuery(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return query.uniqueResult();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por HqlFilter");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findBySqlFilter(finanmadrid.persistencia.filters.SqlFilter, int, int)
	 */
	@Override
	public Collection<?> findBySqlFilter(final SqlFilter sqlfilter, final int index, final int maxRows) throws FinanMadridException {
		try {
			Query query = sqlfilter.construirSqlQuery(siafaDAO.getSesion());
			query.setFirstResult(index);
			if (maxRows != 0){
				query.setMaxResults(maxRows);
			}
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return  query.list();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por SqlFilter");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findBySqlFilter(finanmadrid.persistencia.filters.SqlFilter)
	 */
	@Override
	public Collection<?> findBySqlFilter(final SqlFilter sqlfilter) throws FinanMadridException {
		try {
			Query query = sqlfilter.construirSqlQuery(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return  query.list();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por SqlFilter");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#getUniqueResultBySqlFilter(finanmadrid.persistencia.filters.SqlFilter)
	 */
	@Override
	public Object getUniqueResultBySqlFilter(final SqlFilter sqlfilter) throws FinanMadridException {
		try {
			Query query = sqlfilter.construirUniqueResultSqlQuery(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return  query.uniqueResult();	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar por SqlFilter");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#executeBySqlFilter(finanmadrid.persistencia.filters.SqlFilter)
	 */
	@Override
    public Object executeBySqlFilter(final SqlFilter sqlfilter)  throws FinanMadridException  {
		try {
			Query query = sqlfilter.construirSqlQuery(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
	        return query.executeUpdate();
		} catch (Exception e) {			
			throw new FinanMadridException(e, "error.general", "Error al ejecutar script como sql filter ");
		}
    }
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#executeBySqlFilter(finanmadrid.persistencia.dml.Updater)
	 */
	@Override
    public Object executeBySqlFilter(final Updater updater)  throws FinanMadridException  {
		try {
			
			Query query = updater.construirUpdate(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
	        return query.executeUpdate();
	        
	    } catch (Exception e) {			
			throw new FinanMadridException(e, "error.general", "Error al ejecutar script como sql filter ");
		}
    }
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#executeBySqlFilter(finanmadrid.persistencia.dml.Inserter)
	 */
	@Override
    public Object executeBySqlFilter(final Inserter inserter)  throws FinanMadridException  {
		try {
			
			Query query = inserter.construirInsert(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
	        return query.executeUpdate();
	        
		 } catch (Exception e) {			
			throw new FinanMadridException(e, "error.general", "Error al ejecutar script como sql filter ");
		}
    }

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.FilterService#findByNQFilter(finanmadrid.persistencia.filters.NQFilter)
	 */
	@Override
	public Collection<?> findByNQFilter(final NQFilter nqFilter) throws FinanMadridException {
		try {
			Query query = nqFilter.construirNQQuery(siafaDAO.getSesion());
			log.info(query.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return query.list();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al ejecutar nqFilter");
		}
	}
	
	
	public void setSiafaDAO(SiafaDAO siafaDAO) 
	{
		this.siafaDAO = siafaDAO;
	}
	
}
