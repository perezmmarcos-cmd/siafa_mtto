package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.persistencia.DAO.ResidenciaMovtosCotizacionDAO;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;

@SuppressWarnings("unchecked")
public class ResidenciaMovtosCotizacionExtDAO extends ResidenciaMovtosCotizacionDAO {
	private static final Log log = LogFactory.getLog(ResidenciaMovtosCotizacionDAO.class);

	/**
	 * se encuentra en anidada en una transaccion
	 * @param value
	 * @return
	 */
	
	public List<ResidenciaMovtosCotizacion> findByCot(Cotizaciones value) {
		log.debug("finding ResidenciaMovtosCotizacion instance with: " + value);
		try {
			//String queryString = "from ResidenciaMovtosCotizacion as model where model.id.cotizaciones=:cot and model.catFormaLiquidacion.idFormaLiquidacion != 2 
			String queryString = "from ResidenciaMovtosCotizacion as model where model.id.cotizaciones=:cot ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("cot", value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by cotiza failed", re);
			throw re;
		}
	}
	
	/**
	 * se encuentra en anidada en una transaccion
	 * @param value
	 * @return
	 */
	public List<ResidenciaMovtosCotizacion> findByCotAll(Cotizaciones value) {
		log.debug("finding ResidenciaMovtosCotizacion instance with: " + value);
		try {
			String queryString = "from ResidenciaMovtosCotizacion as model where model.id.cotizaciones=:cot ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("cot", value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by cotiza failed", re);
			throw re;
		}
	}
}
