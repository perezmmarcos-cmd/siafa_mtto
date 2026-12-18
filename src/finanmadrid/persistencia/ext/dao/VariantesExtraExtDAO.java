package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Restrictions;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;


@SuppressWarnings("unchecked")
public class VariantesExtraExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(VariantesExtraExtDAO.class);

	
	public List<VwTarifas> findByVwTarifas(Object value) {
		log.debug("finding VwTarifas instance with: " + value);
		try {
			String queryString = "from VwTarifas as model where model.id.cotizaciones=:cot";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("cot", value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			return new ArrayList<VwTarifas>();
		}
	}
	
	
	
	
	/**
	 * tiene sesiones anidadas, hay que hacer reingenieria
	 * @param value
	 * @return
	 */
	public List<VariantesExtra> findByCot(Object value) 
	{
		log.debug("finding VariantesExtra instance with: " + value);
		try {
			String queryString = "from VariantesExtra as model where model.id.cotizaciones=:cot";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("cot", value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			return new ArrayList<VariantesExtra>();
		}
	}
	
	/**
	 * es criteria, maneja las esiones sin ser explicito
	 * @param idCotizacion
	 * @param fecha
	 * @return
	 */
	public List<VariantesExtra> findByFecha(Long idCotizacion, Date fecha)
	{
		Criteria cri = getSession().createCriteria(VariantesExtra.class);
		log.debug("finding VariantesExtra instance with idCotizacion: " + idCotizacion);
		if (fecha != null) {
			cri.add(Restrictions.ge("fechaPago", fecha));
		}
		if (idCotizacion != null) {
			cri.add(Restrictions.eq("id.cotizaciones.idCotizacion", idCotizacion));			
		}
		return cri.list();
	}
}
