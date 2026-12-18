package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Vehiculos;

public class VehiculosExtDAO extends BaseHibernateDAO 
{
	/**
	 * vive en sesiones anidadas, hay que hacer reingenieria
	 */
	private static final Log log = LogFactory.getLog(VehiculosExtDAO.class);
	public Long maxId() {
		log.debug("finding max idVehiculo ");
		try {
			String queryString = "select NVL(max(model.idVehiculo),0) from Vehiculos as model ";
			Long valor = (Long) getSession().createQuery(queryString)
					.uniqueResult();
			int total = valor.intValue() + 1;
			return new Long(total);

		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}	
	
	public Vehiculos findById(java.lang.Long id) {
		log.debug("getting Vehiculos instance with id: " + id);
		try {
			Vehiculos instance = (Vehiculos) getSession().get(
					"finanmadrid.persistencia.pojo.Vehiculos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(Vehiculos instance) {
		log.debug("attaching dirty Vehiculos instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
