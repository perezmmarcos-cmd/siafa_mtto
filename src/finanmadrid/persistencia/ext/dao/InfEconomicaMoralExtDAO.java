package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.persistencia.DAO.InfEconomicaMoralDAO;

public class InfEconomicaMoralExtDAO extends InfEconomicaMoralDAO 
{
	private static final Log log = LogFactory.getLog(InfEconomicaMoralDAO.class);
    public Long maxIdAccesorio()
    {
	      try {
	         String queryString = "select nvl(max(idIem),0) + 1 from InfEconomicaMoral";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         log.error("find by property name failed", re);
	         throw re;
	      }
	}
}
