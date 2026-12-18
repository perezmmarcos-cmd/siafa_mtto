package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.criterion.Example;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

/**
 * Data access object (DAO) for domain model class VwProsVehiculoCotizacion.
 * 
 * @see finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class VwProsVehiculoCotizacionDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(VwProsVehiculoCotizacionDAO.class);

	// property constants

	public void save(VwProsVehiculoCotizacion transientInstance) {
		log.debug("saving VwProsVehiculoCotizacion instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(VwProsVehiculoCotizacion persistentInstance) {
		log.debug("deleting VwProsVehiculoCotizacion instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	public List findByExample(VwProsVehiculoCotizacion instance) {
		log.debug("finding VwProsVehiculoCotizacion instance by example");
		try {
			List results = getSession().createCriteria(
				"finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion").add(Example.create(instance)).list();
			log.debug("find by example successful, result size: " + results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	public List findByProperty(String propertyName, Object value) {
		log.debug("finding VwProsVehiculoCotizacion instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from VwProsVehiculoCotizacion as model where model."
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
		log.debug("finding all VwProsVehiculoCotizacion instances");
		try {
			String queryString = "from VwProsVehiculoCotizacion";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public VwProsVehiculoCotizacion merge(
			VwProsVehiculoCotizacion detachedInstance) {
		log.debug("merging VwProsVehiculoCotizacion instance");
		try {
			VwProsVehiculoCotizacion result = (VwProsVehiculoCotizacion) getSession()
					.merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(VwProsVehiculoCotizacion instance) {
		log.debug("attaching dirty VwProsVehiculoCotizacion instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(VwProsVehiculoCotizacion instance) {
		log.debug("attaching clean VwProsVehiculoCotizacion instance");
		try {
			getSession().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}	
}
	
	
	
	
	













