package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTiposRamo;

/**
 * Data access object (DAO) for domain model class CatTiposRamo.
 * 
 * @see finanmadrid.persistencia.pojo.CatTiposRamo
 * @author MyEclipse Persistence Tools
 */
public class CatTiposRamoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTiposRamoDAO.class);
	

	public CatTiposRamo findById(java.lang.Long id) {
		log.debug("getting CatTiposRamo instance with id: " + id);
		try {
			CatTiposRamo instance = (CatTiposRamo) getSession().get(
					"finanmadrid.persistencia.pojo.CatTiposRamo", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}