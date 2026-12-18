package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.criterion.Example;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwRptPagosActiva;

/**
 * Data access object (DAO) for domain model class VwRptPagosActiva.
 * 
 * @see finanmadrid.persistencia.pojo.VwRptPagosActiva
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class VwRptPagosActivaDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(VwRptPagosActivaDAO.class);

	// property constants

	public void save(VwRptPagosActiva transientInstance) {
		log.debug("saving VwRptPagosActiva instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(VwRptPagosActiva persistentInstance) {
		log.debug("deleting VwRptPagosActiva instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public VwRptPagosActiva findById(java.lang.Long id) {
		log.debug("getting VwRptPagosActiva instance with id: " + id);
		try {
			VwRptPagosActiva instance = (VwRptPagosActiva) getSession().get(
					"finanmadrid.persistencia.ext.pojo.VwRptPagosActiva", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(VwRptPagosActiva instance) {
		log.debug("finding VwRptPagosActiva instance by example");
		try {
			List results = getSession()
					.createCriteria("finanmadrid.persistencia.ext.pojo.VwRptPagosActiva").add(
							Example.create(instance)).list();
			log.debug("find by example successful, result size: "
					+ results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	public List findByProperty(String propertyName, Object value) {
		log.debug("finding VwRptPagosActiva instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from VwRptPagosActiva as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findAll() {
		log.debug("finding all VwRptPagosActiva instances");
		try {
			String queryString = "from VwRptPagosActiva";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public VwRptPagosActiva merge(VwRptPagosActiva detachedInstance) {
		log.debug("merging VwRptPagosActiva instance");
		try {
			VwRptPagosActiva result = (VwRptPagosActiva) getSession().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(VwRptPagosActiva instance) {
		log.debug("attaching dirty VwRptPagosActiva instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(VwRptPagosActiva instance) {
		log.debug("attaching clean VwRptPagosActiva instance");
		try {
			getSession().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}