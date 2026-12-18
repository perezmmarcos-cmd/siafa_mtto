package finanmadrid.persistencia.ext.dao.bitacoraIva;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;

public class BitacoraIvaXOperDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(BitacoraIvaXOperDAO.class);
    public Long maxId()
    {
        log.debug("finding max id Cotizaciones");
        try 
        {
           String queryString = "select nvl(max(model.idCotizacion),0) +1  from Cotizaciones as model";
           
           
           
           
           Query queryObject = getSession().createQuery(queryString);
  		 return (Long)queryObject.uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}    
}
