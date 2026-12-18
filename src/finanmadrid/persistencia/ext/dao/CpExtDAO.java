package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.persistencia.DAO.CpDAO;
import finanmadrid.persistencia.pojo.Cp;

@SuppressWarnings("unchecked")
public class CpExtDAO extends CpDAO
{
	private static final Log log = LogFactory.getLog(CpExtDAO.class);
	public List<Cp> findLAsenta(String asenta) {
		log.debug("finding like asenta by Cp instance with property: " + asenta);
		try {
			return getSession().createQuery("from Cp where asenta like '%" + asenta + "%'").list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public Cp findByIdCp(Long idCp) {
	      log.debug("finding cp instance with: " + idCp);
	      try {
	         String queryString = "from Cp as model where model.id.idCp=:idCp";
	         Query queryObject = getSession().createQuery(queryString);
			 queryObject.setParameter("idCp", idCp);
			 return (Cp)queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         log.error("find by property name failed", re);
	         throw re;
	      }
		}

/**
 * Código: No se usa
 * 
 */
//	public List findByCveCiudad(Long cveCiudad) {
//		log.debug("finding CveCd by Cp instance with property: " + cveCiudad);
//		try {
//			String queryString = "from Cp as model " +
//			"where model.id.cveCiudad=:cveCiudad " +
//			"order by model.id.asenta";
//			Query queryObject = getSession().createQuery(queryString);
//			queryObject.setParameter("cveCiudad", cveCiudad);
//
//			return queryObject.list();
//		} catch (RuntimeException re) {
//			log.error("find by property name failed", re);
//			throw re;
//		}
//	}
//    
/**
 * Código: No se usa
 * 
 */
//    public List findByIdCP(Long idCp) {
//		log.debug("finding CveCd by Cp instance with property: " + idCp);
//		try {
//			String queryString = "from Cp as model " +
//			"where model.id.idCp=:idCp ";
//			Query queryObject = getSession().createQuery(queryString);
//			queryObject.setParameter("idCp", idCp);
//
//			return queryObject.list();
//		} catch (RuntimeException re) {
//			log.error("find by property name failed", re);
//			throw re;
//		}
//	}
//    
/**
 * Código: No se usa
 * 
 */
//    public List findByColonia(Long idColonia) {
//		log.debug("finding CveCd by Cp instance with property: " + idColonia);
//		try {
//			String queryString = "from Cp as model " +
//			"where model.id.idCp=:tipo";
//			Query queryObject = getSession().createQuery(queryString);
//			queryObject.setParameter("tipo", idColonia);
//
//			return queryObject.list();
//		} catch (RuntimeException re) {
//			log.error("find by property name failed", re);
//			throw re;
//		}
//	}

}
