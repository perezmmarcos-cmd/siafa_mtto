package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTiposContrato;

/**
 * Data access object (DAO) for domain model class CatTiposContrato.
 * 
 * @see finanmadrid.persistencia.pojo.CatTiposContrato
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatTiposContratoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTiposContratoDAO.class);
	// property constants

	public CatTiposContrato findById(java.lang.Long id) {
		log.debug("getting CatTiposContrato instance with id: " + id);
		try {
			CatTiposContrato instance = (CatTiposContrato) getSession().get(
					"finanmadrid.persistencia.pojo.CatTiposContrato", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public List<CatTiposContrato> findAll() {
		log.debug("finding all CatTiposContrato instances");
		try {
			String queryString = "from CatTiposContrato";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}