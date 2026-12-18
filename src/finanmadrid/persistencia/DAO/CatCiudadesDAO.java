package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatCiudades;

/**
 * Data access object (DAO) for domain model class CatCiudades.
 * 
 * @see finanmadrid.persistencia.pojo.CatCiudades
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatCiudadesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatCiudadesDAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";



	public CatCiudades findById(java.lang.Long id) {
		log.debug("getting CatCiudades instance with id: " + id);
		try {
			CatCiudades instance = (CatCiudades) getSession().get(
					"finanmadrid.persistencia.pojo.CatCiudades", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public CatCiudades findByIdPuente(java.lang.Long id) {
		log.debug("getting CatCiudades instance with id: " + id);
		Session session = getSession();
		try {
			CatCiudades instance = (CatCiudades) session.get(
					"finanmadrid.persistencia.pojo.CatCiudades", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}finally{
			session.close();
		}
	}
	
	/**
	 * Codigo: memoria rota
	 * 
	 * @param propertyName
	 * @param value
	 * @return
	 */
	public List<CatCiudades> findByProperty(String propertyName, Object value) {
		log.debug("finding CatCiudades instance with property: " + propertyName
				+ ", value: " + value);
		Session session = getSession();
		try {
			String queryString = "from CatCiudades as model where model."
					+ propertyName + "= ?";
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}finally {
			session.close();
		}
	}


}