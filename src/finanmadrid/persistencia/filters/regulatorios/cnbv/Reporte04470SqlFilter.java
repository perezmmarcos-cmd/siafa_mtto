package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0470;

/**
 * 
 * @author amarroquin
 *
 */

public class Reporte04470SqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte04470SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 470 clave_Formulario ");
		stringSqlQuery.append(", rownum numero_Secuencia ");
		stringSqlQuery.append(", cli.id_persona || decode(cli.tp,1,'F','M') ID_CREDITO_ASIGNADO ");
		stringSqlQuery.append(", cli.CVE_CLASIFICACION clasif_tamanio_entidad ");
		stringSqlQuery.append(", nvl(cli.pi,0) * 100 pi ");
		stringSqlQuery.append(", nvl(cli.puntaje_total,0) puntaje_total ");
		stringSqlQuery.append(", nvl(cli.puntaje_cuantitativo,0) puntaje_cuantitativo ");
		stringSqlQuery.append(", nvl(cli.puntaje_cualitativo,0) puntaje_cualitativo ");
		stringSqlQuery.append(", 700 credito_Reportado_Sic ");
		stringSqlQuery.append(", cli.CLAVE_ALFA alfa ");
		stringSqlQuery.append(", 1 hit_sic ");
		stringSqlQuery.append(", nvl(TO_CHAR(case when cli.tp = 1 then dacec.fecha_consulta_buro else bc.FECHA_CONSULTA end, 'YYYYMM'),0) fecha_consulta_sic  "); 
		stringSqlQuery.append(", TO_CHAR(nvl(edf.FECHA_EDO_FINAN, cli.fecha_entrada), 'YYYYMM') fecha_edos_finan ");
		stringSqlQuery.append(", nvl(null,0) meses_trans_pi_100 "); // PENDIENTE
		stringSqlQuery.append(", case when cli.credito_en_vencido = 1 then 10 else 0 end ident_cart_vencida "); 
		stringSqlQuery.append(", 1 lugar_radica  ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_1,73) punt_Dias_Mora_Promedio ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_2,54) punt_PORCEN_PT_B ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_3,79) punt_NUMERO_IR ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_4,62) punt_PORCEN_PT ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_5,59) punt_TOTAL_PI ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_6,54) punt_DA_INFONAVIT ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_7,66) punt_TASA_RL ");
		stringSqlQuery.append(", cli.MAYOR_COL_8 punt_ROTACION_AT ");
		stringSqlQuery.append(", cli.MAYOR_COL_9 punt_ROTACION_CT ");
		stringSqlQuery.append(", cli.MAYOR_COL_10 punt_ROE ");
		stringSqlQuery.append(", nvl(bc.BK12_DPD_PROM,-999) num_dias_mora_promedio ");
		stringSqlQuery.append(", nvl(bc.BK12_PCT_PROMT,-99) PORCEN_PAGOS_TIEMPO_IB ");
		stringSqlQuery.append(", nvl(bc.BK_12_INST,-999) NUMERO_INSTI_REPORTADAS ");
		stringSqlQuery.append(", nvl(bc.BK12_IND_QCRA,-99) PORCEN_PAGOS_TIEMPO_NB ");
		stringSqlQuery.append(", nvl(NULL,-999) aportaciones_infona ");
		stringSqlQuery.append(", nvl(NULL,-999) atrasados_infona ");
		stringSqlQuery.append(", nvl(dacec.Num_Empleados,1) NUMERO_EMPLEADOS ");
		stringSqlQuery.append(", nvl(NULL,-99) tasa_retencion_laboral ");
		stringSqlQuery.append(", nvl(edf.PASIVO_CIRCULANTE,0) PASIVO_CIRCULANTE ");
		stringSqlQuery.append(", nvl(edf.UTILIDAD_NETA,0) UTILIDAD_NETA ");
		stringSqlQuery.append(", nvl(edf.CAPITAL_CONTABLE,0) CAPITAL_CONTABLE ");
		stringSqlQuery.append(", nvl(edf.ACTIVO_TOTAL,0) ACTIVO_TOTAL_ANUAL ");
		stringSqlQuery.append(", nvl(edf.VENTAS_ANUALES,0) VENTAS_NETAS_TOTALES ");
		stringSqlQuery.append(", nvl(edf.VENTAS_ANUALES,0) INGRESOS_BRUTOS_ANUALES ");
		stringSqlQuery.append(", to_number(to_char(nvl(edf.FECHA_EDO_FINAN,cli.fecha_entrada),'yyyy')) ANIO_INGRESO_BRUTOS ");
		stringSqlQuery.append(", case when nvl(edf.ACTIVO_TOTAL,0) <> 0 then nvl(edf.VENTAS_ANUALIZADAS,0)/nvl(edf.ACTIVO_CIRCULANTE,0) else 0 end ROTACION_ACTIVOS_TOTALES ");
		stringSqlQuery.append(", nvl(edf.ACTIVO_CIRCULANTE,0) ACTIVO_CIRCULANTE ");
		stringSqlQuery.append(", case when (nvl(edf.ACTIVO_CIRCULANTE,0) - nvl(edf.PASIVO_CIRCULANTE,0)) <> 0 then nvl(edf.VENTAS_ANUALIZADAS,0)/(nvl(edf.ACTIVO_CIRCULANTE,0) - nvl(edf.PASIVO_CIRCULANTE,0)) else -999 end ROTACION_CAPITAL_TRABAJO ");
		stringSqlQuery.append(", case when nvl(edf.CAPITAL_CONTABLE,0) <> 0 then edf.UTILIDAD_NETA/edf.CAPITAL_CONTABLE else -999 end RENDIMIENTO_SOBRE_CAPITAL ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_11,57) punt_EST_ECONOMICA ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_12,17) punt_INTENSIDAD ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_13,28) punt_PROVEEDORES ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_14,37) punt_CLIENTES ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_15,24) punt_EDOS_FINANC ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_16,54) punt_NUMERO_AGENCIAS ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_17,41) punt_INDEPENDENCIA ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_18,60) punt_ESTRUCTURA_ORG ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_19,55) punt_COMPOSICION ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_20,46) punt_LIQUIDEZ ");
		stringSqlQuery.append(", nvl(cli.MAYOR_COL_21,49) punt_RAZON_UAFIR ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("    select vcp.id_persona , vcp.tp ");
		stringSqlQuery.append("    , max(case when op.id_estatus_cartera = 2 then 1 else 0 end) credito_en_vencido ");
		stringSqlQuery.append("    , max(po.fecha_entrada) fecha_entrada ");
		stringSqlQuery.append("    , max(CASE WHEN vcp.tp = 1 THEN decode(nvl(f.actividad_empresarial,1),2,1,3) else 2 END) tipo_persona");
		
		stringSqlQuery.append("    , max( ec.cve_atrasos) cve_atrasos ");
		stringSqlQuery.append("    , max( ecpi.pi ) pi ");
		stringSqlQuery.append("    , max( ecpi.puntaje_total ) puntaje_total ");		
		stringSqlQuery.append("    , max( ecpi.puntaje_cuantitativo ) puntaje_cuantitativo ");
		stringSqlQuery.append("    , max( ecpi.puntaje_cualitativo ) puntaje_cualitativo ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_1 ) MAYOR_COL_1 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_2 ) MAYOR_COL_2 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_3 ) MAYOR_COL_3 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_4 ) MAYOR_COL_4 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_5 ) MAYOR_COL_5 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_6 ) MAYOR_COL_6 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_7 ) MAYOR_COL_7 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_8 ) MAYOR_COL_8 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_9 ) MAYOR_COL_9 ");
		
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_10 ) MAYOR_COL_10 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_11 ) MAYOR_COL_11 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_12 ) MAYOR_COL_12 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_13 ) MAYOR_COL_13 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_14 ) MAYOR_COL_14 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_15 ) MAYOR_COL_15 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_16 ) MAYOR_COL_16 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_17 ) MAYOR_COL_17 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_18 ) MAYOR_COL_18 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_19 ) MAYOR_COL_19 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_20 ) MAYOR_COL_20 ");
		stringSqlQuery.append("    , max( ecpi.MAYOR_COL_21 ) MAYOR_COL_21 ");
		stringSqlQuery.append("    , max( cce.CLAVE_ALFA ) CLAVE_ALFA ");
		stringSqlQuery.append("    , max( cce.CVE_CLASIFICACION ) CVE_CLASIFICACION ");
		
		
		stringSqlQuery.append("    from operaciones op ");
		stringSqlQuery.append("    inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("    inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.id_pros_oper  ");
		stringSqlQuery.append("	   left join FMATF_T_EPRC_COMERCIAL ec on op.id_oper = ec.id_oper and ec.id_periodo = :periodo ");
		stringSqlQuery.append("    left join FMATF_T_EPRC_COMERCIAL_PI ecpi on ec.id_pi = ecpi.id_pi ");
		stringSqlQuery.append("	   left join FMATF_T_CAT_CLASIF_ENTIDADES cce on ec.CVE_CLASIFICACION = cce.CVE_CLASIFICACION ");		
		stringSqlQuery.append("    left join fisicas f on vcp.id_persona =  f.id_persona and vcp.tp = 1  ");
		stringSqlQuery.append("    left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("    where op.id_tipo_cartera = 2 and op.id_propietario = 1 and trunc(op.fecha_activacion) <= vfpc.fecha_fin ");
		stringSqlQuery.append("    group by vcp.id_persona , vcp.tp     ");
		stringSqlQuery.append(") cli  ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("    select e.id_persona, e.tipo_persona  ");
		stringSqlQuery.append("      , e.FECHA_EDO_FINAN  ");
		stringSqlQuery.append("      , e.AUDITADOS  ");
		stringSqlQuery.append("      , e.VENTAS_ANUALES  ");
		stringSqlQuery.append("      , e.UTILIDAD_OPERATIVA  ");
		stringSqlQuery.append("      , e.GASTOS_FINANCIEROS  ");
		stringSqlQuery.append("      , e.UTILIDAD_NETA  ");
		stringSqlQuery.append("      , e.ACTIVO_TOTAL  ");
		stringSqlQuery.append("      , e.ACTIVO_CIRCULANTE  ");
		stringSqlQuery.append("      , e.PASIVO_TOTAL  ");
		stringSqlQuery.append("      , e.PASIVO_CIRCULANTE  ");
		stringSqlQuery.append("      , e.CAPITAL_CONTABLE         ");
		stringSqlQuery.append("      , case when e.FECHA_EDO_FINAN is not null then (nvl(e.VENTAS_ANUALES,0)*12) / EXTRACT(month FROM e.FECHA_EDO_FINAN) else nvl(e.VENTAS_ANUALES,0) end VENTAS_ANUALIZADAS ");
		stringSqlQuery.append("    from (       ");
		stringSqlQuery.append("           select ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append("            , min(ef.FECHA_EDO_FINAN) keep (dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN  ");
		stringSqlQuery.append("            , min(ea.valor) keep (dense_rank last order by ef.id_periodo) AUDITADOS  ");
		stringSqlQuery.append("            , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES  ");
		stringSqlQuery.append("            , min(ef.UTILIDAD_OPERATIVA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_OPERATIVA  ");
		stringSqlQuery.append("            , min(ef.GASTOS_FINANCIEROS) keep (dense_rank last order by ef.id_periodo) GASTOS_FINANCIEROS  ");
		stringSqlQuery.append("            , min(ef.UTIILIDAD_NETA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_NETA  ");
		stringSqlQuery.append("            , min(ef.ACTIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) ACTIVO_TOTAL  ");
		stringSqlQuery.append("            , min(ef.ACTIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) ACTIVO_CIRCULANTE  ");
		stringSqlQuery.append("            , min(ef.PASIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) PASIVO_TOTAL  ");
		stringSqlQuery.append("            , min(ef.PASIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) PASIVO_CIRCULANTE  ");
		stringSqlQuery.append("            , min(ef.CAPITAL_CONTABLE) keep (dense_rank last order by ef.id_periodo) CAPITAL_CONTABLE  ");
		stringSqlQuery.append("           from fmatf_t_edos_financieros ef   ");
		stringSqlQuery.append("           left join EEFF_Auditados ea on ef.auditados = ea.clave  ");
		stringSqlQuery.append("           where ef.id_periodo <= :periodo  ");
		stringSqlQuery.append("           group by  ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append("     ) e ");
		stringSqlQuery.append(") edf on cli.id_persona = edf.id_persona and cli.tp = edf.tipo_persona ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select last_day(mcv.fecha_cotizacion) fecha_ult_cot ");
		stringSqlQuery.append("    , max(mcv.valor) keep (dense_rank last order by mcv.fecha_cotizacion) valor  ");
		stringSqlQuery.append("    from fmatf_t_mercado_cambi_val mcv  ");
		stringSqlQuery.append("    where mcv.id_indicador = 3  ");
		stringSqlQuery.append("    group by last_day(mcv.fecha_cotizacion) ");
		stringSqlQuery.append(") udi on vfpc.fecha_fin = udi.fecha_ult_cot ");		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("		 select buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append("		 , min(buro.FECHA_CONSULTA) keep (dense_rank last order by buro.id_periodo) FECHA_CONSULTA ");
		stringSqlQuery.append("		 , min(buro.BK12_CLEAN) keep (dense_rank last order by buro.id_periodo) BK12_CLEAN ");
		stringSqlQuery.append("		 , min(buro.BK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) BK12_NUM_CRED ");
		stringSqlQuery.append("		 , min(buro.BK12_NUM_TC_ACT) keep (dense_rank last order by buro.id_periodo) BK12_NUM_TC_ACT ");
		stringSqlQuery.append("		 , min(buro.NBK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) NBK12_NUM_CRED ");
		stringSqlQuery.append("		 , min(buro.BK12_NUM_EXP_PAIDONTIME) keep (dense_rank last order by buro.id_periodo) BK12_NUM_EXP_PAIDONTIME ");
		stringSqlQuery.append("		 , min(buro.BK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_PROMT ");
		stringSqlQuery.append("		 , min(buro.NBK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_PROMT ");
		stringSqlQuery.append("		 , min(buro.BK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_SAT ");
		stringSqlQuery.append("		 , min(buro.NBK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_SAT ");
		stringSqlQuery.append("		 , min(buro.BK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) BK24_PCT_60PLUS ");
		stringSqlQuery.append("		 , min(buro.NBK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) NBK24_PCT_60PLUS ");
		stringSqlQuery.append("		 , min(buro.NBK12_COMM_PCT_PLUS) keep (dense_rank last order by buro.id_periodo) NBK12_COMM_PCT_PLUS ");
		stringSqlQuery.append("		 , min(buro.BK12_PCT_90PLUS) keep (dense_rank last order by buro.id_periodo) BK12_PCT_90PLUS ");
		stringSqlQuery.append("		 , min(buro.BK12_DPD_PROM) keep (dense_rank last order by buro.id_periodo) BK12_DPD_PROM ");
		stringSqlQuery.append("		 , min(buro.BK12_IND_QCRA) keep (dense_rank last order by buro.id_periodo) BK12_IND_QCRA ");
		stringSqlQuery.append("		 , min(buro.BK12_MAX_CREDIT_AMT) keep (dense_rank last order by buro.id_periodo) BK12_MAX_CREDIT_AMT ");
		stringSqlQuery.append("		 , min(buro.MONTHS_ON_FILE_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_ON_FILE_BANKING ");
		stringSqlQuery.append("		 , min(buro.MONTHS_SINCE_LAST_OPEN_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_SINCE_LAST_OPEN_BANKING ");
		stringSqlQuery.append("		 , min(buro.BK_IND_PMOR) keep (dense_rank last order by buro.id_periodo) BK_IND_PMOR ");
		stringSqlQuery.append("		 , min(buro.BK24_IND_EXP) keep (dense_rank last order by buro.id_periodo) BK24_IND_EXP ");
		stringSqlQuery.append("		 , min(buro.BK_12_INST) keep (dense_rank last order by buro.id_periodo) BK_12_INST ");
		stringSqlQuery.append("		 , min(buro.BK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_TOT ");
		stringSqlQuery.append("		 , min(buro.BK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_CP ");
		stringSqlQuery.append("		 , min(buro.NBK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_TOT ");
		stringSqlQuery.append("		 , min(buro.NBK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_CP ");
		stringSqlQuery.append("		 , min(buro.DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT ");
		stringSqlQuery.append("		 , min(buro.DEUDA_TOT_CP) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT_CP ");
		stringSqlQuery.append("		 from fmatf_t_califica_buro buro  ");
		stringSqlQuery.append("		 where buro.id_periodo <= :periodo ");
		stringSqlQuery.append("		 group by  buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append(" ) bc on cli.id_persona = bc.id_persona and cli.tp = bc.tipo_persona ");
		stringSqlQuery.append(" LEFT JOIN ( ");
		stringSqlQuery.append("      SELECT p.id_persona, p.tipo_persona  ");
		stringSqlQuery.append("      , min(iem.num_empleados) keep (dense_rank last order by op.fecha_activacion) Num_Empleados  ");
		stringSqlQuery.append("      , max(ba.fecha_autenticacion) keep (dense_rank last order by op.fecha_activacion) fecha_consulta_buro        ");
		stringSqlQuery.append("      FROM prospecto p   ");
		stringSqlQuery.append("      inner join prospecto_operaciones po on p.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25)  ");
		stringSqlQuery.append("      inner join operaciones op on p.id_pros_oper = op.id_pros_oper and op.id_tipo_cartera = 2 and op.id_propietario = 1  ");
		stringSqlQuery.append("      left JOIN inf_economica_moral iem ON p.id_accesorio = iem.id_iem and p.tipo_accesorio = 15 and p.tipo_persona = 2 ");
		stringSqlQuery.append("      left JOIN buros_autenticados ba on p.id_accesorio = ba.id_autenticacion and p.tipo_accesorio = 11 and p.tipo_persona = 1  ");
		stringSqlQuery.append("      left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo       ");
		stringSqlQuery.append("      where p.tipo_accesorio in (15,11) AND p.id_rol = 1 AND p.status_activo = 'S'  ");
		stringSqlQuery.append("      and trunc(op.fecha_activacion) <= vfpc.fecha_fin  ");
		stringSqlQuery.append("      group by p.id_persona, p.tipo_persona  ");
		stringSqlQuery.append(") dacec ON cli.id_persona = dacec.id_persona and cli.tp = dacec.tipo_persona  ");
		stringSqlQuery.append("where (nvl(edf.VENTAS_ANUALES,0)/udi.valor) > 14000000 ");
		stringSqlQuery.append("order by  cli.id_persona  ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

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
		query.addEntity(SqlReporte0470.class);
	}

}
