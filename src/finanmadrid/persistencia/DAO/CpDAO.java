package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Cp;

/**
 * Data access object (DAO) for domain model class Cp.
 * 
 * @see finanmadrid.persistencia.pojo.Cp
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CpDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CpDAO.class);
	// property constants
	public static final String CP = "cp";

	public Cp findById(java.lang.Long id) {
		log.debug("getting Cp instance with id: " + id);
		try {
			Cp instance = (Cp) getSession().get("finanmadrid.persistencia.pojo.Cp", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	
	public Cp findByIdPuente(java.lang.Long id) {
		log.debug("getting Cp instance with id: " + id);
		Session session = getSession();
		try {
			Cp instance = (Cp) session.get("finanmadrid.persistencia.pojo.Cp", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}finally{
			session.close();
		}
	}
	
	public List<Cp> findByProperty(String propertyName, Object value) {
		log.debug("finding Cp instance with property: " + propertyName + ", value: " + value);
		try {
			String queryString = "from Cp as model where model." + propertyName+ "= ?";
			
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
			
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Cp> findByCp(Object cp) {
		return findByProperty(CP, cp);
	}
	
	
	
	public List<Cp> findByPropertyPuente(String propertyName, Object value) {
		log.debug("finding Cp instance with property: " + propertyName + ", value: " + value);
		Session session = getSession();

		try {
			String queryString = "from Cp as model where model." + propertyName+ "= ?";
			
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
			
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}finally{
			session.close();
		}
	}

	public List<Cp> findByCpPuente(Object cp) {
		return findByPropertyPuente(CP, cp);
	}
	
	
	
	
}