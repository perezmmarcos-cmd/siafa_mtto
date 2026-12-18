package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.DetCobros;

/**
 * Data access object (DAO) for domain model class DetCobros.
 * 
 * @see finanmadrid.persistencia.pojo.DetCobros
 * @author MyEclipse Persistence Tools
 */
public class DetCobrosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(DetCobrosDAO.class);

	public void delete(DetCobros persistentInstance) {
		log.debug("deleting DetCobros instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public DetCobros findById(java.lang.Long id) {
		log.debug("getting DetCobros instance with id: " + id);
		try {
			DetCobros instance = (DetCobros) getSession().get(
					"finanmadrid.persistencia.pojo.DetCobros", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public void attachDirty(DetCobros instance) {
		log.debug("attaching dirty DetCobros instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
}