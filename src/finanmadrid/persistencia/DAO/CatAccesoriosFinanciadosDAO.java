package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;

/**
 * Data access object (DAO) for domain model class CatAccesoriosFinanciados.
 * 
 * @see finanmadrid.persistencia.pojo.CatAccesoriosFinanciados
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class CatAccesoriosFinanciadosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory
			.getLog(CatAccesoriosFinanciadosDAO.class);
	// property constants
	public static final String DESCRIPCION = "descripcion";
	public static final String CALCULADO = "calculado";


	public CatAccesoriosFinanciados findById(java.lang.Long id) {
		log.debug("getting CatAccesoriosFinanciados instance with id: " + id);
		try {
			CatAccesoriosFinanciados instance = (CatAccesoriosFinanciados) getSession()
					.get(
							"finanmadrid.persistencia.pojo.CatAccesoriosFinanciados",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<CatAccesoriosFinanciados> findAll() {
		log.debug("finding all CatAccesoriosFinanciados instances");
		try {
			String queryString = "from CatAccesoriosFinanciados";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}