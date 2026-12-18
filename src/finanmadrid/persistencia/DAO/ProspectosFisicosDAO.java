package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.criterion.Example;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

/**
 * Data access object (DAO) for domain model class ProspectosFisicos.
 * 
 * @see finanmadrid.persistencia.pojo.ProspectosFisicos
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class ProspectosFisicosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory
			.getLog(ProspectosFisicosDAO.class);
	// property constants
	public static final String SEXO = "sexo";
	public static final String DEPENDIENTES = "dependientes";
	public static final String CURP = "curp";
	public static final String CORREO = "correo";

	public void save(ProspectosFisicos transientInstance) {
		log.debug("saving ProspectosFisicos instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(ProspectosFisicos persistentInstance) {
		log.debug("deleting ProspectosFisicos instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public ProspectosFisicos findById(java.lang.Long id) {
		log.debug("getting ProspectosFisicos instance with id: " + id);
		try {
			ProspectosFisicos instance = (ProspectosFisicos) getSession().get(
					"finanmadrid.persistencia.pojo.ProspectosFisicos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	public ProspectosFisicos findById2(java.lang.Long id) {
		log.debug("getting ProspectosFisicos instance with id: " + id);
		ProspectosFisicos prospectosFisicos=null;
		org.hibernate.Session ses = getSession();
		ses.beginTransaction();
		
		try {
			prospectosFisicos = (ProspectosFisicos) ses.get("finanmadrid.persistencia.pojo.ProspectosFisicos", id);
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}finally{
			ses.close();	
		}
		return prospectosFisicos;
	}
	
	public List<ProspectosFisicos> findByExample(ProspectosFisicos instance) {
		log.debug("finding ProspectosFisicos instance by example");
		try {
			List results = getSession().createCriteria(
					"finanmadrid.persistencia.pojo.ProspectosFisicos").add(
					Example.create(instance)).list();
			log.debug("find by example successful, result size: "
					+ results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	public List<ProspectosFisicos> findByProperty(String propertyName, Object value) {
		log.debug("finding ProspectosFisicos instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from ProspectosFisicos as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<ProspectosFisicos> findBySexo(Object sexo) {
		return findByProperty(SEXO, sexo);
	}

	public List<ProspectosFisicos> findByDependientes(Object dependientes) {
		return findByProperty(DEPENDIENTES, dependientes);
	}

	public List<ProspectosFisicos> findByCurp(Object curp) {
		return findByProperty(CURP, curp);
	}

	public List<ProspectosFisicos> findByCorreo(Object correo) {
		return findByProperty(CORREO, correo);
	}

	public List<ProspectosFisicos> findAll() {
		log.debug("finding all ProspectosFisicos instances");
		try {
			String queryString = "from ProspectosFisicos";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public ProspectosFisicos merge(ProspectosFisicos detachedInstance) {
		log.debug("merging ProspectosFisicos instance");
		try {
			ProspectosFisicos result = (ProspectosFisicos) getSession().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(ProspectosFisicos instance) {
		log.debug("attaching dirty ProspectosFisicos instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(ProspectosFisicos instance) {
		log.debug("attaching clean ProspectosFisicos instance");
		try {
			getSession().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}