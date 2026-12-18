package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatFormaAutenticacion;

/**
 * Data access object (DAO) for domain model class CatFormaAutenticacion.
 * 
 * @see finanmadrid.persistencia.pojo.CatFormaAutenticacion
 * @author MyEclipse Persistence Tools
 */
public class CatFormaAutenticacionDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatFormaAutenticacionDAO.class);

	public CatFormaAutenticacion findById(java.lang.Long id) {
		log.debug("getting CatFormaAutenticacion instance with id: " + id);
		try {
			CatFormaAutenticacion instance = (CatFormaAutenticacion) getSession()
					.get("finanmadrid.persistencia.pojo.CatFormaAutenticacion",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}