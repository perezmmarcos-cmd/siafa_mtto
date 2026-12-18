package finanmadrid.persistencia.DAO;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;

/**
 * Data access object (DAO) for domain model class CatParametros.
 * 
 * @see finanmadrid.persistencia.pojo.CatParametros
 * @author MyEclipse Persistence Tools
 */
public class CatParametrosDAO extends BaseHibernateDAO {
	// property constants
//	public static final String DESCRIPCION = "descripcion";

//	public CatParametros findById(java.lang.Long id) {
//		log.debug("getting CatParametros instance with id: " + id);
//		try {
//			CatParametros instance = (CatParametros) getSession().get(
//					"finanmadrid.persistencia.pojo.CatParametros", id);
//			return instance;
//		} catch (RuntimeException re) {
//			log.error("get failed", re);
//			throw re;
//		}
//	}

//	public List<CatParametros> findByProperty(String propertyName, Object value) {
//		log.debug("finding CatParametros instance with property: "
//				+ propertyName + ", value: " + value);
//		try {
//			String queryString = "from CatParametros as model where model."
//					+ propertyName + "= ?";
//			Query queryObject = getSession().createQuery(queryString);
//			queryObject.setParameter(0, value);
//			return queryObject.list();
//		} catch (RuntimeException re) {
//			log.error("find by property name failed", re);
//			throw re;
//		}
//	}


//	public List<CatParametros> findByDescripcion(Object descripcion) {
//		return findByProperty(DESCRIPCION, descripcion);
//	}

}