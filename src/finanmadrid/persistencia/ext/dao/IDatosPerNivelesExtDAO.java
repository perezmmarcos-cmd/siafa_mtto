package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.IDatosPerNiveles;

public class IDatosPerNivelesExtDAO extends BaseHibernateDAO {
	
	private static final Log log = LogFactory.getLog(IDatosPerNivelesExtDAO.class);
	
	public Long maxId()
	{
		return (new DatosPerNivelesExtDAO()).maxId();
	}
	
	public IDatosPerNiveles findById(java.lang.Long id) {
		log.debug("getting IDatosPerNiveles instance with id: " + id);
		try {
			IDatosPerNiveles instance = (IDatosPerNiveles) getSession().get(
					"finanmadrid.persistencia.pojo.IDatosPerNiveles", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(IDatosPerNiveles instance) {
		log.debug("attaching dirty IDatosPerNiveles instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
