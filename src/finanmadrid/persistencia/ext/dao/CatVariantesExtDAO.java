package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.tarifas.CatVariantes;

@SuppressWarnings("unchecked")
public class CatVariantesExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatVariantesExtDAO.class);

	public List<CatVariantes> findAll() {
		
		log.debug("finding all CatVariantes");
		Session session = getSession();
		try {
			String queryString = "from CatVariantes";
			Query queryObject = session.createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}finally {
			session.close();
		}
	}	
	
}
