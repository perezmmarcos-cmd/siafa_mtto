package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatRegimenFiscal;

/**
 * Data access object (DAO) for domain model class Fisicas.
 * 
 * @see finanmadrid.persistencia.pojo.Fisicas
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class FisicasDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(FisicasDAO.class);
	// property constants
	public static final String RFC = "rfc";

	public void save(Fisicas transientInstance) {
		log.debug("saving Fisicas instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
	
	public Fisicas findById(java.lang.Long id) {
		log.debug("getting Fisicas instance with id: " + id);
		try {
			Fisicas instance = (Fisicas) getSession().get(
					"finanmadrid.persistencia.pojo.Fisicas", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<Fisicas> findByProperty(String propertyName, Object value) {
		log.debug("finding Fisicas instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from Fisicas as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Fisicas> findByRfc(Object rfc) {
		return findByProperty(RFC, rfc);
	}

	public void attachDirty(Fisicas instance) {
		log.debug("attaching dirty Fisicas instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public List<FmatfTCatRegimenFiscal> findAllRegimenFiscalFisica() {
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
	
}