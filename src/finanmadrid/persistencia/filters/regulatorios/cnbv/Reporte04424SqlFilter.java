package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0420;

/**
 * 
 * 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class Reporte04424SqlFilter extends SqlFilter {
	
	private Long periodo;
//	private Long idEstatusCartera;
	
	public Reporte04424SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
//		this.idEstatusCartera = idEstatusCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select 1 id_estatus_cartera  ");
		stringSqlQuery.append(" , case when grouping(u.id_tipo_cartera) = 1 then 3 else u.id_tipo_cartera end id_tipo_cartera ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo - 1 then r.saldo_final else null end),0)) saldo_inicial ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.interes_dev else null end),0)) interes_dev ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.traspaso_vencido else null end),0)) traspaso_vencido ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.altas else null end),0)) altas ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.reversos else null end),0)) reversos ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.incrementos else null end),0)) incrementos ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.traspaso_vigente else null end),0)) traspaso_vigente ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.venta else null end),0)) venta ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.liquidaciones else null end),0)) liquidaciones ");
		stringSqlQuery.append(" , 0 reestructuras ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.fallidos else null end),0)) fallidos ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.anulados else null end),0)) anulados ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.cobranza else null end),0)) cobranza ");
		stringSqlQuery.append(" , sum(nvl(round(case when r.id_periodo = :periodo then r.saldo_final else null end),0)) saldo_final ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from ( ");
		stringSqlQuery.append("     select ctc.id_tipo_cartera, cec.id_estatus_cartera ");
		stringSqlQuery.append("     from fmatf_t_cat_tipos_Cartera ctc, fmatf_t_cat_estatus_cartera cec ");
		stringSqlQuery.append(" ) u  ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("         select c.id_tipo_cartera ");
		stringSqlQuery.append("         , case when c.estatus = 0 then 2 else 1 end id_estatus_cartera ");
		stringSqlQuery.append("         , c.id_periodo ");
		stringSqlQuery.append("         , sum(nvl(c.sldo_capital,0)) sldo_capital ");
		stringSqlQuery.append("         , sum(nvl(c.sldo_comision,0)) sldo_comision ");
		stringSqlQuery.append("         , sum(case when (c.estatus = 1 and (nvl(c.p_traspaso_vigente,0) <> c.id_periodo)  or (c.estatus = 0 and nvl(c.p_traspaso_vencido,0) = c.id_periodo)) and nvl(c.p_venta,0) <> c.id_periodo and nvl(c.p_anulado,0) <> c.id_periodo then nvl(c.interes_dev_mes,0) else 0 end) interes_dev "); 
		stringSqlQuery.append("         , sum(case when c.estatus = 1 and nvl(c.p_alta,0) = c.id_periodo then nvl(c.sldo_capital,0) + nvl(c.capital_cobrado_altas,0) else 0 end) altas  ");
		stringSqlQuery.append("         , sum(case when ((c.estatus = 1 and nvl(c.p_traspaso_vigente,0) <> c.id_periodo) or (c.estatus = 0 and nvl(c.p_traspaso_vencido,0) = c.id_periodo)) and nvl(c.p_venta,0) <> c.id_periodo then nvl(c.capital_reverso,0) + nvl(c.interes_reverso,0) else 0 end) reversos "); 
		stringSqlQuery.append("         , sum(case when ((c.estatus = 1 and nvl(c.p_traspaso_vigente,0) <> c.id_periodo) or (c.estatus = 0 and nvl(c.p_traspaso_vencido,0) = c.id_periodo)) and nvl(c.p_venta,0) <> c.id_periodo then nvl(c.capital_incremento,0) else 0 end) incrementos  ");
		stringSqlQuery.append("         , sum(case when nvl(c.p_traspaso_vigente,0) = c.id_periodo and nvl(c.p_venta,0) <> c.id_periodo then nvl(c.sldo_cartera,0) else 0 end) traspaso_vigente  ");
		stringSqlQuery.append("         , sum(case when ((c.estatus = 1 and nvl(c.p_traspaso_vigente,0) <> c.id_periodo) or (c.estatus = 0 and nvl(c.p_traspaso_vencido,0) = c.id_periodo)) and nvl(c.p_venta,0) = c.id_periodo then nvl(c.cartera,0)* -1 else 0 end) venta "); 
		stringSqlQuery.append("         , sum(case when c.estatus = 1 and nvl(c.p_liquidacion,0) = c.id_periodo then nvl(c.cobranza_liquidados,0) else 0 end) liquidaciones  ");
		stringSqlQuery.append("         , sum(case when c.estatus = 1 and nvl(c.p_fallido,0) = c.id_periodo then nvl(c.cartera,0) * -1 else 0 end) fallidos  ");
		stringSqlQuery.append("         , sum(case when c.estatus = 1 and nvl(c.p_anulado,0) = c.id_periodo then nvl(c.cartera,0) * -1 else 0 end) anulados  ");
		stringSqlQuery.append("         , sum(case when nvl(c.p_traspaso_vencido,0) = c.id_periodo and nvl(c.p_venta,0) <> c.id_periodo then nvl(c.sldo_cartera,0) else 0 end) traspaso_vencido "); 
		stringSqlQuery.append("         , sum(case when c.estatus = 1 or (c.estatus = 0 and nvl(c.p_traspaso_vencido,0) = c.id_periodo) then nvl(c.cobranza,0) else 0 end) cobranza  ");
		stringSqlQuery.append("         , sum(case when c.estatus = 1 then nvl(c.sldo_cartera,0) else 0 end) saldo_final "); 
		stringSqlQuery.append("         , max(c.estatus) estatus ");
		stringSqlQuery.append("         from ( ");
		stringSqlQuery.append("               select  cnt.id_oper, cnt.id_periodo,  cnt.id_tipo_cartera, cnt.id_estatus_cartera ");
		stringSqlQuery.append("               , cnt.cartera ");
		stringSqlQuery.append("               , cnt.capital             ");
		stringSqlQuery.append("               , cnt.comision ");
		stringSqlQuery.append("               , cnt.interes_dev_mes ");
		stringSqlQuery.append("               , cnt.interes_cobrado_mes ");
		stringSqlQuery.append("               , cnt.interes_dev_no_cbr ");
		stringSqlQuery.append("               , nvl(cbr.capital_incremento,0) capital_incremento ");
		stringSqlQuery.append("               , nvl(cbr.capital_reverso,0) capital_reverso       ");
		stringSqlQuery.append("               , nvl(cbr.capital_cobrado,0) + nvl(cbr.interes_cobrado,0)  cobranza       ");
		stringSqlQuery.append("               , nvl(cbr.capital_cobrado_liquidados,0) + nvl(cbr.interes_cobrado_liquidados,0) cobranza_liquidados ");
		stringSqlQuery.append("               , nvl(cbr.capital_cobrado_altas,0) capital_cobrado_altas ");
		stringSqlQuery.append("               , nvl(cbr.interes_reverso,0) interes_reverso       ");
		stringSqlQuery.append("               , cnt.p_ultimo_cobro ");
		stringSqlQuery.append("               , cnt.p_traspaso_vencido ");
		stringSqlQuery.append("               , cnt.p_traspaso_vigente       ");
		stringSqlQuery.append("               , cnt.p_alta  ");
		stringSqlQuery.append("               , cnt.p_anulado ");
		stringSqlQuery.append("               , cnt.p_venta ");
		stringSqlQuery.append("               , lq.p_liquidacion ");
		stringSqlQuery.append("               , cnt.p_fallido ");
		stringSqlQuery.append("               , sum( case when cnt.p_alta = cnt.id_periodo then 1 ");
		stringSqlQuery.append("                           when cnt.p_traspaso_vencido = cnt.id_periodo then -1 ");
		stringSqlQuery.append("                           when cnt.p_traspaso_vigente = cnt.id_periodo then 1  ");
		stringSqlQuery.append("                           else 0 end ");
		stringSqlQuery.append("                    ) over (partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) estatus ");
		stringSqlQuery.append("               , sum(nvl(cnt.capital,0)) over (partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) sldo_capital ");
		stringSqlQuery.append("               , sum(nvl(cnt.comision,0)) over (partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) sldo_comision ");
		stringSqlQuery.append("               , sum(nvl(cnt.interes_dev_no_cbr,0)) over (partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) sldo_int_dev_no_cbr              ");
		stringSqlQuery.append("               , sum(nvl(cnt.cartera,0)) over (partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) sldo_cartera ");
		stringSqlQuery.append("               , sum(nvl(cnt.cobranza,0)) over (partition by cnt.id_oper order by cnt.id_periodo asc rows unbounded preceding) sldo_cobranza         ");
		stringSqlQuery.append("               from ( ");
		stringSqlQuery.append("                    select a.id_oper, a.id_periodo, a.id_tipo_cartera, a.id_estatus_cartera ");
		stringSqlQuery.append("                    , sum(a.cartera) cartera ");
		stringSqlQuery.append("                    , sum(a.comision) comision ");
		stringSqlQuery.append("                    , sum(a.capital) capital ");
		stringSqlQuery.append("                    , sum(a.interes_dev_mes) interes_dev_mes ");
		stringSqlQuery.append("                    , sum(a.interes_cobrado_mes) interes_cobrado_mes ");
		stringSqlQuery.append("                    , sum(a.interes_dev_no_cbr) interes_dev_no_cbr ");
		stringSqlQuery.append("                    , sum(a.cobranza) cobranza ");
		stringSqlQuery.append("                    , max(a.p_ultimo_cobro) p_ultimo_cobro ");
		stringSqlQuery.append("                    , max(a.p_traspaso_vencido) p_traspaso_vencido ");
		stringSqlQuery.append("                    , max(a.p_traspaso_vigente) p_traspaso_vigente  ");
		stringSqlQuery.append("                    , max(a.p_alta) p_alta  ");
		stringSqlQuery.append("                    , max(a.p_anulado) p_anulado ");
		stringSqlQuery.append("                    , max(a.p_venta) p_venta         ");
		stringSqlQuery.append("                    , max(a.p_fallido) p_fallido ");
		stringSqlQuery.append("                    from (   ");
		stringSqlQuery.append("                         select ac.id_oper, co.id_periodo, op.id_tipo_cartera, op.id_estatus_cartera ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) cartera ");		
//		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) cartera ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) comision ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,14080200,14080201) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) capital                         ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (51400000) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) interes_dev_mes ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) interes_cobrado_mes ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) interes_dev_no_cbr ");
		stringSqlQuery.append("                        ,  sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,51400000) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) cobranza ");
		stringSqlQuery.append("                         , max(case when ct.id_proceso = 2 and ac.reverso = 1 then co.id_periodo else null end) p_ultimo_cobro ");
		stringSqlQuery.append("                         , max(case when ac.id_transaccion in (245,248,254) and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vencido ");
		stringSqlQuery.append("                         , max(case when ct.id_proceso = 13 and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vigente  ");
		stringSqlQuery.append("                         , max(case when ct.id_proceso = 1 and ac.reverso = 1 then co.id_periodo else null end) p_alta  ");
		stringSqlQuery.append("                         , max(case when ct.id_proceso = 1 and ac.reverso = 2 then co.id_periodo else null end) p_anulado  ");
		stringSqlQuery.append("                         , max(case when ac.id_transaccion in (258) then co.id_periodo else null end) p_fallido  ");
		stringSqlQuery.append("                         , null p_venta             ");
		stringSqlQuery.append("                         from contabilidad co ");
		stringSqlQuery.append("                         inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad  ");
		stringSqlQuery.append("                         inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion  ");
		stringSqlQuery.append("                         inner join operaciones op on ac.id_oper = op.id_oper and op.fecha_activacion > to_date('01012015','ddmmrrrr') ");
		stringSqlQuery.append("                         inner join Fmatf_t_Cat_Propietario cp on op.id_propietario = cp.id_propietario  ");
		stringSqlQuery.append("                         left join vw_fecha_periodo_conta vfpc on co.id_periodo = vfpc.ID_PERIODO         ");
		stringSqlQuery.append("                         where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201,51400000) ");
		stringSqlQuery.append("                         and nvl(cp.fecha_venta,sysdate) > vfpc.Fecha_inicio    ");
		stringSqlQuery.append("                         group by ac.id_oper, co.id_periodo, op.id_tipo_cartera, op.id_estatus_cartera  ");
		stringSqlQuery.append("                         union all ");
		stringSqlQuery.append("                         select ac.id_oper, max(co.id_periodo)id_periodo, op.id_tipo_cartera, op.id_estatus_cartera ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) cartera ");
//		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) cartera ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) comision ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,14080200,14080201) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) capital ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (51400000) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) interes_dev_mes ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) interes_cobrado_mes ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) interes_dev_no_cbr ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,51400000) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) cobranza ");
		stringSqlQuery.append("                         , null p_ultimo_cobro ");
		stringSqlQuery.append("                         , null p_traspaso_vencido ");
		stringSqlQuery.append("                         , null p_traspaso_vigente  ");
		stringSqlQuery.append("                         , null p_alta  ");
		stringSqlQuery.append("                         , null p_anulado ");
		stringSqlQuery.append("                         , null p_fallido ");
		stringSqlQuery.append("                         , max(co.id_periodo) p_venta ");
		stringSqlQuery.append("                         from contabilidad co ");
		stringSqlQuery.append("                         inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad  ");
		stringSqlQuery.append("                         inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion  ");
		stringSqlQuery.append("                         inner join operaciones op on ac.id_oper = op.id_oper and op.fecha_activacion > to_date('01012015','ddmmrrrr') ");
		stringSqlQuery.append("                         inner join Fmatf_t_Cat_Propietario cp on op.id_propietario = cp.id_propietario  ");
		stringSqlQuery.append("                         left join vw_fecha_periodo_conta vfpc on cp.fecha_venta between vfpc.Fecha_inicio and vfpc.Fecha_fin   ");
		stringSqlQuery.append("                         where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201,51400000) ");
		stringSqlQuery.append("                         and cp.fecha_venta between vfpc.Fecha_inicio and vfpc.Fecha_fin ");
		stringSqlQuery.append("                         and co.id_periodo <= vfpc.ID_PERIODO ");
		stringSqlQuery.append("                         group by ac.id_oper, op.id_tipo_cartera, op.id_estatus_cartera ");
		stringSqlQuery.append("                     ) a ");
		stringSqlQuery.append("                     group by a.id_oper, a.id_periodo, a.id_tipo_cartera, a.id_estatus_cartera ");
		stringSqlQuery.append("               ) cnt ");
		stringSqlQuery.append("               left join (       ");
		stringSqlQuery.append("                     select op.id_oper ");
		stringSqlQuery.append("                     , max(co.id_periodo) p_liquidacion ");
		stringSqlQuery.append("                     from contabilidad co ");
		stringSqlQuery.append("                     inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad  ");
		stringSqlQuery.append("                     inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("                     inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 1 ");
		stringSqlQuery.append("                     inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                     where po.cve_status in (:liquidados) and ct.id_proceso = 2 ");
		stringSqlQuery.append("                     group by op.id_oper ");
		stringSqlQuery.append("               ) lq on cnt.id_oper = lq.id_oper ");
		stringSqlQuery.append("               left join ( ");
		stringSqlQuery.append("                     select rc.id_oper, rc.id_periodo ");
		stringSqlQuery.append("                     , case when rc.cobro_principal <= 0 and rc.sdo_principal_cierre > 0 then nvl(rc.cobro_principal,0) *-1 else 0 end capital_cobrado ");
		stringSqlQuery.append("                     , case when rc.cobro_principal <= 0 and rc.sdo_principal_cierre <= 0  then nvl(rc.cobro_principal,0) *-1 else 0 end capital_cobrado_liquidados ");
		stringSqlQuery.append("                     , case when rc.cobro_principal <= 0 and rc.sdo_principal_inicial <= 0  then nvl(rc.cobro_principal,0) *-1 else 0 end capital_cobrado_altas ");
		stringSqlQuery.append("                     , case when rc.cobro_principal > 0 and rc.cobro_capital_tot <= 0 then nvl(rc.cobro_principal,0) else 0 end  ");
		stringSqlQuery.append("                     + case when rc.nuevas_disposciones > 0 and rc.sdo_principal_inicial > 0 then nvl(rc.nuevas_disposciones,0) else 0 end capital_incremento ");
		stringSqlQuery.append("                     , case when rc.cobro_principal > 0 and rc.cobro_capital_tot > 0 then nvl(rc.cobro_principal,0) else 0 end capital_reverso ");
		stringSqlQuery.append("                     , case when rc.interes_cobrado <= 0 and rc.sdo_principal_cierre > 0 then nvl(rc.interes_cobrado,0) *-1 else 0 end interes_cobrado ");
		stringSqlQuery.append("                     , case when rc.interes_cobrado <= 0 and rc.sdo_principal_cierre <= 0  then nvl(rc.interes_cobrado,0) *-1 else 0 end interes_cobrado_liquidados ");
		stringSqlQuery.append("                     , case when rc.interes_cobrado > 0  then nvl(rc.interes_cobrado,0) else 0 end interes_reverso ");
		stringSqlQuery.append("                     from fmatf_t_rpt_cobranza rc ");
		stringSqlQuery.append("               ) cbr on cnt.id_oper = cbr.id_oper and cnt.id_periodo = cbr.id_periodo ");
		stringSqlQuery.append("         ) c  ");
		stringSqlQuery.append("         where c.id_periodo in (:periodo,:periodo -1) ");
		stringSqlQuery.append("         group by c.id_tipo_cartera, case when c.estatus = 0 then 2 else 1 end,c.id_periodo ");
		stringSqlQuery.append(" ) r on u.id_tipo_cartera = r.id_tipo_cartera and u.id_estatus_cartera = r.id_estatus_cartera ");
		
		

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameterList("liquidados", ConstantesContable.LIQUIDADOS);
		query.setParameter("periodo", periodo);
//		query.setParameter("estatusCartera", idEstatusCartera);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by grouping sets((),(u.id_tipo_cartera)) ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0420.class);
	}

}
