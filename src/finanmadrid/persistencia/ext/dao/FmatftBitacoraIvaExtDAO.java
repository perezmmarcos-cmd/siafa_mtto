package finanmadrid.persistencia.ext.dao;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatftBitacoraIva;

public class FmatftBitacoraIvaExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(FmatftBitacoraIvaExtDAO.class);
    
	
	  public void save(FmatftBitacoraIva transientInstance) {
	        log.debug("saving FmatftBitacoraIva instance");
	        try {
	            getSession().save(transientInstance);
	            log.debug("save successful");
	        } catch (RuntimeException re) {
	            log.error("save failed", re);
	            throw re;
	        }
	    }
	
	public Long consultaBitacoraIvaXHistorico(Date FechaFinRecibo)
    {
        log.debug("finding max id Cotizaciones");
        try 
        {
           StringBuffer queryString = new StringBuffer();
           
           Query queryObject = getSession().createQuery(queryString.toString());
  		 return (Long)queryObject.uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}
	public Long getMaxId(Class<?> clase, String campoId){
		log.debug("finding max id Bitacora IVA");
        try 
        {
		String queryString = "select nvl(max(entity."+campoId+"),0) +1 from "+clase.getName()+" as entity";
		return (Long) getSession().createQuery(queryString).uniqueResult();
        } catch (RuntimeException re) {
            log.error("No se encontro el valor maximo ", re);
            throw re;
         }
	}
	
	/**
	 * Devuelve el maximo valor del campo especificado 
	 */
	public Long getMaxBitIVAxOper(Class<?> clase, String campoId,String where ) throws FinanMadridException {
		log.debug("finding max id Bitacora IVA");
        try 
        {
		String queryString = "select nvl(max(entity."+campoId+"),0) +1 from "+clase.getName()+" as entity where "+where ;
		return Long.valueOf(getSession().createQuery(queryString).uniqueResult().toString());
        } catch (Exception re) {
            log.error("No se encontro el ultimo registro", re);
            throw new FinanMadridException("No se encontro el ultimo registro");
         }
	}
}
