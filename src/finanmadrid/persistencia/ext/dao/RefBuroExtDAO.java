package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RefBuro;

public class RefBuroExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RefBuroExtDAO.class);

	public RefBuro findIdes(RefBuro instance) {
		log.debug("finding RefBuro instance with value: " + instance);
		try {
			String queryString = "from RefBuro as model where model.idRefBuro=:idRef and " + "model.catTipoBuro.idDocBuro=:idDoc";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("idRef", instance.getIdRefBuro());
			queryObject.setParameter("idDoc", instance.getCatTipoBuro().getIdDocBuro());
			return (RefBuro) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public Long maxId() {
		log.debug("making max id");
		try {
			String queryString = "select nvl(max(model.idRefBuro),0) + 1 from RefBuro as model";
			Query queryObject = getSession().createQuery(queryString);
			return (Long) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("making max id failed", re);
			throw re;
		}
	}
	
	public RefBuro findById(java.lang.Long id) {
		log.debug("getting RefBuro instance with id: " + id);
		try {
			RefBuro instance = (RefBuro) getSession().get(
					"finanmadrid.persistencia.pojo.RefBuro", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(RefBuro instance) {
		log.debug("attaching dirty RefBuro instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void delete(RefBuro persistentInstance) {
		log.debug("deleting RefBuro instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
}
