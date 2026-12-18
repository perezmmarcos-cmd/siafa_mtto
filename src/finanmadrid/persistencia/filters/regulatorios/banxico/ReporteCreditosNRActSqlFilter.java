package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteCNR;
/***
 * @author MCHAVEZ
 * @since 10/07/2017
 * 
 **/
public class ReporteCreditosNRActSqlFilter extends SqlFilter {
	private Long periodo;
	private int propietario;
	private String fechaAct;
	
	public ReporteCreditosNRActSqlFilter(Long periodo, int propietario, String fechaAct) {
		this.periodo = periodo;
		this.propietario= propietario;
		this.fechaAct = fechaAct;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("SELECT CASE WHEN vh.usado = 'S' THEN 300 ELSE 100 END c1_id_producto, ");
		stringSqlQuery.append("opers.numero_contrato c2_num_contrato, ");
		stringSqlQuery.append("pros.id_persona||'F' c3_num_cliente, ");
		stringSqlQuery.append("CASE WHEN (rst.folio_credito_reestructura IS NOT NULL) THEN '200' ELSE '50' END c4_reestructura, ");
		stringSqlQuery.append("to_char(opers.fecha_activacion, 'yyyy/mm/dd') c5_fecha_origen, ");
		stringSqlQuery.append("to_char(opers.FECHA_ACTIVACION, 'yyyy/mm/dd') c6_fecha_reg, ");
		stringSqlQuery.append("to_char(add_months(add_months(a.FECHA_FIN+1,-1),cot.plazo),'yyyy/mm/dd') c7_fecha_vto, ");
		stringSqlQuery.append("'50' c8_periodos, ");
		stringSqlQuery.append("cot.plazo c9_plazo_total, ");
		stringSqlQuery.append("nvl(paf.Valor_Fact_Vehiculo, 0) + nvl(paf.Seguro_Vida, 0) + nvl(paf.Seguro_Auto, 0) + nvl(paf.Comision_Apertura, 0) + nvl(paf.Localizador, 0) + nvl(paf.Garantia_Extendida, 0) + nvl(paf.Accesorios, 0) + nvl(paf.Otros_Gastos, 0) c10_importe_credito, ");
		stringSqlQuery.append("nvl(paf.Valor_Fact_Vehiculo, 0) c11_VB, ");
		stringSqlQuery.append("ct.TASA_BASE c12_tasa_interes, ");
		stringSqlQuery.append("CASE WHEN cot.DOMICILIADO = 'S' THEN '10' ELSE '80' END c13_mecanismo_pago, ");
		stringSqlQuery.append("to_char(vfpc.Fecha_fin, 'yyyy/mm/dd') c14_fecha_corte, ");
		stringSqlQuery.append("ROUND(eprc.cartera_total,2) c15_saldo_credito, ");
		stringSqlQuery.append("ROUND(eprc.exigible_sp_t0,2) c16_monto_exigible, ");
		stringSqlQuery.append("ROUND(tes.t0_exigible_capital,2) c17_monto_exigible_capital, ");
		stringSqlQuery.append("ROUND(tes.t0_exigible_interes,2) c18_monto_exigible_intereses, ");
		stringSqlQuery.append("0 c19_monto_exigible_comisiones, ");
		stringSqlQuery.append("ROUND(tes.t0_exigible_iva,2) c20_monto_exigible_iva, ");
		stringSqlQuery.append("0 c21_monto_exigible_comisionesf, ");
		stringSqlQuery.append("ROUND(eprc.pago_t0,2) c22_pago_realizado, ");
		stringSqlQuery.append("ROUND(tes.t0_pago_capital,2) c23_pago_realizado_capital, ");
		stringSqlQuery.append("ROUND(tes.t0_pago_interes,2) c24_pago_realizado_intereses, ");
		stringSqlQuery.append("0 c25_pago_realizado_comisiones, ");
		stringSqlQuery.append("ROUND(tes.t0_pago_iva,2) c26_pago_realizado_iva, ");
		stringSqlQuery.append("0 c27_pago_realizado_comisionesf, ");
		stringSqlQuery.append("CASE WHEN eprc.atr > 3 THEN 5 ELSE 1 END c28_clasificacion_credito, ");
		stringSqlQuery.append("0 c29_qcbd, ");
		stringSqlQuery.append("CASE WHEN racr.nombre LIKE '%FINANMADRID%' THEN ");
		stringSqlQuery.append("CASE WHEN (racr.puesto LIKE '%RESPONSABLE%') OR (racr.puesto like '%DIRECTOR%') OR(racr.puesto like '%GERENTE%') THEN 7 ELSE 5 END ");
		stringSqlQuery.append("ELSE 1 END c30_rel_acreditado, ");
		stringSqlQuery.append("buro.num_control_bc c31_clave_consulta, ");
		stringSqlQuery.append("'3' c32_indicador_garantias, ");
		stringSqlQuery.append("'1' c33_numero_garantias, ");
		stringSqlQuery.append("ROUND(eprc.PORC_PAGO,2) c34_promedio_porcentaje_pago, ");
		stringSqlQuery.append("CASE WHEN eprc.porc_pago = 1 THEN 0 ELSE to_date(:fechaFinPeriodo) - ria.fecha_vencimiento_pago + 1 END c35_dias_atraso, ");
		stringSqlQuery.append("ATR c36_atr, ");
		stringSqlQuery.append("eprc.meses c37_meses_trans_atraso, ");
		stringSqlQuery.append("CASE  ");
		stringSqlQuery.append("  WHEN eprc.alto = 1 THEN 1 ");
		stringSqlQuery.append("  WHEN eprc.medio = 1 THEN 2 ");
		stringSqlQuery.append("  WHEN eprc.bajo = 1 THEN 3 ");
		stringSqlQuery.append("END c38_segmento_riesgo, ");
		stringSqlQuery.append("CASE WHEN eprc.monto_pagar_sics is null THEN 0 ELSE ROUND(eprc.monto_pagar_sics,2) END c39_monto_pagar_reportado, ");
		stringSqlQuery.append("CASE WHEN eprc.monto_pagar_sics is null THEN 0 ELSE ROUND(eprc.monto_pagar_sics/eprc.ingresos,2) END c40_cociente, ");
		stringSqlQuery.append("CASE WHEN eprc.antiguedad_sics is null THEN 0 ELSE eprc.antiguedad_sics END c41_antiguedad_acreditado, ");
		stringSqlQuery.append("ROUND(eprc.ingresos,2) c42_ingreso_mensual_acred, ");
		stringSqlQuery.append("ROUND(eprc.ei,2) c43_exp_incumplimiento_total,  ");
		stringSqlQuery.append("ROUND(eprc.MONTO_RESERVA,2) c44_monto_reserva, ");
		stringSqlQuery.append("0 c45_metodologia, ");
		stringSqlQuery.append("0 c46_pi_interna, "); //eprc.pi
		stringSqlQuery.append("0 c47_severidad_perd_interna, "); //eprc.sp
		stringSqlQuery.append("0 c48_exp_incumplimiento_interna, ");
		stringSqlQuery.append("0 c49_MR_constituir, ");
		stringSqlQuery.append("nvl(paf.Valor_Fact_Vehiculo, 0) + nvl(paf.Localizador, 0) + nvl(paf.Garantia_Extendida, 0) + nvl(paf.Accesorios, 0) - nvl(cot.enganche, 0) c50_aforo, ");
		stringSqlQuery.append("cot.enganche c51_enganche, ");
		stringSqlQuery.append("nvl(paf.Valor_Fact_Vehiculo, 0) + nvl(paf.Localizador, 0) + nvl(paf.Garantia_Extendida, 0) + nvl(paf.Accesorios, 0) c52_valor_total_bien, ");
		stringSqlQuery.append("ROUND(case when cot.cat >= 55 then 54.9 else cot.cat end, 1) c53_cat_calculado, ");
		stringSqlQuery.append("21.1 c54_cat_publicado, ");
		stringSqlQuery.append("ROUND((((100 * paf.Valor_Fact_Vehiculo / vmf.monto) * eprc.Exigible_sp_T0) / 100), 2) c55_monto_exigible_ssyc, ");
		stringSqlQuery.append("1 c56_catalogo_calculo_cat, ");
		stringSqlQuery.append("segs.monto_vida c57_prima_seg_obligatorio, ");
		stringSqlQuery.append("segs.monto_auto c58_prima_seg_daño  ");
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("FROM FMATF_T_EPRC_CONSUMO eprc ");
		stringSqlQuery.append("INNER JOIN operaciones opers on opers.id_oper = eprc.id_oper ");
		stringSqlQuery.append("INNER JOIN PROSPECTO pros ON pros.ID_PROS_OPER = opers.ID_PROS_OPER ");
		stringSqlQuery.append("INNER JOIN COTIZACIONES cot ON cot.ID_COTIZACION = pros.ID_ACCESORIO AND pros.STATUS_ACTIVO = 'S' AND pros.ID_ROL = 8 and pros.tipo_accesorio = 8 ");
		stringSqlQuery.append("INNER JOIN condiciones_tarifa ct ON ct.id_condicion = cot.id_condicion ");
		stringSqlQuery.append("INNER JOIN vw_monto_financiado vmf on vmf.id_pros_oper = pros.id_pros_oper ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON po.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append("INNER JOIN vw_pros_vehiculo_cotizacion vpvc on vpvc.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append("INNER JOIN vehiculos vh on vh.id_vehiculo = vpvc.id_vehiculo ");
		stringSqlQuery.append("LEFT JOIN fmatf_t_garantia_rugm rug on rug.id_oper = opers.id_oper ");
		stringSqlQuery.append("LEFT JOIN (SELECT em.nombre, em.puesto, p.id_pros_oper ");
		stringSqlQuery.append("           FROM prospecto p ");
		stringSqlQuery.append("           inner join empleos em on em.id_empleo = p.id_accesorio ");
		stringSqlQuery.append("           WHERE p.tipo_accesorio = 3 AND p.status_activo = 'S' AND p.id_rol = 1 AND em.nombre LIKE '%FINANMADRID%') racr ");
		stringSqlQuery.append("ON racr.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("LEFT JOIN (Select se.numero_contrato folio_credito_original, ");
		stringSqlQuery.append("                    se.id_oper         id_oper_se, ");
		stringSqlQuery.append("                    cr.numero_contrato folio_credito_reestructura, ");
		stringSqlQuery.append("                    cr.id_oper         id_oper_cr ");
		stringSqlQuery.append("           from operaciones ops ");
		stringSqlQuery.append("           inner join prospecto pr on pr.id_pros_oper = ops.id_pros_oper ");
		stringSqlQuery.append("           inner join (select opr.id_oper, pr.id_persona, opr.numero_contrato, vh.serie, po.cve_status, opr.id_propietario ");
		stringSqlQuery.append("                       from operaciones opr ");
		stringSqlQuery.append("                       inner join prospecto pr on pr.id_pros_oper = opr.id_pros_oper ");
		stringSqlQuery.append("                       inner join vehiculos vh on vh.id_vehiculo = pr.id_accesorio ");
		stringSqlQuery.append("                       inner join prospecto_operaciones po on po.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("                       inner join (select count(vhs.serie) total, vhs.serie ");
		stringSqlQuery.append("                                   from prospecto prp ");
		stringSqlQuery.append("                                   inner join operaciones op on op.id_pros_oper = prp.id_pros_oper ");
		stringSqlQuery.append("                                   inner join vehiculos vhs on vhs.id_vehiculo = prp.id_accesorio ");
		stringSqlQuery.append("                                   inner join prospecto_operaciones po on po.id_pros_oper = prp.id_pros_oper ");
		stringSqlQuery.append("                                   where prp.tipo_accesorio = 14 and prp.status_activo = 'S' and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58) ");
		stringSqlQuery.append("                                   and vhs.serie is not null and vhs.serie not like '%null%' ");
		stringSqlQuery.append("                                   group by vhs.serie ");
		stringSqlQuery.append("                                   order by total desc) series ");
		stringSqlQuery.append("                       on series.serie = vh.serie and series.total > 1 ");
		stringSqlQuery.append("                       where pr.tipo_accesorio = 14 and pr.status_activo = 'S' and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58) ");
		stringSqlQuery.append("                       and vh.serie is not null and vh.serie not like '%null%' ");
		stringSqlQuery.append("                       order by vh.serie) se ");
		stringSqlQuery.append("           on se.id_oper = ops.id_oper and se.id_persona = pr.id_persona ");
		stringSqlQuery.append("           inner join (select se.id_oper, se.numero_contrato, se.serie, se.id_persona, pr.tipo_persona, pr.id_pros_oper, se.id_propietario ");
		stringSqlQuery.append("                       from operaciones ops ");
		stringSqlQuery.append("                       inner join prospecto pr on pr.id_pros_oper = ops.id_pros_oper ");
		stringSqlQuery.append("                       inner join (select opr.id_oper, pr.id_persona, opr.numero_contrato, vh.serie, opr.id_propietario ");
		stringSqlQuery.append("                                   from operaciones opr ");
		stringSqlQuery.append("                                   inner join prospecto pr on pr.id_pros_oper = opr.id_pros_oper ");
		stringSqlQuery.append("                                   inner join vehiculos vh on vh.id_vehiculo = pr.id_accesorio ");
		stringSqlQuery.append("                                   inner join prospecto_operaciones po on po.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("                                   inner join (select count(vhs.serie) total, vhs.serie ");
		stringSqlQuery.append("                                               from prospecto prp ");
		stringSqlQuery.append("                                               inner join operaciones op on op.id_pros_oper = prp.id_pros_oper ");
		stringSqlQuery.append("                                               inner join vehiculos vhs on vhs.id_vehiculo = prp.id_accesorio ");
		stringSqlQuery.append("                                               inner join prospecto_operaciones po on po.id_pros_oper = prp.id_pros_oper ");
		stringSqlQuery.append("                                               where prp.tipo_accesorio = 14 and prp.status_activo = 'S' and po.CVE_STATUS IN (7,8,19,20,21,23,25,58) ");
		stringSqlQuery.append("                                               and vhs.serie is not null and vhs.serie not like '%null%' ");
		stringSqlQuery.append("                                               group by vhs.serie ");
		stringSqlQuery.append("                                               order by total desc) series ");
		stringSqlQuery.append("                                   on series.serie = vh.serie and series.total > 1 ");
		stringSqlQuery.append("                                   where pr.tipo_accesorio = 14 and pr.status_activo = 'S' and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58) ");
		stringSqlQuery.append("                                   and vh.serie is not null and vh.serie not like '%null%' ");
		stringSqlQuery.append("                                   order by vh.serie) se ");
		stringSqlQuery.append("                       on se.id_oper = ops.id_oper and se.id_persona = pr.id_persona ");
		stringSqlQuery.append("                       where pr.tipo_accesorio in (4, 9)) cr ");
		stringSqlQuery.append("           on cr.serie = se.serie and cr.id_persona = se.id_persona ");
		stringSqlQuery.append("           and cr.tipo_persona = pr.tipo_persona and cr.id_oper > se.id_oper ");
		stringSqlQuery.append("           where pr.tipo_accesorio = 4 and cr.id_propietario = :propietario) rst ");
		stringSqlQuery.append("ON rst.folio_credito_reestructura = opers.numero_contrato ");
		//stringSqlQuery.append("LEFT JOIN vw_pros_accesorios_financiados paf on paf.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("	select op.id_oper  ");
		stringSqlQuery.append("	, nvl(m.valor_vehiculo,0) Valor_Fact_Vehiculo  ");
		stringSqlQuery.append(" , nvl(m.Seguro_Vida,0) Seguro_Vida ");
        stringSqlQuery.append(" , nvl(m.Seguro_Auto,0) Seguro_Auto ");
        stringSqlQuery.append(" , nvl(m.Comision_Apertura, 0) Comision_Apertura ");
		stringSqlQuery.append("	, nvl(m.Localizador,0) Localizador  ");
		stringSqlQuery.append("	, nvl(m.Garantia_Extendida,0) Garantia_Extendida  ");
		stringSqlQuery.append("	, nvl(m.Accesorios,0) Accesorios  ");
		stringSqlQuery.append("	, nvl(m.Otros_Gastos,0) Otros_Gastos  ");
		stringSqlQuery.append("	from operaciones op  ");
		stringSqlQuery.append("	inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 21, 23, 25, 58) ");
		stringSqlQuery.append("	left join (  ");
		stringSqlQuery.append("	      select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo,  ");
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto,  ");
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida,  ");
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto,  ");
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura, "); 
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador,  ");
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida,  ");
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios,  ");
		stringSqlQuery.append("	        sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) Otros_Gastos  ");
		stringSqlQuery.append("	      from prospecto_operaciones po  ");
		stringSqlQuery.append("	      inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper  ");
		stringSqlQuery.append("	      left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append("	      left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append("	      group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo  ");
		stringSqlQuery.append("	) m on op.id_pros_oper = m.id_pros_oper  ");
		stringSqlQuery.append("	where 1=1  ");
		stringSqlQuery.append("		 and  op.id_propietario in (:propietario)  ");
		stringSqlQuery.append("		 and  op.id_tipo_cartera  in (:tipoCartera)  ");
		stringSqlQuery.append(") paf on opers.id_oper = paf.id_oper  ");		
		stringSqlQuery.append("left join amortizaciones a on eprc.id_oper = a.id_oper and a.numero_recibo = 1 ");
		stringSqlQuery.append("LEFT JOIN (select op.id_pros_oper, ");
		stringSqlQuery.append("           sum(nvl(case when rmc.id_opcion_accesorio in (3, 8) then rmc.monto else 0 end,0)) monto_auto, ");
		stringSqlQuery.append("           sum(nvl(case when rmc.id_opcion_accesorio = 2 then rmc.monto else 0 end,0)) monto_vida ");
		stringSqlQuery.append("           from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("           inner join vw_pros_vehiculo_cotizacion vc on rmc.id_cotizacion = vc.id_cotizacion ");
		stringSqlQuery.append("           inner join operaciones op on vc.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("           where rmc.id_opcion_accesorio in (2, 3, 8) ");
		stringSqlQuery.append("           group by op.id_pros_oper) segs ");
		stringSqlQuery.append("on opers.id_pros_oper = segs.id_pros_oper ");
		stringSqlQuery.append("LEFT JOIN (select p.id_pros_oper, ");
		stringSqlQuery.append("           min(ba.fecha_autenticacion) keep(dense_rank last order by ba.fecha_autenticacion) fecha_autenticacion, ");
		stringSqlQuery.append("           min(ba.id_estatus_autenticacion) keep(dense_rank last order by ba.fecha_autenticacion) id_estatus_autenticacion, ");
		stringSqlQuery.append("           min(ba.num_control_bc) keep(dense_rank last order by ba.fecha_autenticacion) num_control_bc ");
		stringSqlQuery.append("           from buros_autenticados ba ");
		stringSqlQuery.append("           inner join prospecto p on ba.id_autenticacion = p.id_accesorio and p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 11 ");
		stringSqlQuery.append("           where ba.id_estatus_autenticacion = 1 ");
		stringSqlQuery.append("           group by p.id_pros_oper) buro ");
		stringSqlQuery.append("on opers.id_pros_oper = buro.id_pros_oper ");
		/*stringSqlQuery.append("left join (select ccd.id_oper, ");
		stringSqlQuery.append("           max(ccd.cat) keep(dense_rank first order by cc.fecha desc) cat ");
		stringSqlQuery.append("           from fmatf_t_calculo_cat_detalle ccd ");
		stringSqlQuery.append("           inner join fmatf_t_calculo_cat cc on ccd.id_cat = cc.id_cat ");
		stringSqlQuery.append("           group by ccd.id_oper) cat ");
		stringSqlQuery.append("on opers.id_oper = cat.id_oper ");*/
		//Días Atraso
		stringSqlQuery.append("left outer join (SELECT a.id_oper ");
		stringSqlQuery.append("                 ,max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("                 ,min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(TO_DATE('30/06/2018')),1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                 then a.fecha_fin else add_months(trunc(to_date(:fechaFinPeriodo)),-1) end)+1 fecha_vencimiento_pago  ");
		stringSqlQuery.append("                 ,max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(to_date('30/06/2018')),1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                 then MONTHS_BETWEEN(trunc(to_date(:fechaFinPeriodo)),a.fecha_fin) else 0 end) meses_atraso            ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio   ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible  ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial            ");
		stringSqlQuery.append("                 ,sum (a.amortizacion + a.interes + a.iva + a.extra) ppa  ");
		stringSqlQuery.append("                 FROM amortizaciones a  ");
		stringSqlQuery.append("                 LEFT OUTER JOIN (SELECT ca.id_oper  ");
		stringSqlQuery.append("                                  ,ca.numero_recibo  ");
		stringSqlQuery.append("                                  ,max(c.fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.interes,0)) cobro_amort_interes  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.iva,0)) cobro_amort_iva  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("                                  FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("                                  inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("                                  inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo  ");
		stringSqlQuery.append("                                  GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("                 ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo   ");
		stringSqlQuery.append("                 group by a.id_oper ");
		stringSqlQuery.append("                 ) ria  ");
		stringSqlQuery.append("on opers.id_oper = ria.id_oper ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		//Montos Exigibles y Pagos (Desglose) 
		stringSqlQuery.append("left join (       ");
		stringSqlQuery.append("select tot.contrato   ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) t0_exigible   ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente  ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) t0_pago   ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago   ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) t0_pendiente   ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_capital else 0 end) t0_exigible_capital  ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_interes else 0 end) t0_exigible_interes  ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_iva else 0 end) t0_exigible_iva ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.pago_capital else 0 end) t0_pago_capital  ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.pago_interes else 0 end) t0_pago_interes  ");
		stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.pago_iva else 0 end) t0_pago_iva ");
		stringSqlQuery.append("from (       ");
		stringSqlQuery.append("     select t.contrato , t.periodo , t.exigible_mes , t.monto_exigible monto_exigible_acumulado   ");
		stringSqlQuery.append("     , t.pago , t.monto_exigible - t.pago pendiente   ");
		stringSqlQuery.append("     , ROUND(CASE WHEN t.monto_exigible = 0 THEN 1  ELSE t.pago / t.monto_exigible END,6) voluntad_pago   ");
		stringSqlQuery.append("     , t.monto_exigible_capital monto_exigible_capital ");
		stringSqlQuery.append("     , t.monto_exigible_interes monto_exigible_interes ");
		stringSqlQuery.append("     , t.monto_exigible_iva monto_exigible_iva  ");
		stringSqlQuery.append("     , t.pago_capital pago_capital ");
		stringSqlQuery.append("     , t.pago_interes pago_interes ");
		stringSqlQuery.append("     , t.pago_iva pago_iva    ");
		stringSqlQuery.append("     from (   ");
		stringSqlQuery.append("          select ov.contrato , ov.periodo , nvl(exg.mensualidad,0)  exigible_mes   ");
		stringSqlQuery.append("          , nvl(cbr.pago,0) pago   ");
		stringSqlQuery.append("          , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible   ");
		stringSqlQuery.append("          , nvl(exg.capital,0) + (sum( nvl(exg.capital,0) - nvl(cbr.capital,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.capital,0) - nvl(cbr.capital,0))) monto_exigible_capital ");
		stringSqlQuery.append("          , nvl(exg.interes,0) + (sum( nvl(exg.interes,0) - nvl(cbr.interes,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.interes,0) - nvl(cbr.interes,0))) monto_exigible_interes   ");
		stringSqlQuery.append("          , nvl(exg.iva,0) + (sum( nvl(exg.iva,0) - nvl(cbr.iva,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.iva,0) - nvl(cbr.iva,0))) monto_exigible_iva   ");
		stringSqlQuery.append("          , nvl(cbr.capital,0) pago_capital  ");
		stringSqlQuery.append("          , nvl(cbr.interes,0) pago_interes ");
		stringSqlQuery.append("          , nvl(cbr.iva,0) pago_iva  ");
		stringSqlQuery.append("          from  (   ");
		stringSqlQuery.append("                select v.periodo, op.id_oper, op.contrato   ");
		stringSqlQuery.append("                from (   ");
		stringSqlQuery.append("                     select o.id_oper, to_number(o.numero_contrato) contrato   ");
		stringSqlQuery.append("                     from operaciones o   ");
		stringSqlQuery.append("                     inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 21, 23, 25, 58)  ");
		stringSqlQuery.append("                     left join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("                     where 1=1  ");
		stringSqlQuery.append("                     and o.id_propietario in (:propietario)  ");
		stringSqlQuery.append("                     and o.id_tipo_cartera in (:tipoCartera)  ");
		stringSqlQuery.append("                ) op ,  ");
		stringSqlQuery.append("                     ( select v.ID_PERIODO, v.PERIODO   ");
		stringSqlQuery.append("                       from vw_fecha_periodo_conta v   ");
		stringSqlQuery.append("                       union   ");
		stringSqlQuery.append("                       select 0 ID_PERIODO , '200806' periodo   ");
		stringSqlQuery.append("                       from cat_periodos_contables cpc   ");
		stringSqlQuery.append("                       where cpc.id_periodo = 1   ");
		stringSqlQuery.append("                      ) v   ");
		stringSqlQuery.append("                ) ov  ");
		stringSqlQuery.append("                left outer join (   ");
		stringSqlQuery.append("                      select a.id_oper  "); 
		stringSqlQuery.append("                      , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo   ");
		stringSqlQuery.append("                      , sum(case when a.fecha_inicio < a.fecha_fin then a.capital + a.extraordinario + a.interes + a.iva else 0 end) mensualidad   ");
		stringSqlQuery.append("                      , sum(case when a.fecha_inicio < a.fecha_fin then a.capital else 0 end) capital ");
		stringSqlQuery.append("                      , sum(case when a.fecha_inicio < a.fecha_fin then a.interes else 0 end) interes ");
		stringSqlQuery.append("                      , sum(case when a.fecha_inicio < a.fecha_fin then a.iva else 0 end) iva ");
		stringSqlQuery.append("                      from  fmatf_t_amortizaciones_detalle a   ");
		stringSqlQuery.append("                      group by a.id_oper  ");
		stringSqlQuery.append("                      , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')   ");
		stringSqlQuery.append("                 ) exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo   ");
		stringSqlQuery.append("                 left join (   ");
		stringSqlQuery.append("                      select ant.id_oper   ");
		stringSqlQuery.append("                      , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo   ");
		stringSqlQuery.append("                      , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago   ");
		stringSqlQuery.append("                      , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_capital else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_capital else 0 end) capital   ");
		stringSqlQuery.append("                      , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_interes else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_interes else 0 end) interes   ");
		stringSqlQuery.append("                      , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_iva else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_iva else 0 end) iva ");
		stringSqlQuery.append("                      from (   ");
		stringSqlQuery.append("                            select ca.id_oper  ");
		stringSqlQuery.append("                            , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1)  ");
		stringSqlQuery.append("                            else   ");
		stringSqlQuery.append("                                case when c.fecha_cobro > a.fecha_fin  ");
		stringSqlQuery.append("                                then add_months(c.fecha_cobro,-1)  ");
		stringSqlQuery.append("                                else c.fecha_cobro  ");
		stringSqlQuery.append("                            end   ");
		stringSqlQuery.append("                            end)  mes_aplicacion   ");
		stringSqlQuery.append("                            , c.fecha_cobro            ");      
		stringSqlQuery.append("                            , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro   ");
		stringSqlQuery.append("                            , sum(nvl(ca.capital,0) + nvl(ca.interes,0) + nvl(ca.iva,0)) cobro_disperso  ");
		stringSqlQuery.append("                            , sum(nvl(ca.capital,0)) cobro_capital ");
		stringSqlQuery.append("                            , sum(nvl(ca.interes,0)) cobro_interes  ");
		stringSqlQuery.append("                            , sum(nvl(ca.iva,0)) cobro_iva ");
		stringSqlQuery.append("                            from fmatf_t_cobro_amortiza_detalle ca   ");
		stringSqlQuery.append("                            inner join fmatf_t_amortizaciones_detalle a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo and ca.id_accesorio = a.id_accesorio   ");
		stringSqlQuery.append("                            inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("                            inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
		stringSqlQuery.append("                            group by ca.id_oper  ");
		stringSqlQuery.append("                            , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1)  ");
		stringSqlQuery.append("                            else   ");
		stringSqlQuery.append("                                case when c.fecha_cobro > a.fecha_fin  ");
		stringSqlQuery.append("                                then add_months(c.fecha_cobro,-1)  ");
		stringSqlQuery.append("                                else c.fecha_cobro  ");
		stringSqlQuery.append("                            end   ");
		stringSqlQuery.append("                            end)  ");
		stringSqlQuery.append("                            , c.fecha_cobro                  ");
		stringSqlQuery.append("                            , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end ");
		stringSqlQuery.append("                            order by c.fecha_cobro desc  ");
		stringSqlQuery.append("                      ) ant   ");
		stringSqlQuery.append("                      group by ant.id_oper   ");
		stringSqlQuery.append("                      , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm')   ");
		stringSqlQuery.append("                      ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo  ");
		stringSqlQuery.append("     ) t   ");
		stringSqlQuery.append(") tot   ");
		stringSqlQuery.append("left join VW_FECHA_PERIODO_CONTA cpc on trunc(cpc.fecha_fin) = add_months(:fechaFinPeriodo,-1)     ");
		stringSqlQuery.append("group by tot.contrato   ");
		stringSqlQuery.append(") tes on to_number(opers.numero_contrato) = tes.contrato ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("WHERE eprc.id_propietario = :propietario ");
		stringSqlQuery.append("AND eprc.id_periodo = :periodo ");
		stringSqlQuery.append("AND eprc.id_tipo_cartera = :tipoCartera ");
		stringSqlQuery.append("order by opers.numero_contrato ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("propietario", propietario);
		query.setParameter("periodo", periodo);
		query.setParameter("fechaFinPeriodo", fechaAct);
		query.setParameter("tipoCartera", 1l);

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteCNR.class);
	}


}
