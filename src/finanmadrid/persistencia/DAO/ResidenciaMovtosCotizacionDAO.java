package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;

/**
 * Data access object (DAO) for domain model class ResidenciaMovtosCotizacion.
 * 
 * @see finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class ResidenciaMovtosCotizacionDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory .getLog(ResidenciaMovtosCotizacionDAO.class);
	// property constants


	public List<ResidenciaMovtosCotizacion> findByProperty(String propertyName, Object value) {
		log.debug("finding ResidenciaMovtosCotizacion instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from ResidenciaMovtosCotizacion as model where model."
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