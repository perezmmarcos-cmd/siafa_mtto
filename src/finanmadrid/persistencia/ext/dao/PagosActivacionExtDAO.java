package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.PagosActivacion;

public class PagosActivacionExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(PagosActivacionExtDAO.class);
	
	
	public void attachDirty(PagosActivacion instance) {
		log.debug("attaching dirty PagosActivacion instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
