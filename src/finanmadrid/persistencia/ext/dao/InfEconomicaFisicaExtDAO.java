package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;

public class InfEconomicaFisicaExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(InfEconomicaFisicaExtDAO.class);
	public Long maxIdAccesorio()
	{		
        try {
            String queryString = "select nvl(max(idIef),0) + 1 from InfEconomicaFisica";
            return (Long) getSession().createQuery(queryString).uniqueResult();
         } catch (RuntimeException re) {
            log.error("find by property name failed", re);
            throw re;
         }
	}
	
	public InfEconomicaFisica findById(java.lang.Long id) {
		log.debug("getting InfEconomicaFisica instance with id: " + id);
		try {
			InfEconomicaFisica instance = (InfEconomicaFisica) getSession()
					.get("finanmadrid.persistencia.pojo.InfEconomicaFisica", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(InfEconomicaFisica instance) {
		log.debug("attaching dirty InfEconomicaFisica instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
