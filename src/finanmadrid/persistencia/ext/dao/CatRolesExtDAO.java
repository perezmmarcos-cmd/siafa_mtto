package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatRoles;

@SuppressWarnings("unchecked")
public class CatRolesExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatRolesExtDAO.class);
	
	/**
	 * Codigo: memoria rota
	 * 
	 * @param property
	 * @param value
	 * @return
	 */
	public List<CatRoles> findInProperty(String property, String value) {
		
		Session session = getSession();
		try {
			return getSession().
				createSQLQuery(" select * from cat_roles where " + property + " in (" + value + ") ").
				addEntity(CatRoles.class).
				list();
		} finally {
			session.close();
		}
	}
	
	public CatRoles findById(java.lang.Long id) {
		log.debug("getting CatRoles instance with id: " + id);
		try {
			CatRoles instance = (CatRoles) getSession().get(
					"finanmadrid.persistencia.pojo.CatRoles", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}
