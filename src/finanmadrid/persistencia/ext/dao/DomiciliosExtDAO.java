package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;

import finanmadrid.persistencia.DAO.DomiciliosDAO;
import finanmadrid.persistencia.pojo.Domicilios;

public class DomiciliosExtDAO extends DomiciliosDAO 
{
	private static final Log log = LogFactory.getLog(DomiciliosExtDAO.class);
	
	
	@SuppressWarnings("unchecked")
	public List<Domicilios> obtenerDomicilioParticularAval(Long idProsOper, Long idPersona){
		return getSession().createSQLQuery(
				"  SELECT " +
				"   do.ANIOS_RESIDENCIA" +
				" , do.id_domicilio" +
				" , do.calle" +
				" , do.numero_ext" +
				" , do.numero_int" +
				" , do.cve_tipo_calle" +
				" , do.cp" +
				" , do.cve_ciudad" +
				" , do.cve_estado" +
				" , do.MESES_RESIDENCIA" +
				" , do.id_tipos_domicilios" +	
				" , null numera_domicilio_cnbv" +	
				" , null ultima_modificacion_domicilio" +	
				" , do.id_puc_domi  "+
				" ,CASE WHEN cp.asenta IS NULL THEN cp.asenta ELSE do.colonia END colonia" +
				"  from prospecto p" +
				"  inner join domicilios do on p.id_accesorio = do.id_domicilio" +
				"  LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(do.colonia)" +
				"  where p.id_pros_oper =:idProsOper and p.tipo_accesorio = 1 and p.id_rol = 2 and p.status_activo = 'S' and p.id_persona =:idPersona  ").
			addEntity(Domicilios.class).
			setParameter("idProsOper", idProsOper).
			setParameter("idPersona", idPersona).
			list();
	}
	
	@SuppressWarnings("unchecked")
	public List<Domicilios> obtenerDomicilioFiscalInicial(Long idProsOper){
		return getSession().createSQLQuery(
				"  SELECT " +
				"   do.ANIOS_RESIDENCIA" +
				" , do.id_domicilio" +
				" , do.calle" +
				" , do.numero_ext" +
				" , do.numero_int" +
				" , do.cve_tipo_calle" +
				" , do.cp" +
				" , do.cve_ciudad" +
				" , do.cve_estado" +
				" , do.MESES_RESIDENCIA" +
				" , do.id_tipos_domicilios" +	
				" , null numera_domicilio_cnbv" +	
				" , null ultima_modificacion_domicilio" +	
				" , do.id_puc_domi  "+
				" ,CASE WHEN cp.asenta IS NULL THEN cp.asenta ELSE do.colonia END colonia" +
//				" ,CASE WHEN cp.asenta IS not NULL THEN cp.asenta ELSE do.colonia END colonia" +
				"  from prospecto p" +
				"  inner join domicilios do on p.id_accesorio = do.id_domicilio" +
				"  LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(do.colonia)" +
				"  where p.id_pros_oper =:idProsOper and p.tipo_accesorio = 27 and p.id_rol = 1 and p.status_activo = 'S' ").
			addEntity(Domicilios.class).
			setParameter("idProsOper", idProsOper).
			list();
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Domicilios> obtenerDomicilioParticular(Long idProsOper, Long idPersona){
		return getSession().createSQLQuery(
				"  SELECT " +
				"   do.ANIOS_RESIDENCIA" +
				" , do.id_domicilio" +
				" , do.calle" +
				" , do.numero_ext" +
				" , do.numero_int" +
				" , do.cve_tipo_calle" +
				" , do.cp" +
				" , do.cve_ciudad" +
				" , do.cve_estado" +
				" , do.MESES_RESIDENCIA" +
				" , do.id_tipos_domicilios" +	
				" , null numera_domicilio_cnbv" +	
				" , null ultima_modificacion_domicilio" +	
				" , do.id_puc_domi  "+
				" ,CASE WHEN cp.asenta IS NULL THEN cp.asenta ELSE do.colonia END colonia" +
				"  from prospecto p" +
				"  inner join domicilios do on p.id_accesorio = do.id_domicilio" +
				"  LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(do.colonia)" +
				"  where p.id_pros_oper =:idProsOper and p.tipo_accesorio = 1 and p.id_rol = 1 and p.status_activo = 'S' and p.id_persona =:idPersona  ").
			addEntity(Domicilios.class).
			setParameter("idProsOper", idProsOper).
			setParameter("idPersona", idPersona).
			list();
	}
	
	
	
	@SuppressWarnings("unchecked")
	public List<Domicilios> obtenerDomicilioActual(Long idProsOper){
		return getSession().createSQLQuery(
				"  SELECT " +
				"   do.ANIOS_RESIDENCIA" +
				" , do.id_domicilio" +
				" , do.calle" +
				" , do.numero_ext" +
				" , do.numero_int" +
				" , do.cve_tipo_calle" +
				" , do.cp" +
				" , do.cve_ciudad" +
				" , do.cve_estado" +
				" , do.MESES_RESIDENCIA" +
				" , do.id_tipos_domicilios" +	
				" , null numera_domicilio_cnbv" +	
				" , null ultima_modificacion_domicilio" +	
				" , do.id_puc_domi  "+
				" ,CASE WHEN cp.asenta IS NULL THEN cp.asenta ELSE do.colonia END colonia" +
				"  from prospecto p" +
				"  inner join domicilios do on p.id_accesorio = do.id_domicilio" +
				"  LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(do.colonia)" +
				"  where p.id_pros_oper =:idProsOper and p.tipo_accesorio = 1 and p.id_rol = 6 and p.status_activo = 'S' and p.id_persona in( select p.id_accesorio from prospecto p where p.id_pros_oper = 97126 and p.tipo_accesorio = 3 and p.status_activo = 'S' and p.id_rol = 1)  ").
			
				addEntity(Domicilios.class).
			setParameter("idProsOper", idProsOper).
			list();
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Domicilios> obtenerDomiciliosBeneficiarios(Long idProsOper){
		return getSession().createSQLQuery(
				"  SELECT do.ANIOS_RESIDENCIA, do.id_domicilio, do.calle,do.numero_ext,do.numero_int,do.cve_tipo_calle,do.cp,do.cve_ciudad,do.cve_estado, do.id_puc_domi " +
				"  from prospecto p" +
				"  inner join domicilios do on p.id_accesorio = do.id_domicilio" +
				"  where p.id_pros_oper =:idProsOper and p.tipo_accesorio = 1 and p.id_rol = 9").
			addEntity(Domicilios.class).
			setParameter("idProsOper", idProsOper).
			list();
	}
	
	public Long maxId() 
    {
        log.debug("finding max idDomicilio ");
        try {
           String queryString = "select nvl(max(model.idDomicilio),0) +1 from Domicilios as model";           
           return (Long)getSession().createQuery(queryString).uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}
    
    public Long maxId(Session session) {
        log.debug("finding max idDomicilio ");
        try {
           String queryString = "select nvl(max(model.idDomicilio),0) +1 from Domicilios as model";           
           return (Long) session.createQuery(queryString).uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}

    public Domicilios findNSId(Long idDom)
    {
    	getSession().flush();
		Domicilios dom = findById(idDom);
		return dom;
    }
	
	/**
	 * Se sobre escribe el metodo para verificar si el id es null obtener uno de forma manual
	 */
    public void attachDirty(Domicilios instance) {
		if (instance.getIdDomicilio() == null) {
			instance.setIdDomicilio(maxId());
		}
		super.attachDirty(instance);
	}
    
    /**
	 * Se sobre escribe el metodo para verificar si el id es null obtener uno de forma manual
	 */
    public void attachDirty(Domicilios instance, Session session) {
    	log.debug("attaching dirty Domicilios instance");
    	try {
    		if (instance.getIdDomicilio() == null) {
    			instance.setIdDomicilio(maxId());
    		}
    		session.saveOrUpdate(instance);
    		log.debug("attach successful");
    	} catch (RuntimeException re) {
    		log.error("attach failed", re);
    		throw re;
    	}
	}
    
    public void delete(Domicilios persistentInstance, Session session) {
		log.debug("deleting Domicilios instance");
		try {
			session.delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
}
