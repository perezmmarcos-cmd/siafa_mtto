package finanmadrid.persistencia.ext.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;

import finanmadrid.persistencia.DAO.CatUsuariosDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;

@SuppressWarnings("unchecked")
public class CatUsuariosExtDAO extends CatUsuariosDAO 
{	
	private static final Log log = LogFactory.getLog(CatUsuariosExtDAO.class);
	
	public List<CatUsuarios> findByUsrPass(CatUsuarios usuario) {
		log.debug("finding CatUsuarios instance, value: " + usuario);
		try {
			Query queryObject = getSession().createQuery(
				"from CatUsuarios where trim(usuario)=:usr and trim(password)=:pass and catStatusUsuario.cveStatusUsuario=1");
			queryObject.setParameter("usr", usuario.getUsuario());
			queryObject.setParameter("pass", usuario.getPassword());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed ", re);
			throw re;
		}
	}
	
	public List<CatUsuarios> find(CatUsuarios usuario)
	{
		Criteria crite = getSession().createCriteria(CatUsuarios.class);
		
		if (usuario.getUsuario()!=null)
			crite.add(Expression.like("usuario", usuario.getUsuario(), MatchMode.ANYWHERE));
		if (usuario.getCatStatusUsuario()!=null)
			crite.add(Expression.eq("catStatusUsuario.cveStatusUsuario", usuario.getCatStatusUsuario().getCveStatusUsuario()));
		if (usuario.getFechaAlta()!=null)
			crite.add(Expression.eq("fechaAlta", usuario.getFechaAlta()));
		
		return crite.list();
	}
	
	public Long maxId(){
		log.debug("finding max idUsuario ");
		try {
			String queryString = "select nvl(max(model.idUsuario),0) +1 from CatUsuarios as model";           
			return (Long)getSession().createQuery(queryString).uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	/* 
	 * Para la bitacora de bloqueos
	 * */
	
	public Long maxIdBitacoraLogeo(){
		log.debug("finding max idBitacoraLogeo ");
		try {
			String queryString = "select nvl(max(model.idBitacoraLogeo),0) +1 from FmatfTBitacoraLogeo as model";           
			return (Long)getSession().createQuery(queryString).uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public BigDecimal buscarIdPersona(Long oper){
		try {
			Query hql= getSession().createSQLQuery(" select id_bitacora_logeo" +
					" from fmatf_t_bitacora_logeo "+
			        " where id_usuario = ? ");
					
			hql.setParameter(0, oper);
			return (BigDecimal)hql.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	/**
	 * Obtener tipo de estatus de la entidad CatUsuarios
	 * @param idUsuario
	 * @return
	 */
	public BigDecimal obtenerIdStatus(Long idUsuario){
		try {
			Query hql= getSession().createSQLQuery(" select cat.cve_status_usuario" +
					" from cat_usuarios cat "+
			        " where cat.id_usuario = ? ");
					
			hql.setParameter(0, idUsuario);
			return (BigDecimal)hql.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	/**
	 * obtener maximo id de la bitacora de estatus
	 * @return
	 */
	public Long maxIdBitacoraBitacoraEstatus(){
		log.debug("finding max idBitacoraEstatus ");
		try {
			String queryString = "select nvl(max(model.idBitacoraEstatus),0) +1 from FmatfTBitacoraEstatus as model";           
			return (Long)getSession().createQuery(queryString).uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	/**
	 * obtener nombre de usuario
	 * @param idUsuario
	 * @return
	 */
	public String obtenerUsuario(Long idUsuario){	
		return (String)getSession().createSQLQuery(
		" select cat.usuario  "+
		" from cat_usuarios cat  "+
		" where cat.id_usuario = "+idUsuario+" "+
		" ").uniqueResult();
	}
	
	/**
	 * 
	 * @param idUsuario
	 * @return
	 */
	public Date obtenerFechaBitacora(Long idUsuario){	
		return (Date)getSession().createSQLQuery(
		" select "+
		" max(t.fecha_ultima_modificacion)fecha_ultima_modificacion  "+
		" from   fmatf_t_bitacora_est t " +
		" where t.id_usuario = "+idUsuario+" "+
		" group by id_usuario " +
		" ").uniqueResult();
	}

	/**
	 * 
	 * @param idUsuario
	 * @return
	 */
	public String obtenerUsuarioUltimaModific(Long idUsuario){	
		return (String)getSession().createSQLQuery(
		" select max(est1.usuario_ultima_modificacion) usuario_ultima_modificacion from fmatf_t_bitacora_est est1  "+
		" inner join (  "+
		" select  "+
		" max(t.fecha_ultima_modificacion) fecha_ultima_modificacion  "+
		" ,t.id_bitacora_est  "+
		" from   fmatf_t_bitacora_est t   "+
		" where t.id_usuario = "+idUsuario+" "+
		" group by t.id_bitacora_est   "+
		" )RIO on est1.id_bitacora_est = RIO.id_bitacora_est   "+
		" ").uniqueResult();
	}
	
	
	public BigDecimal obtenerIdUsuarioNuevo(String nombreUsuario){
			return (BigDecimal)getSession().createSQLQuery( " select yy.id_usuario " +
					"										from cat_usuarios yy  where yy.usuario = '"+nombreUsuario+"'  ").uniqueResult();           
	}
	
	/**
	 * 
	 * @return
	 */
	public Long maxIdUsuario(){
		log.debug("finding max idUsuario ");
		try {
			String queryString = "select nvl(max(model.idUsuario),0) +1 from CatUsuarios as model";           
			return (Long)getSession().createQuery(queryString).uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
}
