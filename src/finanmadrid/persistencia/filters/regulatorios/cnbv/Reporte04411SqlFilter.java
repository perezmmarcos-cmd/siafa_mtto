package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Reporte04411SqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte04411SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select case when grouping(op.id_tipo_cartera) = 1 then 3 else op.id_tipo_cartera end id_tipo_cartera ");
		stringSqlQuery.append(", round(sum (nvl(sdo.capital,0) + nvl(sdo.interes,0)),0) total ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 then nvl(sdo.capital,0) + nvl(sdo.interes,0) else 0 end),0) total_vigente ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 then nvl(sdo.capital,0) else 0 end),0) vig_capital ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 then nvl(sdo.interes,0) else 0 end),0) vig_interes ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 and nvl(ria.meses_atraso,0) <= 0 then nvl(sdo.capital,0) + nvl(sdo.interes,0) else 0 end),0) vig_sa_total ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 and nvl(ria.meses_atraso,0) <= 0 then nvl(sdo.capital,0) else 0 end),0) vig_sa_capital ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 and nvl(ria.meses_atraso,0) <= 0 then nvl(sdo.interes,0) else 0 end),0) vig_sa_interes ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 and nvl(ria.meses_atraso,0) > 0 then nvl(sdo.capital,0) + nvl(sdo.interes,0) else 0 end),0) vig_ca_total ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 and nvl(ria.meses_atraso,0) > 0 then nvl(sdo.capital,0) else 0 end),0) vig_ca_capital ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 1 and nvl(ria.meses_atraso,0) > 0 then nvl(sdo.interes,0) else 0 end),0) vig_ca_interes ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 2 then nvl(sdo.capital,0) + nvl(sdo.interes,0) else 0 end),0) ven_total ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 2 then nvl(sdo.capital,0) else 0 end),0) ven_capital ");
		stringSqlQuery.append(", round(sum (case when op.id_estatus_cartera = 2 then nvl(sdo.interes,0) else 0 end),0) ven_interes ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("		select slds.id_oper ");
		stringSqlQuery.append("		, sum(nvl(slds.saldo_capital,0)) capital ");
		stringSqlQuery.append("		, sum(nvl(slds.saldo_interes,0)) interes ");
		stringSqlQuery.append("		, sum(nvl(slds.saldo_comision,0)) comision ");
		stringSqlQuery.append("		from FMATF_T_CARTERA_SLDS_OP_CIERRE slds ");
		stringSqlQuery.append("		where slds.id_periodo = :periodo ");
		stringSqlQuery.append("		group by slds.id_oper ");
		stringSqlQuery.append(") sdo on op.id_oper = sdo.id_oper  ");
		stringSqlQuery.append("left outer join (  ");
		stringSqlQuery.append("          SELECT a.id_oper  ");
		stringSqlQuery.append("          , max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
		stringSqlQuery.append("                           and MONTHS_BETWEEN(add_months(vfpc.Fecha_fin,1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                     then MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) else 0  ");
		stringSqlQuery.append("                     end) meses_atraso            ");
		stringSqlQuery.append("          FROM amortizaciones a   ");
		stringSqlQuery.append("          inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario = :propietario ");
		stringSqlQuery.append("          inner join prospe	cto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("          LEFT OUTER JOIN (  ");
		stringSqlQuery.append("                  SELECT ca.id_oper  ");
		stringSqlQuery.append("                  ,ca.numero_recibo  ");
		stringSqlQuery.append("                  , max(c.fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital  ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.interes,0)) cobro_amort_interes  ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.iva,0)) cobro_amort_iva  ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("                  FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("                  inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                  left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("                  inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= vfpc.Fecha_fin ");
		stringSqlQuery.append("                  GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("          ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append("          left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("          group by a.id_oper  ");
		stringSqlQuery.append("          having max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
		stringSqlQuery.append("                           and MONTHS_BETWEEN(add_months(vfpc.Fecha_fin,1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                     then MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) else 0  ");
		stringSqlQuery.append("                     end) > 0 ");
		stringSqlQuery.append(") ria on op.id_oper = ria.id_oper ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where op.id_propietario = :propietario ");		

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
		query.setParameter("propietario", Propietario.FINANMADRID.getId());
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by grouping sets((),( op.id_tipo_cartera)) ");
		stringSqlQuery.append("order by op.id_tipo_cartera desc");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0411.class);
	}

}
