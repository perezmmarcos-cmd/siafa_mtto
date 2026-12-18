package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Cobros;

/**
 * A data access object (DAO) providing persistence and search support for
 * Cobros entities. Transaction control of the save(), update() and delete()
 * operations can directly support Spring container-managed transactions or they
 * can be augmented to handle user-managed Spring transactions. Each of these
 * methods provides additional information for how to configure it for the
 * desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.Cobros
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CobrosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CobrosDAO.class);
	// property constants
	public static final String ARCHIVO = "archivo";

	public void delete(Cobros persistentInstance) {
		log.debug("deleting Cobros instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public List<Cobros> findByProperty(String propertyName, Object value) {
		log.debug("finding Cobros instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from Cobros as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Cobros> findByArchivo(Object archivo) {
		return findByProperty(ARCHIVO, archivo);
	}

	public void attachDirty(Cobros instance) {
		log.debug("attaching dirty Cobros instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
}