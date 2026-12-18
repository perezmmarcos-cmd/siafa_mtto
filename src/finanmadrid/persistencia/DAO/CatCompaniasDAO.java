package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatCompanias;

/**
 * Data access object (DAO) for domain model class CatCompanias.
 * 
 * @see finanmadrid.persistencia.pojo.CatCompanias
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatCompaniasDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatCompaniasDAO.class);

	public CatCompanias findById(finanmadrid.persistencia.pojo.CatCompaniasId id) {
		log.debug("getting CatCompanias instance with id: " + id);
		try {
			CatCompanias instance = (CatCompanias) getSession().get(
					"finanmadrid.persistencia.pojo.CatCompanias", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public List<CatCompanias> findAll() {
		log.debug("finding all CatCompanias instances");
		try {
			String queryString = "from CatCompanias";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}