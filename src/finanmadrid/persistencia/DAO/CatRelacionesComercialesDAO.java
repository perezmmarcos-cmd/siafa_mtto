package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatRelacionesComerciales;

/**
 * Data access object (DAO) for domain model class CatRelacionesComerciales.
 * 
 * @see finanmadrid.persistencia.pojo.CatRelacionesComerciales
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatRelacionesComercialesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory
			.getLog(CatRelacionesComercialesDAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";

	
	public CatRelacionesComerciales findById(java.lang.Long id) {
		log.debug("getting CatRelacionesComerciales instance with id: " + id);
		try {
			CatRelacionesComerciales instance = (CatRelacionesComerciales) getSession()
					.get(
							"finanmadrid.persistencia.pojo.CatRelacionesComerciales",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<CatRelacionesComerciales> findByClave(final Long... claves) {
		log.debug("finding all CatRelacionesComerciales instances");
		try {
			Criteria criteria = getSession().createCriteria(CatRelacionesComerciales.class);
			criteria.add(Restrictions.in("cveRelacionComercial", claves));
			return criteria.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
}