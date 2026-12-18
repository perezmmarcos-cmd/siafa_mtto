package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.criterion.Example;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatFtEmpleoInegi;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatClienteEmpleado;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * A data access object (DAO) providing persistence and search support for
 * ProspectoOperaciones entities. Transaction control of the save(), update()
 * and delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.ProspectoOperaciones
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class ProspectoOperacionesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory
			.getLog(ProspectoOperacionesDAO.class);
	// property constants
	public static final String RFC = "rfc";

	public void save(ProspectoOperaciones transientInstance) {
		log.debug("saving ProspectoOperaciones instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(ProspectoOperaciones persistentInstance) {
		log.debug("deleting ProspectoOperaciones instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public ProspectoOperaciones findById(java.lang.Long id) {
		log.debug("getting ProspectoOperaciones instance with id: " + id);
		try {
			ProspectoOperaciones instance = (ProspectoOperaciones) getSession().get("finanmadrid.persistencia.pojo.ProspectoOperaciones",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	
	public List<ProspectoOperaciones> findByExample(ProspectoOperaciones instance) {
		log.debug("finding ProspectoOperaciones instance by example");
		try {
			List results = getSession().createCriteria(
					"finanmadrid.persistencia.pojo.ProspectoOperaciones").add(
					Example.create(instance)).list();
			log.debug("find by example successful, result size: "
					+ results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	public List<ProspectoOperaciones> findByProperty(String propertyName, Object value) {
		log.debug("finding ProspectoOperaciones instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from ProspectoOperaciones as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<ProspectoOperaciones> findByRfc(Object rfc) {
		return findByProperty(RFC, rfc);
	}

	public List<ProspectoOperaciones> findAll() {
		log.debug("finding all ProspectoOperaciones instances");
		try {
			String queryString = "from ProspectoOperaciones";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public ProspectoOperaciones merge(ProspectoOperaciones detachedInstance) {
		log.debug("merging ProspectoOperaciones instance");
		try {
			ProspectoOperaciones result = (ProspectoOperaciones) getSession()
					.merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachClean(ProspectoOperaciones instance) {
		log.debug("attaching clean ProspectoOperaciones instance");
		try {
			getSession().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}	
	
	public List<FmatfTCatClienteEmpleado> findAllFmatfTCatClienteEmpleado() {
		log.debug("finding all FmatfTCatClienteEmpleado instances");
		try {
			String queryString = "from FmatfTCatClienteEmpleado";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public List<FmatFtEmpleoInegi> findAllEmpleoInegi() {
		log.debug("finding all FmatFtEmpleoInegi instances");
		try {
			String queryString = "from FmatFtEmpleoInegi";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	public List<FmatfTCatActividadEcoCnbv> findAllActividadCnbv() {
		log.debug("finding all FmatfTCatActividadEcoCnbv instances");
		try {
			String queryString = "from FmatfTCatActividadEcoCnbv";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public void deleteFmatfTFormatoUnicoMoral(FmatfTFormatoUnicoMoral persistentInstance) {
		log.debug("deleting FmatfTFormatoUnicoMoral instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	public void deleteFmatfTSoliciExtranjero(FmatfTSoliciExtranjero persistentInstance) {
		log.debug("deleting FmatfTSoliciExtranjero instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	
	
	
	
}