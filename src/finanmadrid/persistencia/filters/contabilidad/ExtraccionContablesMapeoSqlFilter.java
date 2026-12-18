package finanmadrid.persistencia.filters.contabilidad;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AperturaConstantes.PersonasConsumoComercial;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaMapeoFallido;

public class ExtraccionContablesMapeoSqlFilter extends SqlFilter {
	
	private String numContrato;
	private Long[] idPropietario;
	
	private Long idPeriodo;
	private Date fechaInicio;
	private Date fechaFin;
	private Long idProceso;
	
	private Long cveTipoPersona;
	private Long    tipoCartera;
	
	public ExtraccionContablesMapeoSqlFilter(String numContrato, Long[] idPropietario, Long idPeriodo, Date fechaInicio, Date fechaFin, Long idProceso,/*, Long idBanco, Long idTransaccion, Long idTipoCobro,*/ Long cveTipoPersona,/*, boolean AsientosContablesXguardar, boolean generaSci,*/ Long tipoCartera) {
		super();
		this.numContrato = numContrato;
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.idProceso = idProceso;
		this.tipoCartera = tipoCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	ROWNUM IDENTIFICADOR   "); 
		
		stringSqlQuery.append("	,NVL((ff.CAPITAL_VIGENTE_NO_EXIGIBLE) + (ff.CAPITAL_VIGENTE_EXIGIBLE) + (ff.CAPITAL_VENCIDO_NO_EXIGIBLE) + (ff.CAPITAL_VENCIDO_EXIGIBLE),0.0) CAPITAL  ");
		stringSqlQuery.append("	,ff.CAPITAL_VIGENTE_NO_EXIGIBLE_ID_MINIMO  ");
		stringSqlQuery.append("	,mini1.CLAVE_CIBANCO CAPITAL_CLABE  ");
		
//		stringSqlQuery.append("	,NVL((ff.INTERES_VIGENTE_NO_EXIGIBLE)  +  (ff.INTERES_VIGENTE_EXIGIBLE) + (ff.INTERES_VENCIDO_NO_EXIGIBLE) + (ff.INTERES_VENCIDO_EXIGIBLE) + (ff.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE) +   ");
//		stringSqlQuery.append("	(ff.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE) + (ff.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE) + (ff.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE),0.0) INTERES  ");
		
		stringSqlQuery.append("	,ff.SUMA_TOTAL_INTERES INTERES  ");
		
		stringSqlQuery.append("	,ff.INTERES_VIGENTE_NO_EXIGIBLE_ID_MINIMO   ");
		stringSqlQuery.append("	,mini5.CLAVE_CIBANCO INTERES_CLABE  ");
		
		stringSqlQuery.append("	,NVL((ff.IVA_VIGENTE_NO_EXIGIBLE) + (ff.IVA_VIGENTE_EXIGIBLE) +  (ff.IVA_VENCIDO_NO_EXIGIBLE) +  (ff.IVA_VENCIDO_EXIGIBLE)+(ff.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE)+  ");
		stringSqlQuery.append("	(ff.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE)+(ff.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE)+(ff.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE),0.0) IVA  ");
		stringSqlQuery.append("	,ff.IVA_VIGENTE_NO_EXIGIBLE_ID_MINIMO  ");
		stringSqlQuery.append("	,mini9.CLAVE_CIBANCO IVA_CLABE   ");
		stringSqlQuery.append("	,NVL((ff.EPRC_PROVISION),0.0)  EPRC_PROVISION  ");
		stringSqlQuery.append("	,ff.EPRC_PROVISION_ID_MINIMO  ");
		stringSqlQuery.append("	,mini21.CLAVE_CIBANCO EPRC_PROVISION_CLABE  ");
		stringSqlQuery.append("	,NVL((ff.OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES),0.0)  OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES  ");
		stringSqlQuery.append("	,ff.OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES_ID_MINIMO   ");
		stringSqlQuery.append("	,mini22.CLAVE_CIBANCO OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES_CLABE  ");
		stringSqlQuery.append("	,NVL((ff.COMISION_POR_APERTURA),0.0) COMISION_POR_APERTURA   ");
		stringSqlQuery.append("	,ff.COMISION_POR_APERTURA_ID_MINIMO    ");
		stringSqlQuery.append("	,mini23.CLAVE_CIBANCO COMISION_POR_APERTURA_CLABE  ");
		stringSqlQuery.append("	,NVL((ff.IVA_POR_APERTURA),0.0)  IVA_POR_APERTURA  ");
		stringSqlQuery.append("	,ff.IVA_POR_APERTURA_ID_MINIMO     ");
		stringSqlQuery.append("	,mini24.CLAVE_CIBANCO IVA_POR_APERTURA_CLABE  ");
		stringSqlQuery.append("	,NVL((ff.ACREEDORES_COMISION_POR_APERTURA),0.0)  ACREEDORES_COMISION_POR_APERTURA  ");
		stringSqlQuery.append("	,ff.ACREEDORES_COMISION_POR_APERTURA_ID_MINIMO  ");
		stringSqlQuery.append("	,mini25.CLAVE_CIBANCO ACREEDORES_COMISION_POR_APERTURA_CLABE  ");
		stringSqlQuery.append("	,NVL((ff.ACREEDORES_IVA_COMISION_POR_APERTURA),0.0)  ACREEDORES_IVA_COMISION_POR_APERTURA  ");
		stringSqlQuery.append("	,ff.ACREEDORES_IVA_COMISION_POR_APERTURA_ID_MINIMO   ");
		stringSqlQuery.append("	,mini26.CLAVE_CIBANCO ACREEDORES_IVA_COMISION_POR_APERTURA_CLABE  ");
		stringSqlQuery.append("	,NVL((ff.PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO),0.0)  PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO  ");
		stringSqlQuery.append("	,ff.PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ID_MINIMO     ");
		stringSqlQuery.append("	,mini27.CLAVE_CIBANCO PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_CLABE  ");
		stringSqlQuery.append("	,NVL((ff.PASO_A_EPRC_PROVISION),0.0)  PASO_A_EPRC_PROVISION  ");
		stringSqlQuery.append("	,ff.PASO_A_EPRC_PROVISION_ID_MINIMO     ");
		stringSqlQuery.append("	,mini28.CLAVE_CIBANCO PASO_A_EPRC_PROVISION_CLABE  ");
		
//		stringSqlQuery.append("	,NVL((ff.PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO),0.0)  PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO  ");
//		stringSqlQuery.append("	,ff.PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ID_MINIMO    ");
//		stringSqlQuery.append("	,mini29.CLAVE_CIBANCO PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_CLABE  ");
//		
//		stringSqlQuery.append("	,NVL((ff.PASO_B_EPRC_PROVISION),0.0)  PASO_B_EPRC_PROVISION  ");
//		stringSqlQuery.append("	,ff.PASO_B_EPRC_PROVISION_ID_MINIMO    ");
//		stringSqlQuery.append("	,mini30.CLAVE_CIBANCO PASO_B_EPRC_PROVISION_CLABE   ");
		
		stringSqlQuery.append("	,NVL((ff.SUMA_CAPITAL_INTERES_A),0.0)  SUMA_CAPITAL_INTERES_A  ");
		stringSqlQuery.append("	,mini31.CLAVE_CIBANCO CLAVE_CIBANCO_CREDITO_INCOBRABLE_A  ");
		stringSqlQuery.append("	,NVL((ff.SUMA_CAPITAL_INTERES_B),0.0)  SUMA_CAPITAL_INTERES_B  ");
		stringSqlQuery.append("	,mini32.CLAVE_CIBANCO CLAVE_CIBANCO_CREDITO_INCOBRABLE_B  ");

		
		stringSqlQuery.append("	,ff.id_sub_estatus_anterior   ");
		stringSqlQuery.append("	,ff.id_sub_estatus_actual   ");
		stringSqlQuery.append("	,o.referencia_unica   ");
		stringSqlQuery.append("	,o.numero_contrato   ");
		stringSqlQuery.append("	,ff.fecha   ");
		stringSqlQuery.append("	,perio.PERIODO   ");
		
		stringSqlQuery.append("	from fmatf_t_fallidos_sub_estatus ff  ");
		stringSqlQuery.append("	inner join cat_periodos_contables perio on ff.id_periodo = perio.id_periodo ");
		stringSqlQuery.append("	inner join operaciones o on o.id_oper = ff.id_oper   ");
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vw on o.id_pros_oper = vw.id_pros_oper   ");
		stringSqlQuery.append("	inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion   ");
		stringSqlQuery.append("	inner join VW_CLIENTES_PROSPECTO vwpro on o.id_pros_oper = vwpro.id_pros_oper   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini1 on ff.CAPITAL_VIGENTE_NO_EXIGIBLE_ID_MINIMO = mini1.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini2 on ff.CAPITAL_VIGENTE_EXIGIBLE_ID_MINIMO = mini2.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini3 on ff.CAPITAL_VENCIDO_NO_EXIGIBLE_ID_MINIMO = mini3.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini4 on ff.CAPITAL_VENCIDO_EXIGIBLE_ID_MINIMO = mini4.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini5 on ff.INTERES_VIGENTE_NO_EXIGIBLE_ID_MINIMO = mini5.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini6 on ff.INTERES_VIGENTE_EXIGIBLE_ID_MINIMO = mini6.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini7 on ff.INTERES_VENCIDO_NO_EXIGIBLE_ID_MINIMO = mini7.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini8 on ff.INTERES_VENCIDO_EXIGIBLE_ID_MINIMO = mini8.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini9 on ff.IVA_VIGENTE_NO_EXIGIBLE_ID_MINIMO = mini9.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini10 on ff.IVA_VIGENTE_EXIGIBLE_ID_MINIMO = mini10.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini11 on ff.IVA_VENCIDO_NO_EXIGIBLE_ID_MINIMO = mini11.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini12 on ff.IVA_VENCIDO_EXIGIBLE_ID_MINIMO = mini12.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini13 on ff.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE_ID_MINIMO = mini13.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini14 on ff.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE_ID_MINIMO = mini14.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini15 on ff.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE_ID_MINIMO = mini15.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini16 on ff.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE_ID_MINIMO = mini16.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini17 on ff.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE_ID_MINIMO = mini17.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini18 on ff.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE_ID_MINIMO = mini18.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini19 on ff.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE_ID_MINIMO = mini19.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini20 on ff.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE_ID_MINIMO = mini20.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini21 on ff.EPRC_PROVISION_ID_MINIMO = mini21.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini22 on ff.OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES_ID_MINIMO = mini22.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini23 on ff.COMISION_POR_APERTURA_ID_MINIMO = mini23.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini24 on ff.IVA_POR_APERTURA_ID_MINIMO = mini24.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini25 on ff.ACREEDORES_COMISION_POR_APERTURA_ID_MINIMO = mini25.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini26 on ff.ACREEDORES_IVA_COMISION_POR_APERTURA_ID_MINIMO = mini26.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini27 on ff.PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ID_MINIMO = mini27.ID_MINIMO   ");
		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini28 on ff.PASO_A_EPRC_PROVISION_ID_MINIMO = mini28.ID_MINIMO   ");
//		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini29 on ff.PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ID_MINIMO = mini29.ID_MINIMO   ");
//		stringSqlQuery.append("	inner join fmatf_t_cat_minimo mini30 on ff.PASO_B_EPRC_PROVISION_ID_MINIMO = mini30.ID_MINIMO     ");
		stringSqlQuery.append("	left join fmatf_t_cat_minimo mini31 on ff.CREDITO_INCOBRABLE_A_ID_MINIMO = mini31.ID_MINIMO   ");
		stringSqlQuery.append("	left join fmatf_t_cat_minimo mini32 on ff.CREDITO_INCOBRABLE_B_ID_MINIMO = mini32.ID_MINIMO   ");
		
		
		
		
		
		stringSqlQuery.append(" where ff.id_fallidos_sub_estatus > 0 ");
		if(PersonasConsumoComercial.CONSUMO.getId().equals(tipoCartera)) {
			stringSqlQuery.append(" and o.id_tipo_cartera = 1 ");
		}else if(PersonasConsumoComercial.COMERCIAL.getId().equals(tipoCartera)){
			stringSqlQuery.append(" and o.id_tipo_cartera = 2 ");
		}
		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		

				
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

			String aux = "and ";
			
			if (idPropietario != null && idPropietario.length > 0){
				stringSqlQuery.append(aux + "o.id_propietario in (:idPropietario) ");
				aux = "and ";
			}
			if (StringUtils.isNotEmpty(numContrato)){
				stringSqlQuery.append(aux + "o.numero_contrato like :numContrato ");
				aux = "and ";
			}
			if (idPeriodo != null){
				stringSqlQuery.append(aux + "ff.id_periodo = :idPeriodo ");
				aux = "and ";
			}
			if (fechaInicio != null){
				stringSqlQuery.append(aux + "trunc(ff.fecha) >= trunc(:fechaInicio) ");
				aux = "and ";
			}
			if (fechaFin != null){
				stringSqlQuery.append(aux + "trunc(ff.fecha) <= trunc(:fechaFin) ");
				aux = "and ";
			}
			if (idProceso != null){
				stringSqlQuery.append(aux + "ff.id_proceso = :idProceso ");
				aux = "and ";
			}

			if (cveTipoPersona != null){
				stringSqlQuery.append(aux + "vwpro.tp = :cveTipoPersona ");
			}

	}

	@Override
	protected void addOptionalParameters(Query query) {
		
			if (idPropietario != null && idPropietario.length > 0){
				query.setParameterList("idPropietario",idPropietario);		
			}
			
			if (StringUtils.isNotEmpty(numContrato)){
				query.setParameter("numContrato","%"+numContrato+"%");	
			}
			if (idPeriodo != null){
				query.setParameter("idPeriodo",idPeriodo);	
			}
			if (fechaInicio != null){
				query.setParameter("fechaInicio",fechaInicio);	
			}
			if (fechaFin != null){
				query.setParameter("fechaFin",fechaFin);	
			}
			if (idProceso != null){
				query.setParameter("idProceso",idProceso);	
			}
			if (cveTipoPersona != null){
				query.setParameter("cveTipoPersona",cveTipoPersona);	
			}

		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
			query.addEntity(SqlConsultaMapeoFallido.class);
	}
	
	
	
	

}
