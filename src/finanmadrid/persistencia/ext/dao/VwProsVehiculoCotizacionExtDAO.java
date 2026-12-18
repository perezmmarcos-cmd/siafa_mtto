package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.SQLQuery;
import org.hibernate.criterion.Expression;

import finanmadrid.persistencia.DAO.VwProsVehiculoCotizacionDAO;
import finanmadrid.persistencia.pojo.Campana;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

@SuppressWarnings("unchecked")
public class VwProsVehiculoCotizacionExtDAO extends VwProsVehiculoCotizacionDAO {
	public CatUsuarios findUserPO(Object idpo)
	{
		return (CatUsuarios) getSession().createSQLQuery(" select cu.* " +
			"from prospecto_operaciones po " +
				"inner join rel_usuario_nivel run on run.id_datos_per_nivel = po.id_datos_per_nivel " +
				"inner join cat_usuarios cu ON run.id_usuario = cu.id_usuario " +
			"where po.id_pros_oper =:idpo ").addEntity(CatUsuarios.class).setParameter("idpo", idpo).uniqueResult();
	}

	public VwProsVehiculoCotizacion findByPOper(Long idProsOper)
	{
		return (VwProsVehiculoCotizacion) getSession().createSQLQuery(
			" select po.id_pros_oper, pV.id_accesorio id_vehiculo, pc.id_accesorio id_cotizacion " +
			"from prospecto_operaciones po " +
				"inner join( " +
					"select * " +
					"from prospecto " +
					"where tipo_Accesorio = 14 and status_Activo = 'S' " +
				") pV on po.id_pros_oper = pV.id_Pros_oper " +
				"left join ( " +
					"select * " +
					"from prospecto " +
					"where tipo_Accesorio = 8 and status_Activo = 'S' " +
				") pC on pV.id_accesorio = pC.id_persona and pc.id_pros_oper = po.id_pros_oper " +
			"where po.id_pros_oper=:po ").
			addEntity(VwProsVehiculoCotizacion.class).
			setParameter("po", idProsOper).
			uniqueResult(); 
	}
	
	public List<VwProsVehiculoCotizacion> findBy2(VwProsVehiculoCotizacion find)
	{
		List<VwProsVehiculoCotizacion> lista = new ArrayList<VwProsVehiculoCotizacion>();
		
		org.hibernate.Session ses = getSession();
		ses.beginTransaction();
		Criteria cite ;
		
		cite = ses.createCriteria(VwProsVehiculoCotizacion.class);
		
		try {
			
			if(find.getIdProsOper() != null)
				cite.add(Expression.eq("idProsOper",find.getIdProsOper()));
			lista = (List<VwProsVehiculoCotizacion>) cite.list();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			ses.close();	
		}	
		if(lista.isEmpty())
			lista = null;
		
		return lista;
	}
	public List<VwProsVehiculoCotizacion> findBy(VwProsVehiculoCotizacion find)
	{
		Criteria cite = getSession().createCriteria(VwProsVehiculoCotizacion.class);
		if(find.getIdProsOper() != null)
		{
			cite.add(Expression.eq("idProsOper",find.getIdProsOper()));
		}
		return cite.list();
	}
	public List<Campana> findCampana(Long idPO){
		
		try {
			SQLQuery hql= getSession().createSQLQuery("select pvc.id_pros_oper, pvc.id_cotizacion,  "+
								" case when extras is null and vc.id_cotizacion is null then 1 else null end ordinario,"+
								" case when vc.id_cotizacion is not null then 1 else null end confianza,  		" +
								" case when extras > 0 then 1 else null end extraordinario 		" +
								"from VW_pros_vehiculo_cotizacion pvc		"+
								" left join( 		" +
								"  select count(numero_pago) extras, id_cotizacion		" +
								
								"   from VARIANTES_EXTRA  		" +
								"  group by id_cotizacion	"+
								"  )ve on pvc.id_cotizacion = ve.id_cotizacion 		" +
								"   left join VARIANTES_CONFIANZA vc on pvc.id_cotizacion = vc.id_cotizacion		" +								
								
					"where pvc.id_pros_oper = ?	");
			
			hql.setParameter(0, idPO);
			
			return hql.addEntity("finanmadrid.persistencia.pojo.Campana").list();
			
		} catch (RuntimeException re) {
			return new ArrayList();
		}
	}
		
	public String extracCamp(Long idPO){
		
		List<Campana> camp = findCampana(idPO);
		for(Campana cam : camp) 
		{
			if(cam.getOrdina()!=null)
			{
				return "Ordinario";
			}
			if(cam.getConfianz()!=null)
			{
				return "Confianza";
			}
			if(cam.getExtra()!=null)
			{
				return "Extraordinario";
			}
			
		}
		return "Ordinario";
	}
	
	public FmatftMensualidadNivelada consultarMensualidadNivelada(Long idProsOper){
		return (FmatftMensualidadNivelada) getSession().createSQLQuery(" select pvc.* " +
			"from fmatf_t_mensualidad_nivelada pvc	" +
			"where pvc.id_pros_oper =:idProsOper ").addEntity(FmatftMensualidadNivelada.class).setParameter("idProsOper", idProsOper).uniqueResult();
	}
	
	
}
