package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;

/**
 * Data access object (DAO) for domain model class CatPerfiles.
 * 
 * @see finanmadrid.persistencia.pojo.CatPerfiles
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatPerfilesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatPerfilesDAO.class);

	public CatPerfiles findById(java.lang.Long id) {
		log.debug("getting CatPerfiles instance with id: " + id);
		try {
			CatPerfiles instance = (CatPerfiles) getSession().get(
					"finanmadrid.persistencia.pojo.CatPerfiles", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	
	public List<CatPerfiles> findAll() {
		log.debug("finding all CatPerfiles instances");
		try {
			String queryString = "from CatPerfiles";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	

	public void attachDirty(CatPerfiles instance) {
		log.debug("attaching dirty CatPerfiles instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	
}