	package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwDatosDomicilia;
import finanmadrid.persistencia.pojo.VwNextDomicilia2;

/**
 * 
 * @author 
 *
 */
public class DomiciliadosExtSqlFilter extends SqlFilter {
	
//	private Long idDetCobro;
	private VwDatosDomicilia vwDatos;
	private Date fechaIni;
	private Date fechaFin;
	private String lstBC;
	
	
	public DomiciliadosExtSqlFilter(VwDatosDomicilia vwDatos,String lstBC) {
		super();
		this.vwDatos =vwDatos;
		this.fechaIni =fechaIni;
		this.fechaFin =fechaFin;
		this.lstBC  =lstBC;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		  stringSqlQuery.append("      select vwnextdomi0_.id_pros_vehiculo_cotizacion , ");
		  stringSqlQuery.append("        	 vwnextdomi0_.id_cliente_prospecto        ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.NUMERO_RECIBO               ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.ID_OPER                     ,	 ");
		  stringSqlQuery.append("        	 operacione1_.numero_contrato             ,	 ");
		  stringSqlQuery.append("        	 bancos.cve_banco                    ,	 ");
		  stringSqlQuery.append("        	 tipCta.Cve_Domicilia                     ,	 ");
		  stringSqlQuery.append("        	 cotiza.num_cuenta                  ,	 ");
		  stringSqlQuery.append("        	 to_char(amortiz.fecha_fin,'dd/mm/yyyy') as fecha_fin    ,	 ");
		  stringSqlQuery.append("        	 nvl(vwClientesProspecto.nombre,'') as nombre    ,	 ");
		  stringSqlQuery.append("        	 nvl(vwClientesProspecto.paterno, '') as paterno ,	 ");
		  stringSqlQuery.append("        	 nvl(vwClientesProspecto.materno,'') as materno  ,	 ");
		  stringSqlQuery.append("        	 operacione1_.referencia_unica            ,	 ");
		  
		  stringSqlQuery.append("        	 vwnextdomi0_.saldo_amortiza              ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.saldo_interes               ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.saldo_iva                   ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.saldo_penalizacion          ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.saldo_iva_penalizacion      ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.saldo_amortiza              ,	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.SALDO_COMISION,              	 ");
		  stringSqlQuery.append("        	 vwnextdomi0_.SALDO_IVA_COMISION              	 ");
		  
		  stringSqlQuery.append("        from VW_next_DOMICILIA           vwnextdomi0_, 	 	 ");
		  stringSqlQuery.append("        	 OPERACIONES                 operacione1_,	 ");
		  stringSqlQuery.append("        	 VW_PROS_VEHICULO_COTIZACION vwprosvehi2_,	 ");
		  stringSqlQuery.append("        	 COTIZACIONES                cotiza,	 ");
		  stringSqlQuery.append("        	 CAT_BANCOS                  bancos,	 ");
		  stringSqlQuery.append("        	 cat_tipos_cuenta                         tipCta,	 ");
		  stringSqlQuery.append("        	 VW_CLIENTES_PROSPECTO       vwClientesProspecto,	 ");
		  stringSqlQuery.append("        	 amortizaciones                           amortiz	 ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("        	where vwnextdomi0_.ID_OPER = operacione1_.ID_OPER	 ");
		stringSqlQuery.append("        	   and vwnextdomi0_.id_pros_vehiculo_cotizacion = vwprosvehi2_.ID_PROS_OPER	 ");
		stringSqlQuery.append("        	   and vwprosvehi2_.ID_COTIZACION = cotiza.ID_COTIZACION	 ");
		stringSqlQuery.append("        	   and cotiza.ID_BANCO = bancos.ID_BANCO	 ");
		stringSqlQuery.append("        	   and tipCta.Cve_Tipo_Cuenta = cotiza.cve_tipo_cuenta	 ");
		stringSqlQuery.append("        	   and vwnextdomi0_.id_cliente_prospecto = vwClientesProspecto.ID_PROS_OPER	 ");
		stringSqlQuery.append("        	   and amortiz.id_oper = operacione1_.ID_OPER	 ");
		stringSqlQuery.append("        	   and amortiz.numero_recibo = vwnextdomi0_.numero_recibo	 ");
//		stringSqlQuery.append("        	   	 ");
		;
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if (Str.tieneValor(vwDatos.getContrato())) 
			stringSqlQuery.append("        	and operacione1_.numero_contrato like :contrato ");
//		
		if(this.lstBC!=null){//&& this.lstBC.length>0){
			stringSqlQuery.append("and bancos.CVE_BANCO in("+lstBC+")" );
			System.out.println("bancos__:" + lstBC);
		}
		
		if (vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta() != null ) {
			stringSqlQuery.append(" and cotiza.cve_tipo_cuenta =:tipoCuenta ");
		}
		
		if (Str.tieneValor(vwDatos.getVwClientesProspecto().getNombre())) {
			stringSqlQuery.append(" and vwClientesProspecto.nombre like :nombre ");
		}
		
		if (Str.tieneValor(vwDatos.getVwClientesProspecto().getPaterno())) {
			stringSqlQuery.append(" and vwClientesProspecto.paterno like :paterno ");
		}
		
		if (Str.tieneValor(vwDatos.getVwClientesProspecto().getMaterno())) {
			stringSqlQuery.append(" and vwClientesProspecto.materno like :materno");
		}
		
//		if(fechaIni != null && fechaFin != null){
//			stringSqlQuery.append("        	and trunc(amortiz.fecha_fin) >= :fechaIni	 ");
//			stringSqlQuery.append("        	and trunc(amortiz.fecha_fin) <= :fechaFin	 ");
//		}
//		
//		if(Str.tieneValor(vwDatos.getEsRia())){
//			stringSqlQuery.append(" and datosDom.ES_RIA IN ('"+vwDatos.getEsRia()+"')" );
//		}else{//Si no selecciono nada en el combo se filtra por S y por N para excluir a los moratorios(M)
//			String listaRia = "'S','N'";
//			stringSqlQuery.append(" and datosDom.ES_RIA IN ("+listaRia+")" );
//		}
//		
//		if (vwDatos.getIdPropietario() != null) {
//			stringSqlQuery.append(" and datosDom.id_propietario =:idPropietario ");
//		}
			
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		;
		if(vwDatos.getContrato()!=null && !"".equals( vwDatos.getContrato()))
			query.setParameter("contrato" , vwDatos.getContrato());
		
		if(vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta()!=null &&
				vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta().intValue() != 0 ){
			query.setParameter("tipoCuenta" , vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta());
		}

		if(vwDatos.getVwClientesProspecto().getNombre()!= null &&
				!"".equals(vwDatos.getVwClientesProspecto().getNombre()) ){
			query.setParameter("nombre" , "%"+vwDatos.getVwClientesProspecto().getNombre()+"%");
		}
		
		if(vwDatos.getVwClientesProspecto().getPaterno()!= null &&
				!"".equals(vwDatos.getVwClientesProspecto().getPaterno()) ){
			query.setParameter("paterno" , "%"+vwDatos.getVwClientesProspecto().getPaterno()+"%");
		}
		
		if(vwDatos.getVwClientesProspecto().getMaterno()!= null &&
				!"".equals(vwDatos.getVwClientesProspecto().getMaterno()) ){
			query.setParameter("materno" , "%"+vwDatos.getVwClientesProspecto().getMaterno()+"%");
		}
		
//  		if(fechaIni != null){
//  			query.setParameter("fechaIni", fechaIni);
//  		}
//  		if(fechaFin != null){
//  			query.setParameter("fechaFin", fechaFin);
//  		}
//  		if (vwDatos.getIdPropietario() != null) {
//  			query.setParameter("idPropietario", vwDatos.getIdPropietario());
//		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwNextDomicilia2.class);

	}
	
}
