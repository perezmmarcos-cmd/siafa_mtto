package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
@SuppressWarnings("unchecked")
public class CatTiposCuentaExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(CatTiposCuentaExtDAO.class);

	public List<CatTiposCuenta> findAll() {
		log.debug("finding all CatTiposCuenta instances");
		try {
			String queryString = "from CatTiposCuenta";  
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	 
	
	public CatTiposCuenta findById(java.lang.Long id) {
		log.debug("getting CatTiposCuenta instance with id: " + id);
		try {
			CatTiposCuenta instance = (CatTiposCuenta) getSession().get(
					"finanmadrid.persistencia.pojo.CatTiposCuenta", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

}
