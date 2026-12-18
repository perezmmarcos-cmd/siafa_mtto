package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwOperDiffMensual;

@SuppressWarnings("unchecked")
public class VwOperDiffMensualExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(VwOperDiffMensualExtDAO.class);
	
	public List<VwOperDiffMensual> findByProperty(String propertyName, Object value) {
		log.debug("finding VwOperDiffMensual instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from VwOperDiffMensual as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

}
