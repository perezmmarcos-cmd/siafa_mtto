package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTrelSubprimeTarifa;
import finanmadrid.persistencia.pojo.Operaciones;

public class CotizacionesExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CotizacionesExtDAO.class);
	public Long maxIdGen()
    {
        log.debug("finding max id Cotizaciones");
        try 
        {
           String queryString = "select nvl(max(model.idCotizacion),0) +1  from Cotizaciones as model ";
           Query queryObject = getSession().createQuery(queryString);
  		 return (Long)queryObject.uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}
    
	public void save(Cotizaciones transientInstance) {
		log.debug("saving Cotizaciones instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
	
	public Cotizaciones findById(java.lang.Long id) {
		log.debug("getting Cotizaciones instance with id: " + id);
		try {
			Cotizaciones instance = (Cotizaciones) getSession().get(
					"finanmadrid.persistencia.pojo.Cotizaciones", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(Cotizaciones instance) {
		log.debug("attaching dirty Cotizaciones instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Cotizaciones> findByIdSubPrime(Long idProsOper){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select co.* " +
				" from vw_pros_vehiculo_cotizacion vw" +
				" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion" +
				" inner join condiciones_tarifa con on co.id_condicion = con.id_condicion" +
				" inner JOIN REL_TARIFA_VARIANTE RT ON RT.CVE_TARIFA = con.CVE_TARIFA  " +
				" where vw.id_pros_oper =:idProsOper and RT.id_variante = 4 " +
				" ").
				addEntity(Cotizaciones.class).
				setParameter("idProsOper", idProsOper).
				list();
		} finally {
			session.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<FmatFtRelReestructurados> findByIdReestructura(Long idProsOper){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select * " +
				"from fmatf_t_rel_reestructurados gg " +
				"where gg.id_pros_oper =:idProsOper " +
				" ").
				addEntity(FmatFtRelReestructurados.class).
				setParameter("idProsOper", idProsOper).
				list();
	} finally {
		session.close();
	}
	}
	
	@SuppressWarnings("unchecked")
	public List<Operaciones> findByIdOperaciones(Long idProsOper){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select * " +
				"from operaciones gg " +
				"where gg.id_pros_oper =:idProsOper " +
				" ").
				addEntity(Operaciones.class).
				setParameter("idProsOper", idProsOper).
				list();
	} finally {
		session.close();
	}
	}
	
	@SuppressWarnings("unchecked")
	public List<FmatFtRelReestructurados> findByIdReestructuraViejoIdProsOper(Long idOper){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select * " +
				"from fmatf_t_rel_reestructurados gg " +
				"where gg.id_oper =:idOper " +
				" ").
				addEntity(FmatFtRelReestructurados.class).
				setParameter("idOper", idOper).
				list();
	} finally {
		session.close();
	}
	}
	
	
}
