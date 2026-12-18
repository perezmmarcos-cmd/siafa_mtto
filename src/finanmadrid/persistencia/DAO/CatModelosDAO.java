package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatModelos;

/**
 * Data access object (DAO) for domain model class CatModelos.
 * 
 * @see finanmadrid.persistencia.pojo.CatModelos
 * @author MyEclipse Persistence Tools
 */
public class CatModelosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatModelosDAO.class);
	
	public CatModelos findById(finanmadrid.persistencia.pojo.CatModelosId id) {
		log.debug("getting CatModelos instance with id: " + id);
		try {
			CatModelos instance = (CatModelos) getSession().get(
					"finanmadrid.persistencia.pojo.CatModelos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}