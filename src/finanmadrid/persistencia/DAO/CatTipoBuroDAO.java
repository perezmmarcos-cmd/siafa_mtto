package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTipoBuro;

/**
 * Data access object (DAO) for domain model class CatTipoBuro.
 * 
 * @see finanmadrid.persistencia.pojo.CatTipoBuro
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatTipoBuroDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTipoBuroDAO.class);

	public List<CatTipoBuro> findAll() {
		log.debug("finding all CatTipoBuro instances");
		try {
			String queryString = "from CatTipoBuro";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}