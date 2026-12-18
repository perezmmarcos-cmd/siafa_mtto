package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RelModalidadTipo;

/**
 * Data access object (DAO) for domain model class RelModalidadTipo.
 * 
 * @see finanmadrid.persistencia.pojo.RelModalidadTipo
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class RelModalidadTipoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RelModalidadTipoDAO.class);

	
	public List<RelModalidadTipo> findByProperty(String propertyName, Object value) {
		log.debug("finding RelModalidadTipo instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from RelModalidadTipo as model where model."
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