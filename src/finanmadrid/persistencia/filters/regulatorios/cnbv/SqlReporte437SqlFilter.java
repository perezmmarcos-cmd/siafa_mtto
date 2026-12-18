package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte437;

/**
 * @author MCHAVEZ
 * @since 24/05/2024
 *
 */

public class SqlReporte437SqlFilter extends SqlFilter {
	
	private Long periodo;

	public SqlReporte437SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 437 REPORTE, ");
		stringSqlQuery.append("       vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("       TRIM(CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		stringSqlQuery.append("       else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) ");
		stringSqlQuery.append("       END) NOMBRE_ACREDITADO,        ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append("       TO_CHAR(eecpi.pi * 100,'fm9990.00000000') PROBABILIDAD_INCUMPLIMIENTO, ");
		stringSqlQuery.append("       eecpi.puntaje_total PUNTAJE_TOTAL, ");
		stringSqlQuery.append("       eecpi.puntaje_cuantitativo PUNTAJE_CUANTITATIVO, ");
		stringSqlQuery.append("       700 CRED_REPORTADO_SIC, ");
		stringSqlQuery.append("       1 SIC_REGRESO_REPORTE, ");
		stringSqlQuery.append("       TO_CHAR(bc.fecha_consulta,'YYYYMM') FECHA_CONSULTA_SIC, ");
		stringSqlQuery.append("       TO_CHAR(edf.FECHA_EDO_FINAN,'YYYYMM') FECHA_EDOS_FINANCIEROS,         ");
		stringSqlQuery.append("       0 MESES_TRANS_PI_100, ");
		stringSqlQuery.append("       0 IDENTIF_CARTERA_RIESGO, ");
		stringSqlQuery.append("       790 GTIA_LEY_GENERAL, ");
		stringSqlQuery.append("       1 LUGAR_DONDE_RADICA, ");
		stringSqlQuery.append("       4 ACREDITADO_DOM_EXTR, ");
		stringSqlQuery.append("       CASE WHEN edf.scian = 11 THEN 1 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (21,22,23) THEN 2 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (31,32,33) THEN 3 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (43,46) THEN 4 ELSE 5 END END END END SCIAN, ");
		stringSqlQuery.append("       eecpi.menor_col_1 PUNTAJE_PCT_PAGOS_B, ");
		stringSqlQuery.append("       eecpi.menor_col_2 PUNTAJE_PCT_PAGOS_NB, ");
		stringSqlQuery.append("       eecpi.menor_col_3 PUNTAJE_PRES_QUITAS, ");
		stringSqlQuery.append("       eecpi.menor_col_4 PUNTAJE_MAX_DA, ");
		stringSqlQuery.append("       eecpi.menor_col_5 PUNTAJE_PROM_MORAS, ");
		stringSqlQuery.append("       CASE WHEN bc.BK12_PCT_PROMT is null THEN -99 ELSE bc.BK12_PCT_PROMT * 100 END PCT_PAGOS_BAN, ");
		stringSqlQuery.append("       CASE WHEN bc.NBK12_PCT_PROMT is null THEN -99 ELSE bc.NBK12_PCT_PROMT * 100 END PCT_PAGOS_NBAN, ");
		stringSqlQuery.append("       CASE WHEN bc.BK12_IND_QCRA is null THEN -999 ELSE bc.BK12_IND_QCRA END EXISTENCIA_QUITAS, ");
		stringSqlQuery.append("       0 MAX_NUM_DIAS_ATRASO, ");
		stringSqlQuery.append("       0 PROMEDIO_DIAS_MORA, ");
		stringSqlQuery.append("       TO_CHAR(edf.VENTAS_ANUALES,'fm9999999990.00') VENTAS_NETAS_ANUALES, ");
		stringSqlQuery.append("       1 INDICADOR_CREDITOS_CALIF ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   from (select op.id_oper ");
		stringSqlQuery.append("         from operaciones op ");
		stringSqlQuery.append("         INNER JOIN prospecto_operaciones poo ON op.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append("         and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("         inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("         LEFT JOIN fisicas fis ON vcp.id_persona = fis.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("         left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo ");
		stringSqlQuery.append("         where op.id_propietario = 1 and op.id_tipo_cartera = 2 ");
		stringSqlQuery.append("         and trunc(op.fecha_activacion) <= cpc.fecha_fin ");
		stringSqlQuery.append("         and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1)) ");
		stringSqlQuery.append("         union ");
		stringSqlQuery.append("         select r443.id_oper ");
		stringSqlQuery.append("         from fmatf_t_443 r443 ");
		stringSqlQuery.append("         where r443.id_periodo = :periodo - 1 and r443.respons_total_final_per > 0 ");
		stringSqlQuery.append("         and r443.id_propietario = 1) u   ");
		stringSqlQuery.append(" inner join operaciones ope on u.id_oper = ope.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append(" and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append(" inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on ope.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" left join condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion  ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial eec on eec.id_oper = ope.id_oper and eec.id_periodo = :periodo ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial_Pi eecpi on eecpi.id_pi = eec.id_pi ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial_sp eecsp on eecsp.id_oper = eec.id_oper and eecsp.id_periodo = :periodo ");
		stringSqlQuery.append(" inner join fmatf_t_calificacion_cartera ccar on ccar.id_oper =ope.id_oper and ccar.id_periodo = :periodo ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append("    select ef.id_persona, ef.tipo_persona   ");
		stringSqlQuery.append("           , min(ef.FECHA_EDO_FINAN) keep (dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN   ");
		stringSqlQuery.append("           , min(ef.SCIAN) keep (dense_rank last order by ef.id_periodo) SCIAN ");
		stringSqlQuery.append("           , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES      ");
		stringSqlQuery.append("    from fmatf_t_edos_financieros ef    ");
		stringSqlQuery.append("    left join EEFF_Auditados ea on ef.auditados = ea.clave   ");
		stringSqlQuery.append("    where ef.id_periodo <= :periodo ");
		stringSqlQuery.append("    group by  ef.id_persona, ef.tipo_persona   ");
		stringSqlQuery.append(" ) edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona   ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append("         select buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append("         , min(buro.fecha_consulta) keep (dense_rank last order by buro.id_periodo) FECHA_CONSULTA   ");
		stringSqlQuery.append("         , min(buro.BK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_PROMT   ");
		stringSqlQuery.append("         , min(buro.NBK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_PROMT   ");
		stringSqlQuery.append("         , min(buro.BK12_IND_QCRA) keep (dense_rank last order by buro.id_periodo) BK12_IND_QCRA   ");
		stringSqlQuery.append("         from fmatf_t_califica_buro buro    ");
		stringSqlQuery.append("         where buro.id_periodo <= :periodo ");
		stringSqlQuery.append("         group by  buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append("    ) bc on vcp.id_persona = bc.id_persona and vcp.tp = bc.tipo_persona   ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where ope.id_propietario = 1 and ope.id_tipo_cartera = 2 and eec.cve_clasificacion = 1 ");
		stringSqlQuery.append(" group by                  ");
		stringSqlQuery.append("       vcp.id_persona || decode(vcp.tp, 1, 'F', 'M'), ");
		stringSqlQuery.append("       TRIM(CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		stringSqlQuery.append("       else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END),        ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc, ");
		stringSqlQuery.append("       TO_CHAR(eecpi.pi * 100,'fm9990.00000000'), ");
		stringSqlQuery.append("       eecpi.puntaje_total, ");
		stringSqlQuery.append("       eecpi.puntaje_cuantitativo, ");
		stringSqlQuery.append("       TO_CHAR(bc.fecha_consulta,'YYYYMM'), ");
		stringSqlQuery.append("       TO_CHAR(edf.FECHA_EDO_FINAN,'YYYYMM'),   ");      
		stringSqlQuery.append("       CASE WHEN edf.scian = 11 THEN 1 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (21,22,23) THEN 2 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (31,32,33) THEN 3 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (43,46) THEN 4 ELSE 5 END END END END, ");
		stringSqlQuery.append("       eecpi.menor_col_1, ");
		stringSqlQuery.append("       eecpi.menor_col_2, ");
		stringSqlQuery.append("       eecpi.menor_col_3, ");
		stringSqlQuery.append("       eecpi.menor_col_4, ");
		stringSqlQuery.append("       eecpi.menor_col_5, ");
		stringSqlQuery.append("       CASE WHEN bc.BK12_PCT_PROMT is null THEN -99 ELSE bc.BK12_PCT_PROMT * 100 END, ");
		stringSqlQuery.append("       CASE WHEN bc.NBK12_PCT_PROMT is null THEN -99 ELSE bc.NBK12_PCT_PROMT * 100 END, ");
		stringSqlQuery.append("       CASE WHEN bc.BK12_IND_QCRA is null THEN -999 ELSE bc.BK12_IND_QCRA END, ");
		stringSqlQuery.append("       TO_CHAR(edf.VENTAS_ANUALES,'fm9999999990.00') ");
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
		query.addEntity(SqlReporte437.class);
	}

}
