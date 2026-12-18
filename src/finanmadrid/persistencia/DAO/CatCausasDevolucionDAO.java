package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatCausasDevolucion;

/**
 * A data access object (DAO) providing persistence and search support for
 * CatCausasDevolucion entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.CatCausasDevolucion
 * @author MyEclipse Persistence Tools
 */

public class CatCausasDevolucionDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatCausasDevolucionDAO.class);

	// property constants
	public static final String CVE_CAUSA_DEV = "cveCausaDev";


	@SuppressWarnings("unchecked")
	public List<CatCausasDevolucion> findByProperty(String propertyName, Object value) {
		log.debug("finding CatCausasDevolucion instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from CatCausasDevolucion as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<CatCausasDevolucion> findByCveCausaDev(Object cveCausaDev) {
		return findByProperty(CVE_CAUSA_DEV, cveCausaDev);
	}

}