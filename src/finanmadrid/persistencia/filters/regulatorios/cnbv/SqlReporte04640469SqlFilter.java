package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04640469;

/**
 * 
 * @author MCHAVEZ
 *
 */

public class SqlReporte04640469SqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long reporte;
	private String fechaFin;

	public SqlReporte04640469SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	public SqlReporte04640469SqlFilter(Long periodo, Long reporte, String fechaFin) {
		super();
		this.periodo = periodo;
		this.reporte = reporte;
		this.fechaFin = fechaFin;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(reporte.equals(64L)){
			stringSqlQuery.append(" select 464 REPORTE ");
		}else if(reporte.equals(69L)){
			stringSqlQuery.append(" select 469 REPORTE ");
		}
		stringSqlQuery.append("        ,rownum NUMERO_SECUENCIA ");
		
		stringSqlQuery.append("		   , trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then lpad(to_char(ope.consecutivo_cnbv), 3, '0') else to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIGNADO ");
		stringSqlQuery.append("        , case when ope.id_estatus_cartera = 1 then '130107019000' else '135051019000' end CLASIFICACION_CONTABLE ");
		stringSqlQuery.append("        , 2 CREDITO_EVALUADO ");
		stringSqlQuery.append("        , to_char(ope.fecha_activacion, 'yyyymm') FECHA_DISP_CREDITO ");
		stringSqlQuery.append("        , to_char(am.fecha_fin, 'yyyymm') FECHA_VENC_CREDITO  ");
		stringSqlQuery.append("        , 999 MONEDA_DISP ");
		stringSqlQuery.append("        , 1 NUMERO_DISP ");
		stringSqlQuery.append("        , 'NO APLICA' NOMBRE_FACTORADO ");
		stringSqlQuery.append("        , 'XXXX010101AAA' RFC_FACTORADO ");
		
		stringSqlQuery.append("        , case when ope.fecha_activacion < vfpc.Fecha_inicio then nvl(r443_ant.saldo_principal_final_per, 0) else 0 end SALDO_PRINCIPAL_IP ");
		
		stringSqlQuery.append("        , NVL(cta.tasa_base, 0) TASA_INTERES_BP ");
		stringSqlQuery.append("        , 999 TASA_INTERES_DISP ");
		stringSqlQuery.append("        , 0 DIFERENCIAL_TASA_REF ");
		stringSqlQuery.append("        , 110 OPERACION_TASA_REF ");
		stringSqlQuery.append("        , 0 FRECUENCIA_REV_TASA ");
		
		stringSqlQuery.append("     	,	case when ope.fecha_activacion >= vfpc.Fecha_inicio then nvl(sdo.capital_inicial,0) else  0 end  ");
		stringSqlQuery.append("             + case when nvl(cbr.cobro_principal,0) > 0 then nvl(cbr.cobro_principal,0) else 0 end "); //Incrementos por Impago
		stringSqlQuery.append("             + case when nvl(r443_ant.saldo_principal_final_per,0) > 0 then nvl(cbr.nuevas_disposciones,0) else 0 end "); // Incremento por renovacion de seguros
		stringSqlQuery.append("    	     MONTO_DISP_LC ");
		
		stringSqlQuery.append("        ,case when ope.id_propietario = 1 then nvl(tes.t0_exigible_mas_pendiente, 0) else 0 end MONTO_PAGO_TOTAL_EX ");
		
		stringSqlQuery.append("        ,abs(cbr.cobro_capital_tot) MONTO_CAPITAL_PAGO ");
		stringSqlQuery.append("        ,case when ope.id_propietario = 1 then nvl(sdo.interes_cobrado, 0) else 0 end MONTO_INTERES_PAGADOS ");
		stringSqlQuery.append("        ,0 MONTO_COMISIONES_PAGADAS ");
		stringSqlQuery.append("        ,abs(cob.moratorio) MONTO_INTERES_MORAS ");
		
		stringSqlQuery.append("        ,case when ope.id_propietario = 1 then ");
		stringSqlQuery.append("                 case when nvl(cbr.cobro_principal, 0) <= 0 then ");
		stringSqlQuery.append("                    (nvl(cbr.cobro_principal, 0) * -1) ");
		stringSqlQuery.append("                   else 0 ");
		stringSqlQuery.append("                 end + nvl(sdo.interes_cobrado, 0) ");
		stringSqlQuery.append("                else ");
		stringSqlQuery.append("                 case when ope.fecha_activacion < vfpc.Fecha_inicio then ");
		stringSqlQuery.append("                    nvl(r443_ant.saldo_principal_final_per, 0) ");
		stringSqlQuery.append("                   else 0 ");
		stringSqlQuery.append("                 end ");
		stringSqlQuery.append("              end MONTO_TOTAL_PAGADO ");
		
		stringSqlQuery.append("        ,0 MONTO_RECONOCIDO_COND ");
		stringSqlQuery.append("        ,fall.fallidos MONTO_RECONOCIDO_QUITAS ");
		stringSqlQuery.append("        ,0 MONTO_BONIF_SOCIEDAD ");
		stringSqlQuery.append("        ,0 MONTO_RECONOCIDO_DTOS ");
		stringSqlQuery.append("        ,CASE WHEN cbr.cobro_comision > 0 THEN cbr.cobro_comision ELSE 0 END MONTO_OTROS_AD ");
		stringSqlQuery.append("        ,case when ope.id_propietario = 1 then ");
		stringSqlQuery.append("                 case when nvl(sdo.capital, 0) > 0 then ");
		stringSqlQuery.append("                    nvl(sdo.capital, 0) ");
		stringSqlQuery.append("                   else ");
		stringSqlQuery.append("                    nvl(sdo.capital, 0) ");
		stringSqlQuery.append("                 end ");
		stringSqlQuery.append("                else 0 ");
		stringSqlQuery.append("              end SALDO_PRINCIPAL ");
		//stringSqlQuery.append("        ,abs(cob.capital) SALDO_BASE_CI ");
		stringSqlQuery.append("        ,cbr.sdo_principal_inicial SALDO_BASE_CI ");
		stringSqlQuery.append("        ,30 NUM_DIAS_CI ");
		stringSqlQuery.append("        ,cbr.interes_devengado INTERESES_RESULTANTES ");
		//stringSqlQuery.append("        ,abs(cob.capital) * (cta.tasa_base/100) INTERESES_RESULTANTES ");		
		stringSqlQuery.append("        ,cbr.sdo_cartera_tot_cierre SALDO_INSOLUTO ");
		stringSqlQuery.append("        ,ope.id_estatus_cartera SITUACION_CREDITO ");
		//stringSqlQuery.append("        ,nvl(ria.dias_atraso, 0) NUM_DIAS_ATRASO ");
		//stringSqlQuery.append("        ,to_char(ria.ultima_fecha, 'yyyymm') FECHA_ULT_PAGO_CE ");
		stringSqlQuery.append("        ,nvl(dria.dias_atraso, 0) NUM_DIAS_ATRASO ");
		stringSqlQuery.append("        ,to_char(dria.fecha_vencimiento_pago, 'yyyymm') FECHA_ULT_PAGO_CE ");		
		stringSqlQuery.append("        ,0 MONTO_FONDEADO ");
		stringSqlQuery.append("        ,'0' INSTITUCION_BANCARIA "); 
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  from (");
		stringSqlQuery.append("  		select op.id_oper ");
		stringSqlQuery.append("     	from operaciones op ");
		stringSqlQuery.append("     	INNER JOIN prospecto_operaciones poo ON op.id_pros_oper = poo.id_pros_oper and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("         inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("        	LEFT JOIN fisicas fis ON vcp.id_persona = fis.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("        	left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo ");		
		stringSqlQuery.append("        	where op.id_propietario = :idPropietario ");
		stringSqlQuery.append("        	and op.id_tipo_cartera = :tipoCartera and trunc(op.fecha_activacion) <= cpc.fecha_fin ");
		stringSqlQuery.append("         and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1)) ");
		stringSqlQuery.append("       	union ");
		stringSqlQuery.append("       	select r443.id_oper ");
		stringSqlQuery.append("       	from fmatf_t_443 r443 ");
		stringSqlQuery.append("       	where r443.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("       	and r443.respons_total_final_per > 0 and r443.id_propietario = 1 ");
		stringSqlQuery.append(" ) u ");
		stringSqlQuery.append(" inner join operaciones ope on u.id_oper = ope.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (7, 8, 19, 20, 23, 25) ");		
		stringSqlQuery.append(" inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo  ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER ");		
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on ope.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" left join condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion ");
//		stringSqlQuery.append(" left join fisicas fis ON TRIM(poo.rfc) = TRIM(fis.rfc) AND fis.actividad_empresarial = 1 ");
		stringSqlQuery.append(" left join fmatf_t_443 r443_ant on ope.id_oper = r443_ant.id_oper and r443_ant.id_periodo = :periodo -1 "); 
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("       select amor.id_oper, max(amor.fecha_fin) fecha_fin ");
		stringSqlQuery.append("       from amortizaciones amor  ");
		stringSqlQuery.append("       group by amor.id_oper ");
		stringSqlQuery.append(" ) am on am.id_oper = ope.id_oper ");		
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append(" left join (select ac.id_oper, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) then ");
		stringSqlQuery.append("                              case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, ");
		stringSqlQuery.append("                           0)) capital, ");
		stringSqlQuery.append("                   sum(nvl(case ");
		stringSqlQuery.append("                             when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100) then ");
		stringSqlQuery.append("                              case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end ");
		stringSqlQuery.append("                             else 0 end, ");
		stringSqlQuery.append("                           0)) interes, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (14080200, 14080201) then ");
		stringSqlQuery.append("                              case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end, ");
		stringSqlQuery.append("                           0)) comision, ");
		stringSqlQuery.append("                   sum(nvl(case ");
		stringSqlQuery.append("                             when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and ct.id_proceso = 1 then ");
		stringSqlQuery.append("                             case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, ");
		stringSqlQuery.append("                           0)) capital_inicial, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                             case ac.naturaleza when 'C' then ac.importe else -ac.importe end else 0 end, ");
		stringSqlQuery.append("                           0)) capital_cobrado, ");
		stringSqlQuery.append("                   sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100, 51400000) and ");
		stringSqlQuery.append("                                  co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                             case ac.naturaleza when 'C' then ac.importe else -ac.importe end ");
		stringSqlQuery.append("                             else 0 end, 0)) interes_cobrado ");
		stringSqlQuery.append("             from contabilidad co ");
		stringSqlQuery.append("             inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("             inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 1 ");
		stringSqlQuery.append("             inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("             where ac.id_cuenta in (14080200,14080201,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) ");
		stringSqlQuery.append("              and co.id_periodo <= :periodo ");
		stringSqlQuery.append("             group by ac.id_oper ");
		stringSqlQuery.append(" ) sdo on u.id_oper = sdo.id_oper ");
		
//		stringSqlQuery.append("  left outer join (SELECT a.id_oper, ");
//		stringSqlQuery.append("                         min(case ");
//		stringSqlQuery.append("                               when MONTHS_BETWEEN(vfpc.Fecha_fin, a.fecha_fin) > 0 ");
//		stringSqlQuery.append("                                    and NVL(cobros_a.importe, 0) < NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0) ");
//		stringSqlQuery.append("                               then  a.fecha_fin + 1 else null end) vencimiento_ria, ");
//		stringSqlQuery.append("                         max(case ");
//		stringSqlQuery.append("                               when MONTHS_BETWEEN(vfpc.Fecha_fin, a.fecha_fin) > 0 and ");
//		stringSqlQuery.append("                                    NVL(cobros_a.importe, 0) < ");
//		stringSqlQuery.append("                                    NVL(a.amortizacion, 0) + NVL(a.interes, 0) + ");
//		stringSqlQuery.append("                                    NVL(a.iva, 0) + NVL(a.extra, 0) then ");
//		stringSqlQuery.append("                                vfpc.Fecha_fin - a.fecha_fin ");
//		stringSqlQuery.append("                               else 0 end) dias_atraso, ");
//		stringSqlQuery.append("                         sum(NVL(a.amortizacion, 0) + NVL(a.interes, 0) + ");
//		stringSqlQuery.append("                             NVL(a.iva, 0) + NVL(a.extra, 0) - case ");
//		stringSqlQuery.append("                               when cobros_a.ultima_fecha_cobro < ");
//		stringSqlQuery.append("                                    vfpc.Fecha_inicio then ");
//		stringSqlQuery.append("                                NVL(cobros_a.importe, 0) ");
//		stringSqlQuery.append("                               else 0 end) exigible, ");
//		stringSqlQuery.append("                           max(cobros_a.ultima_fecha_cobro) ultima_fecha ");
//		stringSqlQuery.append("                    FROM amortizaciones a ");
//		stringSqlQuery.append("                    left join vw_fecha_periodo_conta vfpc ");
//		stringSqlQuery.append("                      on vfpc.id_periodo = :periodo ");
//		stringSqlQuery.append("                    LEFT OUTER JOIN (SELECT ca.id_oper, ");
//		stringSqlQuery.append("                                           ca.numero_recibo, ");
//		stringSqlQuery.append("                                           max(c.fecha_cobro) ultima_fecha_cobro, ");
//		stringSqlQuery.append("                                           SUM(NVL(ca.amortizacion, 0)) cobro_amort_capital, ");
//		stringSqlQuery.append("                                           SUM(NVL(ca.interes, 0)) cobro_amort_interes, ");
//		stringSqlQuery.append("                                           SUM(NVL(ca.iva, 0)) cobro_amort_iva, ");
//		stringSqlQuery.append("                                           SUM(NVL(ca.amortizacion, 0) + ");
//		stringSqlQuery.append("                                               NVL(ca.interes, 0) + ");
//		stringSqlQuery.append("                                               NVL(ca.iva, 0)) importe ");
//		stringSqlQuery.append("                                      FROM cobros_amortizacion ca ");
//		stringSqlQuery.append("                                     inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
//		stringSqlQuery.append("                                     inner join cobros c on dc.id_cobro = c.id_cobro ");
//		stringSqlQuery.append("                                     GROUP BY ca.id_oper, ca.numero_recibo) cobros_a ");
//		stringSqlQuery.append("                      ON a.id_oper = cobros_a.id_oper ");
//		stringSqlQuery.append("                     AND a.numero_recibo = cobros_a.numero_recibo ");
//		stringSqlQuery.append("                   where a.fecha_fin + 1 <= vfpc.Fecha_inicio ");
//		stringSqlQuery.append("                   group by a.id_oper ");
//		stringSqlQuery.append(" ) ria on ope.id_oper = ria.id_oper ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" SELECT opers.numero_contrato ");
		stringSqlQuery.append(" , ria.fecha_vencimiento_pago ");
		stringSqlQuery.append(" , ria.meses_atraso ");
		stringSqlQuery.append(" , CASE WHEN ria.meses_atraso = 0 THEN 0 ELSE to_date(:fechaFin,'dd/MM/yyyy') - ria.fecha_vencimiento_pago + 1 END dias_atraso ");
		stringSqlQuery.append(" , tc.descripcion tipo_cartera ");
		stringSqlQuery.append(" from operaciones opers  ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera ");
		stringSqlQuery.append(" left outer join (SELECT a.id_oper ");
		stringSqlQuery.append("                 ,max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("                 ,min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(TO_DATE(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                 then a.fecha_fin else add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),-1) end)+1 fecha_vencimiento_pago  ");
		stringSqlQuery.append("                 ,max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                 then MONTHS_BETWEEN(trunc(to_date(:fechaFin,'dd/MM/yyyy')),a.fecha_fin) else 0 end) meses_atraso  ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio   ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible  ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial  ");
		stringSqlQuery.append("                 ,sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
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
		stringSqlQuery.append("                                  inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= TO_DATE(:fechaFin,'dd/MM/yyyy')  ");
		stringSqlQuery.append("                                  GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("                 ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo   ");
		stringSqlQuery.append("                 group by a.id_oper ");
		stringSqlQuery.append(" 	) ria  ");
		stringSqlQuery.append(" 	on opers.id_oper = ria.id_oper ");	
		stringSqlQuery.append(" ) dria  ");
		stringSqlQuery.append(" on ope.numero_contrato = dria.numero_contrato ");
		
		stringSqlQuery.append("  left join ( ");
		stringSqlQuery.append("  			select  moras.id_oper, moras.capital, moras.interes, moras.iva, moras.moratorio, moras.moratorio_iva ");
		stringSqlQuery.append("             from ( ");
		stringSqlQuery.append("                  select ac.id_oper ");  
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300)  then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");   
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");       
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030806,24030804) and ac.id_transaccion = 225)  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) IVA ");   
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (51420000,51460000) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) moratorio    ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (24030806) and ac.id_transaccion <> 225 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) moratorio_iva    ");
		stringSqlQuery.append("                  from asientos_contables ac     ");
		stringSqlQuery.append("                  inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 1 ");
		stringSqlQuery.append("                  inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("                  inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion  ");
		stringSqlQuery.append("                  where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030806,51420000,51460000,24030804) ");   
		stringSqlQuery.append("                  group by ac.id_oper ");
		stringSqlQuery.append("            ) moras  ");
		stringSqlQuery.append(" ) cob on cob.id_oper = ope.id_oper ");
		stringSqlQuery.append(" left join (select c.id_tipo_cartera   ");
		stringSqlQuery.append(" 	, case when c.estatus = 0 then 2 else 1 end id_estatus_cartera ");  
		stringSqlQuery.append(" 	, c.id_periodo, c.id_oper   ");
		stringSqlQuery.append(" 	, case when c.estatus = 1 and nvl(c.p_fallido,0) = c.id_periodo then nvl(c.cartera,0) * -1 else 0 end fallidos ");  
		stringSqlQuery.append(" 	, max(c.estatus) estatus   ");
		stringSqlQuery.append(" 	from (   ");
		stringSqlQuery.append("      	select  cnt.id_oper, cnt.id_periodo,  cnt.id_tipo_cartera, cnt.id_estatus_cartera ");  
		stringSqlQuery.append("      	, cnt.cartera, cnt.p_traspaso_vencido, cnt.p_traspaso_vigente, cnt.p_alta, cnt.p_fallido ");  
		stringSqlQuery.append("      	, sum( case when cnt.p_alta = cnt.id_periodo then 1   ");
		stringSqlQuery.append("        				when cnt.p_traspaso_vencido = cnt.id_periodo then -1   ");
		stringSqlQuery.append("        				when cnt.p_traspaso_vigente = cnt.id_periodo then 1    ");
		stringSqlQuery.append("        				else 0 end   ");
		stringSqlQuery.append("      		  ) over (partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) estatus ");  
		stringSqlQuery.append("        from (   ");
		stringSqlQuery.append("             select a.id_oper, a.id_periodo, a.id_tipo_cartera, a.id_estatus_cartera ");  
		stringSqlQuery.append("             , sum(a.cartera) cartera   ");
		stringSqlQuery.append("             , max(a.p_traspaso_vencido) p_traspaso_vencido ");  
		stringSqlQuery.append("             , max(a.p_traspaso_vigente) p_traspaso_vigente ");   
		stringSqlQuery.append("             , max(a.p_alta) p_alta ");   
		stringSqlQuery.append("             , max(a.p_fallido) p_fallido ");  
		stringSqlQuery.append("             from (     ");
		stringSqlQuery.append("                    select ac.id_oper, co.id_periodo, op.id_tipo_cartera, op.id_estatus_cartera ");  
		stringSqlQuery.append("                    , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) cartera ");  
		stringSqlQuery.append("                    , max(case when ac.id_transaccion in (245,248,254) and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vencido   ");
		stringSqlQuery.append("                    , max(case when ct.id_proceso = 13 and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vigente    ");
		stringSqlQuery.append("                    , max(case when ct.id_proceso = 1 and ac.reverso = 1 then co.id_periodo else null end) p_alta    ");
		stringSqlQuery.append("                    , max(case when ac.id_transaccion in (258) then co.id_periodo else null end) p_fallido    ");
		stringSqlQuery.append("                      from contabilidad co   ");
		stringSqlQuery.append("                      inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");   
		stringSqlQuery.append("                      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion    ");
		stringSqlQuery.append("                      inner join operaciones op on ac.id_oper = op.id_oper and op.fecha_activacion > to_date('01012015','ddmmrrrr') ");  
		stringSqlQuery.append("                      inner join Fmatf_t_Cat_Propietario cp on op.id_propietario = cp.id_propietario    ");
		stringSqlQuery.append("                      left join vw_fecha_periodo_conta vfpc on co.id_periodo = vfpc.ID_PERIODO   ");
		stringSqlQuery.append("                      where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201,51400000) ");  
		stringSqlQuery.append("                      and nvl(cp.fecha_venta,sysdate) > vfpc.Fecha_inicio      ");
		stringSqlQuery.append("                      and op.id_tipo_cartera = 2 and op.id_propietario = 1 ");
		stringSqlQuery.append("                      group by ac.id_oper, co.id_periodo, op.id_tipo_cartera, op.id_estatus_cartera ");   
		stringSqlQuery.append("             ) a   ");
		stringSqlQuery.append("             group by a.id_oper, a.id_periodo, a.id_tipo_cartera, a.id_estatus_cartera ");  
		stringSqlQuery.append("        ) cnt   ");
		stringSqlQuery.append(" 	) c ");
		stringSqlQuery.append(" 	where c.id_periodo in (:periodo) ");  
		stringSqlQuery.append(" 	group by c.id_tipo_cartera, case when c.estatus = 0 then 2 else 1 end,c.id_periodo, c.id_oper, c.estatus,c.p_fallido, c.cartera ");
		stringSqlQuery.append(" ) fall on fall.id_oper = ope.id_oper ");	
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("    	select ef.id_persona, ef.tipo_persona ");  
		stringSqlQuery.append("     , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");  
		stringSqlQuery.append("    	from fmatf_t_edos_financieros ef    ");
		stringSqlQuery.append("    	where ef.id_periodo <= :periodo   ");
		stringSqlQuery.append("    	group by  ef.id_persona, ef.tipo_persona "); 
		stringSqlQuery.append(" ) edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona ");
		stringSqlQuery.append("left join (  ");		
		stringSqlQuery.append("     select tot.contrato  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.voluntad_pago else 0 end) t1_vol_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pendiente else 0 end) t1_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) t0_exigible  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) t0_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) t0_pendiente  ");
		stringSqlQuery.append("      from (  ");		
		stringSqlQuery.append("           select t.contrato , t.periodo , t.exigible_mes , t.monto_exigible monto_exigible_acumulado  ");
		stringSqlQuery.append("           , t.pago , t.monto_exigible - t.pago pendiente  ");
		stringSqlQuery.append("           , ROUND(CASE WHEN t.monto_exigible = 0 THEN 1  ELSE t.pago / t.monto_exigible END,2) voluntad_pago  ");
		stringSqlQuery.append("           from (  ");
		stringSqlQuery.append("                select ov.contrato , ov.periodo , nvl(exg.mensualidad,0)  exigible_mes  ");
		stringSqlQuery.append("                , nvl(cbr.pago,0) pago  ");
		stringSqlQuery.append("                , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible  ");
		stringSqlQuery.append("                from  (  ");
		stringSqlQuery.append("                      select v.periodo, op.id_oper, op.contrato  ");
		stringSqlQuery.append("                      from (  ");
		stringSqlQuery.append("                           select o.id_oper, to_number(o.numero_contrato) contrato  ");
		stringSqlQuery.append("                           from operaciones o  ");
		stringSqlQuery.append("                           inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("                           inner join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER");
		stringSqlQuery.append("                           where o.id_propietario in (:idPropietario) ");
		stringSqlQuery.append("						      and o.id_tipo_cartera in (:tipoCartera) ");		
		stringSqlQuery.append("                           ) op , ( select v.ID_PERIODO, v.PERIODO  ");
		stringSqlQuery.append("                                   from vw_fecha_periodo_conta v  ");
		stringSqlQuery.append("                                   union  ");
		stringSqlQuery.append("                                   select 0 ID_PERIODO , '200806' periodo  ");
		stringSqlQuery.append("                                   from cat_periodos_contables cpc  ");
		stringSqlQuery.append("                                   where cpc.id_periodo = 1  ) v  ");
		stringSqlQuery.append("                 ) ov left outer join (  ");
		stringSqlQuery.append("                      select a.id_oper  ");
		stringSqlQuery.append("                      , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo  ");
		stringSqlQuery.append("                      , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva else 0 end) mensualidad  ");
		stringSqlQuery.append("                      from  amortizaciones a  ");
		stringSqlQuery.append("                      group by a.id_oper ");
		stringSqlQuery.append("                      , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')  ");
		stringSqlQuery.append("                 ) exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo  ");
		stringSqlQuery.append("                 left join (  ");
		stringSqlQuery.append("                      select ant.id_oper  ");
		stringSqlQuery.append("                      , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo  ");
		stringSqlQuery.append("                      , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago  ");
		stringSqlQuery.append("                      from (  ");
		stringSqlQuery.append("                                 select ca.id_oper ");
		stringSqlQuery.append("                                 , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1) ");
		stringSqlQuery.append("                                                 else  ");
		stringSqlQuery.append("                                                      case when c.fecha_cobro > a.fecha_fin ");
		stringSqlQuery.append("                                                           then add_months(c.fecha_cobro,-1) ");
		stringSqlQuery.append("                                                           else c.fecha_cobro ");
		stringSqlQuery.append("                                                      end  ");
		stringSqlQuery.append("                                                 end)  mes_aplicacion  ");
		stringSqlQuery.append("                                 , c.fecha_cobro                 ");
		stringSqlQuery.append("                                 , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro  ");
		stringSqlQuery.append("                                 , nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0) cobro_disperso  ");
		stringSqlQuery.append("                                 from cobros_amortizacion ca  ");
		stringSqlQuery.append("                                 inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("                                 inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("                                 left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("                                 inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= cpc.fecha_fin ");
		stringSqlQuery.append("                                 order by c.fecha_cobro desc ");
		stringSqlQuery.append("                       ) ant  ");
		stringSqlQuery.append("                       group by ant.id_oper  ");
		stringSqlQuery.append("                       , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm')  ");
		stringSqlQuery.append("                  ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo ");
		stringSqlQuery.append("               ) t  ");
		stringSqlQuery.append("         ) tot  ");
		stringSqlQuery.append("         left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo - 1   ");
		stringSqlQuery.append("         group by tot.contrato  ");
		stringSqlQuery.append(") tes on to_number(ope.numero_contrato) = tes.contrato ");
//		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select last_day(mcv.fecha_cotizacion) fecha_ult_cot ");
		stringSqlQuery.append("    , max(mcv.valor) keep (dense_rank last order by mcv.fecha_cotizacion) valor  ");
		stringSqlQuery.append("    from fmatf_t_mercado_cambi_val mcv  ");
		stringSqlQuery.append("    where mcv.id_indicador = 3  ");
		stringSqlQuery.append("    group by last_day(mcv.fecha_cotizacion) ");
		stringSqlQuery.append(") udi on vfpc.fecha_fin = udi.fecha_ult_cot ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where ope.id_propietario = :idPropietario ");
		if(reporte.equals(64L)){
			stringSqlQuery.append(" and (nvl(edf.VENTAS_ANUALES,0) / udi.valor) < 14000000 ");
		}else if(reporte.equals(69L)){
			stringSqlQuery.append(" and (nvl(edf.VENTAS_ANUALES,0) / udi.valor) >= 14000000 ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
//		query.setParameter("valor", valor);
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
		query.addEntity(SqlReporte04640469.class);
	}

}
