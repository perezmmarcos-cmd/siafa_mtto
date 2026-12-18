package finanmadrid.persistencia.filters.cat;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.consulta.ConsultaTasaActualBean;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Universo de contratos considerados para calcular el promedio ponderado de los CAT´s
 * 
 * @author AMARROQUIN
 * @author MCHAVEZ
 * @version 2.0
 * @since 22/07/2019
 *
 */
public class ConsultaUniversoCATPublicadoSqlFilter extends SqlFilter{
	private Long idPeriodo;
	private ArchivosExcelHoja conceptoCat;
	private boolean operacion; 
	
	public ConsultaUniversoCATPublicadoSqlFilter() {
		super();
	}

	public ConsultaUniversoCATPublicadoSqlFilter(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	
	public ConsultaUniversoCATPublicadoSqlFilter(Long idPeriodo,ArchivosExcelHoja conceptoCat,boolean operacion) {
		this.idPeriodo = idPeriodo;
		this.conceptoCat = conceptoCat;
		this.operacion = operacion;
	}
	
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(operacion){
			stringSqlQuery.append("	SELECT count(op.numero_contrato) numero_contrato ");
			stringSqlQuery.append("	, null nombre_cliente ");
			stringSqlQuery.append("	, round(sum((c.cat*vmf.monto))/(sum(vmf.monto)),2) cat ");
			stringSqlQuery.append("	, sum((c.cat*vmf.monto))    tasa_anual  ");
			stringSqlQuery.append("	, null descripcion ");
			stringSqlQuery.append("	, null fecha_activacion ");
			stringSqlQuery.append("	, null tipo_persona ");
			stringSqlQuery.append("	, sum(vmf.monto)            importe_financiado ");
			stringSqlQuery.append("	, null tipo_cartera ");
			stringSqlQuery.append("	, sum((c.cat))              iva  ");
			stringSqlQuery.append("	, 1 id_oper");			
			
		}else{
			stringSqlQuery.append("	SELECT op.numero_contrato ");
			stringSqlQuery.append("	, CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente  ");
			stringSqlQuery.append("	, c.cat cat  ");
			stringSqlQuery.append("	, ts.tasa_anual*100 tasa_anual  ");
			stringSqlQuery.append("	, so.descripcion ");
			stringSqlQuery.append("	, to_char(op.fecha_activacion,'dd/mm/rrrr') fecha_activacion ");
			stringSqlQuery.append("	, case when vcp.tp = 1 then 'FISICA' else 'MORAL' end tipo_persona   ");
			stringSqlQuery.append("	, vmf.monto importe_financiado   ");
			stringSqlQuery.append("	, ctc.descripcion tipo_cartera ");
			stringSqlQuery.append("	, null iva");
			stringSqlQuery.append("	, op.id_oper");
			
		}

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		//stringSqlQuery.append("	from operaciones op  ");
		
		if(conceptoCat!=null){
			switch (conceptoCat) {
			case TASA_PONDERADA_CONSUMO:
				stringSqlQuery.append("	from fmatf_t_eprc_consumo ec "); 
				break;
			case TASA_PONDERADA_COMERCIAL:
				stringSqlQuery.append("	from fmatf_t_eprc_comercial ec "); 
				break;
			case TASA_PONDERADA_CONSUMO_OPERADA:
				stringSqlQuery.append("	from fmatf_t_eprc_consumo ec "); 
				break;
			case TASA_PONDERADA_COMERCIAL_OPERADA:
				stringSqlQuery.append("	from fmatf_t_eprc_comercial ec "); 
				break;
			default:
				break;
				
			}
		}		
		
		//stringSqlQuery.append("	from fmatf_t_eprc_consumo ec "); 
		stringSqlQuery.append("	inner join operaciones op on op.id_oper = ec.id_oper ");		
		
		stringSqlQuery.append("	inner join prospecto_operaciones po on op.id_pros_oper = po.ID_PROS_OPER    ");
		stringSqlQuery.append("	inner join cat_status_operacion so ON po.cve_status = so.cve_status  ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER  ");
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper  ");
		stringSqlQuery.append("	inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append("	inner JOIN vw_tasas_operaciones ts ON  po.id_pros_oper = ts.id_pros_oper  ");
		stringSqlQuery.append("	inner join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("	inner join fmatf_T_cat_tipos_cartera ctc on op.id_tipo_cartera = ctc.id_tipo_cartera ");
		
		if(conceptoCat!=null){
			switch (conceptoCat) {
			case TASA_PONDERADA_CONSUMO:
				//stringSqlQuery.append("	and op.id_tipo_cartera = 1   ");
				break;
			case TASA_PONDERADA_COMERCIAL:
				//stringSqlQuery.append("	left join FMATF_V_PAGOS_IMPAGOS imp on ec.id_oper = imp.id_oper  ");
				break;
			case TASA_PONDERADA_CONSUMO_OPERADA:
				//stringSqlQuery.append("	and op.id_tipo_cartera = 1   ");
				break;
			case TASA_PONDERADA_COMERCIAL_OPERADA:
				//stringSqlQuery.append("	left join FMATF_V_PAGOS_IMPAGOS imp on ec.id_oper = imp.id_oper  ");
				break;
			default:
				break;
				
			}
		}
		
		/*stringSqlQuery.append("	left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = "+idPerido+" ");
		stringSqlQuery.append("	left join (  ");
		stringSqlQuery.append("	select po.id_pros_oper, vc.id_cotizacion  ");
		stringSqlQuery.append("	, sum(decode(rmc.id_forma_liquidacion, 1, decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0),0))   ");
		stringSqlQuery.append("	+ sum(decode(rmc.id_forma_liquidacion, 1, decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0),0))  Seguro_Auto_financiado  ");
		stringSqlQuery.append("	, sum(decode(rmc.id_forma_liquidacion, 2, decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0),0))   ");
		stringSqlQuery.append("	+ sum(decode(rmc.id_forma_liquidacion, 2, decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0),0))  Seguro_Auto_no_financiado  ");
		stringSqlQuery.append("	from prospecto_operaciones po  ");
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper  ");
		stringSqlQuery.append("	inner join cotizaciones cot on cot.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append("	inner join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append("	where rmc.id_forma_liquidacion = 1  ");
		stringSqlQuery.append("	group by po.id_pros_oper, vc.id_cotizacion  ");
		stringSqlQuery.append("	) af on op.id_pros_oper = af.id_pros_oper      ");
		stringSqlQuery.append("	left join (  ");
		stringSqlQuery.append("	select max(p.id_pros_oper) id_pros_oper  ");
		stringSqlQuery.append("	from prospecto p  ");
		stringSqlQuery.append("	inner join empleos e on p.id_accesorio = e.id_empleo  ");
		stringSqlQuery.append("	where p.id_rol = 1 and p.tipo_persona = 1 and p.status_activo = 'S' and p.tipo_accesorio = 3  ");
		stringSqlQuery.append("	and e.id_cliente_empleado = 2  ");
		stringSqlQuery.append("	group by  p.id_pros_oper  ");
		stringSqlQuery.append("	) em on op.id_pros_oper = em.id_pros_oper  ");

		stringSqlQuery.append("	left join (  ");
		stringSqlQuery.append("	select max(a.id_oper) id_oper  ");
		stringSqlQuery.append("	from amortizaciones a   ");
		stringSqlQuery.append("	where (a.fecha_inicio = a.fecha_fin or a.interes = 0)      ");
		stringSqlQuery.append("	group by a.id_oper  ");
		stringSqlQuery.append("	) ant on op.id_oper = ant.id_oper  ");
		
		stringSqlQuery.append("	left join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	COUNT(1) as incidencias ");
		stringSqlQuery.append("	,opera.id_oper ");
		stringSqlQuery.append("	from amortizaciones a ");
		stringSqlQuery.append("	inner join operaciones opera ");
		stringSqlQuery.append("	on a.id_oper = opera.id_oper ");
		stringSqlQuery.append("	left outer join ( ");
		stringSqlQuery.append("	select cb.id_oper, ");
		stringSqlQuery.append("	cb.numero_recibo, ");
		stringSqlQuery.append("	sum(cb.amortizacion) cobro_amortizacion, ");
		stringSqlQuery.append("	sum(cb.interes) c_interes, ");
		stringSqlQuery.append("	sum(cb.iva) c_Iva, ");
		stringSqlQuery.append("	max(cb.fecha_cobro) fecha_liquidacion ");
		stringSqlQuery.append("	from vw_cobros_aplicados cb ");
		stringSqlQuery.append("	group by cb.id_oper, cb.numero_recibo) ccb ");
		stringSqlQuery.append("	on a.id_oper = ccb.id_oper ");
		stringSqlQuery.append("	and a.numero_recibo = ccb.numero_recibo ");
		stringSqlQuery.append("	where a.fecha_fin <= sysdate ");
		stringSqlQuery.append("	AND (nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) ) > 0 ");
		stringSqlQuery.append("	AND a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and ");
		stringSqlQuery.append("	nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 ");
		stringSqlQuery.append("	and ccb.fecha_liquidacion is not NULL ");
		stringSqlQuery.append("	and ((a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and ");
		stringSqlQuery.append("	nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5) or ");
		stringSqlQuery.append("	(a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and ");
		stringSqlQuery.append("	nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5) or ");
		stringSqlQuery.append("	(a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and ");
		stringSqlQuery.append("	months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6)) ");
		stringSqlQuery.append("	GROUP BY opera.id_oper ");
		stringSqlQuery.append("	ORDER BY OPERA.id_oper desc ");
		stringSqlQuery.append("	)RIO on op.id_oper = RIO.id_oper "); */

		if(conceptoCat!=null){
			switch (conceptoCat) {
			case TASA_PONDERADA_CONSUMO:
				stringSqlQuery.append("	inner join prospecto p on p.id_pros_oper = po.id_pros_oper and p.id_rol = 1 and p.tipo_persona = 1 and p.status_activo = 'S' and p.tipo_accesorio = 3  "); 
				stringSqlQuery.append("	inner join empleos e on p.id_accesorio = e.id_empleo and e.id_cliente_empleado = 1 ");
				break;
			case TASA_PONDERADA_COMERCIAL:
				//stringSqlQuery.append("	and op.id_tipo_cartera = 2   ");
				break;
			case TASA_PONDERADA_CONSUMO_OPERADA:
				stringSqlQuery.append("	inner join prospecto p on p.id_pros_oper = po.id_pros_oper and p.id_rol = 1 and p.tipo_persona = 1 and p.status_activo = 'S' and p.tipo_accesorio = 3  "); 
				stringSqlQuery.append("	inner join empleos e on p.id_accesorio = e.id_empleo and e.id_cliente_empleado = 1 ");
				break;
			case TASA_PONDERADA_COMERCIAL_OPERADA:
				//stringSqlQuery.append("	and op.id_tipo_cartera = 2   ");
				break;
			default:
				break;
				
			}
		}
		
		//stringSqlQuery.append("	inner join prospecto p on p.id_pros_oper = po.id_pros_oper and p.id_rol = 1 and p.tipo_persona = 1 and p.status_activo = 'S' and p.tipo_accesorio = 3  "); 
		//stringSqlQuery.append("	inner join empleos e on p.id_accesorio = e.id_empleo and e.id_cliente_empleado = 1 ");
		

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if(conceptoCat!=null){
			switch (conceptoCat) {
			case TASA_PONDERADA_CONSUMO:
				stringSqlQuery.append("	where ec.id_periodo = "+idPeriodo+" and ec.facturaciones_atrasadas = 0 and ec.id_estatus_cartera = 1 and po.cve_status = 7 and op.numero_contrato not like '004%' ");
				stringSqlQuery.append("	and op.fecha_activacion between add_months(TRUNC(SYSDATE,'MM'),-12) and TRUNC(SYSDATE,'MM') ");
				break;
			case TASA_PONDERADA_COMERCIAL:
				stringSqlQuery.append("	where ec.id_periodo = "+idPeriodo+" and po.cve_status = 7 and ec.recibos_impagados = 0 ");
				stringSqlQuery.append("	and op.fecha_activacion between add_months(TRUNC(SYSDATE,'MM'),-12) and TRUNC(SYSDATE,'MM') ");
				//stringSqlQuery.append("	where ec.id_periodo = "+idPeriodo+" and ec.cve_atrasos = 1 ");
				break;
			case TASA_PONDERADA_CONSUMO_OPERADA:
				stringSqlQuery.append("	where ec.id_periodo = "+idPeriodo+"  and ec.facturaciones_atrasadas = 0 and ec.id_estatus_cartera = 1 and po.cve_status = 7 and op.numero_contrato not like '004%' ");
				stringSqlQuery.append("	and op.fecha_activacion between add_months(TRUNC(SYSDATE,'MM'),-12) and TRUNC(SYSDATE,'MM') ");
				break;
			case TASA_PONDERADA_COMERCIAL_OPERADA:
				stringSqlQuery.append("	where ec.id_periodo = "+idPeriodo+" and po.cve_status = 7 and ec.recibos_impagados = 0 ");
				stringSqlQuery.append("	and op.fecha_activacion between add_months(TRUNC(SYSDATE,'MM'),-12) and TRUNC(SYSDATE,'MM') ");
				//stringSqlQuery.append("	where ec.id_periodo = "+idPeriodo+" and ec.cve_atrasos = 1 ");
				break;
			default:
				break;
				
			}
		}
		
		//stringSqlQuery.append("	where ec.id_periodo = "+idPeriodo+" and ec.facturaciones_atrasadas in (0) and ec.id_estatus_cartera = 1   ");
		
		/*stringSqlQuery.append("	where op.id_propietario = :propietario and po.cve_status in (:estatus)  ");
		stringSqlQuery.append("	and trunc(op.fecha_activacion) between add_months(vfpc.Fecha_inicio,-12) and add_months(vfpc.Fecha_fin,-1)  ");
		stringSqlQuery.append("	and op.id_tipo_reneg  is null  ");
		stringSqlQuery.append("	and em.id_pros_oper  is null  ");
		//stringSqlQuery.append("	and ria.meses_atraso <= 0  ");
		//stringSqlQuery.append("	and ant.id_oper is null  ");
		stringSqlQuery.append("	and c.cat is not null   ");
		stringSqlQuery.append("	and RIO.incidencias is null ");
		
		String operacionesNoCATParam = ParametrosSistema.obtenerValor(IndiceParametros.OPERACIONES_NO_UTILIZADAS_CAT_PONDERADO);
		stringSqlQuery.append("	and op.id_oper not in ("+operacionesNoCATParam+") ");
		
		if(conceptoCat!=null){
			switch (conceptoCat) {
			case TASA_PONDERADA_CONSUMO:
				stringSqlQuery.append("	and op.id_tipo_cartera = 1   ");
				break;
			case TASA_PONDERADA_COMERCIAL:
				stringSqlQuery.append("	and op.id_tipo_cartera = 2   ");
				break;
			case TASA_PONDERADA_CONSUMO_OPERADA:
				stringSqlQuery.append("	and op.id_tipo_cartera = 1   ");
				break;
			case TASA_PONDERADA_COMERCIAL_OPERADA:
				stringSqlQuery.append("	and op.id_tipo_cartera = 2   ");
				break;
			default:
				break;
				
			}
		} */
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		//query.setParameter("estatus", EstatusOperacion.VIGENTE.getClave());
		//query.setParameter("periodo", SiafaConstantes.ACTIVO);
		//query.setParameter("propietario",Propietario.FINANMADRID.getId());
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ConsultaTasaActualBean.class);
		
	}
}
