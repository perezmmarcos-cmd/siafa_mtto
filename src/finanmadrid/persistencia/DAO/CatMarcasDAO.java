package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatMarcas;

/**
 * Data access object (DAO) for domain model class CatMarcas.
 * 
 * @see finanmadrid.persistencia.pojo.CatMarcas
 * @author MyEclipse Persistence Tools
 */
public class CatMarcasDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatMarcasDAO.class);

	public CatMarcas findById(java.lang.Long id) {
		log.debug("getting CatMarcas instance with id: " + id);
		try {
			CatMarcas instance = (CatMarcas) getSession().get(
					"finanmadrid.persistencia.pojo.CatMarcas", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
}