	package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwDatosDomicilia;
import finanmadrid.persistencia.pojo.VwDatosDomicilia2;

/**
 * 
 * @author 
 *
 */
public class DomiciliadosSqlFilter extends SqlFilter {
	
//	private Long idDetCobro;
	private VwDatosDomicilia vwDatos;
	private Date fechaIni;
	private Date fechaFin;
	private String lstBC;
	
	
	public DomiciliadosSqlFilter(Date fechaIni, Date fechaFin, VwDatosDomicilia vwDatos,String lstBC) {
		super();
		this.vwDatos =vwDatos;
		this.fechaIni =fechaIni;
		this.fechaFin =fechaFin;
		this.lstBC  =lstBC;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		  stringSqlQuery.append("        	select datosDom.NUMERO_RECIBO, 	 ");
		  stringSqlQuery.append("        	       datosDom.ID_OPER,  	 ");
		  stringSqlQuery.append("        	       datosDom.FECHA_EXIGIBILIDAD,  	 ");
		  stringSqlQuery.append("        	       datosDom.PRIMA_NETA,   	 ");
		  stringSqlQuery.append("        	       datosDom.IVA,   	 ");
		  stringSqlQuery.append("        	       datosDom.FECHA_ACTUAL,  	 ");
		  stringSqlQuery.append("        	       datosDom.REFERENCIA_UNICA,   	 ");
		  stringSqlQuery.append("        	       datosDom.CONTRATO,   	 ");
		  stringSqlQuery.append("        	       datosDom.REFERENCIA,   	 ");
		  stringSqlQuery.append("        	       datosDom.ES_RIA,   	 ");
		  stringSqlQuery.append("        	       datosDom.id_propietario,  	 ");
			       	
		  stringSqlQuery.append("        	       bancos.cve_banco,    	 ");
		  stringSqlQuery.append("        	       tipCta.Cve_Domicilia,  	 ");
		  stringSqlQuery.append("        	       cotiza.num_cuenta, 	 ");
		  stringSqlQuery.append("        	       vwClientesProspecto.nombre,   	 ");
		  stringSqlQuery.append("        	       vwClientesProspecto.paterno,   	 ");
		  stringSqlQuery.append("        	       vwClientesProspecto.materno  	 ");

		  stringSqlQuery.append("        	  from VW_DATOS_DOMICILIA 		datosDom,	 ");
		  stringSqlQuery.append("        	       COTIZACIONES       		cotiza,	 ");
		  stringSqlQuery.append("        	       CAT_BANCOS         		bancos,	 ");
		  stringSqlQuery.append("        	       cat_tipos_cuenta 		tipCta,	 ");
		  stringSqlQuery.append("        	       vw_clientes_prospecto 	vwClientesProspecto 	 ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("        	where datosDom.ID_COTIZACION = cotiza.ID_COTIZACION	 ");
		stringSqlQuery.append("        	   and cotiza.ID_BANCO = bancos.ID_BANCO	 ");
		stringSqlQuery.append("        	   and tipCta.Cve_Tipo_Cuenta =cotiza.cve_tipo_cuenta	 ");
		stringSqlQuery.append("        	   and vwClientesProspecto.ID_PROS_OPER = datosDom.id_pros_oper	 ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (Str.tieneValor(vwDatos.getContrato())) 
			stringSqlQuery.append("        	and datosDom.CONTRATO like :contrato ");
		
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
		
		if(fechaIni != null && fechaFin != null){
			stringSqlQuery.append("        	and trunc(datosDom.FECHA_EXIGIBILIDAD) >= :fechaIni	 ");
			stringSqlQuery.append("        	and trunc(datosDom.FECHA_EXIGIBILIDAD) <= :fechaFin	 ");
		}
		
		if(Str.tieneValor(vwDatos.getEsRia())){
			stringSqlQuery.append(" and datosDom.ES_RIA IN ('"+vwDatos.getEsRia()+"')" );
		}else{//Si no selecciono nada en el combo se filtra por S y por N para excluir a los moratorios(M)
			String listaRia = "'S','N'";
			stringSqlQuery.append(" and datosDom.ES_RIA IN ("+listaRia+")" );
		}
		
		if (vwDatos.getIdPropietario() != null) {
			stringSqlQuery.append(" and datosDom.id_propietario =:idPropietario ");
		}
			
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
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
		
  		if(fechaIni != null){
  			query.setParameter("fechaIni", fechaIni);
  		}
  		if(fechaFin != null){
  			query.setParameter("fechaFin", fechaFin);
  		}
  		if (vwDatos.getIdPropietario() != null) {
  			query.setParameter("idPropietario", vwDatos.getIdPropietario());
		}
//  		System.out.println("query domiciliados:"+ query.getQueryString() );
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwDatosDomicilia2.class);

	}
	
}
