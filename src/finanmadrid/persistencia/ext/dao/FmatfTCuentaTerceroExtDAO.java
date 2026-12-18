package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTCuentaTercero;

public class FmatfTCuentaTerceroExtDAO extends BaseHibernateDAO{
	private static final Log log = LogFactory.getLog(FmatfTCuentaTerceroExtDAO.class);
	public Long maxIdGen()
    {
        log.debug("finding max id FmatfTCuentaTercero");
        try 
        {
           String queryString = "select nvl(max(model.idCuentaTercero),0) +1  from FmatfTCuentaTercero as model ";
           Query queryObject = getSession().createQuery(queryString);
  		 return (Long)queryObject.uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}
  
	@SuppressWarnings("unchecked")
	public List<FmatfTCuentaTercero> findByProperty(String propertyName, Object value) {
		log.debug("finding FmatfTCuentaTercero instance with property: " + propertyName + ", value: " + value);
		try {
			String queryString = "from FmatfTCuentaTercero as model where model." + propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public void attachDirty(FmatfTCuentaTercero instance) {
		log.debug("attaching dirty FmatfTCuentaTercero instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
