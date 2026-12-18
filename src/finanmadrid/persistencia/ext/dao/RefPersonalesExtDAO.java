package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.persistencia.DAO.RefPersonalesDAO;
import finanmadrid.persistencia.pojo.RefPersonales;

public class RefPersonalesExtDAO extends RefPersonalesDAO 
{
	private static final Log log = LogFactory.getLog(RefPersonalesDAO.class);
    
	public Long maxIdAccesorio() 
    {
        log.debug("finding max idRefPersonales ");
        try 
        {
           String queryString = "select nvl(max(model.idRefPersonales),0) from RefPersonales as model ";
           Long valor = (Long)getSession().createQuery(queryString).uniqueResult(); 		 
           int total = valor.intValue() + 1;
           return new Long(total);
  		 	
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;           
        }
  	}
	
	public void attachDirty(RefPersonales instance) {
		try {
			if (instance.getIdRefPersonales() == null){
				instance.setIdRefPersonales(maxIdAccesorio());
			}
			super.attachDirty(instance);
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
