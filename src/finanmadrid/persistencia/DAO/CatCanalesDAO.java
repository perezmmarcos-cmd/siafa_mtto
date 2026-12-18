package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.tarifas.CatCanales;

/**
 * Data access object (DAO) for domain model class CatCanales.
 * 
 * @see finanmadrid.persistencia.pojo.tarifas.CatCanales
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatCanalesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatCanalesDAO.class);


	public List<CatCanales> findAll() {
		log.debug("finding all CatCanales instances");
		try {
			String queryString = "from CatCanales";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}