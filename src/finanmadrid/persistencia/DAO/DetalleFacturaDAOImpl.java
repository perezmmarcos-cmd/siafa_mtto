package finanmadrid.persistencia.DAO;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAOImpl;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import finanmadrid.forms.procesos.factura.ReporteEnvioFacturas;
import finanmadrid.persistencia.pojo.ConsultaFactura;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
/**
 * A data access object (DAO) providing persistence and search support for
 * DetalleFactura entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * @see finanmadrid.persistencia.ext.pojo.DetalleFactura
 * @author MyEclipse Persistence Tools
 */

public class DetalleFacturaDAOImpl extends SiafaDAOImpl implements DetalleFacturaDAO {
	private static final Log log = LogFactory.getLog(DetalleFacturaDAOImpl.class);
	private String tiposFacturas="3, 4,7,8";

	/**
	 * 
	 * @return
	 */
	public  List<?> findByContrato(String contrato,String idTipoFactura,String claseFactura,boolean fechaEmision){		
		Session  see=getSession();
		Query query=null;
		try{
			StringBuffer buffer = new StringBuffer(); 
			buffer.append("select ");
			buffer.append("  new finanmadrid.persistencia.pojo.ConsultaFactura( ");	
			buffer.append("  opera.numeroContrato ");		
			buffer.append(", opera.idOper ");			
			buffer.append(", detalleFac.id.idDetalle ");		
			buffer.append(", detalleFac.factura.idFactura ");			
			buffer.append(", detalleFac.factura.fechaEmision ");			
			buffer.append(", detalleFac.numRecibo ");			  
			buffer.append(", detalleFac.intereses ");						
			buffer.append(", detalleFac.iva ");
			buffer.append(", detalleFac.idContabilidad ");
			buffer.append(", fac.serieWeb ");
			buffer.append(", fac.folioWeb ");			
			buffer.append(", fac.cancelada ");
			buffer.append(", fac.xml ");
			buffer.append(", fac.nota ");
			buffer.append(" ) ");
			buffer.append(" from   DetalleFactura detalleFac " );
			buffer.append("        inner join detalleFac.factura fac" );
			buffer.append("        inner join detalleFac.operacion opera  " );
			buffer.append("	where opera.idOper=detalleFac.idOper ");
			buffer.append("	      and fac.idFactura=detalleFac.factura.idFactura "	);	
			buffer.append("       and fac.catTipoFactura.idTipoFactura="+idTipoFactura+" ");
			buffer.append("       and fac.catClaseFactura.idClaseFactura= "+claseFactura+" ");	
			if(contrato!=null &&!contrato.equals("")){
				buffer.append(" and opera.numeroContrato like '%"+contrato+"%'  ");
			}	
			if(fechaEmision){
				buffer.append(" and  fac.fecha_emision is not null "); 	
			}
			 query = see.createQuery(buffer.toString());				
		}
		catch(Exception e){
			e.printStackTrace();
			log.error(e.getMessage());
		}
		List<?> list=query.list();
		return list;	
	}
	/**
	 * 
	 */
	
	public List<?> consultaEmisionFactura(String idTipoFactura,String claseFactura){
		Session  see=getSession();
		Query query=null;					
		String stringQuery=
			" select new finanmadrid.persistencia.pojo.ConsultaFactura(fac.idFactura ,tiposFac.tipoFactura,  sum(fac.total) ,sum (fac.iva) , sum (fac.contratos)  ) "+ 
	        " from Factura fac " +
	        " inner join  fac.catTipoFactura tiposFac  "+ 
	        " inner join  fac.catClaseFactura claseFac "+
	        " where  fac.fechaEmision is not null and tiposFac.idTipoFactura="+idTipoFactura+" and claseFac.idClaseFactura="+claseFactura+
	        " group by fac.idFactura,tiposFac.tipoFactura ";
		try{
			 query = see.createQuery(stringQuery);					
		}
		catch(Exception e ){
			log.error(e.getMessage());
			e.printStackTrace();
		}		
		List<?> list=query.list();
		return list;
	}
	/**
	 * 
	 */
	
//	@SuppressWarnings("unchecked")
//	@Deprecated
	/*public List<DetFactura> getCorreo(String contrato,String fechaIni,String fechaFin,String fechaIniCobro,String fechaFinCobro,Long tipoFactura,Long envioFactura,Long index,boolean paginado){
		Session  see=getSession();
		SQLQuery query=null;
		String sql="";
		try{					
				sql=getFacturas(contrato, fechaIni, fechaFin, fechaIniCobro, fechaFinCobro, tipoFactura, envioFactura,index);												
			 query = see.createSQLQuery(sql );	
		}		
		catch(Exception e){
			log.error(e.getMessage());
			e.printStackTrace();
		}
		if(paginado){
			query.setFirstResult(index.intValue());		
			query.setMaxResults(20);
		}
		query.addEntity(DetFactura.class);
		List<?> list=query.list();
		return (List<DetFactura>) list;
	}*/
/*	@Deprecated
	public Long getCountCorreo(String contrato,String fechaIni,String fechaFin,String fechaIniCobro,String fechaFinCobro,Long tipoFactura,Long envioFactura){
		Session  see=getSession();
		SQLQuery query=null;
		String sql="";
				
			if(tipoFactura==null||tipoFactura==0||tipoFactura==3||tipoFactura==4||tipoFactura==7||tipoFactura==8){
				sql=getFacturas(contrato, fechaIni, fechaFin, fechaIniCobro, fechaFinCobro, tipoFactura, envioFactura,null);
				query = see.createSQLQuery(sql );
				Object result =query.uniqueResult();
				return result==null?new Long(-1):new Long(result.toString());
			}								 					
	}*/
	
/*	@Deprecated
	private String getFacturas(String contrato,String fechaIni,String fechaFin,String fechaIniCobro,String fechaFinCobro,Long tipoFactura,Long envioFactura,Long index){
 		QUERRY 
	}*/
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	public List<ReporteEnvioFacturas> getEnviados(String contrato,String cliente){
		Session  see=getSession();
		SQLQuery query=null;
		String sql="";
		try{		
			  	sql="select bf.id_bit_factura, bf.id_factura, acf.nombre, o.numero_contrato, f.folio_xml, bf.fecha_emision, bf.descripcion"+
			  	" from fmatf_t_facturas f"+
			  	" inner join fmatf_t_bit_factura bf"+
			  	" on bf.id_factura = f.id_factura"+
			  	" and bf.descripcion like '%@%'"+
			  	" inner join fmatf_t_det_factura df"+
			  	" on f.id_factura = df.id_factura"+
			  	" inner join operaciones o"+
			  	" on df.id_oper = o.id_oper"+
			  	" inner join vw_apertura_consulta_full acf"+
			  	" on o.id_pros_oper = acf.Num_Solicitud"+
			  	" where f.id_tipo_factura in ("+tiposFacturas+")";
			  	if(cliente!=null && !cliente.equals("")){
			  		sql+=" and acf.nombre like '%"+cliente+"%'";
			  	}
			  	if(contrato!=null && !contrato.equals("")){
			  		sql+=" and o.numero_contrato like '%"+contrato+"%'";
			  	}
			  	sql+=" group by bf.id_bit_factura, bf.id_factura, acf.Nombre, f.folio_xml, o.numero_contrato, bf.fecha_emision, bf.descripcion"+
			  	" order by o.numero_contrato, f.folio_xml, bf.fecha_emision";
			
			 query = see.createSQLQuery(sql );	
		}		
		catch(Exception e){
			
			e.printStackTrace();
		}
		query.addEntity(ReporteEnvioFacturas.class);
		List<ReporteEnvioFacturas> list=(List<ReporteEnvioFacturas>)query.list();
		return list;
	}
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<ConsultaFactura>  getNumeroMaxReciboTablaAmortizacion(){
		Session  see=getSession();		
		Query query=null;
		String sql="";					
			 sql=" select new finanmadrid.persistencia.pojo.ConsultaFactura( max(df.numRecibo),df.idOper, df.factura.idFactura )"+
			 	" from DetalleFactura df " +
		        " inner join df.factura.catTipoFactura tiposFac  "+ 
		        " inner join df.factura factura "+
		        " where  df.factura.idFactura=df.factura.idFactura and  "+
		        " factura.fechaEmision is  null and "+
		        " factura.xml is  null and "+
		        " tiposFac.idTipoFactura in("+tiposFacturas+") " +
		        " group by df.idOper,df.factura.idFactura ";
			 try{
				 query = see.createQuery(sql);		
			}
			catch(Exception e ){
				e.printStackTrace();
			}		
			List<ConsultaFactura>  list=query.list();
			return list;
	}
	
	@Override
	public List<ConsultaFactura> getFacturasSinCat(Long periodo, Long propietario) {
		Session  see=getSession();		
		Query query=null;
		String sql="";
		sql=" select new finanmadrid.persistencia.pojo.ConsultaFactura( max(df.numRecibo),df.idOper, df.factura.idFactura, factura.contratos )"+
				 	" from DetalleFactura df " +
			        " inner join df.factura.catTipoFactura tiposFac  "+ 
			        " inner join df.factura factura "+
			        " where  df.factura.idFactura=df.factura.idFactura and  "+
			        " factura.fechaEmision is  null and "+
			        " factura.xml is  null and "+
			        " tiposFac.idTipoFactura in("+tiposFacturas+") " +
			        " and factura.cat is null" +
			        " and factura.idPeriodo in ("+periodo+") " +
			        " and factura.idPropietario in ("+propietario+") " +
			        " group by df.idOper,df.factura.idFactura, factura.contratos ";
		 try{
			 query = see.createQuery(sql);		
		}
		catch(Exception e ){
			e.printStackTrace();
		}		
		List<ConsultaFactura>  list=query.list();
		return list;
	}
	
	/**
	 * 
	 * @return
	 */
	public VwMontoFinanciado  getMontoCredito(Long idOper){
		Session  see=getSession();		
		Query query=null;
		String sql="";					
			 sql= 
			 	" select new finanmadrid.persistencia.pojo.VwMontoFinanciado(monto.idProsOper,monto.prospectoOperaciones,monto.monto ) "+
				" from VwMontoFinanciado monto,Operaciones op " +		         		        
		        " where monto.idProsOper=op.prospectoOperaciones.idProsOper  and op.idOper="+idOper;			 			
			 try{
				 query = see.createQuery(sql);		
			}
			catch(Exception e ){
				e.printStackTrace();
			}					
			return (VwMontoFinanciado)query.uniqueResult();
	}
}