package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTCatFacturar;

/**
 * A data access object (DAO) providing persistence and search support for
 * FmatfTCatFacturar entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.FmatfTCatFacturar
 * @author MyEclipse Persistence Tools
 */
public class FmatfTCatFacturarDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(FmatfTCatFacturarDAO.class);
	

	public FmatfTCatFacturar findById(java.lang.Long id) {
		log.debug("getting FmatfTCatFacturar instance with id: " + id);
		try {
			FmatfTCatFacturar instance = (FmatfTCatFacturar) getSession().get(
					"finanmadrid.persistencia.pojo.FmatfTCatFacturar", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	}