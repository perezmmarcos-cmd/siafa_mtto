package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraEstatus;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatSesionAbierta;

/**
 * Data access object (DAO) for domain model class CatUsuarios.
 * 
 * @see finanmadrid.persistencia.pojo.CatUsuarios
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatUsuariosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatUsuariosDAO.class);

	// property constants

	public CatUsuarios findById(java.lang.Long id) {
		log.debug("getting CatUsuarios instance with id: " + id);
		try {
			CatUsuarios instance = (CatUsuarios) getSession().get(
					"finanmadrid.persistencia.pojo.CatUsuarios", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public void attachDirty(CatUsuarios instance) {
		log.debug("attaching dirty CatUsuarios instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	
	public void attachDirtyBitacoraStatus(FmatfTBitacoraEstatus instance) {
		log.debug("attaching dirty FmatfTBitacoraEstatus instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	/*
	 *guardar informacion de usuario en bitacora de logeo [para sesiones] 
	 * 
	 * */
	public void attachDirtyBitacoraLogeoSesiones(FmatfTBitacoraLogeo instance) {
		log.debug("attaching dirty FmatfTBitacoraLogeo instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	/*
	 *consultar informacion de usuario en bitacora de logeo [para sesiones] 
	 *
	 * */
	public List<FmatfTBitacoraLogeo> findByPropertyBitacoraLogeoSesiones(String propertyName, Object value) {
		log.debug("finding FmatfTBitacoraLogeo instance with property: " + propertyName + ", value: " + value);
		try {
			String queryString = "from FmatfTBitacoraLogeo as model where model." + propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	/*
	 * 
	 * consultar el catalogo de tipos de sesiones 
	 * 
	 * */
	
	public List<FmatfTCatSesionAbierta> findAllCatSesionAbierta() {
		log.debug("finding all FmatfTCatSesionAbierta instances");
		try {
			String queryString = "from FmatfTCatSesionAbierta";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
}