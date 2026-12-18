package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.ArchivoPago;

/**
 * Data access object (DAO) for domain model class ArchivoPago.
 * 
 * @see finanmadrid.persistencia.pojo.ArchivoPago
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class ArchivoPagoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(ArchivoPagoDAO.class);

	// property constants

	public void save(ArchivoPago transientInstance) {
		log.debug("saving ArchivoPago instance");
		Session sx = getSession();
		Transaction tx = sx.beginTransaction();
		try {
			sx.merge(transientInstance);
			sx.evict(transientInstance);
			sx.flush();
			tx.commit();
			log.debug("save successful");
		} catch (RuntimeException re) {
			tx.rollback();
			log.error("save failed", re);
			throw re;
		} finally {
			sx.close();
		}
	}
	
	public List<ArchivoPago> findByProperty(String propertyName, Object value) {
		log.debug("finding ArchivoPago instance with property: "
				+ propertyName + ", value: " + value);
		try {
			//Transaction tx = getSession().beginTransaction();
			String queryString = "from ArchivoPago as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			//tx.commit();
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	}