package finanmadrid.persistencia.filters.credito.bajaware;
import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware5Transac;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_5_Transac2SqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private Date fechaFinPeriodo;
	
	
	public Bajaware_5_Transac2SqlFilter(Long periodo, Propietario propietario, Date fechaFinPeriodo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.fechaFinPeriodo = fechaFinPeriodo;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cnt.id_oper, cnt.numero_contrato id_cred  ");
		stringSqlQuery.append(", :fechaFinPeriodo fch_cie  ");
		stringSqlQuery.append(", cnt.mensualidad pag_teor  ");
		stringSqlQuery.append(", nvl(cnt.saldo_inicial,0) sald_ini  ");
		stringSqlQuery.append(", nvl(cnt.capital_inicial,0) cap_ini  ");
		stringSqlQuery.append(", nvl(cnt.alta,0) dispo ");
		stringSqlQuery.append(", null compras  ");
		stringSqlQuery.append(", nvl(cnt.renovasiones_seguros,0) fin_seg  ");
		stringSqlQuery.append(", 0 int_refin  ");
		stringSqlQuery.append(", case when nvl(cnt.cobro_capital,0) < 0 then nvl(cnt.cobro_capital,0) * -1 else 0 end rev_pags  ");
		stringSqlQuery.append(", case when nvl(cnt.cobro_capital,0) > 0 then nvl(cnt.cobro_capital,0) else 0 end pag_cap_r  ");
		stringSqlQuery.append(", null vnta_cap  ");
		stringSqlQuery.append(", 0 burs_cap  ");
		stringSqlQuery.append(", null dacion_cap  ");
		stringSqlQuery.append(", null adjudi_cap  ");
		stringSqlQuery.append(", nvl(cnt.quebranto,0) quebrant  ");
		stringSqlQuery.append(", null ap_anti_cap  ");
		stringSqlQuery.append(", nvl(cnt.capital_final,0) cap_fin  ");
		stringSqlQuery.append(", nvl(cnt.interes_inicial,0) int_ini  ");
		stringSqlQuery.append(", nvl(cnt.interes_devengado,0) int_dev  ");
		stringSqlQuery.append(", case when nvl(cnt.cobro_interes,0) < 0 then nvl(cnt.cobro_interes,0) * -1 else 0 end int_rever  ");
		stringSqlQuery.append(", case when nvl(cnt.cobro_interes,0) > 0 then nvl(cnt.cobro_interes,0) else 0 end pag_int_r  ");
		stringSqlQuery.append(", null vnta_int  ");
		stringSqlQuery.append(", 0 burs_int  ");
		stringSqlQuery.append(", null dacion_int  ");
		stringSqlQuery.append(", null adjudi_int  ");
		stringSqlQuery.append(", 0 int_ref_dis  ");
		stringSqlQuery.append(", nvl(cnt.descuento_interes,0) bonif_desc  ");
		stringSqlQuery.append(", null ap_anti_int  ");
		stringSqlQuery.append(", nvl(cnt.interes_final,0) int_fin  ");
		stringSqlQuery.append(", nvl(cnt.saldo_final,0) sald_fin  ");
		stringSqlQuery.append(", ria.fact_atr dias_atr  ");
		stringSqlQuery.append(", null st_an  ");
		stringSqlQuery.append(", CASE WHEN round(cnt.cobro_capital) > 0 and  round(cnt.saldo_final) <= 0 then 5  ");
		stringSqlQuery.append("     WHEN cnt.id_estatus_cartera = 2 THEN 4  ");
		stringSqlQuery.append("     WHEN cnt.id_estatus_cartera = 1 and  ria.fact_atr > 0  then 3  ");
		stringSqlQuery.append("     WHEN cnt.id_estatus_cartera = 1 and  ria.fact_atr <= 0  then 2  ");
		stringSqlQuery.append("     when cnt.alta > 0 then 1  ");
		stringSqlQuery.append("     else null end stat       ");
		stringSqlQuery.append(", vto.tasa_anual tasa  ");
		stringSqlQuery.append(", nvl(am.capital_ex,0) exig_m_cap  ");
		stringSqlQuery.append(", nvl(am.interes_ex,0) exig_m_int  ");
		stringSqlQuery.append(", nvl(am.iva_ex,0) exig_m_iva  ");
		stringSqlQuery.append(", nvl(am.comision_ex,0) exig_m_acc  ");
		stringSqlQuery.append(", nvl(am.capital_ex,0) + nvl(am.interes_ex,0) + nvl(am.iva_ex,0) + nvl(am.comision_ex,0) exig_mes  ");
		stringSqlQuery.append(", nvl(am.capital_atr,0) ex_atr_cap  ");
		stringSqlQuery.append(", nvl(am.interes_atr,0) ex_atr_int  ");
		stringSqlQuery.append(", nvl(am.iva_atr,0) ex_atr_iva  ");
		stringSqlQuery.append(", nvl(am.comision_atr,0) ex_atr_acc  ");
		stringSqlQuery.append(", nvl(am.capital_atr,0) + nvl(am.interes_atr,0) + nvl(am.iva_atr,0) + nvl(am.comision_atr,0) exig_atr  ");
		stringSqlQuery.append(", nvl(am.capital_ex,0) + nvl(am.interes_ex,0) + nvl(am.iva_ex,0) + nvl(am.comision_ex,0) + nvl(am.capital_atr,0) + nvl(am.interes_atr,0) + nvl(am.iva_atr,0) + nvl(am.comision_atr,0) pago_exig      ");
		stringSqlQuery.append(", nvl(cnt.iva_cobrado,0) pag_iva_r  ");
		stringSqlQuery.append(", null ap_anti_iva  ");
		stringSqlQuery.append(", nvl(cnt.comision_cobrada,0) pag_acc_r  ");
		stringSqlQuery.append(", null ap_anti_acc  ");
		stringSqlQuery.append(", nvl(cnt.moratorio_cobrado,0) pag_i_mor_r  ");
		stringSqlQuery.append(", nvl(cnt.total_cobrado,0) pago_real  ");
		stringSqlQuery.append(", null vol_pago  ");
		stringSqlQuery.append(", nvl(cnt.capital_no_exigible,0) cap_n_e  ");
		stringSqlQuery.append(", nvl(cnt.capital_exigible,0) cap_ex      ");
		stringSqlQuery.append(", nvl(cnt.interes_no_exigible,0) int_n_e  ");
		stringSqlQuery.append(", nvl(cnt.interes_exigible,0) int_ex  ");
		stringSqlQuery.append(", ria.sig_exigible fch_prx_am  ");
		stringSqlQuery.append(", ria.fecha_exigible_mes fch_exig  ");
		stringSqlQuery.append(", ria.fecha_ult_cobro fch_pag  ");
		stringSqlQuery.append(", ria.fecha_ult_cobro_completo fch_UPC  ");
		stringSqlQuery.append(", 30 dias_clc_in  ");
		stringSqlQuery.append(", (cnt.saldo_inicial + cnt.saldo_final)/ 2 sald_prm ");
		stringSqlQuery.append(", null anticip_ini  ");
		stringSqlQuery.append(", null anticip_recib  ");
		stringSqlQuery.append(", null anticip_fin  ");
		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("     select ac.id_oper, op.id_propietario, op.numero_contrato, op.mensualidad, op.id_pros_oper, op.id_estatus_cartera ");
		stringSqlQuery.append("      , sum(case when c.id_periodo in ( :periodo , :periodo  - 1) then 1 else 0 end) num_movs ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100) and c.id_periodo < :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) saldo_inicial ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and c.id_periodo < :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) capital_inicial ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 1 and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) alta ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 14 and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) renovasiones_seguros       ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 2 and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) cobro_capital ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100) and ac.id_transaccion = 258 and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) quebranto ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) capital_final ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) and c.id_periodo < :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_inicial ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (51400000) and ct.id_proceso in (2,6) and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) interes_devengado       ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000) and ct.id_proceso = 2  and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) cobro_interes ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) and ac.id_transaccion = 257 and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) descuento_interes ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_final       ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) saldo_final       ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120200,13533200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) capital_no_exigible ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13120100,13530300) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) capital_exigible ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13190500,13190800) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) interes_no_exigible ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (13720200,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) interes_exigible      ");
		stringSqlQuery.append("      , sum(nvl(case when ct.id_proceso = 2 and c.id_periodo = :periodo and (ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030804,24030806) and ac.id_transaccion = 225)) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) iva_cobrado ");
		stringSqlQuery.append("      , sum(nvl(case when ct.id_proceso = 2 and c.id_periodo = :periodo and ac.id_cuenta in (24030806,51420000,51460000) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) moratorio_cobrado       ");
		stringSqlQuery.append("      , sum(nvl(case when ct.id_proceso = 2 and c.id_periodo = :periodo and ac.id_cuenta in (14010309) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) comision_cobrada ");
		stringSqlQuery.append("      , sum(nvl(case when ct.id_proceso = 2 and c.id_periodo = :periodo and ac.id_cuenta in (13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200)  or (ac.id_cuenta in (24030804,24030806) and ac.id_transaccion = 225) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) total_cobrado ");
		stringSqlQuery.append("      from asientos_contables ac   ");
		stringSqlQuery.append("      inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo <= :periodo  ");
		stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("      inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and  po.cve_status in (7,8,19,20,23,25,9,18,21,24)                 ");
		stringSqlQuery.append("      left join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion        ");
		stringSqlQuery.append("      where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200, 51400000, 14010309,24030806,51420000,51460000)     ");
		stringSqlQuery.append("      group by ac.id_oper, op.id_propietario, op.numero_contrato, op.mensualidad, op.id_pros_oper, op.id_estatus_cartera     ");
		stringSqlQuery.append("      having sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100) and c.id_periodo < :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) >= 0.01 ");
		stringSqlQuery.append("      or sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 1 and c.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) >= 0.01 ");
		stringSqlQuery.append(") cnt  ");
		stringSqlQuery.append("left join vw_tasas_operaciones vto on cnt.id_pros_oper = vto.id_pros_oper ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select ad.id_oper           ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) = add_months(:fechaFinPeriodo,-1) and ad.id_accesorio in (1,2,3) then nvl(ad.capital,0) + nvl(ad.extraordinario,0) else 0 end) capital_ex ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) = add_months(:fechaFinPeriodo,-1) and ad.id_accesorio in (4,5) then nvl(ad.capital,0) + nvl(ad.extraordinario,0) else 0 end) comision_ex ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) = add_months(:fechaFinPeriodo,-1) then nvl(ad.interes,0) else 0 end) interes_ex ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) = add_months(:fechaFinPeriodo,-1) then nvl(ad.iva,0) else 0 end) iva_ex     ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) < add_months(:fechaFinPeriodo,-1) and ad.id_accesorio in (1,2,3) then nvl(ad.capital,0) + nvl(ad.extraordinario,0) - nvl(cad.capital,0) else 0 end) capital_atr ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) < add_months(:fechaFinPeriodo,-1) and ad.id_accesorio in (4,5) then nvl(ad.capital,0) + nvl(ad.extraordinario,0) - nvl(cad.capital,0) else 0 end) comision_atr ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) < add_months(:fechaFinPeriodo,-1) then nvl(ad.interes,0) - nvl(cad.interes,0) else 0 end) interes_atr ");
		stringSqlQuery.append("    , sum(case when trunc(ad.fecha_fin) < add_months(:fechaFinPeriodo,-1) then nvl(ad.iva,0)  - nvl(cad.iva,0) else 0 end) iva_atr     ");
		stringSqlQuery.append("    from fmatf_t_amortizaciones_detalle ad ");
		stringSqlQuery.append("    inner join operaciones op on ad.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("    left join (           ");
		stringSqlQuery.append("          select ad.id_oper, ad.numero_recibo, ad.id_accesorio ");
		stringSqlQuery.append("          , sum(ad.capital) capital                   ");
		stringSqlQuery.append("          , sum(ad.interes) interes ");
		stringSqlQuery.append("          , sum(ad.iva) iva  ");
		stringSqlQuery.append("          from FMATF_T_COBRO_AMORTIZA_DETALLE ad   ");
		stringSqlQuery.append("          inner join operaciones op on ad.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("          left join det_cobros dc on ad.id_det_cobro = dc.id_det_cobro    ");
		stringSqlQuery.append("          left join cobros c on dc.id_cobro = c.id_cobro  ");
		stringSqlQuery.append("          where trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
		stringSqlQuery.append("          group by ad.id_oper, ad.numero_recibo, ad.id_accesorio            ");
		stringSqlQuery.append("    ) cad on ad.id_oper = cad.id_oper and ad.numero_recibo = cad.numero_recibo and ad.id_accesorio = cad.id_accesorio         ");
		stringSqlQuery.append("    group by ad.id_oper ");
		stringSqlQuery.append(") am on cnt.id_oper = am.id_oper ");
		stringSqlQuery.append("left join (         ");
		stringSqlQuery.append("     select a.id_oper    ");
		stringSqlQuery.append("     , max(case when a.fecha_fin = :fechaFinPeriodo then  a.fecha_fin +1 else null end) sig_exigible ");
		stringSqlQuery.append("     , max(case when a.fecha_fin = add_months(:fechaFinPeriodo,-1) then  a.fecha_fin +1 else null end) fecha_exigible_mes ");
		stringSqlQuery.append("     , max(cobros_a.fecha_cobro) fecha_ult_cobro  ");
		stringSqlQuery.append("     , max(case when nvl(cobros_a.importe,0) >= nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0) then cobros_a.fecha_cobro else null end ) fecha_ult_cobro_completo  ");
		stringSqlQuery.append("     ,  MONTHS_BETWEEN(:fechaFinPeriodo, min(case when ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= add_months(:fechaFinPeriodo,-1) then a.fecha_fin else :fechaFinPeriodo end )) meses_atraso ");
		stringSqlQuery.append("     , sum(case when ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= add_months(:fechaFinPeriodo,-1) then 1 else 0 end) fact_atr      ");
		stringSqlQuery.append("     from  amortizaciones a    ");
		stringSqlQuery.append("     inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("     left join (    ");
		stringSqlQuery.append("          select ca.id_oper, ca.numero_recibo    ");
		stringSqlQuery.append("          , sum(ca.amortizacion + ca.interes + ca.iva) importe     ");
		stringSqlQuery.append("          , max(c.fecha_cobro) fecha_cobro  ");
		stringSqlQuery.append("          from cobros_amortizacion ca    ");
		stringSqlQuery.append("          inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("          left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro    ");
		stringSqlQuery.append("          left join cobros c on dc.id_cobro = c.id_cobro    ");
		stringSqlQuery.append("          where trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
		stringSqlQuery.append("          group by ca.id_oper, ca.numero_recibo    ");
		stringSqlQuery.append("     ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo    ");
		stringSqlQuery.append("     group by a.id_oper            ");
		stringSqlQuery.append(") ria on cnt.id_oper = ria.id_oper  ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (periodo != null){
			query.setParameter("periodo", periodo);
		}
		if (propietario != null){
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
		if (fechaFinPeriodo != null) {
			query.setParameter("fechaFinPeriodo", fechaFinPeriodo);
		}
		
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by cnt.id_oper ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBajaware5Transac.class);
	}
}
