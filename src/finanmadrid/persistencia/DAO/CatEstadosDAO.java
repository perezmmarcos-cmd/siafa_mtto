package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatEstados;

/**
 * Data access object (DAO) for domain model class CatEstados.
 * 
 * @see finanmadrid.persistencia.pojo.CatEstados
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("unchecked")
public class CatEstadosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatEstadosDAO.class);
	// property constants


	public CatEstados findById(java.lang.Long id) {
		log.debug("getting CatEstados instance with id: " + id);
		try {
			CatEstados instance = (CatEstados) getSession().get(
					"finanmadrid.persistencia.pojo.CatEstados", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public CatEstados findByIdPuente(java.lang.Long id) {
		log.debug("getting CatEstados instance with id: " + id);
		Session session = getSession();
		try {
			CatEstados instance = (CatEstados) session.get(
					"finanmadrid.persistencia.pojo.CatEstados", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}finally{
			session.close();
		}
	}


	public List<CatEstados> findAll() {
		log.debug("finding all CatEstados instances");
		try {
			String queryString = "from CatEstados";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}



}