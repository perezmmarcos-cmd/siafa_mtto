package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatGrupos;

/**
 * Data access object (DAO) for domain model class CatGrupos.
 * 
 * @see finanmadrid.persistencia.pojo.CatGrupos
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatGruposDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatGruposDAO.class);

	public List<CatGrupos> findAll() {
		log.debug("finding all CatGrupos instances");
		try {
			String queryString = "from CatGrupos";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}