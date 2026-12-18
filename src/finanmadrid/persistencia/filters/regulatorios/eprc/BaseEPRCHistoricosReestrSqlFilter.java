package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCHistoricos;

/**
 * Extrae información base de montos y pagos exigibles de contratos que quedaron en estatus reestructurados
 * @author MCHAVEZ
 * @since 21/07/2025 
 *
 */
public class BaseEPRCHistoricosReestrSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long idOper;
	
	public BaseEPRCHistoricosReestrSqlFilter(Long idPeriodo, Long idOper) {
		super();
		this.idPeriodo = idPeriodo;
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("    select tot.id_oper ");
//		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.exigible_mes else 0 end) t4_exigible ");
//		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t4_exigible_mas_pendiente ");
//		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pago else 0 end) t4_pago ");
//		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.voluntad_pago else 0 end) t4_vol_pago ");
//		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pendiente else 0 end) t4_pendiente ");
		stringSqlQuery.append("    , null t4_exigible ");
		stringSqlQuery.append("    , null t4_exigible_mas_pendiente ");
		stringSqlQuery.append("    , null t4_pago ");
		stringSqlQuery.append("    , null t4_vol_pago ");
		stringSqlQuery.append("    , null t4_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.exigible_mes else 0 end) t3_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t3_exigible_mas_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pago else 0 end) t3_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.voluntad_pago else 0 end) t3_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pendiente else 0 end) t3_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.exigible_mes else 0 end) t2_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t2_exigible_mas_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pago else 0 end) t2_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.voluntad_pago else 0 end) t2_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pendiente else 0 end) t2_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.exigible_mes else 0 end) t1_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t1_exigible_mas_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pago else 0 end) t1_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.voluntad_pago else 0 end) t1_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pendiente else 0 end) t1_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) t0_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente   ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) t0_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) t0_pendiente ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("     from (  ");
		stringSqlQuery.append("          select t.id_oper, t.contrato , t.periodo , t.exigible_mes , t.monto_exigible monto_exigible_acumulado ");
		stringSqlQuery.append("          , t.pago , t.monto_exigible - t.pago pendiente ");
		stringSqlQuery.append("          , ROUND(CASE WHEN t.monto_exigible = 0 or to_date(t.periodo,'yyyymm')+1 between nvl(cd.fecha_inicio,to_date('01011900','ddmmyyyy')) and nvl(cd.fecha_fin,to_date('01011900','ddmmyyyy')) THEN 1  ELSE t.pago / t.monto_exigible END,6) voluntad_pago ");
		stringSqlQuery.append("          from ( ");
		stringSqlQuery.append("               select ov.contrato, ov.id_oper, ov.periodo , nvl(exg.mensualidad,0)  exigible_mes ");
		stringSqlQuery.append("               , nvl(cbr.pago,0) pago ");
		stringSqlQuery.append("               , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible ");
		stringSqlQuery.append("               from  ( ");
		stringSqlQuery.append("                     select v.periodo, op.id_oper, op.contrato ");
		stringSqlQuery.append("                     from ( ");
		stringSqlQuery.append("                            select o.id_oper, to_number(o.numero_contrato) contrato ");
		stringSqlQuery.append("                            from operaciones o ");
		stringSqlQuery.append("                            left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper   ");
		stringSqlQuery.append("                            left join FMATF_T_CONTINGENCIA_DETALLE cd on o.id_oper = cd.id_oper ");
		stringSqlQuery.append("                            left join vw_fecha_periodo_conta vfpc on vfpc.ABIERTO = 'S' ");
		stringSqlQuery.append("                            where po.cve_status in (7,8,19,20,23,25,31) and o.id_propietario = 1 and o.id_tipo_cartera = 1  ");
		stringSqlQuery.append("                            and (cd.id_oper is null or (cd.id_oper is not null and vfpc.Fecha_fin not between cd.fecha_inicio and cd.fecha_fin)) ");
		stringSqlQuery.append("                          ) op   ");
		stringSqlQuery.append("                       , (   ");
		stringSqlQuery.append("                            select v.ID_PERIODO, v.PERIODO ");
		stringSqlQuery.append("                            from vw_fecha_periodo_conta v ");
		stringSqlQuery.append("                            union ");
		stringSqlQuery.append("                            select 0 ID_PERIODO , '200806' periodo ");
		stringSqlQuery.append("                            from cat_periodos_contables cpc ");
		stringSqlQuery.append("                            where cpc.id_periodo = 1 ");
		stringSqlQuery.append("                        ) v ");
		stringSqlQuery.append("                ) ov left outer join ( ");
		stringSqlQuery.append("                     select a.id_oper ");
		stringSqlQuery.append("                     , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo ");
		stringSqlQuery.append("                     , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva + nvl(aa.comision,0) + nvl(aa.iva_comision,0) else 0 end) mensualidad ");
		stringSqlQuery.append("                     from  amortizaciones a ");
		stringSqlQuery.append("                     left join fmatf_t_bit_comision_interes aa on aa.id_oper = a.id_oper and aa.recibo = a.numero_recibo ");
		stringSqlQuery.append("                     group by a.id_oper   ");
		stringSqlQuery.append("                     , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') ");
		stringSqlQuery.append("                ) exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo ");
		stringSqlQuery.append("                left join ( ");
		stringSqlQuery.append("                     select ant.id_oper ");
		stringSqlQuery.append("                     , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo ");
		stringSqlQuery.append("                     , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago ");
		stringSqlQuery.append("                     from ( ");
		stringSqlQuery.append("                                select ca.id_oper   ");
		stringSqlQuery.append("                                , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1)   ");
		stringSqlQuery.append("                                                else ");
		stringSqlQuery.append("                                                     case when c.fecha_cobro > a.fecha_fin   ");
		stringSqlQuery.append("                                                          then add_months(c.fecha_cobro,-1)   ");
		stringSqlQuery.append("                                                          else c.fecha_cobro   ");
		stringSqlQuery.append("                                                     end ");
		stringSqlQuery.append("                                                end)  mes_aplicacion ");
		stringSqlQuery.append("                                , c.fecha_cobro                ");
		stringSqlQuery.append("                                , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro ");
		stringSqlQuery.append("                                , nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0) + nvl(sci.comision,0) + nvl(sci.iva_comision,0) cobro_disperso "); 
		stringSqlQuery.append("                                from cobros_amortizacion ca ");
		stringSqlQuery.append("                                left join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                                left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                                left join cobros c on dc.id_cobro = c.id_cobro   ");
		
		stringSqlQuery.append("                                left join ( ");
		stringSqlQuery.append("                                	        select aa.id_oper, aa.recibo, aa.id_det_cobro, sum(nvl(aa.comision,0)) comision, sum(nvl(aa.iva_comision,0)) iva_comision ");
		stringSqlQuery.append("                                	        from fmatf_t_saldo_comision_interes aa ");
		stringSqlQuery.append("                                	        group by aa.id_oper, aa.recibo, aa.id_det_cobro ");
		stringSqlQuery.append("                                	        ) sci on ca.id_oper = sci.id_oper and ca.numero_recibo = sci.recibo and ca.id_det_cobro = sci.id_det_cobro ");
		
		stringSqlQuery.append("                                left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo  ");
		stringSqlQuery.append("                                where trunc(c.fecha_cobro) <= cpc.fecha_fin   ");
		stringSqlQuery.append("                                order by c.fecha_cobro desc   ");
		stringSqlQuery.append("                      ) ant ");
		stringSqlQuery.append("                      group by ant.id_oper ");
		stringSqlQuery.append("                      , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') ");
		stringSqlQuery.append("                 ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo   ");
		stringSqlQuery.append("              ) t ");
		stringSqlQuery.append("              left join FMATF_T_CONTINGENCIA_DETALLE cd on t.id_oper = cd.id_oper ");
		stringSqlQuery.append("        ) tot ");
		stringSqlQuery.append("        left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo - 1          ");


	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        where tot.id_oper in (:idOper) ");
		stringSqlQuery.append("        group by tot.id_oper ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", idPeriodo);
		query.setParameter("idOper", idOper);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCHistoricos.class);
	}


	



}
