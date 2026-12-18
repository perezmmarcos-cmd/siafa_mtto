package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatActividades;

/**
 * Data access object (DAO) for domain model class CatActividades.
 * 
 * @see finanmadrid.persistencia.pojo.CatActividades
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatActividadesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatActividadesDAO.class);

	public List<CatActividades> findAll() {
		log.debug("finding all CatActividades instances");
		try {
			String queryString = "from CatActividades";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}