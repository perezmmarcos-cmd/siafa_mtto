package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Cobradores;

/**
 * A data access object (DAO) providing persistence and search support for
 * Cobradores entities. Transaction control of the save(), update() and delete()
 * operations can directly support Spring container-managed transactions or they
 * can be augmented to handle user-managed Spring transactions. Each of these
 * methods provides additional information for how to configure it for the
 * desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.Cobradores
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CobradoresDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CobradoresDAO.class);

	public List<Cobradores> findByProperty(String propertyName, Object value) {
		log.debug("finding Cobradores instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from Cobradores as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public void attachDirty(Cobradores instance) {
		log.debug("attaching dirty Cobradores instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}