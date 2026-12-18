package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0465;

/**
 * 
 * @author amarroquin
 *
 */

public class Reporte0465SqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte0465SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 465 clave_Formulario ");
		stringSqlQuery.append(", rownum numero_Secuencia ");
		stringSqlQuery.append(",  cli.id_persona || decode(cli.tp,1,'F','M') ID_CREDITO_ASIGNADO ");
		stringSqlQuery.append(", cli.cve_atrasos indicador_atrasos ");
		stringSqlQuery.append(", nvl(cli.pi,0) * 100 pi");
		stringSqlQuery.append(", cli.puntaje_total ");
		stringSqlQuery.append(", cli.puntaje_cuantitativo ");
		stringSqlQuery.append(", 700 credito_Reportado_Sic ");
		stringSqlQuery.append(", 1 hit_sic ");
		stringSqlQuery.append(", nvl(TO_CHAR(case when cli.tp = 1 then dacec.fecha_consulta_buro else bc.FECHA_CONSULTA end, 'YYYYMM'),0) fecha_consulta_sic "); 
		stringSqlQuery.append(", TO_CHAR(nvl(edf.FECHA_EDO_FINAN, cli.fecha_entrada), 'YYYYMM') fecha_edos_finan ");
		stringSqlQuery.append(", nvl(null,0) meses_trans_pi_100 "); // PENDIENTE
		stringSqlQuery.append(", case when cli.credito_en_vencido = 1 then 10 else 0 end ident_cart_vencida "); 
		stringSqlQuery.append(", 1 lugar_radica ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_1,decode(cli.cve_atrasos,1,53,49)) punt_antiguedad ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_2,decode(cli.cve_atrasos,1,53,49)) punt_quitas ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_3,decode(cli.cve_atrasos,1,52,49)) punt_pct_pagos_atiempo_No_Ban ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_4,decode(cli.cve_atrasos,1,55,0)) punt_pct_pagos_entidades ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_5,decode(cli.cve_atrasos,1,53,0)) punt_creditos_abiertos ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_6,decode(cli.cve_atrasos,1,53,0)) punt_monto_max_cred ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_7,decode(cli.cve_atrasos,1,58,0)) punt_numero_meses ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_8,decode(cli.cve_atrasos,1,53,0)) punt_pct_pagos_instit_60 ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_9,decode(cli.cve_atrasos,1,0,49)) punt_pct_pagos_instit_29 ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_10,decode(cli.cve_atrasos,1,0,49)) punt_pct_pagos_instit_90 ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_11,decode(cli.cve_atrasos,1,0,49)) punt_Dias_Mora_Promedio ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_12,decode(cli.cve_atrasos,1,0,49)) punt_num_pagos_atiempo ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_13,decode(cli.cve_atrasos,1,48,0)) punt_aportaciones_infona ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_14,decode(cli.cve_atrasos,1,53,49)) punt_atrasados_infona ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_15,decode(cli.cve_atrasos,1,53,49)) punt_tasa_retencion_laboral ");
		stringSqlQuery.append(", nvl(cli.MENOR_COL_16,decode(cli.cve_atrasos,1,0,null)) punt_indicador_pm ");
		stringSqlQuery.append(", cli.MENOR_COL_17 punt_procesos_originacion "); //Columna 32 No tiene clave para sin informacion 
		stringSqlQuery.append(", nvl(bc.MONTHS_ON_FILE_BANKING,-999) antiguedad_sociedad ");
		stringSqlQuery.append(", nvl(bc.BK12_IND_QCRA,-99) pct_pagos_atiempo_No_Ban ");
		stringSqlQuery.append(", nvl(bc.NBK12_COMM_PCT_PLUS,-99) pct_pagos_entidades_comer ");
		stringSqlQuery.append(", nvl(bc.BK12_NUM_CRED,-999) credits_abier_instit_Finan ");
		stringSqlQuery.append(", nvl(bc.BK12_MAX_CREDIT_AMT,-999) monto_max_cred_Inst_Finan ");
		stringSqlQuery.append(", nvl(bc.MONTHS_SINCE_LAST_OPEN_BANKING,-999) num_meses_ult_cred ");
		stringSqlQuery.append(", nvl(bc.BK24_PCT_60PLUS,-99) pct_pagos_instit_60 ");
		stringSqlQuery.append(", nvl(bc.BK12_PCT_SAT,-99) pct_pagos_instit_29 ");
		stringSqlQuery.append(", nvl(bc.BK12_PCT_90PLUS,-99) pct_pagos_instit_90 ");
		stringSqlQuery.append(", nvl(bc.BK12_DPD_PROM,-999) num_dias_mora_promedio ");
		stringSqlQuery.append(", nvl(bc.BK12_NUM_EXP_PAIDONTIME,-999) num_pagos_atiempo  ");
		stringSqlQuery.append(", nvl(null,-999) aportaciones_infona ");
		stringSqlQuery.append(", nvl(null,-999) atrasados_infona ");
		stringSqlQuery.append(", nvl(dacec.Num_Empleados,1) numero_empleados ");
		stringSqlQuery.append(", nvl(null,-99)  tasa_retencion_laboral ");
		stringSqlQuery.append(", nvl(bc.BK_IND_PMOR,decode(cli.tipo_persona,2,1,0)) indic_morales_fideicomiso ");
		stringSqlQuery.append(", edf.VENTAS_ANUALES ventas_netas_totales ");
		stringSqlQuery.append(", edf.VENTAS_ANUALES ingresos_brutos_anuales ");
		stringSqlQuery.append(", to_number(to_char(nvl(edf.FECHA_EDO_FINAN,cli.fecha_entrada),'yyyy')) anio_ingreso_brutos ");
		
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
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_1 ) MENOR_COL_1 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_2 ) MENOR_COL_2 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_3 ) MENOR_COL_3 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_4 ) MENOR_COL_4 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_5 ) MENOR_COL_5 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_6 ) MENOR_COL_6 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_7 ) MENOR_COL_7 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_8 ) MENOR_COL_8 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_9 ) MENOR_COL_9 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_10 ) MENOR_COL_10 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_11 ) MENOR_COL_11 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_12 ) MENOR_COL_12 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_13 ) MENOR_COL_13 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_14 ) MENOR_COL_14 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_15 ) MENOR_COL_15 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_16 ) MENOR_COL_16 ");
		stringSqlQuery.append("    , max( ecpi.MENOR_COL_17 ) MENOR_COL_17 ");
		
		stringSqlQuery.append("    from operaciones op ");
		stringSqlQuery.append("    inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("    inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.id_pros_oper  ");
		stringSqlQuery.append("	   left join FMATF_T_EPRC_COMERCIAL ec on op.id_oper = ec.id_oper and ec.id_periodo = :periodo ");
		stringSqlQuery.append("    left join FMATF_T_EPRC_COMERCIAL_PI ecpi on ec.id_pi = ecpi.id_pi ");
		stringSqlQuery.append("    left join fisicas f on vcp.id_persona =  f.id_persona and vcp.tp = 1  ");
		stringSqlQuery.append("    left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("    where op.id_tipo_cartera = 2 and op.id_propietario = 1 and trunc(op.fecha_activacion) <= vfpc.fecha_fin ");
//		stringSqlQuery.append("    group by op.id_oper, vcp.id_persona , vcp.tp     ");
		stringSqlQuery.append("    group by vcp.id_persona , vcp.tp     ");
		stringSqlQuery.append(") cli  ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("     select ef.id_persona, ef.tipo_persona ");
		stringSqlQuery.append("     , min(ef.FECHA_EDO_FINAN) keep (dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN ");
		stringSqlQuery.append("     , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");
		stringSqlQuery.append("     from fmatf_t_edos_financieros ef  ");
		stringSqlQuery.append("     left join EEFF_Auditados ea on ef.auditados = ea.clave ");
		stringSqlQuery.append("     where ef.id_periodo <= :periodo ");
		stringSqlQuery.append("     group by  ef.id_persona, ef.tipo_persona      ");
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
		stringSqlQuery.append("		 where buro.id_periodo <= :periodo				 ");
		stringSqlQuery.append("		 group by  buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append(" ) bc on cli.id_persona = bc.id_persona and cli.tp = bc.tipo_persona ");
		stringSqlQuery.append(" LEFT JOIN (  ");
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
		stringSqlQuery.append(") dacec ON cli.id_persona = dacec.id_persona and cli.tp = dacec.tipo_persona   ");
		stringSqlQuery.append("where (nvl(edf.VENTAS_ANUALES,0)/udi.valor) <= 14000000 ");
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
		query.addEntity(SqlReporte0465.class);
	}

}
