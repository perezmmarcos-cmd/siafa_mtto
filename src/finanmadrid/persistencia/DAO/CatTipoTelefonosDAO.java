package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;

/**
 * Data access object (DAO) for domain model class CatTipoTelefonos.
 * 
 * @see finanmadrid.persistencia.pojo.CatTipoTelefonos
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatTipoTelefonosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTipoTelefonosDAO.class);
	

	public CatTipoTelefonos findById(java.lang.Long id) {
		log.debug("getting CatTipoTelefonos instance with id: " + id);
		try {
			CatTipoTelefonos instance = (CatTipoTelefonos) getSession().get(
					"finanmadrid.persistencia.pojo.CatTipoTelefonos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<CatTipoTelefonos> findAll() {
		log.debug("finding all CatTipoTelefonos instances");
		Session session = getSession();
		try {
			String queryString = "from CatTipoTelefonos";
			Query queryObject = session.createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		} finally {
			session.close();
		}
	}

}