package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;

/**
 * Data access object (DAO) for domain model class CatTipoVehiculo.
 * 
 * @see finanmadrid.persistencia.pojo.CatTipoVehiculo
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatTipoVehiculoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTipoVehiculoDAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";


	public CatTipoVehiculo findById(Long id) {
		log.debug("getting CatTipoVehiculo instance with id: " + id);
		try {
			CatTipoVehiculo instance = (CatTipoVehiculo) getSession().get(
					"finanmadrid.persistencia.pojo.CatTipoVehiculo", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public List<CatTipoVehiculo> findByProperty(String propertyName, Object value) {
		log.debug("finding CatTipoVehiculo instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from CatTipoVehiculo as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

}