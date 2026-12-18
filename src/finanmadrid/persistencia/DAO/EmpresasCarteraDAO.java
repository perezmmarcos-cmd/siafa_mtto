package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.EmpresasCartera;

/**
 * A data access object (DAO) providing persistence and search support for
 * EmpresasCartera entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.EmpresasCartera
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class EmpresasCarteraDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(EmpresasCarteraDAO.class);
	// property constants

	public EmpresasCartera findById(java.lang.Integer id) {
		log.debug("getting EmpresasCartera instance with id: " + id);
		try {
			EmpresasCartera instance = (EmpresasCartera) getSession().get(
					"finanmadrid.persistencia.pojo.EmpresasCartera", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public List<EmpresasCartera> findAll() {
		log.debug("finding all EmpresasCartera instances");
		try {
			String queryString = "from EmpresasCartera";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
}