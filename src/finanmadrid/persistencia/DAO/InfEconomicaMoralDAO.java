package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTCatRangoEmpleados;
import finanmadrid.persistencia.pojo.FmatfTCatTipoOrganizacion;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;

/**
 * Data access object (DAO) for domain model class InfEconomicaMoral.
 * 
 * @see finanmadrid.persistencia.pojo.InfEconomicaMoral
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class InfEconomicaMoralDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(InfEconomicaMoralDAO.class);

	public InfEconomicaMoral findById(java.lang.Long id) {
		log.debug("getting InfEconomicaMoral instance with id: " + id);
		try {
			InfEconomicaMoral instance = (InfEconomicaMoral) getSession().get(
					"finanmadrid.persistencia.pojo.InfEconomicaMoral", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<FmatfTCatRangoEmpleados> findAllFmatfTCatRangoEmpleados() {
		log.debug("finding all FmatfTCatRangoEmpleados instances");
		try {
			String queryString = "from FmatfTCatRangoEmpleados order by idCatRangoEmpleados desc ";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public List<FmatfTCatTipoOrganizacion> findAllFmatfTCatTipoOrganizacion() {
		log.debug("finding all FmatfTCatTipoOrganizacion instances");
		try {
			String queryString = "from FmatfTCatTipoOrganizacion order by idTipoOrganizacion asc ";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public void attachDirty(InfEconomicaMoral instance) {
		log.debug("attaching dirty InfEconomicaMoral instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
}