package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatParentescos;
@SuppressWarnings("unchecked")
public class ParentescosExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(ParentescosExtDAO.class);

    public List<CatParentescos> findAll(String restriccion) {
		log.debug("finding all Parentescos");
		try {
			String queryString = "from CatParentescos as modelo "+ restriccion;
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

    public List<CatParentescos> findAval() {
		log.debug("finding Familiar");
		try {
			String queryString = "from CatParentescos as modelo ";	
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
    
    public List<CatParentescos> findBeneficiario() {
		log.debug("finding Familiar");
		try {
			String queryString = "from CatParentescos as modelo " +
			"where modelo.cveParentesco not in (1,2,3,4,5)";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

}
