package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;

/**
 * Data access object (DAO) for domain model class RelPerfilObjetos.
 * 
 * @see finanmadrid.persistencia.pojo.RelPerfilObjetos
 * @author MyEclipse Persistence Tools
 */
public class RelPerfilObjetosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RelPerfilObjetosDAO.class);

	public RelPerfilObjetos findById(
			finanmadrid.persistencia.pojo.RelPerfilObjetosId id) {
		log.debug("getting RelPerfilObjetos instance with id: " + id);
		try {
			RelPerfilObjetos instance = (RelPerfilObjetos) getSession().get(
					"finanmadrid.persistencia.pojo.RelPerfilObjetos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void save(RelPerfilObjetos transientInstance) {
		log.debug("saving RelPerfilObjetos instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(RelPerfilObjetos persistentInstance) {
		log.debug("deleting RelPerfilObjetos instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}


	public void attachDirty(RelPerfilObjetos instance) {
		log.debug("attaching dirty RelPerfilObjetos instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}


}