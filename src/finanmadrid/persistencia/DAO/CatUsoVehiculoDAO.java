package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatUsoVehiculo;

/**
 * Data access object (DAO) for domain model class CatUsoVehiculo.
 * 
 * @see finanmadrid.persistencia.pojo.CatUsoVehiculo
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatUsoVehiculoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatUsoVehiculoDAO.class);

	public List<CatUsoVehiculo> findAll() {
		log.debug("finding all CatUsoVehiculo instances");
		try {
			String queryString = "from CatUsoVehiculo";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}