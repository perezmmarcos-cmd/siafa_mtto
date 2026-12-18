package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwImpagadosAgr;

/**
 * A data access object (DAO) providing persistence and search support for
 * VwImpagadosAgr entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.VwImpagadosAgr
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class VwImpagadosAgrDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(VwImpagadosAgrDAO.class);


	public List<VwImpagadosAgr> findAll() {
		log.debug("finding all VwImpagadosAgr instances");
		try {
			String queryString = "from VwImpagadosAgr";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	
}