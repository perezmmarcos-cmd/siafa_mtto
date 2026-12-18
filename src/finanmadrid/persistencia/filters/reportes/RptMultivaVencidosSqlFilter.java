package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptMultivaVencidos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptMultivaVencidosSqlFilter extends SqlFilter {

	private Long periodo;
	
	public RptMultivaVencidosSqlFilter(Long periodo){
		this.periodo = periodo;
	}
	


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("select imp.contrato ");
		stringSqlQuery.append(", atc.fecha_vencimiento_ria  ");
		stringSqlQuery.append(", atc.recibos_impagados ");
		stringSqlQuery.append(", atc.meses_atraso   ");

		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-12) then nvl(imp.capital,0) else 0 end) capital_T12 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-12) then nvl(imp.interes,0) else 0 end) interes_T12 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-12) then nvl(imp.iva,0) else 0 end) iva_T12 ");

		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-11) then nvl(imp.capital,0) else 0 end) capital_T11 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-11) then nvl(imp.interes,0) else 0 end) interes_T11 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-11) then nvl(imp.iva,0) else 0 end) iva_T11 ");

		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-10) then nvl(imp.capital,0) else 0 end) capital_T10 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-10) then nvl(imp.interes,0) else 0 end) interes_T10 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-10) then nvl(imp.iva,0) else 0 end) iva_T10 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-9) then nvl(imp.capital,0) else 0 end) capital_T9 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-9) then nvl(imp.interes,0) else 0 end) interes_T9 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-9) then nvl(imp.iva,0) else 0 end) iva_T9 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-8) then nvl(imp.capital,0) else 0 end) capital_T8 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-8) then nvl(imp.interes,0) else 0 end) interes_T8 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-8) then nvl(imp.iva,0) else 0 end) iva_T8 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-7) then nvl(imp.capital,0) else 0 end) capital_T7 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-7) then nvl(imp.interes,0) else 0 end) interes_T7 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-7) then nvl(imp.iva,0) else 0 end) iva_T7 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-6) then nvl(imp.capital,0) else 0 end) capital_T6 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-6) then nvl(imp.interes,0) else 0 end) interes_T6 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-6) then nvl(imp.iva,0) else 0 end) iva_T6 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-5) then nvl(imp.capital,0) else 0 end) capital_T5 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-5) then nvl(imp.interes,0) else 0 end) interes_T5 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-5) then nvl(imp.iva,0) else 0 end) iva_T5 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-4) then nvl(imp.capital,0) else 0 end) capital_T4 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-4) then nvl(imp.interes,0) else 0 end) interes_T4 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-4) then nvl(imp.iva,0) else 0 end) iva_T4 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-3) then nvl(imp.capital,0) else 0 end) capital_T3 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-3) then nvl(imp.interes,0) else 0 end) interes_T3 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-3) then nvl(imp.iva,0) else 0 end) iva_T3 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-2) then nvl(imp.capital,0) else 0 end) capital_T2 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-2) then nvl(imp.interes,0) else 0 end) interes_T2 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-2) then nvl(imp.iva,0) else 0 end) iva_T2 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-1) then nvl(imp.capital,0) else 0 end) capital_T1 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-1) then nvl(imp.interes,0) else 0 end) interes_T1 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = add_months(vfpc.Fecha_inicio,-1) then nvl(imp.iva,0) else 0 end) iva_T1 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", max(case when imp.vencimiento = vfpc.Fecha_inicio then nvl(imp.capital,0) else 0 end) capital_T0 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = vfpc.Fecha_inicio then nvl(imp.interes,0) else 0 end) interes_T0 ");
		stringSqlQuery.append(", max(case when imp.vencimiento = vfpc.Fecha_inicio then nvl(imp.iva,0) else 0 end) iva_T0 ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", sum(nvl(imp.capital,0) + nvl(imp.interes,0) + nvl(imp.iva,0)) TOTAL ");
		
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("      select to_number(op.numero_contrato) contrato , a.fecha_fin +1 vencimiento ");
		stringSqlQuery.append("      , sum(nvl(a.amortizacion,0)  + nvl(a.extra,0)  - nvl(cobros_a.capital,0)) capital  ");
		stringSqlQuery.append("      , sum(nvl(a.interes,0)  - nvl(cobros_a.interes,0)) interes ");
		stringSqlQuery.append("      , sum(nvl(a.iva,0)  - nvl(cobros_a.iva,0)) iva ");
		stringSqlQuery.append("      from amortizaciones a  ");
		stringSqlQuery.append("      inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("      left join (  ");
		stringSqlQuery.append("                select ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("                , sum(ca.amortizacion) capital  ");
		stringSqlQuery.append("                , sum(ca.interes) interes  ");
		stringSqlQuery.append("                , sum(ca.iva) iva  ");
		stringSqlQuery.append("                from cobros_amortizacion ca  ");
		stringSqlQuery.append("                inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("                inner join cobros c on dc.id_cobro = c.id_cobro  ");
		stringSqlQuery.append("                group by ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("       ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo         ");
		stringSqlQuery.append("       left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("       where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)  ");
		stringSqlQuery.append("       and a.fecha_fin <= vfpc.fecha_inicio ");
		stringSqlQuery.append("       group by to_number(op.numero_contrato) , a.fecha_fin +1  ");
		stringSqlQuery.append(") imp ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     SELECT to_number(op.numero_contrato) contrato ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.cobro_amort_capital,0) else 0 end) saldo_capital ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= vfpc.Fecha_fin then nvl(a.interes,0) - nvl(cobros_a.cobro_amort_interes,0) else 0 end) saldo_interes ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= vfpc.Fecha_fin then nvl(a.iva,0) -  nvl(cobros_a.cobro_amort_iva,0) else 0 end ) saldo_iva         ");
		stringSqlQuery.append("      , max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro                          ");
		stringSqlQuery.append("      , min(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(vfpc.Fecha_fin,1),a.fecha_fin) > 0  ");
		stringSqlQuery.append("                then a.fecha_fin else add_months(vfpc.Fecha_fin,-1) end)+1 fecha_vencimiento_ria                                                    ");
		stringSqlQuery.append("      , max(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(vfpc.Fecha_fin,1),a.fecha_fin) > 0  ");
		stringSqlQuery.append("                then MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) else 0 end) meses_atraso ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) > 0  ");
		stringSqlQuery.append("                then 1 else 0 end) recibos_impagados       ");
		stringSqlQuery.append("      , max(a.FECHA_FIN + 1) ultimo_exigible ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 then nvl(a.amortizacion,0) + nvl(a.extra,0) else 0 end) ex_capital_anticipado       ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 then nvl(a.interes,0) else 0 end) ex_interes_anticipado ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 then nvl(a.iva,0) else 0 end) ex_iva_anticipado ");
		stringSqlQuery.append("      FROM amortizaciones a  ");
		stringSqlQuery.append("      inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("      left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("      LEFT OUTER JOIN (  ");
		stringSqlQuery.append("          SELECT ca.id_oper ");
		stringSqlQuery.append("              ,ca.numero_recibo ");
		stringSqlQuery.append("              , max(c.fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");
		stringSqlQuery.append("              ,SUM(NVL(ca.interes,0)) cobro_amort_interes ");
		stringSqlQuery.append("              ,SUM(NVL(ca.iva,0)) cobro_amort_iva  ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");
		stringSqlQuery.append("          FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("          inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("          inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("          inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("          GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("      ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo        ");
		stringSqlQuery.append("      group by  to_number(op.numero_contrato) ");
		stringSqlQuery.append(") atc on imp.contrato = atc.contrato ");
		stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameter("propietario", Propietario.MULTIVA.getId());
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by imp.contrato, atc.fecha_vencimiento_ria , atc.recibos_impagados, atc.meses_atraso ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptMultivaVencidos.class);
		
	}
}
