package finanmadrid.persistencia.filters.procesos.cierre;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlTraspasoACarteraVigente;

/**
 * 
 * @author amarroqu
 *
 */
public class TraspasoACarteraVigenteSqlFilter extends SqlFilter {

	private Date fechaFinPeriodo;
	
	public TraspasoACarteraVigenteSqlFilter(final Date fechaFinPeriodo) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
			stringSqlQuery.append(" select  op.id_oper ");
			stringSqlQuery.append(", op.id_tipo_reneg ");
			stringSqlQuery.append(", tes.t0_vol_pago  ");
			stringSqlQuery.append(", tes.t1_vol_pago  ");
			stringSqlQuery.append(", tes.t2_vol_pago ");
			
		}
	
		@Override
		protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
			stringSqlQuery.append("from operaciones op ");
			stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
			stringSqlQuery.append("inner join (  ");
			stringSqlQuery.append("     select tot.contrato  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pago else 0 end) t2_pago  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.voluntad_pago else 0 end) t2_vol_pago  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pago else 0 end) t1_pago  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.voluntad_pago else 0 end) t1_vol_pago       ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pendiente else 0 end) t1_pendiente  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) t0_exigible  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) t0_pago  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago  ");
			stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) t0_pendiente  ");
			stringSqlQuery.append("      from (  ");
			stringSqlQuery.append("           select t.contrato , t.periodo , t.exigible_mes , t.monto_exigible monto_exigible_acumulado  ");
			stringSqlQuery.append("           , t.pago , t.monto_exigible - t.pago pendiente  ");
			stringSqlQuery.append("           , ROUND(CASE WHEN t.monto_exigible = 0 THEN 0  ELSE ROUND(t.pago,2) / ROUND(t.monto_exigible,2) END,2) voluntad_pago  ");
			stringSqlQuery.append("           from (  ");
			stringSqlQuery.append("                select ov.contrato , ov.periodo , nvl(exg.mensualidad,0)  exigible_mes  ");
			stringSqlQuery.append("                , nvl(cbr.pago,0) pago  ");
			stringSqlQuery.append("                , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible  ");
			stringSqlQuery.append("                from  (  ");
			stringSqlQuery.append("                      select v.periodo, op.id_oper, op.contrato  ");
			stringSqlQuery.append("                      from (  ");
			stringSqlQuery.append("                           select o.id_oper, to_number(o.numero_contrato) contrato  ");
			stringSqlQuery.append("                           from operaciones o  ");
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
			stringSqlQuery.append("                                 select ca.id_oper                                   ");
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
			stringSqlQuery.append("                                 inner join cobros c on dc.id_cobro = c.id_cobro ");
			stringSqlQuery.append("                                 order by c.fecha_cobro desc ");
			stringSqlQuery.append("                       ) ant  ");
			stringSqlQuery.append("                       group by ant.id_oper  ");
			stringSqlQuery.append("                       , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm')  ");
			stringSqlQuery.append("                  ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo ");
			stringSqlQuery.append("               ) t  ");
			stringSqlQuery.append("         ) tot  ");
			stringSqlQuery.append("         left join VW_FECHA_PERIODO_CONTA cpc on trunc(cpc.fecha_fin) = add_months(:fechaFinPeriodo,-1)    ");
			stringSqlQuery.append("         group by tot.contrato  ");
			stringSqlQuery.append(") tes on to_number(op.numero_contrato) = tes.contrato ");
			stringSqlQuery.append("where op.id_estatus_cartera = :estatusCartera ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("estatusCartera", EstatusCartera.VENCIDO.getId());
		query.setParameter("fechaFinPeriodo", fechaFinPeriodo);
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlTraspasoACarteraVigente.class);
	}

}
