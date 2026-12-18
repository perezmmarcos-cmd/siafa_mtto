package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte434;

/**
 * 
 * @author MCHAVEZ
 *
 */

public class SqlReporte434SqlFilter extends SqlFilter {
	
	private Long periodo;
	private String fechaFin;

	public SqlReporte434SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	public SqlReporte434SqlFilter(Long periodo, String fechaFin) {
		super();
		this.periodo = periodo;
		this.fechaFin = fechaFin;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   select 434 reporte, ");
		stringSqlQuery.append("       rownum NUMERO_SECUENCIA, ");
		stringSqlQuery.append("       vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("       TRIM(CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		stringSqlQuery.append("       else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) ");
		stringSqlQuery.append("       END) NOMBRE_ACREDITADO,        ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append("       trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then ");
		stringSqlQuery.append("       lpad(to_char(ope.consecutivo_cnbv), 3, '0') ");
		stringSqlQuery.append("       else to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIGNADO, ");
		stringSqlQuery.append("       1 NUM_DISPOSICION,  ");
		stringSqlQuery.append("       nvl(dria.dias_atraso, 0) NUM_DIAS_ATRASO, ");
		stringSqlQuery.append("       TO_CHAR(eecsp.sp_ajustada * 100,'fm9990.00000000') SP_TOTAL, ");
		stringSqlQuery.append("       CASE WHEN eecsp.monto_expuesto = 0 THEN TO_CHAR(0,'fm990.000000')  ");
		stringSqlQuery.append("       ELSE TO_CHAR(((nvl(vpaf.Auto,0) + nvl(vpaf.Localizador,0) + nvl(vpaf.Accesorios,0) + nvl(vpaf.Garantia_Extendida,0))/eecsp.monto_expuesto),'fm9990.000000') END SP_PARTE_EXPUESTA_NC,  ");
		stringSqlQuery.append("       TO_CHAR(eecsp.sp_expuesta * 100,'fm9990.00000000') SP_EXPUESTA, ");
		stringSqlQuery.append("       CASE WHEN eecsp.sp_expuesta = 0 THEN '0' ELSE TO_CHAR(eecsp.monto_expuesto,'fm9999999990.00') END EI_TOTAL, ");
		stringSqlQuery.append("       0 NUM_GTIAS_REALES, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') PCT_BRUTO_COB_GTIA_REAL, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') FACTOR_AJUSTE_HE, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') FACTOR_AJUSTE_HFX, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') FACTOR_AJUSTE_HC, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') VALOR_CONT_GTIA_REAL, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') SP_AJUSTADA_GTIA_REAL, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') EI_AJUSTADA_GTIA_REAL, ");
		stringSqlQuery.append("       1 NUM_GTIA_REALES_NO_FINAN, ");
		stringSqlQuery.append("       TO_CHAR(eecsp.cobertura,'fm9990.00000000') * 100 PCT_GTIA_REAL_NO_FINAN, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') VALOR_GTIA_DER_COB, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') VALOR_GTIA_BIENES_INMB, ");
		stringSqlQuery.append("       TO_CHAR(cot.valor_vehiculo,'fm99999999990.00') VALOR_GTIA_BIENEN_MBL, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00')VALOR_GTIA_FIDEICOM_PF, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') VALOR_GTIA_FIDEICOM_IP, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') VALOR_GTIA_OTRAS_GTIAS, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') FLUJO_ESTIMADO, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') SP_AJUSTADA_DC, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') SP_AJUSTADA_BI, ");
		stringSqlQuery.append("       TO_CHAR(eecsp.sp_ajustada * 100,'fm990.00000000') SP_AJUSTADA_BM, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') SP_AJUSTADA_FIDEI_GTIA_PF, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') SP_AJUSTADA_FIDEI_GTIA_IP, ");
		stringSqlQuery.append("       TO_CHAR(eecsp.sp_ajustada * 100,'fm990.00000000') SP_AJUSTADA_OTRAS_GTIAS, ");
		stringSqlQuery.append("       TO_CHAR(eecsp.sp_ajustada * 100,'fm990.00000000') TOTAL_SP_AJUSTADA_GTIAS_REALES, ");
		stringSqlQuery.append("       0 NUM_GTIAS_PERSONALES, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') PCT_CUB_GTIAS_PERSONALES, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') PCT_CUB_OBLIGADO_SOLIDARIO, ");
		stringSqlQuery.append("       nvl(aval.nombre,'SIN AVAL') NOMBRE_OBLIGADO_SOLIDARIO, ");
		stringSqlQuery.append("       nvl(aval.rfc,'XXXX010101AAA') RFC_OBLIGADO_SOLIDARIO, ");
		stringSqlQuery.append("       case when aval.tipo_persona = 1 then 3 else 0 end TIPO_OBLIGADO_SOLIDARIO, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') MONTO_CUB_GTIA_PERSONAL, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') VALUACION_MERCADO_DC, ");
		stringSqlQuery.append("       0 MONEDA_GTIA_PERSONAL, ");
		stringSqlQuery.append("       'SIN GARANTE' NOMBRE_GARANTE_ESQUEMA, ");
		stringSqlQuery.append("       'SIN GARANTE' NOMBRE_GARENTE_PP, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') PCT_CUB_ESQUEMA_PM, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.000000') PCT_CUB_ESQUEMA_PP, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') MONTO_CUB_ESQUEMA_PM, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') MONTO_CUB_ESQUEMA_PP, ");
		stringSqlQuery.append("       0 IDENT_PORTAFOLIO_PM, ");
		stringSqlQuery.append("       0 IDENT_PORTAFOLIO_PP, ");
		stringSqlQuery.append("       0 CLASIF_CREDITOS_EFM, ");
		stringSqlQuery.append("       0 INDICADOR_DEUDA_EST_GARANT, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') FONDO_RESERVA_CREDITOS_ESTR, ");
		stringSqlQuery.append("       TO_CHAR(0,'fm990.00') RAZON_COBERTURA_SERVICIO_DEUDA, ");
		stringSqlQuery.append("       0 AGENCIA_CALIF_CREDITO_ESTR, ");
		stringSqlQuery.append("       0 CALIFICACION_CREDITO_ESTR, ");
		stringSqlQuery.append("       0 PERDIDA_ESPERADA_CREDITOS_ESTR ");	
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
		stringSqlQuery.append("     left join (  ");
		stringSqlQuery.append("        select per.id_oper, per.id_pros_oper  ");
		stringSqlQuery.append("        , max(CASE WHEN per.tipo_persona = 1 THEN TRIM(f.PATERNO) || ' ' || f.MATERNO || ' ' || f.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(m.razon_social) END) keep (dense_rank last order by per.tipo_persona desc) nombre  ");
		stringSqlQuery.append("        , max(CASE WHEN per.tipo_persona = 1 THEN f.rfc else m.rfc END) keep (dense_rank last order by per.tipo_persona desc) rfc  ");
		stringSqlQuery.append("        , max(CASE WHEN per.tipo_persona = 1 THEN decode(nvl(f.actividad_empresarial,1),2,1,1) else 2 END) keep (dense_rank last order by per.tipo_persona desc) tipo_persona  ");
		stringSqlQuery.append("        , max(CASE WHEN per.tipo_persona = 1 THEN nvl(ief.ingreso_fijo,0) + nvl(ief.ingreso_bien_raiz,0) + nvl(ief.otro_ingreso,0)else nvl(iem.facturacion_ultimo_ejercicio,0) END) keep (dense_rank last order by per.tipo_persona desc) ingreso  ");
		stringSqlQuery.append("        from (  ");
		stringSqlQuery.append("            select op.id_oper, p.id_pros_oper, p.tipo_persona  ");
		stringSqlQuery.append("            , max(p.id_persona) id_persona  ");
		stringSqlQuery.append("            , max(p.id_accesorio) keep (dense_rank last order by p.id_persona) id_accesorio  ");
		stringSqlQuery.append("            from prospecto p  ");
		stringSqlQuery.append("            inner join prospecto_operaciones po on p.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25)  ");
		stringSqlQuery.append("            inner join operaciones op on po.id_pros_oper = op.id_pros_oper and op.id_tipo_cartera = 2 and op.id_propietario = 1  ");
		stringSqlQuery.append("            where p.id_rol = 2 and p.status_activo = 'S' and p.tipo_accesorio in (4,9)  ");
		stringSqlQuery.append("            group by op.id_oper, p.id_pros_oper, p.tipo_persona   ");
		stringSqlQuery.append("        ) per  ");
		stringSqlQuery.append("        left join fisicas f on per.id_persona =  f.id_persona and per.tipo_persona = 1  ");
		stringSqlQuery.append("        left join morales m on per.id_persona =  m.id_persona and per.tipo_persona = 2  ");
		stringSqlQuery.append("        left join INF_ECONOMICA_FISICA ief on per.id_accesorio = ief.id_ief and per.tipo_persona = 1  ");
		stringSqlQuery.append("        left join INF_ECONOMICA_MORAL iem on per.id_accesorio = iem.id_iem  ");
		stringSqlQuery.append("        group by per.id_oper, per.id_pros_oper  ");
		stringSqlQuery.append("    ) aval on ope.id_pros_oper = aval.id_pros_oper  ");
		stringSqlQuery.append("  left join (SELECT opers.numero_contrato, ");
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
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  where ope.id_propietario = 1 and ope.id_tipo_cartera = 2 ");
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
		query.addEntity(SqlReporte434.class);
	}

}
