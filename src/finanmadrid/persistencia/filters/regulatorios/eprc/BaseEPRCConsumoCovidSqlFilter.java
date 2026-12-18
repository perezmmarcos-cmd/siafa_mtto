package finanmadrid.persistencia.filters.regulatorios.eprc;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo;

/**
 * Extrae información base para el calculo de reservas preventicas EPRC
 *  
 * @author amarroqu
 *
 */
public class BaseEPRCConsumoCovidSqlFilter extends SqlFilter {
	
	private Date fechaFinPeriodo;
	private Long idPropietario;
	private Long tipoCartera;
	private Long estatusCartera;
	private Long idOper;

	public BaseEPRCConsumoCovidSqlFilter(Date fechaFinPeriodo, Long idOper) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
		this.idOper = idOper;
	}
	
	public BaseEPRCConsumoCovidSqlFilter(Date fechaFinPeriodo, Long idPropietario, Long tipoCartera, Long estatusCartera) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
		this.idPropietario = idPropietario;
		this.tipoCartera = tipoCartera;
		this.estatusCartera = estatusCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("select ");
		stringSqlQuery.append(" ope.id_propietario, vcp.tp tipo_persona ");
		stringSqlQuery.append(", trunc(ope.fecha_firma) fecha_registro ");
		stringSqlQuery.append(", trunc(ope.fecha_activacion) fecha_activacion ");
		stringSqlQuery.append(", add_months(ria.fecha_inicio,cot.vigencia) fecha_vencimiento ");
		stringSqlQuery.append(", to_number(ope.numero_contrato) numero_contrato ");
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente "); 
		stringSqlQuery.append(", vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end) numero_cliente ");

		stringSqlQuery.append(", nvl(sdo.capital,0) saldo_capital ");
		stringSqlQuery.append(", 0 comision_apertura ");
		stringSqlQuery.append(", nvl(sdo.interes,0) interes_devengado ");

		stringSqlQuery.append(", add_months(ria.fecha_inicio,cot.vigencia) vto_contrato "); 
		stringSqlQuery.append(", cot.valor_factura ");
		stringSqlQuery.append(", ria.insoluto_inicial - cot.COMISION_APERTURA  importe_financiado "); 
		stringSqlQuery.append(", cot.vigencia ");
 	
		stringSqlQuery.append(", ria.ultima_fecha_cobro fecha_pago ");
		stringSqlQuery.append(", ria.fecha_vencimiento_pago vto_periodo_actual "); 
		stringSqlQuery.append(", nvl(ria2.meses_atraso,0) meses_atraso_ria ");

		stringSqlQuery.append(", tes.t4_exigible , tes.t4_exigible_mas_pendiente , tes.t4_pago , tes.t4_vol_pago , tes.t4_pendiente ");   
		stringSqlQuery.append(", tes.t3_exigible , tes.t3_exigible_mas_pendiente , tes.t3_pago , tes.t3_vol_pago , tes.t3_pendiente "); 
		stringSqlQuery.append(", tes.t2_exigible , tes.t2_exigible_mas_pendiente , tes.t2_pago , tes.t2_vol_pago , tes.t2_pendiente ");
		stringSqlQuery.append(", tes.t1_exigible , tes.t1_exigible_mas_pendiente , tes.t1_pago , tes.t1_vol_pago , tes.t1_pendiente ");
		stringSqlQuery.append(", tes.t0_exigible , tes.t0_exigible_mas_pendiente , tes.t0_pago , tes.t0_vol_pago , tes.t0_pendiente ");

		stringSqlQuery.append(", ppa.ppa ");
		stringSqlQuery.append(", vbf.Valor_Fact_Vehiculo + vbf.Localizador  + vbf.Garantia_Extendida  + vbf.Accesorios  vbf ");
		stringSqlQuery.append(", nvl(ria2.recibos_impagados,0) facturaciones_impagadas ");
		stringSqlQuery.append(", cd.fecha_inicio covid_fecha_inicio ");
		stringSqlQuery.append(", cd.fecha_fin covid_fecha_fin ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones ope  ");
		stringSqlQuery.append("inner join prospecto_operaciones po on ope.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("left join FMATF_T_CONTINGENCIA_DETALLE cd on ope.id_oper = cd.id_oper ");
		stringSqlQuery.append("left join cat_status_operacion cso on po.cve_status = cso.cve_status ");		
		stringSqlQuery.append("left join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER ");		
		stringSqlQuery.append("left join fmatf_t_ppa ppa on ope.id_oper = ppa.id_oper ");
		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("          select ac.id_oper ");
		stringSqlQuery.append("          , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append("          , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
		stringSqlQuery.append("          , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision ");
		stringSqlQuery.append("          from contabilidad co ");
		stringSqlQuery.append("          inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("          left join VW_FECHA_PERIODO_CONTA cpc on trunc(cpc.fecha_fin) = :fechaFinPeriodo ");
		stringSqlQuery.append("          where ac.id_cuenta in (14080200,14080201,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14010309)  ");
		stringSqlQuery.append("          and co.id_periodo <= cpc.id_periodo ");
		stringSqlQuery.append("          group by ac.id_oper       ");
		stringSqlQuery.append(") sdo on ope.id_oper = sdo.id_oper ");
		
		stringSqlQuery.append("left join (  ");		
		stringSqlQuery.append("     select tot.contrato  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.exigible_mes else 0 end) t4_exigible  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t4_exigible_mas_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pago else 0 end) t4_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.voluntad_pago else 0 end) t4_vol_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pendiente else 0 end) t4_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.exigible_mes else 0 end) t3_exigible  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t3_exigible_mas_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pago else 0 end) t3_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.voluntad_pago else 0 end) t3_vol_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pendiente else 0 end) t3_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.exigible_mes else 0 end) t2_exigible  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t2_exigible_mas_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pago else 0 end) t2_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.voluntad_pago else 0 end) t2_vol_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pendiente else 0 end) t2_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.exigible_mes else 0 end) t1_exigible  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t1_exigible_mas_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pago else 0 end) t1_pago  ");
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
		stringSqlQuery.append("           , ROUND(CASE WHEN t.monto_exigible = 0 or to_date(t.periodo,'yyyymm')+1 between nvl(cd.fecha_inicio,to_date('01011900','ddmmyyyy')) and nvl(cd.fecha_fin,to_date('01011900','ddmmyyyy')) THEN 1  ELSE t.pago / t.monto_exigible END,6) voluntad_pago   ");
		stringSqlQuery.append("           from (  ");
		stringSqlQuery.append("                select ov.contrato, ov.id_oper, ov.periodo , nvl(exg.mensualidad,0)  exigible_mes  ");
		stringSqlQuery.append("                , nvl(cbr.pago,0) pago  ");
		stringSqlQuery.append("                , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible  ");
		stringSqlQuery.append("                from  (  ");
		stringSqlQuery.append("                      select v.periodo, op.id_oper, op.contrato  ");
		stringSqlQuery.append("                      from (  ");
		stringSqlQuery.append("                           select o.id_oper, to_number(o.numero_contrato) contrato  ");
		stringSqlQuery.append("                           from operaciones o  ");
		stringSqlQuery.append("                           inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("                           left join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER");
		stringSqlQuery.append("                           where 1=1 ");
		if (idPropietario != null) {
			stringSqlQuery.append("                           and o.id_propietario in (:propietario) ");
		}
		if (tipoCartera != null) {
			stringSqlQuery.append("						      and o.id_tipo_cartera in (:tipoCartera) ");
		}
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
		stringSqlQuery.append("                                 inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
		stringSqlQuery.append("                                 order by c.fecha_cobro desc ");
		stringSqlQuery.append("                       ) ant  ");
		stringSqlQuery.append("                       group by ant.id_oper  ");
		stringSqlQuery.append("                       , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm')  ");
		stringSqlQuery.append("                  ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo ");
		stringSqlQuery.append("               ) t  ");
		stringSqlQuery.append("               left join FMATF_T_CONTINGENCIA_DETALLE cd on t.id_oper = cd.id_oper ");
		stringSqlQuery.append("         ) tot  ");
		stringSqlQuery.append("         left join VW_FECHA_PERIODO_CONTA cpc on trunc(cpc.fecha_fin) = add_months(:fechaFinPeriodo,-1)    ");
		stringSqlQuery.append("         group by tot.contrato  ");
		stringSqlQuery.append(") tes on to_number(ope.numero_contrato) = tes.contrato ");
		
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select vpvc.id_pros_oper ");
		stringSqlQuery.append("     , cot.VALOR_VEHICULO valor_factura ");
		stringSqlQuery.append("     , vw_pros_acc.COMISION_APERTURA ");
		stringSqlQuery.append("     , cot.PLAZO vigencia ");
		stringSqlQuery.append("     , cot.VALOR_VEHICULO vbf ");
		stringSqlQuery.append("     , ci.valor iva ");
		stringSqlQuery.append("     from vw_pros_vehiculo_cotizacion vpvc  ");
		stringSqlQuery.append("     inner join prospecto_operaciones po on vpvc.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");		
		stringSqlQuery.append("     inner join operaciones op on po.id_pros_oper = op.id_pros_oper  ");
		
		if (idPropietario != null) {
			stringSqlQuery.append("     and op.id_propietario in (:propietario) ");
		}
		if (tipoCartera != null) {
			stringSqlQuery.append("     and op.id_tipo_cartera in (:tipoCartera) ");
		}
		stringSqlQuery.append("     left join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("     left join COTIZACIONES cot ON vpvc.id_cotizacion  = cot.ID_COTIZACION  ");
		stringSqlQuery.append("     left join cat_iva ci on cot.cve_iva = ci.cve_iva  ");
		stringSqlQuery.append("     left join VW_PROS_ACCESORIOS_FINANCIADOS vw_pros_acc ON po.id_pros_oper = vw_pros_acc.ID_PROS_OPER ");
		stringSqlQuery.append(") cot on ope.id_pros_oper = cot.id_pros_oper ");
		
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("SELECT a.id_oper ");
			stringSqlQuery.append(", max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");
			
			stringSqlQuery.append(", min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(:fechaFinPeriodo),1),a.fecha_fin) > 0 "); 
				stringSqlQuery.append("then a.fecha_fin else add_months(trunc(:fechaFinPeriodo),-1) end)+1 fecha_vencimiento_pago ");
			
				stringSqlQuery.append(", max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(:fechaFinPeriodo),1),a.fecha_fin) > 0 "); 
				stringSqlQuery.append("then MONTHS_BETWEEN(trunc(:fechaFinPeriodo),a.fecha_fin) else 0 end) meses_atraso ");          

			stringSqlQuery.append(", sum(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(trunc(:fechaFinPeriodo),a.fecha_fin) > 0 "); 
				stringSqlQuery.append("then 1 else 0 end) facturaciones_impagadas ");	
				
			stringSqlQuery.append(", max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio "); 
			stringSqlQuery.append(", max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible ");
			stringSqlQuery.append(", max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial ");          
			stringSqlQuery.append(", sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
			stringSqlQuery.append("FROM amortizaciones a ");
			stringSqlQuery.append("LEFT OUTER JOIN ( ");
				stringSqlQuery.append("SELECT ca.id_oper ");
				stringSqlQuery.append(",ca.numero_recibo ");
				stringSqlQuery.append(", max(c.fecha_cobro) ultima_fecha_cobro ");
				stringSqlQuery.append(",SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");
				stringSqlQuery.append(",SUM(NVL(ca.interes,0)) cobro_amort_interes ");
				stringSqlQuery.append(",SUM(NVL(ca.iva,0)) cobro_amort_iva ");
				stringSqlQuery.append(",SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe "); 
				stringSqlQuery.append("FROM cobros_amortizacion ca ");
				stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
				stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
				stringSqlQuery.append("GROUP BY ca.id_oper, ca.numero_recibo ");
			stringSqlQuery.append(") cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo "); 
			stringSqlQuery.append("group by a.id_oper ");
		stringSqlQuery.append(") ria on ope.id_oper = ria.id_oper ");				
		stringSqlQuery.append("left outer join (  ");
		stringSqlQuery.append("      SELECT a.id_oper ");
		stringSqlQuery.append("      , case when max(MONTHS_BETWEEN(cpc.fecha_fin,a.fecha_fin)) < max(ROUND(MONTHS_BETWEEN(cpc.fecha_fin,nvl(cd.fecha_inicio,cpc.fecha_fin)))) then 0 ");
		stringSqlQuery.append("             else max(MONTHS_BETWEEN(cpc.fecha_fin,a.fecha_fin)) - max(ROUND(MONTHS_BETWEEN(cpc.fecha_fin,nvl(cd.fecha_inicio,cpc.fecha_fin)))) end meses_atraso ");
		stringSqlQuery.append("      , sum(case when a.fecha_fin +1 not between nvl(cd.fecha_inicio,to_date('01011900','ddmmrrrr')) and nvl(cd.fecha_fin,to_date('01011900','ddmmrrrr')) then 1 else 0 end) recibos_impagados ");
		stringSqlQuery.append("      FROM amortizaciones a ");
		stringSqlQuery.append("      left join operaciones op on a.id_oper = op.id_oper ");
		stringSqlQuery.append("      left join FMATF_T_CONTINGENCIA_DETALLE cd on op.id_oper = cd.id_oper ");
		stringSqlQuery.append("      left join (  ");
		stringSqlQuery.append("            SELECT ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("            ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("            FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("            left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("            left join cobros c on dc.id_cobro = c.id_cobro  ");
		stringSqlQuery.append("            left join VW_FECHA_PERIODO_CONTA cpc on cpc.fecha_fin = :fechaFinPeriodo ");
		stringSqlQuery.append("            where trunc(c.fecha_cobro) <= cpc.fecha_fin ");
		stringSqlQuery.append("            GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("      ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo   ");
		stringSqlQuery.append("      left join VW_FECHA_PERIODO_CONTA cpc on cpc.fecha_fin = :fechaFinPeriodo ");
		stringSqlQuery.append("      where ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
		stringSqlQuery.append("      and a.fecha_fin <= add_months(cpc.fecha_fin,-1)   ");
		stringSqlQuery.append("      and op.id_tipo_cartera = 1 ");
		stringSqlQuery.append("      group by a.id_oper ");
		stringSqlQuery.append(") ria2 on ope.id_oper = ria2.id_oper ");

		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("select op.id_oper ");
			stringSqlQuery.append(", nvl(m.valor_vehiculo,0) Valor_Fact_Vehiculo ");
			stringSqlQuery.append(", nvl(m.Localizador,0) Localizador ");
			stringSqlQuery.append(", nvl(m.Garantia_Extendida,0) Garantia_Extendida ");
			stringSqlQuery.append(", nvl(m.Accesorios,0) Accesorios ");
			stringSqlQuery.append(", nvl(m.Otros_Gastos,0) Otros_Gastos ");
			stringSqlQuery.append("from operaciones op ");
			stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");					
			stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("      select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios, ");
			stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) Otros_Gastos ");
			stringSqlQuery.append("      from prospecto_operaciones po ");
			stringSqlQuery.append("      inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper ");
			stringSqlQuery.append("      left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
			stringSqlQuery.append("      left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion ");
			stringSqlQuery.append("      group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo ");
			stringSqlQuery.append(") m on op.id_pros_oper = m.id_pros_oper ");
			stringSqlQuery.append("where 1=1 ");
			if (idPropietario != null) {
				stringSqlQuery.append(" and  op.id_propietario in (:propietario) ");
			}
			if (tipoCartera != null) {
				stringSqlQuery.append(" and  op.id_tipo_cartera  in (:tipoCartera) ");
			}
			
		stringSqlQuery.append(") vbf on ope.id_oper = vbf.id_oper ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where ope.fecha_activacion < :fechaFinPeriodo+1 ");
//		stringSqlQuery.append("and to_number(ope.numero_contrato) in (802007491,804008080,807009250,810009924,812010278,905010836,907011219,907011239,910011699,912012044,1003012568,1005012739,1005012791,1005012808,1005012820,1005012873,1006012996,1006013009,1007013128,1007013152,1007013212,1007013258,1008013323,1008013328,1009013439,1009013461,1010013649,1010013668,1010013699,1010013704,1011013827,1011013903,1012013972,1102014255,1103014418,1103014522,1104014683,1104014689,1105014736,1107015063,1107015086,1107015089,1107015191,1107015192,1108015202,1108015309,1108015311,1109015481,1109015591,1109015594,1109015595,1110015906,1111016018,1111016022,1111016040,1111016051,1111016122,1112016168,1112016182,1112016272,1112016325,1201016470,1201016544,1203016794,1203016797,1203016836,1204017044,1205017195,1206017301,1207017402,10906011036,10908011302,11109015635,11110015866,11112016247,21103014498) ");
		
		if (tipoCartera != null) {
			stringSqlQuery.append("and ope.id_tipo_cartera = :tipoCartera ");
		}
		
		if (idPropietario != null) {
			stringSqlQuery.append("and ope.id_propietario in (:propietario) ");
		}
		
		if (idOper != null) {
			stringSqlQuery.append("and ope.id_oper = :idOper ");
		}
		
		
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaFinPeriodo", fechaFinPeriodo);
		
		if (estatusCartera != null) {
			EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(estatusCartera);
			query.setParameterList("carteraViva", estatusOperacionGrupo.getGroup());
		} 
		
		if (tipoCartera != null) {
			query.setParameter("tipoCartera", tipoCartera);	
		} 
		
		if (idPropietario != null) {
			Propietario propietario = Propietario.getById(idPropietario);
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
		
		if (idOper != null) {
			query.setParameter("idOper", idOper);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCBaseConsumo.class);
	}


	



}
