package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte431;

/**
 * 
 * @author MCHAVEZ
 *
 */

public class SqlReporte431SqlFilter extends SqlFilter {
	
	private Long periodo;
	private String fechaFin;

	public SqlReporte431SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	public SqlReporte431SqlFilter(Long periodo, String fechaFin) {
		super();
		this.periodo = periodo;
		this.fechaFin = fechaFin;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 431 REPORTE, ");
		stringSqlQuery.append("       rownum NUMERO_SECUENCIA, ");
		stringSqlQuery.append("       vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("       CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END NOMBRE_ACREDITADO,  ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append("       trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then lpad(to_char(ope.consecutivo_cnbv), 3, '0') ");
		stringSqlQuery.append("       else to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIGNADO, ");
		stringSqlQuery.append("       case when ecc.etapa_actual = 1 then '101600108008' else ");
		stringSqlQuery.append("       case when ecc.etapa_actual = 2 then '101600707040' else '101602307056' end end CLASIFICACION_CONTABLE, ");
		stringSqlQuery.append("       2 CREDITO_EVALUADO, ");
		stringSqlQuery.append("       0 NUM_REG_UNICO_OBLIG_EMPR_LOCAL, ");
		stringSqlQuery.append("       0 NUM_REG_UNICO_OBLIG_EMPR_EF,        ");
		stringSqlQuery.append("       1 NUMERO_DISP,        ");
		stringSqlQuery.append("       to_char(ope.fecha_activacion, 'yyyymm') FECHA_DISP_CREDITO, ");
		stringSqlQuery.append("       to_char(am.fecha_fin, 'yyyymm') FECHA_VENC_CREDITO, ");
		stringSqlQuery.append("       0 MONEDA_DISP, ");
		stringSqlQuery.append("       600 TASA_INTERES_DISP, ");
		stringSqlQuery.append("       '0.000000' DIFERENCIAL_TASA_REF, ");
		stringSqlQuery.append("       110 OPERACION_TASA_REF, ");
		stringSqlQuery.append("       0 FRECUENCIA_REV_TASA, ");
		stringSqlQuery.append("       'NO APLICA' NOMBRE_FACTORADO, ");
		stringSqlQuery.append("       'XXXX010101AAA' RFC_FACTORADO, ");
		stringSqlQuery.append("       case when ope.fecha_activacion < vfpc.Fecha_inicio then TO_CHAR(nvl(r443_ant.saldo_principal_final_per, 0),'fm9999999990.00') ");
		stringSqlQuery.append("       else '0.00' end SALDO_PRINCIPAL_IP, ");
		stringSqlQuery.append("       TO_CHAR(NVL(cta.tasa_base, 0),'fm9999999990.000000') TASA_INTERES_BP, ");
		stringSqlQuery.append("       '60.000000' TASA_INTERES_MOR, ");
		stringSqlQuery.append("       case when ope.fecha_activacion >= vfpc.Fecha_inicio then nvl(sdo.capital_inicial, 0) else 0 ");
		stringSqlQuery.append("       end + case when nvl(cbr.cobro_principal, 0) > 0 then nvl(cbr.cobro_principal, 0) else 0 ");
		stringSqlQuery.append("       end + case when nvl(r443_ant.saldo_principal_final_per, 0) > 0 then nvl(cbr.nuevas_disposciones, 0) else 0 end MONTO_DISP_LC, ");
		stringSqlQuery.append("       case when ope.id_propietario = :idPropietario then  nvl(tes.t0_exigible, 0) else 0 end MONTO_PAGO_TOTAL_EX,  ");
		stringSqlQuery.append("       abs(cbr.cobro_capital_tot) MONTO_CAPITAL_PAGO, ");
//		stringSqlQuery.append("       case when ope.id_propietario = :idPropietario then nvl(sdo.interes_cobrado, 0) else 0 end MONTO_INTERES_PAGADOS, ");
		stringSqlQuery.append("       case when ope.id_oper = 45071 then nvl(sdo.interes_cobrado, 0) + nvl(tes.t0_pago,0) else nvl(sdo.interes_cobrado, 0) end MONTO_INTERES_PAGADOS, ");
		stringSqlQuery.append("       0 MONTO_COMISIONES_PAGADAS, ");
		stringSqlQuery.append("       0 MONTO_INTERES_MORAS, ");
		stringSqlQuery.append("       0 OTROS_MONTOS, ");
		stringSqlQuery.append("       case when ope.id_propietario = :idPropietario then case when nvl(cbr.cobro_principal, 0) <= 0 then (nvl(cbr.cobro_principal, 0) * -1) ");
		stringSqlQuery.append("       else 0 end + case when ope.id_oper = 45071 then nvl(sdo.interes_cobrado, 0) + nvl(tes.t0_pago,0) else nvl(sdo.interes_cobrado, 0) end else ");
		stringSqlQuery.append("       case when ope.fecha_activacion < vfpc.Fecha_inicio then nvl(r443_ant.saldo_principal_final_per, 0) else 0 end end MONTO_TOTAL_PAGADO, ");
		stringSqlQuery.append("       0 MONTO_RECONOCIDO_COND, ");
		//stringSqlQuery.append("       fall.fallidos MONTO_RECONOCIDO_QUITAS, ");
		stringSqlQuery.append("       0 MONTO_RECONOCIDO_QUITAS, ");
		stringSqlQuery.append("       0 MONTO_BONIF_SOCIEDAD, ");
		stringSqlQuery.append("       0 MONTO_RECONOCIDO_DTOS, ");
		//stringSqlQuery.append("       sdo.interes MONTO_INTERESES_DEVENGADOS, ");
		stringSqlQuery.append("       CASE WHEN ecc.etapa_actual = 3 THEN sdo.interes ELSE 0 END MONTO_INTERESES_DEVENGADOS, ");
		stringSqlQuery.append("       0 MONTO_OTROS_AD,  ");
		stringSqlQuery.append("       case when ope.id_propietario = :idPropietario then ");
		stringSqlQuery.append("       case when nvl(sdo.capital, 0) + nvl(sdo.comision, 0) > 0 then nvl(sdo.capital, 0) + nvl(sdo.comision, 0) else nvl(sdo.capital, 0) + nvl(sdo.comision, 0) end else 0 end SALDO_PRINCIPAL, ");
		stringSqlQuery.append("       cbr.sdo_principal_inicial SALDO_BASE_CI,  ");
		stringSqlQuery.append("       30 NUM_DIAS_CI, ");
		//stringSqlQuery.append("       TO_CHAR(NVL(cbr.interes_devengado, 0),'fm9999999990.00') INTERESES_RESULTANTES, ");
		stringSqlQuery.append("       TO_CHAR(NVL(cbr.sdo_interes_cierre, 0),'fm9999999990.00') INTERESES_RESULTANTES, ");
		stringSqlQuery.append("       cbr.sdo_cartera_tot_cierre SALDO_INSOLUTO, ");
		stringSqlQuery.append("       0 SDO_COMPR_NO_DISPUESTO, ");
		stringSqlQuery.append("       1 ETAPA_DETERIORO_MET_GRAL, ");
		stringSqlQuery.append("       0 ETAPA_DETERIORO_MET_INT,  ");
		stringSqlQuery.append("       nvl(dria.dias_atraso, 0) NUM_DIAS_ATRASO, ");
		stringSqlQuery.append("       to_char(dria.fecha_vencimiento_pago, 'yyyymm') FECHA_ULT_PAGO_CE, ");
		stringSqlQuery.append("       CASE WHEN DACEC.Num_Emp_Acreditado <= 10 THEN 1 WHEN DACEC.Num_Emp_Acreditado > 10 THEN 2 ELSE 1 END TAMANIO_ACREDITADO, ");
		stringSqlQuery.append("       CASE WHEN DACEC.Num_Emp_Acreditado is null THEN 1 ELSE DACEC.Num_Emp_Acreditado end NUM_EMPLEADOS, ");
		//stringSqlQuery.append("       TO_CHAR(NVL(edf.ventas_anuales,0),'fm999999999990.00') VENTAS_NETAS_ANUALES ");
		stringSqlQuery.append("       edf.ventas_anuales VENTAS_NETAS_ANUALES ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from (select op.id_oper ");
		stringSqlQuery.append("        from operaciones op ");
		stringSqlQuery.append("        INNER JOIN prospecto_operaciones poo ON op.id_pros_oper = poo.id_pros_oper and poo.cve_status in (:carteraViva) ");
		stringSqlQuery.append("        inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("        LEFT JOIN fisicas fis ON vcp.id_persona = fis.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("        left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo ");
		stringSqlQuery.append("        where op.id_propietario = :idPropietario and op.id_tipo_cartera = :tipoCartera and trunc(op.fecha_activacion) <= cpc.fecha_fin ");
		stringSqlQuery.append("        and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1)) ");
		stringSqlQuery.append("        union ");
		stringSqlQuery.append("        select r443.id_oper ");
		stringSqlQuery.append("        from fmatf_t_443 r443 ");
		stringSqlQuery.append("        where r443.id_periodo = :periodo - 1 and r443.respons_total_final_per > 0 and r443.id_propietario = :idPropietario) u ");
		stringSqlQuery.append(" inner join operaciones ope on u.id_oper = ope.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (:carteraViva) ");
		stringSqlQuery.append(" inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo ");
		stringSqlQuery.append(" left join fmatf_t_eprc_comercial ecc on ecc.id_oper = u.id_oper and ecc.id_periodo = :periodo ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on ope.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" left join condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion ");
		stringSqlQuery.append(" left join fmatf_t_443 r443_ant on ope.id_oper = r443_ant.id_oper and r443_ant.id_periodo = :periodo - 1 ");
		stringSqlQuery.append(" left join (select amor.id_oper, max(amor.fecha_fin) fecha_fin ");
		stringSqlQuery.append("            from amortizaciones amor ");
		stringSqlQuery.append("            group by amor.id_oper) am on am.id_oper = ope.id_oper ");
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append(" left join (select ef.id_persona, ");
		stringSqlQuery.append("                   ef.tipo_persona, ");
		stringSqlQuery.append("                   min(ef.FECHA_EDO_FINAN) keep(dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN, ");
		stringSqlQuery.append("                   min(ef.VENTAS_ANUALES) keep(dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");
		stringSqlQuery.append("            from fmatf_t_edos_financieros ef ");
		stringSqlQuery.append("            left join EEFF_Auditados ea on ef.auditados = ea.clave ");
		stringSqlQuery.append("            where ef.id_periodo <= :periodo ");
		stringSqlQuery.append("            group by ef.id_persona, ef.tipo_persona) edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona     ");
		stringSqlQuery.append(" LEFT JOIN (SELECT pro.id_pros_oper, ");
		stringSqlQuery.append("                   pro.id_persona, ");
		stringSqlQuery.append("                   iem.num_empleados   Num_Emp_Acreditado, ");
		stringSqlQuery.append("                   pf.cve_nacionalidad nacionalidad_Acreditado ");
		stringSqlQuery.append("            FROM prospecto pro ");
		stringSqlQuery.append("            inner JOIN inf_economica_moral iem ON pro.id_accesorio = iem.id_iem ");
		stringSqlQuery.append("            LEFT JOIN prospectos_fisicos pf ON pf.id_pros_fisico = pro.id_accesorio ");
		stringSqlQuery.append("            where pro.tipo_persona = 2 AND pro.tipo_accesorio = 15 AND pro.id_rol = 1 AND pro.status_activo = 'S') DACEC ON ope.id_pros_oper = DACEC.id_pros_oper     ");
		stringSqlQuery.append(" left join (select ac.id_oper, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) then ");
		stringSqlQuery.append("                           case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100) then  ");
		stringSqlQuery.append("                           case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) interes, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (14080200, 14080201, 14010309) then ");
		stringSqlQuery.append("                           case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end, 0)) comision, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and ct.id_proceso = 1 then ");
		stringSqlQuery.append("                           case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital_inicial, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                           case ac.naturaleza when 'C' then ac.importe else -ac.importe end else 0 end, 0)) capital_cobrado, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100, 51400000) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then ac.importe else -ac.importe end else 0 end, 0)) interes_cobrado ");
		stringSqlQuery.append("            from contabilidad co ");
		stringSqlQuery.append("            inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("            inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = :idPropietario ");
		stringSqlQuery.append("            inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("            where ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) and co.id_periodo <= :periodo ");
		stringSqlQuery.append("            group by ac.id_oper) sdo on u.id_oper = sdo.id_oper ");
		stringSqlQuery.append(" left join (SELECT opers.numero_contrato, ");
		stringSqlQuery.append("                   ria.fecha_vencimiento_pago, ");
		stringSqlQuery.append("                   ria.meses_atraso, ");
		stringSqlQuery.append("                   CASE WHEN ria.meses_atraso = 0 THEN 0 ELSE to_date(:fechaFin, 'dd/MM/yyyy') - ria.fecha_vencimiento_pago + 1 END dias_atraso, ");
		stringSqlQuery.append("                   tc.descripcion tipo_cartera ");
		stringSqlQuery.append("            from operaciones opers ");
		stringSqlQuery.append("            inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append("            inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera ");
		stringSqlQuery.append("            left outer join (SELECT a.id_oper, ");
		stringSqlQuery.append("                                    max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro, ");
		stringSqlQuery.append("                                    min(case when ROUND(NVL(cobros_a.importe, 0), 2) < ROUND(NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append("                                        MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), 1), a.fecha_fin) > 0 then ");
		stringSqlQuery.append("                                        a.fecha_fin else add_months(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), -1) end) + 1 fecha_vencimiento_pago, ");
		stringSqlQuery.append("                                    max(case when ROUND(NVL(cobros_a.importe, 0), 2) < ROUND(NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append("                                        MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), 1), a.fecha_fin) > 0 then ");
		stringSqlQuery.append("                                        MONTHS_BETWEEN(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), a.fecha_fin) else 0 end) meses_atraso, ");
		stringSqlQuery.append("                                    max(CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN + 1, -1) END) fecha_inicio, ");
		stringSqlQuery.append("                                    max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible, ");
		stringSqlQuery.append("                                    max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial, ");
		stringSqlQuery.append("                                    sum(a.amortizacion + a.interes + a.iva + a.extra) ppa ");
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
		stringSqlQuery.append("                                              inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= to_date(:fechaFin, 'dd/MM/yyyy') ");
		stringSqlQuery.append("                                              GROUP BY ca.id_oper, ");
		stringSqlQuery.append("                                                       ca.numero_recibo) cobros_a ");
		stringSqlQuery.append("                             ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append("                             group by a.id_oper) ria on opers.id_oper = ria.id_oper) dria ");
		stringSqlQuery.append("            on ope.numero_contrato = dria.numero_contrato ");
		/*stringSqlQuery.append(" left join (select moras.id_oper, ");
		stringSqlQuery.append("                   moras.capital, ");
		stringSqlQuery.append("                   moras.interes, ");
		stringSqlQuery.append("                   moras.iva, ");
		stringSqlQuery.append("                   moras.moratorio, ");
		stringSqlQuery.append("                   moras.moratorio_iva ");
		stringSqlQuery.append("            from (select ac.id_oper, ");
		stringSqlQuery.append("                         sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) then ");
		stringSqlQuery.append("                                 case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital, ");
		stringSqlQuery.append("                         sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000) then ");
		stringSqlQuery.append("                                 case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) interes, ");
		stringSqlQuery.append("                         sum(nvl(case when ac.id_cuenta in (14030002, 14030100, 14030200, 14040200) or (ac.id_cuenta in (24030806, 24030804) and ac.id_transaccion = 225) then ");
		stringSqlQuery.append("                                 case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) IVA, ");
		stringSqlQuery.append("                         sum(nvl(case when ac.id_cuenta in (51420000, 51460000) and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                                 case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) moratorio, ");
		stringSqlQuery.append("                         sum(nvl(case when ac.id_cuenta in (24030806) and ac.id_transaccion <> 225 then  ");
		stringSqlQuery.append("                                 case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) moratorio_iva ");
		stringSqlQuery.append("                  from asientos_contables ac ");
		stringSqlQuery.append("                  inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = :idPropietario ");
		stringSqlQuery.append("                  inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("                  inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("                  where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030806,51420000,51460000,24030804) ");
		stringSqlQuery.append("                  group by ac.id_oper)  ");
		stringSqlQuery.append("            moras) cob on cob.id_oper = ope.id_oper ");
		stringSqlQuery.append(" left join (select c.id_tipo_cartera, ");
		stringSqlQuery.append("                   case when c.estatus = 0 then 2 else 1 end id_estatus_cartera, ");
		stringSqlQuery.append("                   c.id_periodo, ");
		stringSqlQuery.append("                   c.id_oper, ");
		stringSqlQuery.append("                   case when c.estatus = 1 and nvl(c.p_fallido, 0) = c.id_periodo then nvl(c.cartera, 0) * -1 else 0 end fallidos, ");
		stringSqlQuery.append("                   max(c.estatus) estatus ");
		stringSqlQuery.append("            from (select cnt.id_oper, ");
		stringSqlQuery.append("                         cnt.id_periodo, ");
		stringSqlQuery.append("                         cnt.id_tipo_cartera, ");
		stringSqlQuery.append("                         cnt.id_estatus_cartera, ");
		stringSqlQuery.append("                         cnt.cartera, ");
		stringSqlQuery.append("                         cnt.p_traspaso_vencido, ");
		stringSqlQuery.append("                         cnt.p_traspaso_vigente, ");
		stringSqlQuery.append("                         cnt.p_alta, ");
		stringSqlQuery.append("                         cnt.p_fallido, ");
		stringSqlQuery.append("                         sum(case when cnt.p_alta = cnt.id_periodo then 1 when cnt.p_traspaso_vencido = cnt.id_periodo then - 1 ");
		stringSqlQuery.append("                                  when cnt.p_traspaso_vigente = cnt.id_periodo then 1 else 0 ");
		stringSqlQuery.append("                                  end) over(partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) estatus ");
		stringSqlQuery.append("                  from (select a.id_oper, ");
		stringSqlQuery.append("                               a.id_periodo, ");
		stringSqlQuery.append("                               a.id_tipo_cartera, ");
		stringSqlQuery.append("                               a.id_estatus_cartera, ");
		stringSqlQuery.append("                               sum(a.cartera) cartera, ");
		stringSqlQuery.append("                               max(a.p_traspaso_vencido) p_traspaso_vencido, ");
		stringSqlQuery.append("                               max(a.p_traspaso_vigente) p_traspaso_vigente, ");
		stringSqlQuery.append("                               max(a.p_alta) p_alta, ");
		stringSqlQuery.append("                               max(a.p_fallido) p_fallido ");
		stringSqlQuery.append("                        from (select ac.id_oper, ");
		stringSqlQuery.append("                                     co.id_periodo, ");
		stringSqlQuery.append("                                     op.id_tipo_cartera, ");
		stringSqlQuery.append("                                     op.id_estatus_cartera, ");
		stringSqlQuery.append("                                     sum(nvl(case when ac.id_cuenta in ");
		stringSqlQuery.append("                                        (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201) then ");
		stringSqlQuery.append("                                        case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) cartera, ");
		stringSqlQuery.append("                                     max(case when ac.id_transaccion in (245, 248, 254) and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vencido, ");
		stringSqlQuery.append("                                     max(case when ct.id_proceso = 13 and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vigente, ");
		stringSqlQuery.append("                                     max(case when ct.id_proceso = 1 and ac.reverso = 1 then co.id_periodo else null end) p_alta, ");
		stringSqlQuery.append("                                     max(case when ac.id_transaccion in (258) then co.id_periodo else null end) p_fallido ");
		stringSqlQuery.append("                              from contabilidad co ");
		stringSqlQuery.append("                              inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("                              inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("                              inner join operaciones op on ac.id_oper = op.id_oper and op.fecha_activacion > to_date('01012015', 'ddmmrrrr') ");
		stringSqlQuery.append("                              inner join Fmatf_t_Cat_Propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("                              left join vw_fecha_periodo_conta vfpc on co.id_periodo = vfpc.ID_PERIODO ");
		stringSqlQuery.append("                              where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201,51400000) ");
		stringSqlQuery.append("                              and nvl(cp.fecha_venta, sysdate) > vfpc.Fecha_inicio and op.id_tipo_cartera = :tipoCartera and op.id_propietario = :idPropietario ");
		stringSqlQuery.append("                              group by ac.id_oper, ");
		stringSqlQuery.append("                                       co.id_periodo, ");
		stringSqlQuery.append("                                       op.id_tipo_cartera, ");
		stringSqlQuery.append("                                       op.id_estatus_cartera) a ");
		stringSqlQuery.append("                        group by a.id_oper, ");
		stringSqlQuery.append("                                 a.id_periodo, ");
		stringSqlQuery.append("                                 a.id_tipo_cartera, ");
		stringSqlQuery.append("                                 a.id_estatus_cartera) cnt) c ");
		stringSqlQuery.append("            where c.id_periodo in (:periodo) ");
		stringSqlQuery.append("            group by c.id_tipo_cartera, ");
		stringSqlQuery.append("                     case when c.estatus = 0 then 2 else 1 end, ");
		stringSqlQuery.append("                     c.id_periodo, ");
		stringSqlQuery.append("                     c.id_oper, ");
		stringSqlQuery.append("                     c.estatus, ");
		stringSqlQuery.append("                     c.p_fallido, ");
		stringSqlQuery.append("                     c.cartera) fall on fall.id_oper = ope.id_oper ");*/
		stringSqlQuery.append(" left join (select min(ec.cve_clasificacion) keep(dense_rank last order by ec.id_periodo) clasificacion, ");
		stringSqlQuery.append("                   o.id_oper ");
		stringSqlQuery.append("            from fmatf_t_eprc_comercial ec ");
		stringSqlQuery.append("            left join operaciones o on o.id_oper = ec.id_oper ");
		stringSqlQuery.append("            where ec.id_periodo <= :periodo ");
		stringSqlQuery.append("            group by o.id_oper) edfa on edfa.id_oper = ope.id_oper ");
		stringSqlQuery.append(" left join (select tot.contrato, ");
		stringSqlQuery.append("                   max(case when tot.periodo = to_char(add_months(to_date(cpc.periodo, 'yyyymm'), -1), 'yyyymm') then ");
		stringSqlQuery.append("                       tot.voluntad_pago else 0 end) t1_vol_pago, ");
		stringSqlQuery.append("                   max(case when tot.periodo = to_char(add_months(to_date(cpc.periodo, 'yyyymm'), -1), 'yyyymm') then ");
		stringSqlQuery.append("                       tot.pendiente else 0 end) t1_pendiente, ");
		stringSqlQuery.append("                   max(case when tot.periodo = cpc.periodo then tot.exigible_mes else 0 end) t0_exigible, ");
		stringSqlQuery.append("                   max(case when tot.periodo = cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente, ");
		stringSqlQuery.append("                   max(case when tot.periodo = cpc.periodo then tot.pago else 0 end) t0_pago, ");
		stringSqlQuery.append("                   max(case when tot.periodo = cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago, ");
		stringSqlQuery.append("                   max(case when tot.periodo = cpc.periodo then tot.pendiente else 0 end) t0_pendiente ");
		stringSqlQuery.append("            from (select t.contrato, ");
		stringSqlQuery.append("                         t.periodo, ");
		stringSqlQuery.append("                         t.exigible_mes, ");
		stringSqlQuery.append("                         t.monto_exigible monto_exigible_acumulado, ");
		stringSqlQuery.append("                         t.pago, ");
		stringSqlQuery.append("                         t.monto_exigible - t.pago pendiente, ");
		stringSqlQuery.append("                         ROUND(CASE WHEN t.monto_exigible = 0 THEN 1 ELSE t.pago / t.monto_exigible END, 2) voluntad_pago ");
		stringSqlQuery.append("                  from (select ov.contrato, ");
		stringSqlQuery.append("                               ov.periodo, ");
		stringSqlQuery.append("                               nvl(exg.mensualidad, 0) exigible_mes, ");
		stringSqlQuery.append("                               nvl(cbr.pago, 0) pago, ");
		stringSqlQuery.append("                               nvl(exg.mensualidad, 0) + (sum(nvl(exg.mensualidad, 0) - nvl(cbr.pago, 0)) ");
		stringSqlQuery.append("                               over(partition by ov.contrato order by ov.periodo asc rows unbounded ");
		stringSqlQuery.append("                               preceding) - (nvl(exg.mensualidad, 0) - nvl(cbr.pago, 0))) monto_exigible ");
		stringSqlQuery.append("                               from (select v.periodo, op.id_oper, op.contrato ");
		stringSqlQuery.append("                                     from (select o.id_oper, ");
		stringSqlQuery.append("                                                  to_number(o.numero_contrato) contrato ");
		stringSqlQuery.append("                                           from operaciones o ");
		stringSqlQuery.append("                                           inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("                                           inner join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("                                           where o.id_propietario in (:idPropietario) and o.id_tipo_cartera in (:tipoCartera)) op, ");
		stringSqlQuery.append("                                              (select v.ID_PERIODO, v.PERIODO ");
		stringSqlQuery.append("                                               from vw_fecha_periodo_conta v ");
		stringSqlQuery.append("                                               union ");
		stringSqlQuery.append("                                               select 0 ID_PERIODO, ");
		stringSqlQuery.append("                                                      '200806' periodo ");
		stringSqlQuery.append("                                               from cat_periodos_contables cpc ");
		stringSqlQuery.append("                                               where cpc.id_periodo = 1) v) ov ");
		stringSqlQuery.append("                               left outer join (select a.id_oper, ");
		stringSqlQuery.append("                                                       to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008', 'dd/mm/yyyy') then ");
		stringSqlQuery.append("                                                       to_date('30/06/2008', 'dd/mm/yyyy') else last_day(a.fecha_fin) end, 'yyyymm') periodo, ");
		//stringSqlQuery.append("                                                       sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva else 0 end) mensualidad ");
		stringSqlQuery.append("                                                       sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes else 0 end) mensualidad ");		
		stringSqlQuery.append("                                                from amortizaciones a ");
		stringSqlQuery.append("                                                group by a.id_oper, ");
		stringSqlQuery.append("                                                         to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008', 'dd/mm/yyyy') then ");
		stringSqlQuery.append("                                                         to_date('30/06/2008', 'dd/mm/yyyy') else last_day(a.fecha_fin) end, 'yyyymm')) exg ");
		stringSqlQuery.append("                               on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo ");
		stringSqlQuery.append("                               left join (select ant.id_oper, ");
		stringSqlQuery.append("                                                 to_char(case when ant.mes_aplicacion <= to_date('30/06/2008', 'dd/mm/yyyy') then ");
		stringSqlQuery.append("                                                 to_date('30/06/2008', 'dd/mm/yyyy') else ant.mes_aplicacion end, 'yyyymm') periodo, ");
		stringSqlQuery.append("                                                 sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end +  ");
		stringSqlQuery.append("                                                 case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago ");
		stringSqlQuery.append("                                          from (select ca.id_oper, ");
		stringSqlQuery.append("                                                        last_day(case when c.fecha_cobro < add_months(a.fecha_fin + 1, -1) then ");
		stringSqlQuery.append("                                                        add_months(c.fecha_cobro, 1) else ");
		stringSqlQuery.append("                                                        case when c.fecha_cobro > a.fecha_fin then ");
		stringSqlQuery.append("                                                        add_months(c.fecha_cobro, -1) else c.fecha_cobro end end) mes_aplicacion, ");
		stringSqlQuery.append("                                                        c.fecha_cobro, ");
		stringSqlQuery.append("                                                        case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else ");
		stringSqlQuery.append("                                                        case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro, ");
		stringSqlQuery.append("                                                        nvl(ca.amortizacion, 0) + nvl(ca.interes, 0) + nvl(ca.iva, 0) cobro_disperso ");
		stringSqlQuery.append("                                                from cobros_amortizacion ca ");
		stringSqlQuery.append("                                                inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                                                inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                                                left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("                                                inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= cpc.fecha_fin ");
		stringSqlQuery.append("                                                order by c.fecha_cobro desc) ant ");
		stringSqlQuery.append("                                          group by ant.id_oper, ");
		stringSqlQuery.append("                                                   to_char(case when ant.mes_aplicacion <= to_date('30/06/2008', 'dd/mm/yyyy') then ");
		stringSqlQuery.append("                                                   to_date('30/06/2008', 'dd/mm/yyyy') else ant.mes_aplicacion end, 'yyyymm')) cbr ");
		stringSqlQuery.append("            on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo) t) tot ");
		stringSqlQuery.append("            left join VW_FECHA_PERIODO_CONTA cpc  on cpc.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("            group by tot.contrato) tes on to_number(ope.numero_contrato) = tes.contrato  ");
		stringSqlQuery.append(" left join (select last_day(mcv.fecha_cotizacion) fecha_ult_cot, ");
		stringSqlQuery.append("                   max(mcv.valor) keep(dense_rank last order by mcv.fecha_cotizacion) valor ");
		stringSqlQuery.append("            from fmatf_t_mercado_cambi_val mcv ");
		stringSqlQuery.append("            where mcv.id_indicador = 3 ");
		stringSqlQuery.append("            group by last_day(mcv.fecha_cotizacion)) udi on vfpc.fecha_fin = udi.fecha_ult_cot ");		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where ope.id_propietario = :idPropietario and edfa.clasificacion in (1,111,112) ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameter("idPropietario", Propietario.FINANMADRID.getId());
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		query.setParameter("tipoCartera", TipoCartera.COMERCIAL.getId());
		query.setParameter("fechaFin", fechaFin);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte431.class);
	}

}
