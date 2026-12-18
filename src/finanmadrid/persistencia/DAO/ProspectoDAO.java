package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.criterion.Example;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.Prospecto;

/**
 * Data access object (DAO) for domain model class Prospecto.
 * 
 * @see finanmadrid.persistencia.pojo.Prospecto
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class ProspectoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(ProspectoDAO.class);
	// property constants
	public static final String STATUS_ACTIVO = "statusActivo";

	public void save(Prospecto transientInstance) {
		log.debug("saving Prospecto instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(FmatfTProspectosAccionistas persistentInstance) {
		log.debug("deleting FmatfTProspectosAccionistas instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	public void deleteDBExtranjeroRegimen(FmatfTSoliciExtranjero fmatfTSoliciExtranjero) {
		log.debug("deleting Prospecto instance");
		try {
			getSession().delete(fmatfTSoliciExtranjero);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	
	public void deleteDBFormatoMoralRegimen(FmatfTFormatoUnicoMoral fmatfTFormatoUnicoMoral) {
		log.debug("deleting Prospecto instance");
		try {
			getSession().delete(fmatfTFormatoUnicoMoral);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	public Prospecto findById(finanmadrid.persistencia.pojo.ProspectoId id) {
		log.debug("getting Prospecto instance with id: " + id);
		try {
			Prospecto instance = (Prospecto) getSession().get(
					"finanmadrid.persistencia.pojo.Prospecto", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public List<Prospecto> findByExample(Prospecto instance) {
		log.debug("finding Prospecto instance by example");
		try {
			List<Prospecto> results = getSession().createCriteria(
					"finanmadrid.persistencia.pojo.Prospecto").add(
					Example.create(instance)).list();
			log.debug("find by example successful, result size: "
					+ results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByProperty(String propertyName, Object value) {
		log.debug("finding Prospecto instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from Prospecto as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public List<Prospecto> findByProperties(String hqlProperties, Object... values) throws HibernateException {
		log.debug("finding instance with properties: " + hqlProperties + ", value: " + values);
		try {
			String queryString = "from Prospecto p where " + hqlProperties;
			Query queryObject = getSession().createQuery(queryString);
			int i = 0;
			for (Object object : values) {
				queryObject.setParameter(i, object);
				i++;
			}

			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public Prospecto findUniqueByProperties(String hqlProperties, Object... values) {
		try {
			String queryString = "from Prospecto p where " + hqlProperties;
			Query queryObject = getSession().createQuery(queryString);
			int inx = 0;
			for (Object vo : values) {
				queryObject.setParameter(inx++, vo);
			}
			return (Prospecto)queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	

	public List<Prospecto> findByStatusActivo(Object statusActivo) {
		return findByProperty(STATUS_ACTIVO, statusActivo);
	}

	public List<Prospecto> findAll() {
		log.debug("finding all Prospecto instances");
		try {
			String queryString = "from Prospecto";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public Prospecto merge(Prospecto detachedInstance) {
		log.debug("merging Prospecto instance");
		try {
			Prospecto result = (Prospecto) getSession().merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(Prospecto instance) {
		log.debug("attaching dirty Prospecto instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(Prospecto instance) {
		log.debug("attaching clean Prospecto instance");
		try {
			getSession().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}