package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;

/**
 * Data access object (DAO) for domain model class CatTipoAplicacionCobro.
 * 
 * @see finanmadrid.persistencia.pojo.CatTipoAplicacionCobro
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatTipoAplicacionCobroDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatTipoAplicacionCobroDAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";

	

	public List<CatTipoAplicacionCobro> findAll() {
		log.debug("finding all CatTipoAplicacionCobro instances");
		try {
			String queryString = "from CatTipoAplicacionCobro";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	
}