package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Restrictions;

import finanmadrid.persistencia.DAO.OperacionesDAO;
import finanmadrid.persistencia.pojo.Operaciones;

@SuppressWarnings("unchecked")
public class OperacionesExtDAO extends OperacionesDAO 
{
	private static final Log log = LogFactory.getLog(OperacionesDAO.class);
	public Long maxId() 
	{
		log.debug("finding max Operaciones instances");
		try {
			String queryString = "select nvl(max(op.idOper),0) + 1 from Operaciones as op";
			Query queryObject = getSession().createQuery(queryString);
			return (Long)queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	public Operaciones findByIdProsOper(Long idPOper) 
	{
		log.debug("finding Operaciones instances");
		try {
			String queryString = "from Operaciones as op where op.prospectoOperaciones.idProsOper =:idPOper";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("idPOper", idPOper);
			return (Operaciones)queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public Operaciones findByIdOper(Long idOper) 
	{
		log.debug("finding Operaciones instances");
		try {
			String queryString = "from Operaciones as op where op.idOper =:idOper";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("idOper", idOper);
			return (Operaciones)queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public Operaciones findLContra(String contra) 
	{
		log.debug("finding Operaciones instances");
		try 
		{
			return (Operaciones)getSession().createQuery("from Operaciones where numeroContrato like '%" + contra + "%'").uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			return null;
		}
	}

	public List<Operaciones> listaIdProsOper(Long idProsOper){
		Criteria cri = getSession().createCriteria(Operaciones.class);
		try {
			if (idProsOper != null) {
				cri.add(Restrictions.eq("prospectoOperaciones.idProsOper", idProsOper));
				return cri.list();
			} 
			return null;
		} catch (RuntimeException e) {
			log.error("find all failed", e);
			throw e;
		}
	}
	
	public String obtenerTipoPersonaXoperacion(Long idProsOper){	
		return (String)getSession().createSQLQuery(
		" select cat.descripcion  "+
		" from operaciones o  "+
		" inner join fmatf_t_cat_tipos_cartera cat on o.id_tipo_cartera = cat.id_tipo_cartera "+
		" where o.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	
	public String obtenerSeguroAutoExterno(Long idProsOper){	
		return (String)getSession().createSQLQuery(
		" select cf.descripcion   "+
		" from  vw_pros_vehiculo_cotizacion vw  "+
		" inner join RESIDENCIA_MOVTOS_COTIZACION re on vw.id_cotizacion = re.id_cotizacion "+
		" inner join cat_Opciones_Accesorios      co on re.id_opcion_accesorio = co.id_opcion_accesorio "+
		" inner join cat_accesorios_financiados   cf on co.id_accesorio_financiado = cf.id_accesorio_financiado "+
		" where cf.id_accesorio_financiado = 8 and vw.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	public Operaciones obtenerInformacionXsolicitud(Long idProsOper) {
		log.debug("finding Operaciones instances");
		try {
			String queryString = "from Operaciones as op where op.prospectoOperaciones.idProsOper =:idProsOper";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("idProsOper", idProsOper);
			return (Operaciones)queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	
	
}
