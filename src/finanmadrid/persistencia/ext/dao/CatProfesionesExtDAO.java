package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatProfesiones;


@SuppressWarnings("unchecked")
public class CatProfesionesExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatProfesionesExtDAO.class);

	/**
	 * Codigo: memoria rota
	 */
	public List<CatProfesiones> findAll() {
		log.debug("finding all CatProfesiones");
		Session session = getSession();
		try {
			String queryString = "from CatProfesiones where codeCnbv != 999 order by descripcion";
			Query queryObject = session.createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		} finally {
			session.close();
		}
	}

}
