package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;

import finanmadrid.persistencia.DAO.TelefonosDAO;
import finanmadrid.persistencia.pojo.Telefonos;

@SuppressWarnings("unchecked")
public class TelefonosExtDAO extends TelefonosDAO 
{
	private static final Log log = LogFactory.getLog(TelefonosDAO.class);
	
//	public List<Telefonos> obtenerTelefonoOficina(Long idProsOper){
//		return getSession().createSQLQuery(" select t.telefono, t.lada, t.extension, t.id_telefono " +
//			"from prospecto p " +
//				"left join telefonos t on p.id_accesorio = t.id_telefono " +
//					"where p.id_pros_oper =:idProsOper  and p.tipo_accesorio = 2 and t.cve_tipo_telefono = 2 ").
//			addEntity(Telefonos.class).
//			setParameter("idProsOper", idProsOper).
//			list();
//	}
//	
	
//	public List<Telefonos> findTelsJob(Object idProsOper)
//	{
//		return getSession().createSQLQuery(" select t.* " +
//			"from prospecto pe " +
//				"inner join prospecto pt on pe.id_pros_oper =:idProsOper and pe.id_rol = 1 and pt.id_pros_oper = pe.id_pros_oper and " +
//					"pt.id_persona = pe.id_accesorio and pt.tipo_accesorio = 2 and pt.status_activo = 'S' and pe.tipo_accesorio = 3 and " +
//					"pe.status_activo = 'S' " +
//				"inner join telefonos t on t.id_telefono = pt.id_accesorio ").
//			addEntity(Telefonos.class).
//			setParameter("idProsOper", idProsOper).
//			list();
//	}
	
	/**
	 * anidada en varias sesiones, hay que hacer reingenieria
	 */
	public List<Telefonos> findAllTels(Object idProsOper)
	{
		return getSession().createSQLQuery(" select tl.* " +
			"from prospecto pr " +
				"inner join telefonos tl on tl.id_telefono = pr.id_accesorio " +
			"where pr.id_pros_oper =:idProsOper and pr.tipo_accesorio = 2 and pr.id_rol in(1, 6) and pr.status_activo = 'S' ").
			addEntity(Telefonos.class).
			setParameter("idProsOper", idProsOper).
			list();
	}
	/**
	 * anidada en varias sesiones, hay que hacer reingenieria
	 */
	public Long maxId() 
    {
        log.debug("finding max idTelefono ");
        try 
        {
           String queryString = "select nvl(max(model.idTelefono),0) from Telefonos as model ";
           Long valor = (Long)getSession().createQuery(queryString).uniqueResult(); 		 
           int total = valor.intValue() + 1;
           return new Long(total);
  		 	
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;           
        }
  	}
	
	public Long maxId(Session session) 
    {
        log.debug("finding max idTelefono ");
        try 
        {
           String queryString = "select nvl(max(model.idTelefono),0) from Telefonos as model ";
           Long valor = (Long) session.createQuery(queryString).uniqueResult(); 		 
           int total = valor.intValue() + 1;
           return new Long(total);
  		 	
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;           
        }
  	}
    
	
	/**
	 * Se sobre escribe el metodo para verificar si el id es null obtener uno de forma manual
	 */
    public void attachDirty(Telefonos instance) {
		if (instance.getIdTelefono() == null) {
			instance.setIdTelefono(maxId());
		}
		super.attachDirty(instance);
	}
    
    /**
	 * Se sobre escribe el metodo para verificar si el id es null obtener uno de forma manual
	 */
    public void attachDirty(Telefonos instance, Session session) {
		if (instance.getIdTelefono() == null) {
			instance.setIdTelefono(maxId(session));
		}
		super.attachDirty(instance);
	}
    
    /**
     * 
     * @param persistentInstance
     * @param session
     */
    public void delete(Telefonos persistentInstance, Session session) {
		log.debug("deleting Telefonos instance");
		try {
			session.delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
}
