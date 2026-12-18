package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Amortizaciones;

/**
 * Data access object (DAO) for domain model class Amortizaciones.
 * 
 * @see finanmadrid.persistencia.pojo.Amortizaciones
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class AmortizacionesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(AmortizacionesDAO.class);
	// property constants
	public static final String INSOLUTO = "insoluto";
	public static final String AMORTIZACION = "amortizacion";
	public static final String IVA = "iva";
	public static final String INTERES = "interes";
	public static final String PROVISION = "provision";
	public static final String EXTRA = "extra";
	public static final String COMISION_APERTURA = "comisionApertura";
	public static final String COMISION_CEDIDA = "comisionCedida";

	public Amortizaciones findById(finanmadrid.persistencia.pojo.AmortizacionesId id) {
		log.debug("getting Amortizaciones instance with id: " + id);
		try {
			Amortizaciones instance = (Amortizaciones) getSession().get("finanmadrid.persistencia.pojo.Amortizaciones", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<Amortizaciones> findByProperty(String propertyName, Object value) {
		log.debug("finding Amortizaciones instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from Amortizaciones as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public void attachDirty(Amortizaciones instance) {
		log.debug("attaching dirty Amortizaciones instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}