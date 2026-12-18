package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatEstatusAutenticacion;

/**
 * Data access object (DAO) for domain model class CatEstatusAutenticacion.
 * 
 * @see finanmadrid.persistencia.pojo.CatEstatusAutenticacion
 * @author MyEclipse Persistence Tools
 */
public class CatEstatusAutenticacionDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatEstatusAutenticacionDAO.class);

	public CatEstatusAutenticacion findById(java.lang.Long id) {
		log.debug("getting CatEstatusAutenticacion instance with id: " + id);
		try {
			CatEstatusAutenticacion instance = (CatEstatusAutenticacion) getSession()
					.get(
							"finanmadrid.persistencia.pojo.CatEstatusAutenticacion",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}