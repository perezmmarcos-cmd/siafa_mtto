package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.FmatfTCatSectorEmpresa;

/**
 * Data access object (DAO) for domain model class Empleos.
 * 
 * @see finanmadrid.persistencia.pojo.Empleos
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class EmpleosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(EmpleosDAO.class);

	public void delete(Empleos persistentInstance) {
		log.debug("deleting Empleos instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public Empleos findById(java.lang.Long id) {
		log.debug("getting Empleos instance with id: " + id);
		try {
			Empleos instance = (Empleos) getSession().get(
					"finanmadrid.persistencia.pojo.Empleos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	/**
	 * 
	 * @return
	 */
	public List<FmatfTCatSectorEmpresa> findAllFmatfTCatSectorEmpresa() {
		log.debug("finding all FmatfTCatSectorEmpresa instances");
		try {
			String queryString = "from FmatfTCatSectorEmpresa";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public void attachDirty(Empleos instance) {
		log.debug("attaching dirty Empleos instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}