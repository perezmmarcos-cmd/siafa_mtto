package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatActividadCobranza;

/**
 * A data access object (DAO) providing persistence and search support for
 * CatActividadCobranza entities. Transaction control of the save(), update()
 * and delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.CatActividadCobranza
 * @author MyEclipse Persistence Tools
 */
public class CatActividadCobranzaDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatActividadCobranzaDAO.class);


	public CatActividadCobranza findById(java.lang.Long id) {
		log.debug("getting CatActividadCobranza instance with id: " + id);
		try {
			CatActividadCobranza instance = (CatActividadCobranza) getSession()
					.get("finanmadrid.persistencia.pojo.CatActividadCobranza",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}