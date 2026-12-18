package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatRespuestaCliente;

/**
 * A data access object (DAO) providing persistence and search support for
 * CatRespuestaCliente entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.CatRespuestaCliente
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatRespuestaClienteDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatRespuestaClienteDAO.class);
	

	public CatRespuestaCliente findById(java.lang.Short id) {
		log.debug("getting CatRespuestaCliente instance with id: " + id);
		try {
			CatRespuestaCliente instance = (CatRespuestaCliente) getSession()
					.get("finanmadrid.persistencia.pojo.CatRespuestaCliente",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<CatRespuestaCliente> findAll() {
		log.debug("finding all CatRespuestaCliente instances");
		try {
			String queryString = "from CatRespuestaCliente";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	
}