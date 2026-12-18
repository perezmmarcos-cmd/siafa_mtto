package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTiposCalle;

/**
 * Data access object (DAO) for domain model class CatTiposCalle.
 * 
 * @see finanmadrid.persistencia.pojo.CatTiposCalle
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatTiposCalleDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTiposCalleDAO.class);


	public CatTiposCalle findById(java.lang.Long id) {
		log.debug("getting CatTiposCalle instance with id: " + id);
		try {
			CatTiposCalle instance = (CatTiposCalle) getSession().get(
					"finanmadrid.persistencia.pojo.CatTiposCalle", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<CatTiposCalle> findAll() {
		log.debug("finding all CatTiposCalle instances");
		Session session = getSession();
		try {
			Query queryObject = session.createQuery("from CatTiposCalle");
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		} finally {
			session.close();
		}
	}

}