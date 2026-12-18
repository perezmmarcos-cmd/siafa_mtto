package finanmadrid.persistencia.autorizaciones;

import java.sql.SQLException;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.criterion.Expression;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Prospecto;

/**
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class ProspectoDAOImpl extends HibernateDaoSupport implements ProspectoDAO {
	private static final Log log = LogFactory.getLog(ProspectoDAOImpl.class);
	
	@Override
	public Prospecto findUniqueByEntity(Prospecto prospecto) throws HibernateException, SQLException {
		log.debug("Iniciando busqueda de prospectos...");
		if(prospecto != null && prospecto.getId().getCatAccesorios() != null && prospecto.getId().getCatAccesorios().getTipoAccesorio() != null
				&& prospecto.getId().getCatRoles()!= null && prospecto.getId().getCatRoles().getIdRol()!= null
				&& prospecto.getId().getCatPersonas() != null && prospecto.getId().getCatPersonas() != null && prospecto.getId().getCatPersonas().getTipoPersona() != null
				&& prospecto.getId().getProspectoOperaciones() != null && prospecto.getId().getProspectoOperaciones().getIdProsOper() != null){
			Criteria crit = getSession().createCriteria(Prospecto.class);
			crit.add(Expression.eq("id.prospectoOperaciones.idProsOper",prospecto.getId().getProspectoOperaciones().getIdProsOper()));
			crit.add(Expression.eq("id.idPersona", prospecto.getId().getIdPersona()));
			crit.add(Expression.eq("id.catAccesorios.tipoAccesorio", prospecto.getId().getCatAccesorios().getTipoAccesorio()));	
			crit.add(Expression.eq("id.catRoles.idRol", prospecto.getId().getCatRoles().getIdRol()));	
			crit.add(Expression.eq("id.catPersonas.tipoPersona", prospecto.getId().getCatPersonas().getTipoPersona()));	
			
			crit.add(Expression.eq("statusActivo",prospecto.getStatusActivo()));
			
			return (Prospecto) crit.uniqueResult();
		}
		return null;
	}

	
	@Override
	public List<Prospecto> findBy(Prospecto prospecto) throws HibernateException, SQLException {
		log.debug("Iniciando busqueda de prospectos...");
		if(prospecto == null)
			return null;
			Criteria crit = getSession().createCriteria(Prospecto.class);
			
			if(prospecto.getId() != null)
			{
				if(prospecto.getId().getCatAccesorios() != null) 
				{
					if(prospecto.getId().getCatAccesorios().getTipoAccesorio() != null) 
					{
						crit.add(Expression.eq("id.catAccesorios.tipoAccesorio",prospecto.getId().getCatAccesorios().getTipoAccesorio()));	
					}
				}
				if(prospecto.getId().getCatRoles()!= null)
				{
					if(prospecto.getId().getCatRoles().getIdRol()!= null) 
					{
						crit.add(Expression.eq("id.catRoles.idRol",prospecto.getId().getCatRoles().getIdRol()));	
					}
				}
				if(prospecto.getId().getCatPersonas() != null) 
				{
					if(prospecto.getId().getCatPersonas() != null) 
					{
						if(prospecto.getId().getCatPersonas().getTipoPersona() != null) 
						{
							crit.add(Expression.eq("id.catPersonas.tipoPersona",prospecto.getId().getCatPersonas().getTipoPersona()));	
						}
					}
				}
				if(prospecto.getId().getIdPersona() != null)
				{
					crit.add(Expression.eq("id.idPersona",prospecto.getId().getIdPersona()));
				}
				if(prospecto.getId().getProspectoOperaciones() != null) 
				{
					if(prospecto.getId().getProspectoOperaciones().getIdProsOper() != null) 
					{
						crit.add(Expression.eq(
							"id.prospectoOperaciones.idProsOper",prospecto.getId().getProspectoOperaciones().getIdProsOper()));	
					}
				}
				if(prospecto.getId().getIdAccesorio() != null) 
				{
					crit.add(Expression.eq("id.idAccesorio",prospecto.getId().getIdAccesorio()));	
				}
			}
			if(Parser.isCad(prospecto.getStatusActivo()))
			{
				crit.add(Expression.like("statusActivo",prospecto.getStatusActivo()));
			}
			log.debug("Busqueda de prospectos terminada.");
			return crit.list();
	}




}
