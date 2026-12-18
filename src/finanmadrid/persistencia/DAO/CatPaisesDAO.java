package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatPaises;

/**
 * Data access object (DAO) for domain model class CatPaises.
 * 
 * @see finanmadrid.persistencia.pojo.CatPaises
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatPaisesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatPaisesDAO.class);

	public CatPaises findById(java.lang.Long id) {
		log.debug("getting CatPaises instance with id: " + id);
		try {
			CatPaises instance = (CatPaises) getSession().get(
					"finanmadrid.persistencia.pojo.CatPaises", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<CatPaises> findAll() {
		log.debug("finding all CatPaises instances");
		try {
			String queryString = "from CatPaises";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}