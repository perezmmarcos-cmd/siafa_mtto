package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.criterion.Example;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;

/**
 * Data access object (DAO) for domain model class VwMontoFinanciado.
 * 
 * @see finanmadrid.persistencia.pojo.VwMontoFinanciado
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class VwMontoFinanciadoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory
			.getLog(VwMontoFinanciadoDAO.class);

	// property constants

	public void save(VwMontoFinanciado transientInstance) {
		log.debug("saving VwMontoFinanciado instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(VwMontoFinanciado persistentInstance) {
		log.debug("deleting VwMontoFinanciado instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public VwMontoFinanciado findById(Long id) {
		log.debug("getting VwMontoFinanciado instance with id: " + id);
		try {
			VwMontoFinanciado instance = (VwMontoFinanciado) getSession().get(
					"finanmadrid.persistencia.pojo.VwMontoFinanciado", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(VwMontoFinanciado instance) {
		log.debug("finding VwMontoFinanciado instance by example");
		try {
			List results = getSession().createCriteria(
					"finanmadrid.persistencia.pojo.VwMontoFinanciado").add(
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
		log.debug("finding VwMontoFinanciado instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from VwMontoFinanciado as model where model."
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
		log.debug("finding all VwMontoFinanciado instances");
		try {
			String queryString = "from VwMontoFinanciado";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public VwMontoFinanciado merge(VwMontoFinanciado detachedInstance) {
		log.debug("merging VwMontoFinanciado instance");
		try {
			VwMontoFinanciado result = (VwMontoFinanciado) getSession().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(VwMontoFinanciado instance) {
		log.debug("attaching dirty VwMontoFinanciado instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(VwMontoFinanciado instance) {
		log.debug("attaching clean VwMontoFinanciado instance");
		try {
			getSession().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}