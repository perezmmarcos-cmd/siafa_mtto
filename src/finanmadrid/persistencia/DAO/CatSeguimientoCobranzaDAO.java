package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;

/**
 * A data access object (DAO) providing persistence and search support for
 * CatSeguimientoCobranza entities. Transaction control of the save(), update()
 * and delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.CatSeguimientoCobranza
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatSeguimientoCobranzaDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatSeguimientoCobranzaDAO.class);


	public CatSeguimientoCobranza findById(java.lang.Short id) {
		log.debug("getting CatSeguimientoCobranza instance with id: " + id);
		try {
			CatSeguimientoCobranza instance = (CatSeguimientoCobranza) getSession()
					.get(
							"finanmadrid.persistencia.pojo.CatSeguimientoCobranza",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public List<CatSeguimientoCobranza> findByProperty(String propertyName, Object value) {
		log.debug("finding CatSeguimientoCobranza instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from CatSeguimientoCobranza as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}


	public List<CatSeguimientoCobranza> findAll() {
		log.debug("finding all CatSeguimientoCobranza instances");
		try {
			String queryString = "from CatSeguimientoCobranza";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}