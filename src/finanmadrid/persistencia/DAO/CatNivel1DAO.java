package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatNivel1;

/**
 * Data access object (DAO) for domain model class CatNivel1.
 * 
 * @see finanmadrid.persistencia.pojo.CatNivel1
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatNivel1DAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatNivel1DAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";
	public static final String CVE_NIVEL1 = "cveNivel1";


	public List<CatNivel1> findAll() {
		log.debug("finding all CatNivel1 instances");
		try {
			String queryString = "from CatNivel1";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}