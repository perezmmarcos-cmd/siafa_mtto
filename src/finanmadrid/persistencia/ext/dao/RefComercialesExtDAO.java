package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RefComerciales;

public class RefComercialesExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RefComercialesExtDAO.class);

	public Long maxIdAccesorio() {
		log.debug("finding max idRefComerciales ");
		try {
			String queryString = "select nvl(max(model.idRefComercial),0) from RefComerciales as model ";
			Long valor = (Long) getSession().createQuery(queryString).uniqueResult();
			int total = valor.intValue() + 1;
			return new Long(total);

		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	/**
	 * Se sobre escribe el metodo para verificar si el id es null obtener uno de
	 * forma manual
	 * 
	 */
	public void attachDirty(RefComerciales instance) {
		if (instance.getIdRefComercial() == null) {
			instance.setIdRefComercial(maxIdAccesorio());
		}
		attachDirty2(instance);
	}
	
	public void attachDirty2(RefComerciales instance) {
		log.debug("attaching dirty RefComerciales instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public void delete(RefComerciales persistentInstance) {
		log.debug("deleting RefComerciales instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public RefComerciales findById(java.lang.Long id) {
		log.debug("getting RefComerciales instance with id: " + id);
		try {
			RefComerciales instance = (RefComerciales) getSession().get(
					"finanmadrid.persistencia.pojo.RefComerciales", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}
