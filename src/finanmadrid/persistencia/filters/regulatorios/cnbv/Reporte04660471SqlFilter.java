package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04660471;

/**
 * 
 * @author amarroquin
 *
 */

public class Reporte04660471SqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long idReporte;

	public Reporte04660471SqlFilter(Long periodo, Long idReporte) {
		super();
		this.periodo = periodo;
		this.idReporte = idReporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select rownum NUMERO_SECUENCIA ");
				
		if (SiafaConstantes.REPORTE0466.equals(idReporte)) {
			stringSqlQuery.append(", 466 REPORTE ");
		}
		
		if (SiafaConstantes.REPORTE0471.equals(idReporte)) {
			stringSqlQuery.append(", 471 REPORTE ");
		}
		
		
		
		stringSqlQuery.append(", trim(op.identificador_cnbv) || case when length(to_char(op.consecutivo_cnbv)) < 4 then lpad(to_char(op.consecutivo_cnbv),3,'0') else to_char(op.consecutivo_cnbv) end ID_CREDITO_ASIGNADO ");
		stringSqlQuery.append(", 1 NUMERO_DISP ");
		stringSqlQuery.append(", case when (paf.valor_bien/sdo.cartera_total) > 1 then 0 else 1 - (paf.valor_bien/sdo.cartera_total) end PORCENTAJE_BRUTO_NC ");
		stringSqlQuery.append(", nvl(ECSP.SP_EXPUESTA,0) * 100 SEVERIDAD_PERDIDA_CT ");
		stringSqlQuery.append(", case when (sdo.cartera_total - paf.valor_bien) < 0 then 0 else sdo.cartera_total - paf.valor_bien end MONTO_BRUTO_EXP ");
		stringSqlQuery.append(", nvl(null,0) NUMERO_GARANTIAS_RF ");
		stringSqlQuery.append(", nvl(null,0) PORCENTAJE_BRUTO_CF ");
		stringSqlQuery.append(", nvl(null,0) FACTOR_AJUSTE_HE ");
		stringSqlQuery.append(", nvl(null,0) FACTOR_AJUSTE_HFX ");
		stringSqlQuery.append(", nvl(null,0) FACTOR_AJUSTE_HC ");
		stringSqlQuery.append(", nvl(null,0) VALOR_CONTABLE_GR ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_AG ");
		stringSqlQuery.append(", nvl(null,0) EXPOSICION_INCUMP_AJUST ");
		stringSqlQuery.append(", 1 NUMERO_GARANT_REALES_NF ");
		stringSqlQuery.append(", case when sdo.cartera_total > 0 then (paf.valor_bien/sdo.cartera_total) else 0 end PORCENTAJE_BRUTO_COB_NF ");
		stringSqlQuery.append(", nvl(null,0) VALOR_GARANTIA_DC ");
		stringSqlQuery.append(", nvl(null,0) VALOR_GARANTIA_BI ");
		stringSqlQuery.append(", nvl(paf.valor_bien,0) VALOR_GARANTIA_BM ");
		stringSqlQuery.append(", nvl(null,0) VALOR_GARANTIA_FP ");
		stringSqlQuery.append(", nvl(null,0) VALOR_GARANTIA_FI ");
		stringSqlQuery.append(", nvl(null,0) VALOR_GARANTIAS_OTRAS ");
		stringSqlQuery.append(", nvl(null,0) FLUJO_ESTIMADO_DEUDA  "); //-- 'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_AD ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_AI ");
		stringSqlQuery.append(", nvl(ECSP.SP_AJUSTADA,0) * 100 SEVERIDAD_PERDIDA_AM ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_AFP ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_AFI ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_AO ");
		stringSqlQuery.append(", nvl(ECSP.SP,0) * 100 TOTAL_SEVERIDAD_PERDIDA_GAR ");
		stringSqlQuery.append(", nvl(null,0) NUMERO_GARANTIAS_PR ");
		stringSqlQuery.append(", nvl(null,0) PORCENTAJE_BRUTO_CUB_PR ");
		stringSqlQuery.append(", nvl(aval.nombre,'SIN AVAL') NOMBRE_OBLIGADO_SOLID ");
		stringSqlQuery.append(", nvl(null,0) PORCENTAJE_CUB_OS ");
		stringSqlQuery.append(", nvl(null,0) MONTO_CUB_GP ");
		stringSqlQuery.append(", case when aval.tipo_persona = 1 or aval.tipo_persona is null then 0 else  case when (aval.ingreso/udi.valor) <= 14000000 then  3 else 4 end end TIPO_OBLIGADO_SOLIDARIO ");
		stringSqlQuery.append(", nvl(aval.rfc,'XXXX010101AAA') RFC_OBLIGADO_SOLIDARIO ");
		stringSqlQuery.append(", nvl(null,0) TIPO_GARANTE ");
		stringSqlQuery.append(", nvl(null,0) VALUACION_MERCADO_DERIVADO ");
		stringSqlQuery.append(", nvl(null,0) MONEDA_GP ");
		stringSqlQuery.append(", 'SIN GARANTE' NOMBRE_GARANTE_EC ");
		stringSqlQuery.append(", 'SIN GARANTE' NOMRE_GARANTE_PP ");
		stringSqlQuery.append(", nvl(null,0) PORCENTAJE_CUB_EPA ");
		stringSqlQuery.append(", nvl(null,0) PORCENTAJE_CUB_EPR ");
		stringSqlQuery.append(", nvl(null,0) MONTO_CUB_EPA ");
		stringSqlQuery.append(", nvl(null,0) MONTO_CUB_EPR ");
		stringSqlQuery.append(", 'NO APLICA' IDENTIFICACION_PPA ");
		stringSqlQuery.append(", 'NO APLICA' IDENTIFICACION_PPR ");
		stringSqlQuery.append(", nvl(cc.importe_reserva,0) RESERVAS_DERIVADAS ");
		stringSqlQuery.append(", nvl(null,0) RESERVAS_GARANTE ");
		stringSqlQuery.append(", nvl(cc.importe_reserva,0) RESERVAS_ACREDITADO "); //--DUDA 
		stringSqlQuery.append(", nvl(null,0) RESERVAS_ADICIONALES ");
		stringSqlQuery.append(",  nvl(cc.importe_reserva,0) - nvl(cca.importe_reserva,0) RESERVAS_DERIVADAS_CONS ");
		stringSqlQuery.append(", nvl(null,0) RESERVAS_ADICIONALES_CONS ");
		stringSqlQuery.append(",  nvl(ECPI.PI,0)  * 100 PROBABILIDAD_INCUMP_TOTAL ");
		stringSqlQuery.append(", nvl(null,0) PROBABILIDAD_INCUMP_GARANTE ");
		stringSqlQuery.append(",  nvl(ECPI.PI,0)  * 100 PROBABILIDAD_INCUMP_ACRED ");
		stringSqlQuery.append(", nvl(ECSP.SP,0)  * 100 SEVERIDAD_PERDIDA_TOTAL ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_GARANTE ");
		stringSqlQuery.append(", nvl(ECSP.SP,0)  * 100 SEVERIDAD_PERDIDA_ACRED ");
		stringSqlQuery.append(", nvl(ECSP.EI,0) EXPOSICION_INCUMP_TOTAL ");
		stringSqlQuery.append(", nvl(null,0) EXPOSICION_INCUMP_GARANTE ");
		stringSqlQuery.append(",  nvl(ECSP.EI,0) EXPOSICION_INCUMP_ACRED ");
		stringSqlQuery.append(", nvl(null,2) CREDITO_PORC_RESE   "); //--- 'PENDIENTE'
		stringSqlQuery.append(", nvl(null,2) CREDITO_SUST_PROB ");
		stringSqlQuery.append(", nvl(null,0) NUMERO_MESES_TRANSC  "); //--'PENDIENTE'
		stringSqlQuery.append(", replace(cc.calificacion_cartera,'-','') GRADO_RIESGO  ");
		stringSqlQuery.append(", nvl(null,0) RESERVAS_METOD_INT ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA_METOD_INT ");
		stringSqlQuery.append(", nvl(null,0) EXPOS_INCUMP_METOD_INT ");
		stringSqlQuery.append(", nvl(null,0) PROB_INCUMP_METOD_INT ");
		stringSqlQuery.append(", nvl(null,0) MITIGANTE  "); //--'PENDIENTE'
		stringSqlQuery.append(", 100 GRUPO_RIESGO  "); //--'PENDIENTE' SIN VALOR DEFAULT FALLARA LA VALIDACION
		stringSqlQuery.append(", nvl(null,0) FACTOR_CONVERSION  "); //--'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) EXPOSICION_AJUSTADA  "); //--Por mitigantes 'PENDIENTE'
		stringSqlQuery.append(", nvl(ECSP.EI,0) - nvl(cc.importe_reserva,0) EXPOSICION_NETA ");
		stringSqlQuery.append(", nvl(null,0) TABLA_ADEUDO  "); //--'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) GRADO_RIESGO_METODO ");
		stringSqlQuery.append(", nvl(null,0) ESCALA_CALIFICACION ");
		stringSqlQuery.append(", nvl(null,0) AGENCIA_CALIFICADORA ");
		stringSqlQuery.append(", nvl(null,0) CALIFICACION  "); //--'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) PONDERADOR_RIESGO ");
		stringSqlQuery.append(", nvl(null,0) REQ_CAP_METOD_EST  "); //--'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) ENFOQUE_BASICO  "); //--'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) PROB_INCUMP ");
		stringSqlQuery.append(", nvl(null,0) SEVERIDAD_PERDIDA ");
		stringSqlQuery.append(", nvl(null,0) EXPOS_INCUMP ");
		stringSqlQuery.append(", nvl(paf.plazo,0) VENCIMIENTO  ");
		stringSqlQuery.append(", nvl(null,0) CORRELACION  "); //--'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) PONDERADOR_REQ  "); //--'PENDIENTE'
		stringSqlQuery.append(", nvl(null,0) REQ_CAP_METOD_INT  "); //--'PENDIENTE'
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.id_pros_oper  ");
		stringSqlQuery.append("left join FMATF_T_EPRC_COMERCIAL_SP ECSP on op.id_oper = ECSP.id_oper and ECSP.id_periodo = :periodo ");
		stringSqlQuery.append("left join FMATF_T_EPRC_COMERCIAL EPRCC on op.id_oper = EPRCC.id_oper  and EPRCC.id_periodo = :periodo ");
		stringSqlQuery.append("left join FMATF_T_EPRC_COMERCIAL_PI ECPI on EPRCC.ID_PI = ECPI.ID_PI ");
		stringSqlQuery.append("left join FMATF_T_CALIFICACION_CARTERA cc on op.id_oper = cc.id_oper and cc.id_periodo = :periodo ");
		stringSqlQuery.append("left join FMATF_T_CALIFICACION_CARTERA cca on op.id_oper = cca.id_oper and cca.id_periodo = :periodo -1 ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("    select vpaf.id_pros_oper ");
		stringSqlQuery.append("    , c.valor_vehiculo + vpaf.Localizador  + vpaf.Garantia_Extendida  + vpaf.Accesorios valor_bien ");
		stringSqlQuery.append("    , c.plazo ");
		stringSqlQuery.append("    from vw_pros_accesorios_financiados vpaf  ");
		stringSqlQuery.append("    inner join vw_pros_vehiculo_cotizacion vpvc on vpaf.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("    inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("    inner join prospecto_operaciones po on vpaf.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("    inner join operaciones op on vpaf.id_pros_oper = op.id_pros_oper and op.id_tipo_cartera = 2 and op.id_propietario = 1 ");
		stringSqlQuery.append("     ");
		stringSqlQuery.append(") paf on po.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select last_day(mcv.fecha_cotizacion) fecha_ult_cot ");
		stringSqlQuery.append("    , max(mcv.valor) keep (dense_rank last order by mcv.fecha_cotizacion) valor  ");
		stringSqlQuery.append("    from fmatf_t_mercado_cambi_val mcv  ");
		stringSqlQuery.append("    where mcv.id_indicador = 3  ");
		stringSqlQuery.append("    group by last_day(mcv.fecha_cotizacion) ");
		stringSqlQuery.append(") udi on vfpc.fecha_fin = udi.fecha_ult_cot ");
		stringSqlQuery.append("left join (         ");
		stringSqlQuery.append("       select ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append("        , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES  ");
		stringSqlQuery.append("       from fmatf_t_edos_financieros ef   ");
		stringSqlQuery.append("       left join EEFF_Auditados ea on ef.auditados = ea.clave  ");
		stringSqlQuery.append("       where ef.id_periodo <= :periodo  ");
		stringSqlQuery.append("       group by  ef.id_persona, ef.tipo_persona      ");
		stringSqlQuery.append(") edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append("         select ac.id_oper            ");
		stringSqlQuery.append("				 , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital  ");
		stringSqlQuery.append("				 , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes  ");
		stringSqlQuery.append("				 , sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision        ");
//		stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) cartera_total ");
		stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) cartera_total ");
		stringSqlQuery.append("				 from contabilidad co  ");
		stringSqlQuery.append("				 inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad                     ");
		stringSqlQuery.append("         inner join operaciones op on ac.id_oper = op.id_oper and op.id_tipo_cartera = 2 and op.id_propietario = 1 ");
		stringSqlQuery.append("         inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("				 where ac.id_cuenta in (14080200,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100)   ");
		stringSqlQuery.append("				 and co.id_periodo <= :periodo  ");
		stringSqlQuery.append("				 group by ac.id_oper ");
		stringSqlQuery.append(") sdo on op.id_oper = sdo.id_oper ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select per.id_pros_oper ");
		stringSqlQuery.append("    , max(CASE WHEN per.tipo_persona = 1 THEN f.PATERNO || ' ' || f.MATERNO || ' ' || f.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(m.razon_social) END) keep (dense_rank last order by per.tipo_persona desc) nombre ");
		stringSqlQuery.append("    , max(CASE WHEN per.tipo_persona = 1 THEN f.rfc else m.rfc END) keep (dense_rank last order by per.tipo_persona desc) rfc ");
		stringSqlQuery.append("    , max(CASE WHEN per.tipo_persona = 1 THEN decode(nvl(f.actividad_empresarial,1),2,1,3) else 2 END) keep (dense_rank last order by per.tipo_persona desc) tipo_persona ");
		stringSqlQuery.append("    , max(CASE WHEN per.tipo_persona = 1 THEN nvl(ief.ingreso_fijo,0) + nvl(ief.ingreso_bien_raiz,0) + nvl(ief.otro_ingreso,0)else nvl(iem.facturacion_ultimo_ejercicio,0) END) keep (dense_rank last order by per.tipo_persona desc) ingreso ");
		stringSqlQuery.append("    from ( ");
		stringSqlQuery.append("        select p.id_pros_oper, p.tipo_persona ");
		stringSqlQuery.append("        , max(p.id_persona) id_persona ");
		stringSqlQuery.append("        , max(p.id_accesorio) keep (dense_rank last order by p.id_persona) id_accesorio ");
		stringSqlQuery.append("        from prospecto p ");
		stringSqlQuery.append("        inner join prospecto_operaciones po on p.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("        inner join operaciones op on po.id_pros_oper = op.id_pros_oper and op.id_tipo_cartera = 2 and op.id_propietario = 1 ");
		stringSqlQuery.append("        where p.id_rol = 2 and p.status_activo = 'S' and p.tipo_accesorio in (6,15) ");
		stringSqlQuery.append("        group by p.id_pros_oper, p.tipo_persona  ");
		stringSqlQuery.append("    ) per ");
		stringSqlQuery.append("    left join fisicas f on per.id_persona =  f.id_persona and per.tipo_persona = 1 ");
		stringSqlQuery.append("    left join morales m on per.id_persona =  m.id_persona and per.tipo_persona = 2 ");
		stringSqlQuery.append("    left join INF_ECONOMICA_FISICA ief on per.id_accesorio = ief.id_ief and per.tipo_persona = 1 ");
		stringSqlQuery.append("    left join INF_ECONOMICA_MORAL iem on per.id_accesorio = iem.id_iem ");
		stringSqlQuery.append("    group by per.id_pros_oper ");
		stringSqlQuery.append(") aval on op.id_pros_oper = aval.id_pros_oper ");
		stringSqlQuery.append("where op.id_tipo_cartera = 2 and op.id_propietario = 1 and trunc(op.fecha_activacion) <= vfpc.fecha_fin ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (SiafaConstantes.REPORTE0466.equals(idReporte)) {
			stringSqlQuery.append("and (nvl(edf.VENTAS_ANUALES,0)/udi.valor) <= 14000000 ");
		}
		
		if (SiafaConstantes.REPORTE0471.equals(idReporte)) {
			stringSqlQuery.append("and (nvl(edf.VENTAS_ANUALES,0)/udi.valor) > 14000000 ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte04660471.class);
	}

}
