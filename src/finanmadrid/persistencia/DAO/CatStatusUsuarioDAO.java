package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatStatusUsuario;

/**
 * Data access object (DAO) for domain model class CatStatusUsuario.
 * 
 * @see finanmadrid.persistencia.pojo.CatStatusUsuario
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatStatusUsuarioDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatStatusUsuarioDAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";


	public CatStatusUsuario findById(java.lang.Long id) {
		log.debug("getting CatStatusUsuario instance with id: " + id);
		try {
			CatStatusUsuario instance = (CatStatusUsuario) getSession().get(
					"finanmadrid.persistencia.pojo.CatStatusUsuario", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}


	public List<CatStatusUsuario> findAll() {
		log.debug("finding all CatStatusUsuario instances");
		try {
			String queryString = "from CatStatusUsuario";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}