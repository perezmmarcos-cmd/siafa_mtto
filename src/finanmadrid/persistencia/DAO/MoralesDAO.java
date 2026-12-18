package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTAccionistaMoral;
import finanmadrid.persistencia.pojo.FmatfTCatRegimenFiscal;
import finanmadrid.persistencia.pojo.FmatfTCatUsoCfdi;
import finanmadrid.persistencia.pojo.Morales;

/**
 * Data access object (DAO) for domain model class Morales.
 * 
 * @see finanmadrid.persistencia.pojo.Morales
 * @author MyEclipse Persistence Tools
 */
public class MoralesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(MoralesDAO.class);

	public void save(Morales transientInstance) {
		if(transientInstance != null && transientInstance.getRfc() != null)
			transientInstance.setRfc(transientInstance.getRfc().trim());
		log.debug("saving Morales instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}


	public Morales findById(java.lang.Long id) {
		log.debug("getting Morales instance with id: " + id);
		try {
			Morales instance = (Morales) getSession().get(
					"finanmadrid.persistencia.pojo.Morales", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public void attachDirty(Morales instance) 
	{
		if(instance != null && instance.getRfc() != null)
			instance.setRfc(instance.getRfc().trim());
		log.debug("attaching dirty Morales instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public void attachDirtyFmatfTAccionistaMoral(FmatfTAccionistaMoral instance){
		if(instance != null && instance.getIdProsAccionista() != null)
			instance.setIdProsAccionista(instance.getIdProsAccionista());
		log.debug("attaching dirty Morales instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public FmatfTAccionistaMoral findByIdFmatfTAccionistaMoral(java.lang.Long id) {
		log.debug("getting Morales instance with id: " + id);
		try {
			FmatfTAccionistaMoral instance = (FmatfTAccionistaMoral) getSession().get(
					"finanmadrid.persistencia.pojo.FmatfTAccionistaMoral", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	
	public FmatfTAccionistaMoral findUniqueByFmatfTAccionistaMoral(Long idPersona) {
		try {
			String queryString = "from FmatfTAccionistaMoral as model where model.morales.idPersona = :idPersona";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("idPersona", idPersona);
			return (FmatfTAccionistaMoral) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	public List<FmatfTCatRegimenFiscal> findAllRegimenFiscalMoral() {
		log.debug("finding all FmatfTCatRegimenFiscal instances");
		Session session = getSession();
		try {
			Query queryObject = session.createQuery("from FmatfTCatRegimenFiscal");
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		} finally {
			session.close();
		}
	}
	
//	public List<FmatfTCatRegimenCapital> findAllRegimenCapitalMoral() {
//		log.debug("finding all FmatfTCatRegimenCapital instances");
//		Session session = getSession();
//		try {
//			Query queryObject = session.createQuery("from FmatfTCatRegimenCapital");
//			return queryObject.list();
//		} catch (RuntimeException re) {
//			log.error("find all failed", re);
//			throw re;
//		} finally {
//			session.close();
//		}
//	}
	
	public List<FmatfTCatUsoCfdi> findAllUsoCfdiMoral() {
		log.debug("finding all FmatfTCatUsoCfdi instances");
		Session session = getSession();
		try {
			Query queryObject = session.createQuery("from FmatfTCatUsoCfdi");
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		} finally {
			session.close();
		}
	}
	
	
	
	
}