package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.ProspectosMorales;

/**
 * Data access object (DAO) for domain model class ProspectosMorales.
 * 
 * @see finanmadrid.persistencia.pojo.ProspectosMorales
 * @author MyEclipse Persistence Tools
 */
public class ProspectosMoralesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(ProspectosMoralesDAO.class);
	// property constants

	public void save(ProspectosMorales transientInstance) {
		log.debug("saving ProspectosMorales instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public ProspectosMorales findById(java.lang.Long id) {
		log.debug("getting ProspectosMorales instance with id: " + id);
		try {
			ProspectosMorales instance = (ProspectosMorales) getSession().get(
					"finanmadrid.persistencia.pojo.ProspectosMorales", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public void attachDirty(ProspectosMorales instance) {
		log.debug("attaching dirty ProspectosMorales instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}