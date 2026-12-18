package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatAccesorios;

/**
 * Data access object (DAO) for domain model class CatAccesorios.
 * 
 * @see finanmadrid.persistencia.pojo.CatAccesorios
 * @author MyEclipse Persistence Tools
 */
public class CatAccesoriosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatAccesoriosDAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";


	public CatAccesorios findById(java.lang.Long id) {
		log.debug("getting CatAccesorios instance with id: " + id);
		try {
			CatAccesorios instance = (CatAccesorios) getSession().get(
					"finanmadrid.persistencia.pojo.CatAccesorios", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}