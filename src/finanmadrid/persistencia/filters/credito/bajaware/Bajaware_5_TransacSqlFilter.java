package finanmadrid.persistencia.filters.credito.bajaware;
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
public class Bajaware_5_TransacSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	
	
	public Bajaware_5_TransacSqlFilter(Long periodo, Propietario propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper, op.numero_contrato id_cred ");
		stringSqlQuery.append("    , vfpc.Fecha_fin fch_cie ");
		stringSqlQuery.append("    , null pag_teor ");
		stringSqlQuery.append("    , (rpt.sdo_principal_inicial + rpt.sdo_interes_inicial) sald_ini ");
		stringSqlQuery.append("    , case when op.fecha_activacion < vfpc.Fecha_inicio then rpt.sdo_principal_inicial else 0 end cap_ini ");
		stringSqlQuery.append("    , case when op.fecha_activacion >= vfpc.Fecha_inicio then rpt.sdo_principal_inicial  ");
		stringSqlQuery.append("                   when rpt.cobro_principal > 0  then rpt.cobro_principal ");
		stringSqlQuery.append("                     else 0 end dispo ");
		stringSqlQuery.append("    , null compras ");
		stringSqlQuery.append("    , null fin_seg ");
		stringSqlQuery.append("    , 0 int_refin ");
		stringSqlQuery.append("    , null rev_pags ");
		stringSqlQuery.append("    , -1*rpt.cobro_principal pag_cap_r ");
		stringSqlQuery.append("    , null vnta_cap ");
		stringSqlQuery.append("    , 0 burs_cap ");
		stringSqlQuery.append("    , 0 dacion_cap ");
		stringSqlQuery.append("    , 0 adjudi_cap ");
		stringSqlQuery.append("    , fall.sdo_cartera_tot_cierre quebrant ");
		stringSqlQuery.append("    , null ap_anti_cap ");
		stringSqlQuery.append("    , rpt.sdo_principal_cierre cap_fin ");
		stringSqlQuery.append("    , rpt.sdo_interes_inicial int_ini ");
		stringSqlQuery.append("    , rpt.interes_devengado int_dev ");
		stringSqlQuery.append("    , null int_rever ");
		stringSqlQuery.append("    , -1*NVL(rpt.interes_cobrado,0) pag_int_r ");
		stringSqlQuery.append("    , null vnta_int ");
		stringSqlQuery.append("    , 0 burs_int ");
		stringSqlQuery.append("    , 0 dacion_int ");
		stringSqlQuery.append("    , 0 adjudi_int ");
		stringSqlQuery.append("    , 0 int_ref_dis ");
		stringSqlQuery.append("    , 0 bonif_desc ");
		stringSqlQuery.append("    , null ap_anti_int ");
		stringSqlQuery.append("    , rpt.sdo_interes_cierre int_fin ");
		stringSqlQuery.append("    , rpt.sdo_cartera_tot_cierre sald_fin ");
		stringSqlQuery.append("    , est.dias_atraso dias_atr ");
		stringSqlQuery.append("    , CASE WHEN rptAnt.Id_Oper is null THEN null ");
		stringSqlQuery.append("         WHEN rptAnt.Sdo_Principal_Inicial > 0 and  rptAnt.Sdo_Cartera_Tot_Cierre = 0 then 5 ");
		stringSqlQuery.append("         WHEN rptAnt.Id_Estatus_Cartera = 2 THEN 4 ");
		stringSqlQuery.append("         WHEN rptAnt.Sdo_Principal_Inicial = 0 and  rptAnt.Sdo_Cartera_Tot_Cierre > 0  then 1 ");
		stringSqlQuery.append("         when estAnt.Dias_Atraso = 0 then 2 ");
		stringSqlQuery.append("         else 3 end st_an ");
		stringSqlQuery.append("    , CASE WHEN rpt.Sdo_Principal_Inicial > 0 and  rpt.Sdo_Cartera_Tot_Cierre = 0 then 5 ");
		stringSqlQuery.append("           WHEN rpt.Id_Estatus_Cartera = 2 THEN 4 ");
		stringSqlQuery.append("           WHEN rpt.Sdo_Principal_Inicial = 0 and  rpt.Sdo_Cartera_Tot_Cierre > 0  then 1 ");
		stringSqlQuery.append("           when est.Dias_Atraso = 0 then 2 ");
		stringSqlQuery.append("           else 3 end stat ");
		stringSqlQuery.append("    , ct.tasa_base tasa ");
		stringSqlQuery.append("    , null exig_m_cap ");
		stringSqlQuery.append("    , null exig_m_int ");
		stringSqlQuery.append("    , null exig_m_iva ");
		stringSqlQuery.append("    , null exig_m_acc ");
		stringSqlQuery.append("    , est.exigible_t0 exig_mes ");
		stringSqlQuery.append("    , null ex_atr_cap ");
		stringSqlQuery.append("    , null ex_atr_int ");
		stringSqlQuery.append("    , null ex_atr_iva ");
		stringSqlQuery.append("    , null ex_atr_acc ");
		stringSqlQuery.append("    , est.exigible_sp_t1 - est.pago_t1 exig_atr ");
		stringSqlQuery.append("    , est.exigible_sp_t0 pago_exig     ");
		stringSqlQuery.append("    , -1 * NVL(cobr.iva_cobrado,0) pag_iva_r ");
		stringSqlQuery.append("    , null ap_anti_iva ");
		stringSqlQuery.append("    , ROUND((((100*(paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura)/vmf.monto) * est.exigible_sp_t0)/100),2) pag_acc_r ");
		stringSqlQuery.append("    , null ap_anti_acc ");
		stringSqlQuery.append("    , -1 * NVL(cobr.pago_real_moratorios,0) pag_i_mor_r ");
		stringSqlQuery.append("    , -1 * (NVL(rpt.interes_cobrado,0) + NVL(rpt.cobro_principal,0) + NVL(cobr.iva_cobrado,0)) pago_real ");
		stringSqlQuery.append("    , null vol_pago ");
		stringSqlQuery.append("    , ria.capital_no_ex cap_n_e ");
		stringSqlQuery.append("    , ria.capital_ex cap_ex     ");
		stringSqlQuery.append("    , rpt.interes_devengado int_n_e ");
		stringSqlQuery.append("    , NVL(ria.monto_interes_capitalizado,0) - NVL(rpt.interes_devengado,0) int_ex ");
		stringSqlQuery.append("    , vfpc.Fecha_inicio fch_prx_am ");
		stringSqlQuery.append("    , vfpc.Fecha_fin+1 fch_exig ");
		stringSqlQuery.append("    , fechaPago.fecha_ult_cobro fch_pag ");
		stringSqlQuery.append("    , fechaPago.fecha_ult_cobro_completo fch_UPC ");
		stringSqlQuery.append("    , 30 dias_clc_in ");
		stringSqlQuery.append("    , CASE WHEN ria.saldo_insoluto is null THEN amort.insoluto/30 ELSE ria.saldo_insoluto/30 END sald_prm ");
		stringSqlQuery.append("    , null anticip_ini ");
		stringSqlQuery.append("    , null anticip_recib ");
		stringSqlQuery.append("    , null anticip_fin ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op  ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join fmatf_t_rpt_cobranza rpt on op.id_oper = rpt.id_oper and rpt.id_periodo = :periodo ");
		stringSqlQuery.append("inner join fmatf_t_rpt_cobranza rptAnt on op.id_oper = rptAnt.Id_Oper and rptAnt.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("left join fmatf_t_est_reserv_prev est on op.numero_contrato = est.num_contrato and est.id_periodo = :periodo ");
		stringSqlQuery.append("left join fmatf_t_est_reserv_prev estAnt on op.numero_contrato = estAnt.num_contrato and estAnt.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion pvc on op.id_pros_oper = pvc.id_pros_oper ");
		stringSqlQuery.append("inner join cotizaciones cot on pvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("inner join condiciones_tarifa ct on cot.id_condicion = ct.id_condicion ");
		stringSqlQuery.append("inner join vw_pros_accesorios_financiados paf on op.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append("inner join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("left join VW_FECHA_PERIODO_CONTA vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("left join(   ");
		stringSqlQuery.append("         select ac.id_oper   ");
		stringSqlQuery.append("         , sum(nvl(case when (ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030804,24030806) and ac.id_transaccion = 225)) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) iva_cobrado ");
		stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (24030806,51420000,51460000)  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) pago_real_moratorios ");
		stringSqlQuery.append("         from asientos_contables ac   ");
		stringSqlQuery.append("         inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo    ");
		stringSqlQuery.append("         inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (2)        ");
		stringSqlQuery.append("         where ac.id_cuenta in (14030002,14030100,14030200,14040200,13190900,24030804,24030806,51420000,51460000) ");
		stringSqlQuery.append("         group by ac.id_oper        ");
		stringSqlQuery.append("          ");
		stringSqlQuery.append(") cobr on op.id_oper = cobr.id_oper ");
		stringSqlQuery.append("left join (   ");
		stringSqlQuery.append("     select a.id_oper  ");
		stringSqlQuery.append("       , sum(nvl(a.amortizacion,0) + nvl(a.extra,0) - nvl(cobros_a.capital,0)) saldo_insoluto ");
		stringSqlQuery.append("       , sum(case when vfpc.Fecha_fin > a.fecha_fin then nvl(a.amortizacion,0) + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) capital_ex ");
		stringSqlQuery.append("       , sum(case when vfpc.Fecha_fin <= a.fecha_fin then nvl(a.amortizacion,0) + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) capital_no_ex ");
		stringSqlQuery.append("       , sum(nvl(a.interes,0) - nvl(cobros_a.interes,0)) monto_interes_capitalizado ");
		stringSqlQuery.append("       from  amortizaciones a   ");
		stringSqlQuery.append("       left join (   ");
		stringSqlQuery.append("                select ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("                , sum(ca.amortizacion) capital   ");
		stringSqlQuery.append("                , sum(ca.interes) interes  ");
		stringSqlQuery.append("                , sum(ca.iva) iva   ");
		stringSqlQuery.append("                from cobros_amortizacion ca   ");
		stringSqlQuery.append("                inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("                inner join cobros c on dc.id_cobro = c.id_cobro  ");
		stringSqlQuery.append("                group by ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("       ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append("       left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("       where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)  ");
		stringSqlQuery.append("       group by a.id_oper ");
		stringSqlQuery.append(") ria on op.id_oper = ria.id_oper ");
		stringSqlQuery.append("left join( ");
		stringSqlQuery.append("      select am.id_oper, ");
		stringSqlQuery.append("             min(am.insoluto) insoluto ");
		stringSqlQuery.append("      from amortizaciones am  ");
		stringSqlQuery.append("      left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("      where trunc(am.fecha_inicio) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");
		stringSqlQuery.append("      or trunc(am.fecha_fin) <= vfpc.Fecha_fin ");
		stringSqlQuery.append("      group by am.id_oper ");
		stringSqlQuery.append(")amort on op.id_oper = amort.id_oper ");
		stringSqlQuery.append("left join (   ");
		stringSqlQuery.append("     select a.id_oper   ");
		stringSqlQuery.append("     , max(cobros_a.fecha_cobro) fecha_ult_cobro ");
		stringSqlQuery.append("     , max(case when nvl(cobros_a.importe,0) >= nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0) then cobros_a.fecha_cobro else null end ) fecha_ult_cobro_completo ");
		stringSqlQuery.append("     from  amortizaciones a   ");
		stringSqlQuery.append("     left join (   ");
		stringSqlQuery.append("          select ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("          , sum(ca.amortizacion + ca.interes + ca.iva) importe    ");
		stringSqlQuery.append("          , max(c.fecha_cobro) fecha_cobro ");
		stringSqlQuery.append("          from cobros_amortizacion ca   ");
		stringSqlQuery.append("          inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("          inner join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append("          group by ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("     ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append("     group by a.id_oper           ");
		stringSqlQuery.append(") fechaPago on op.id_oper = fechaPago.id_oper ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select rc.id_oper, rc.sdo_cartera_tot_cierre ");
		stringSqlQuery.append("    from fmatf_t_rpt_cobranza rc ");
		stringSqlQuery.append("    where rc.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("    and rc.id_oper in ( ");
		stringSqlQuery.append("        select distinct(ac.id_oper) id_oper ");
		stringSqlQuery.append("        from asientos_contables ac ");
		stringSqlQuery.append("        inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("        where ac.id_transaccion in (258) ");
		stringSqlQuery.append("    ) ");
		stringSqlQuery.append(") fall on op.id_oper = fall.id_oper ");
		stringSqlQuery.append("where rpt.id_propietario in (:propietario) ");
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
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBajaware5Transac.class);
	}
}
