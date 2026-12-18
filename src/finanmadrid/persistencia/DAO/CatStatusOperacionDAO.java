package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatStatusOperacion;

/**
 * Data access object (DAO) for domain model class CatStatusOperacion.
 * 
 * @see finanmadrid.persistencia.pojo.CatStatusOperacion
 * @author MyEclipse Persistence Tools
 */
public class CatStatusOperacionDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory
			.getLog(CatStatusOperacionDAO.class);
	// property constants


	public CatStatusOperacion findById(java.lang.Long id) {
		log.debug("getting CatStatusOperacion instance with id: " + id);
		try {
			CatStatusOperacion instance = (CatStatusOperacion) getSession()
					.get("finanmadrid.persistencia.pojo.CatStatusOperacion", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	
}