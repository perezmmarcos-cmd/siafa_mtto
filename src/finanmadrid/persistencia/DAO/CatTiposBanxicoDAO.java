package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTiposBanxico;

/**
 * Data access object (DAO) for domain model class CatTiposBanxico.
 * 
 * @see finanmadrid.persistencia.pojo.CatTiposBanxico
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatTiposBanxicoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTiposBanxicoDAO.class);
	

	public List<CatTiposBanxico> findAll() {
		log.debug("finding all CatTiposBanxico instances");
		try {
			String queryString = "from CatTiposBanxico";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
}