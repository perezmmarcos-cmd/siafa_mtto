package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Telefonos;

/**
 * Data access object (DAO) for domain model class Telefonos.
 * 
 * @see finanmadrid.persistencia.pojo.Telefonos
 * @author MyEclipse Persistence Tools
 */
public class TelefonosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(TelefonosDAO.class);
	// property constants

	public void save(Telefonos transientInstance) {
		log.debug("saving Telefonos instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(Telefonos persistentInstance) {
		log.debug("deleting Telefonos instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public Telefonos findById(java.lang.Long id) {
		log.debug("getting Telefonos instance with id: " + id);
		try {
			Telefonos instance = (Telefonos) getSession().get(
					"finanmadrid.persistencia.pojo.Telefonos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	
	public Telefonos merge(Telefonos detachedInstance) {
		log.debug("merging Telefonos instance");
		try {
			Telefonos result = (Telefonos) getSession().merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(Telefonos instance) {
		log.debug("attaching dirty Telefonos instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}