package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RefPersonales;

/**
 * Data access object (DAO) for domain model class RefPersonales.
 * 
 * @see finanmadrid.persistencia.pojo.RefPersonales
 * @author MyEclipse Persistence Tools
 */
public class RefPersonalesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RefPersonalesDAO.class);

	public void delete(RefPersonales persistentInstance) {
		log.debug("deleting RefPersonales instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public RefPersonales findById(java.lang.Long id) {
		log.debug("getting RefPersonales instance with id: " + id);
		try {
			RefPersonales instance = (RefPersonales) getSession().get(
					"finanmadrid.persistencia.pojo.RefPersonales", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public RefPersonales merge(RefPersonales detachedInstance) {
		log.debug("merging RefPersonales instance");
		try {
			RefPersonales result = (RefPersonales) getSession().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(RefPersonales instance) {
		log.debug("attaching dirty RefPersonales instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}