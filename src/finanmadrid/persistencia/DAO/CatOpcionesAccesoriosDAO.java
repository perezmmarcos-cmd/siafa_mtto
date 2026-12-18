package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatOpcionesAccesorios;

/**
 * Data access object (DAO) for domain model class CatOpcionesAccesorios.
 * 
 * @see finanmadrid.persistencia.pojo.CatOpcionesAccesorios
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatOpcionesAccesoriosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatOpcionesAccesoriosDAO.class);


	public List<CatOpcionesAccesorios> findByProperty(String propertyName, Object value) {
		log.debug("finding CatOpcionesAccesorios instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from CatOpcionesAccesorios as model where model."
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