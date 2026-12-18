package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte433;

/**
 * 
 * @author MCHAVEZ
 * @since 22/05/2024
 */

public class SqlReporte433SqlFilter extends SqlFilter {
	
	private Long periodo;
	private String fechaFin;

	public SqlReporte433SqlFilter(Long periodo, String fechaFin) {
		super();
		this.periodo = periodo;
		this.fechaFin = fechaFin;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  select 433 REPORTE, ");
		stringSqlQuery.append("       rownum NUMERO_SECUENCIA, ");
		stringSqlQuery.append("       vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("       CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		stringSqlQuery.append("       else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) ");
		stringSqlQuery.append("       END NOMBRE_ACREDITADO,        ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append("       trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then ");
		stringSqlQuery.append("       lpad(to_char(ope.consecutivo_cnbv), 3, '0') ");
		stringSqlQuery.append("       else to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIGNADO, ");
		stringSqlQuery.append("       1 NUM_DISPOSICION,  ");
		stringSqlQuery.append("       cbr.sdo_cartera_tot_cierre SALDO_INSOLUTO_FINAL_PERIODO,  ");
		stringSqlQuery.append("       CASE WHEN dria.meses_atraso = 0 THEN '101812509176' ELSE  ");
		stringSqlQuery.append("       CASE WHEN dria.meses_atraso between 1 and 3 THEN '101811908164' ELSE '101815508300' END END CLASIFICACION_CONTABLE,  ");
		stringSqlQuery.append("       0 CLAS_CRED_ENT_FED_MUN, ");
		stringSqlQuery.append("       0 INDICADOR_DEUDA, ");
		stringSqlQuery.append("       0 IDENTF_PORTAFOLIO_PP, ");
		stringSqlQuery.append("       0 IDENTF_PORTAFOLIO_PM, ");
		stringSqlQuery.append("       nvl(dria.dias_atraso, 0) NUM_DIAS_ATRASO, ");
		stringSqlQuery.append("       eec.etapa_actual ETAPA, ");
		stringSqlQuery.append("       0 PERDIDA_ESPERADA_CRED_REST, ");
		stringSqlQuery.append("       TO_CHAR(eec.monto_reserva,'fm9999999990.00') IMPORTE_RESERVA_ANTERIOR, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm9999999990.00') RESERVAS_GARANTE,  ");
		stringSqlQuery.append("       TO_CHAR(eec.monto_reserva,'fm9999999990.00') RESERVAS_ACREDITADO, ");
		stringSqlQuery.append("       CASE WHEN eec.etapa_actual = 3 THEN TO_CHAR(eec.monto_reserva,'fm9999999990.00') ELSE TO_CHAR(0,'fm9999999990.00') END RESERVAS_LIFETIME, ");
		stringSqlQuery.append("       TO_CHAR(eec.monto_reserva,'fm9999999990.00') RESERVAS_TOTALES, ");
		stringSqlQuery.append("       CASE WHEN eec.monto_reserva > ecc_a.mont_ant THEN TO_CHAR(eec.monto_reserva - ecc_a.mont_ant,'fm9999999990.00') ELSE TO_CHAR(0,'fm9999999990.00') END INCREMENTO_RESERVA, ");
		stringSqlQuery.append("       CASE WHEN eec.monto_reserva < ecc_a.mont_ant THEN TO_CHAR(ecc_a.mont_ant - eec.monto_reserva,'fm9999999990.00') ELSE TO_CHAR(0,'fm9999999990.00') END DECREMENTO_RESERVA, ");
		stringSqlQuery.append("       eecpi.pi * 100 PI, ");
		stringSqlQuery.append("       0 PI_GARANTE, ");
		stringSqlQuery.append("       eecpi.pi * 100 PI_ACREDITADO, ");
		stringSqlQuery.append("       eecsp.sp_ajustada SP_TOTAL, ");
		stringSqlQuery.append("       0 SP_GARANTE, ");
		stringSqlQuery.append("       eecsp.sp_ajustada SP_ACREDITADO, ");
		stringSqlQuery.append("       TO_CHAR(eecsp.ei,'fm9999999990.00') EI_TOTAL, ");
		stringSqlQuery.append("       0 EI_GARANTE, ");
		stringSqlQuery.append("       TO_CHAR(eecsp.ei,'fm9999999990.00') EI_ACREDITADO, ");
		stringSqlQuery.append("       cta.tasa_base TASA, ");
		stringSqlQuery.append("       cot.plazo PLAZO, ");
		//stringSqlQuery.append("       0 PLAZO_REMANENTE,  ");
		
		stringSqlQuery.append(" 	  CASE WHEN ((add_months(add_months(a.FECHA_FIN+1,-1),cot.plazo) - TO_DATE(:fechaFin,'dd/mm/yyyy'))/365.25)*12 < 1 THEN TO_CHAR(1,'fm9999999990.0000')  ");
		stringSqlQuery.append(" 	  ELSE TO_CHAR(ROUND(((add_months(add_months(a.FECHA_FIN+1,-1),cot.plazo) - TO_DATE(:fechaFin,'dd/mm/yyyy'))/365.25)*12,5),'fm9999999990.0000') END PLAZO_REMANENTE, ");		
		
		stringSqlQuery.append("       0 HIPOTESIS_PRESUNCION, ");
		stringSqlQuery.append("       2 CRED_ASIG_PORC_RES, ");
		stringSqlQuery.append("       2 CRED_APL_SUST_PI_CALC_RES, ");
		stringSqlQuery.append("       0 MESES_DESP_100_SP, ");
		stringSqlQuery.append("       REPLACE(ccar.calificacion_cartera,'-') GRADO_RIESGO, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm9999999990.00') RESERVAS_ADICIONALES, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm9999999990.00') RESERVAS_ADIC_CONST, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm9999999990.00') RESERVAS_ADIC_DECONST, ");
		stringSqlQuery.append("       0 SEGMENTO_MET_INT, ");
		stringSqlQuery.append("       0 NOMB_SIST_CAL_MET, ");
		stringSqlQuery.append("       1 IND_MET_INT, ");
		stringSqlQuery.append("       0 CALIF_SCORE_MET_INT,  ");
		stringSqlQuery.append("       0 ETAPA_DET_MET_INT, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm9999999990.00') RESERVAS_MET_INT_12, ");
		stringSqlQuery.append("       0 RESERVAS_MET_INT_LT,  ");
		stringSqlQuery.append("       0 RESERVAS_TOT_MET_INT,  ");
		stringSqlQuery.append("       0 PI_MET_INT,  ");
		stringSqlQuery.append("       0 SP_MET_INT,  ");
		stringSqlQuery.append("       0 EI_MET_INT, ");
		stringSqlQuery.append("       0 FACT_COBV_CRED, ");
		stringSqlQuery.append("       0 TASA_DESC_MET_INT,  ");
		stringSqlQuery.append("       0 TASA_INT_MET_INT,  ");
		stringSqlQuery.append("       0 TASA_PREP_ANUAL_MET_INT,  ");
		stringSqlQuery.append("       0 PLAZO_VC_MET_INT,  ");
		stringSqlQuery.append("       0 PLAZO_ORIG_MET_INT,  ");
		stringSqlQuery.append("       0 PLAZO_REMN_MET_INT,  ");
		stringSqlQuery.append("       0 HIPOTESIS_PRES_REF, ");
		stringSqlQuery.append("       0 MITIGANTE, ");
		stringSqlQuery.append("       60 GRUPO_RIESGO, "); 
		stringSqlQuery.append("       100 FACTOR_CONV_RIESGO_CRED,  ");
		stringSqlQuery.append("       0 EXP_AJUSTADA_MIT,  ");
		stringSqlQuery.append("       eecsp.ei EXPOSICION_NETAS_RESERVAS,  ");
		stringSqlQuery.append("       0 TABLA_ADEUDO, ");
		stringSqlQuery.append("       0 GRADO_RIESGO_MET_ESTAND,  ");
		stringSqlQuery.append("       0 ESCALA_CALIFICACION,  ");
		stringSqlQuery.append("       0 AGENCIA_CALIFICADORA,  ");
		stringSqlQuery.append("       0 CALIFICACION,  ");
		stringSqlQuery.append("       0 PONDERACION_RIESGO,  ");
		stringSqlQuery.append("       0 REQ_CAPITAL_CRED_DISP,  ");
		stringSqlQuery.append("       0 SEGMENTO, ");
		stringSqlQuery.append("       0 NOMBRE_SISTEMA_CALIF,  "); //'NO APLICA'
		stringSqlQuery.append("       0 ENFOQUE,  ");
		stringSqlQuery.append("       1 INDICADOR_MODELO,  ");
		stringSqlQuery.append("       eecpi.puntaje_total CALIFICACION_SCORE,  ");
		stringSqlQuery.append("       0 PI_MOD_INT,  ");
		stringSqlQuery.append("       0 SP_MOD_INT,  ");
		stringSqlQuery.append("       0 EI_MOD_INT, ");
		stringSqlQuery.append("       0 VENCIMIENTO, ");
		stringSqlQuery.append("       0 CORRELACION,  ");
		stringSqlQuery.append("       0 PONDERACION_REQ_CAP_RIES_CRED, ");
		stringSqlQuery.append("       0 REQ_CAPITAL_CRED_DISP_MOD_INT, ");
		stringSqlQuery.append("       0 PORC_PISO_MOD_INT ");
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
		stringSqlQuery.append(" inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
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
		
		stringSqlQuery.append(" left join amortizaciones a on u.id_oper = a.id_oper and a.numero_recibo = 1 ");		
		
		stringSqlQuery.append(" left join (SELECT opers.numero_contrato, ");
		stringSqlQuery.append("            ria.fecha_vencimiento_pago, ");
		stringSqlQuery.append("            ria.meses_atraso, ");
		stringSqlQuery.append("            CASE WHEN ria.meses_atraso = 0 THEN 0 ELSE ");
		stringSqlQuery.append("            to_date(:fechaFin, 'dd/MM/yyyy') - ria.fecha_vencimiento_pago + 1 END dias_atraso, ");
		stringSqlQuery.append("            tc.descripcion tipo_cartera ");
		stringSqlQuery.append("            from operaciones opers ");
		stringSqlQuery.append("            inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append("            inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera ");
		stringSqlQuery.append("            left outer join (SELECT a.id_oper, ");
		stringSqlQuery.append("                             max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro, ");
		stringSqlQuery.append("                             min(case when ROUND(NVL(cobros_a.importe, 0), 2) < ");
		stringSqlQuery.append("                                 ROUND(NVL(a.amortizacion, 0) + NVL(a.interes, 0) + ");
		stringSqlQuery.append("                                 NVL(a.iva, 0) + NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append("                                 MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), 1), ");
		stringSqlQuery.append("                                 a.fecha_fin) > 0 then a.fecha_fin else ");
		stringSqlQuery.append("                                 add_months(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), -1) ");
		stringSqlQuery.append("                                 end) + 1 fecha_vencimiento_pago, ");
		stringSqlQuery.append("                             max(case when ROUND(NVL(cobros_a.importe, 0), 2) < ");
		stringSqlQuery.append("                                 ROUND(NVL(a.amortizacion, 0) + NVL(a.interes, 0) + ");
		stringSqlQuery.append("                                 NVL(a.iva, 0) + NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append("                                 MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), 1),a.fecha_fin) > 0 then ");
		stringSqlQuery.append("                                 MONTHS_BETWEEN(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), a.fecha_fin) ");
		stringSqlQuery.append("                                 else 0 end) meses_atraso, ");
		stringSqlQuery.append("                             max(CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN + 1, -1) ");
		stringSqlQuery.append("                                 END) fecha_inicio, ");
		stringSqlQuery.append("                             max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible, ");
		stringSqlQuery.append("                             max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial, ");
		stringSqlQuery.append("                             sum(a.amortizacion + a.interes + a.iva + a.extra) ppa ");
		stringSqlQuery.append("                             FROM amortizaciones a ");
		stringSqlQuery.append("                             LEFT OUTER JOIN (SELECT ca.id_oper, ");
		stringSqlQuery.append("                                                     ca.numero_recibo, ");
		stringSqlQuery.append("                                                     max(c.fecha_cobro) ultima_fecha_cobro, ");
		stringSqlQuery.append("                                                     SUM(NVL(ca.amortizacion, 0)) cobro_amort_capital, ");
		stringSqlQuery.append("                                                     SUM(NVL(ca.interes, 0)) cobro_amort_interes, ");
		stringSqlQuery.append("                                                     SUM(NVL(ca.iva, 0)) cobro_amort_iva, ");
		stringSqlQuery.append("                                                     SUM(NVL(ca.amortizacion, 0) + NVL(ca.interes, 0) + NVL(ca.iva, 0)) importe ");
		stringSqlQuery.append("                                              FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                                              inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                                              inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("                                              and trunc(c.fecha_cobro) <= to_date(:fechaFin,'dd/MM/yyyy') ");
		stringSqlQuery.append("                                              GROUP BY ca.id_oper, ");
		stringSqlQuery.append("                                                       ca.numero_recibo) cobros_a ON a.id_oper = cobros_a.id_oper ");
		stringSqlQuery.append("                                AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append("                                group by a.id_oper) ria on opers.id_oper = ria.id_oper)  ");
		stringSqlQuery.append("                                dria on ope.numero_contrato = dria.numero_contrato ");

		stringSqlQuery.append("   left join(select ecc_ant.id_oper, ");
		stringSqlQuery.append("             ecc_ant.monto_reserva mont_ant ");
		stringSqlQuery.append("		        from fmatf_t_eprc_comercial ecc_ant ");
		stringSqlQuery.append("             where ecc_ant.id_periodo = :periodo - 1) ecc_a on ecc_a.id_oper = u.id_oper ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   where ope.id_propietario = 1 and ope.id_tipo_cartera = 2 ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameter("fechaFin", fechaFin);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte433.class);
	}

}
