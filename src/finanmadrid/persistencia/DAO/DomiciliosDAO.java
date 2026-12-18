package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;

/**
 * A data access object (DAO) providing persistence and search support for
 * Domicilios entities. Transaction control of the save(), update() and delete()
 * operations can directly support Spring container-managed transactions or they
 * can be augmented to handle user-managed Spring transactions. Each of these
 * methods provides additional information for how to configure it for the
 * desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.Domicilios
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class DomiciliosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(DomiciliosDAO.class);
	
	public void save(Domicilios transientInstance) {
		log.debug("saving Domicilios instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(Domicilios persistentInstance) {
		log.debug("deleting Domicilios instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public Domicilios findById(java.lang.Long id) {
		log.debug("getting Domicilios instance with id: " + id);
		try {
			Domicilios instance = (Domicilios) getSession().get(
					"finanmadrid.persistencia.pojo.Domicilios", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public Domicilios merge(Domicilios detachedInstance) {
		log.debug("merging Domicilios instance");
		try {
			Domicilios result = (Domicilios) getSession().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(Domicilios instance) {
		log.debug("attaching dirty Domicilios instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	/**
	 * Para obtener lista de tipo de documentos
	 * @return
	 */
	public List<FmatfTCatTiposDomicilios> findTiposDomicilio() {
		log.debug("finding all FmatfTCatTiposDomicilios instances");
		try {
			String queryString = "from FmatfTCatTiposDomicilios";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
}