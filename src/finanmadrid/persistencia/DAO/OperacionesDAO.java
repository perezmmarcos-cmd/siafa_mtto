package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTPpa;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosPanel;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStpBncppl;

/**
 * Data access object (DAO) for domain model class Operaciones.
 * 
 * @see finanmadrid.persistencia.pojo.Operaciones
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class OperacionesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(OperacionesDAO.class);
	// property constants
	public static final String NUMERO_CONTRATO = "numeroContrato";
	public static final String POLIZA = "poliza";
	public static final String REFERENCIA_UNICA = "referenciaUnica";

	public Operaciones findById(java.lang.Long id) {
		log.debug("getting Operaciones instance with id: " + id);
		try {
			Operaciones instance = (Operaciones) getSession().get(
					"finanmadrid.persistencia.pojo.Operaciones", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List<Operaciones> findByProperty(String propertyName, Object value) {
		log.debug("finding Operaciones instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from Operaciones as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<FmatfTReferenciasPagosPanel> findByPropertyFinsus(String propertyName, Object value) {
		log.debug("finding FmatfTReferenciasPagosPanel instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from FmatfTReferenciasPagosPanel as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public List<FmatfTReferenciasPagosStp> findByPropertySTP(String propertyName, Object value) {
		log.debug("finding FmatfTReferenciasPagosStp instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from FmatfTReferenciasPagosStp as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public List<FmatfTReferenciasPagosStpBncppl> findByPropertySTPBncpl(String propertyName, Object value) {
		log.debug("finding FmatfTReferenciasPagosStpBncppl instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from FmatfTReferenciasPagosStpBncppl as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	public List<Operaciones> findByNumeroContrato(Object numeroContrato) {
		return findByProperty(NUMERO_CONTRATO, numeroContrato);
	}

	public List<Operaciones> findByPoliza(Object poliza) {
		return findByProperty(POLIZA, poliza);
	}

	public void attachDirty(Operaciones instance) {
		log.debug("attaching dirty Operaciones instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public void attachDirtyPpa(FmatfTPpa instance) {
		log.debug("attaching dirty Operaciones instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}