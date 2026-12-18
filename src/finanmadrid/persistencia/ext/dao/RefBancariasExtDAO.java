package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Example;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RefBancarias;

public class RefBancariasExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RefBancariasExtDAO.class);
	public Long maxIdAccesorio() 
	{
        try {
            String queryString = "select nvl(max(idRefBancaria),0) + 1 from RefBancarias";
            
            return (Long) getSession().createQuery(queryString).uniqueResult();
         } catch (RuntimeException re) {
            log.error("find by property name failed", re);
            return null;
         }
	}
	
	public RefBancarias findById(java.lang.Long id) {
		log.debug("getting RefBancarias instance with id: " + id);
		try {
			RefBancarias instance = (RefBancarias) getSession().get(
					"finanmadrid.persistencia.pojo.RefBancarias", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(RefBancarias instance) {
		log.debug("attaching dirty RefBancarias instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<RefBancarias> findByExample(RefBancarias instance) {
		log.debug("finding RefBancarias instance by example");
		try {
			List<RefBancarias> results = getSession().createCriteria(
					"finanmadrid.persistencia.pojo.RefBancarias").add(
					Example.create(instance)).list();
			log.debug("find by example successful, result size: "
					+ results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}
}
