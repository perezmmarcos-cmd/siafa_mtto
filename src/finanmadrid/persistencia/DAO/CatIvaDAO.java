package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatIva;

/**
 * Data access object (DAO) for domain model class CatIva.
 * 
 * @see finanmadrid.persistencia.pojo.CatIva
 * @author MyEclipse Persistence Tools
 */
public class CatIvaDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatIvaDAO.class);

	public CatIva findById(java.lang.Long id) {
		log.debug("getting CatIva instance with id: " + id);
		try {
			CatIva instance = (CatIva) getSession().get(
					"finanmadrid.persistencia.pojo.CatIva", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}