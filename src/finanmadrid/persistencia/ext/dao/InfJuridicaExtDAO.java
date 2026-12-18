package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.InfJuridica;

public class InfJuridicaExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(InfJuridicaExtDAO.class);
	public int maxIdInfJuridica() 
	{
	      try {
	          String queryString ="select nvl(max(idInfJuridica),0) + 1 from InfJuridica";
	          Query queryObject = getSession().createQuery(queryString);			 
	 		 return ((Long) queryObject.uniqueResult()).intValue();
	       } catch (RuntimeException re) {
	          log.error("find by property name failed", re);
	          throw re;
	       }
    }
	public int maxIdInfJuridica(Session session) 
	{
	      try {
	          String queryString ="select nvl(max(idInfJuridica),0) + 1 from InfJuridica";
	          Query queryObject = session.createQuery(queryString);			 
	 		 return ((Long) queryObject.uniqueResult()).intValue();
	       } catch (RuntimeException re) {
	          log.error("find by property name failed", re);
	          throw re;
	       }
    }
	
	public void attachDirty(InfJuridica infJuridica){
		if (infJuridica.getIdInfJuridica() == null){
			infJuridica.setIdInfJuridica(new Long(maxIdInfJuridica()));
		}
		attachDirty2(infJuridica);
	}

	
	public void attachDirty2(InfJuridica instance) {
		log.debug("attaching dirty InfJuridica instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public InfJuridica findById(java.lang.Long id) {
		log.debug("getting InfJuridica instance with id: " + id);
		try {
			InfJuridica instance = (InfJuridica) getSession().get(
					"finanmadrid.persistencia.pojo.InfJuridica", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	 /**
	  * Inserta o Actualiza la informacion judicial
	  * 
	  * @param infJuridica
	  * @param session
	  */
    public void attachDirty(InfJuridica infJuridica, Session session){
    	if (infJuridica.getIdInfJuridica() == null){
    		infJuridica.setIdInfJuridica(new Long(maxIdInfJuridica(session)));
    	}
    	log.debug("attaching dirty ProspectosMorales instance");
		try {
			session.saveOrUpdate(infJuridica);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
    }
}
