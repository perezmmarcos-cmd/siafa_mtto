package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4112;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte04411SpSqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte04411SpSqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" case when grouping(op.id_tipo_cartera) = 1 then 3 else op.id_tipo_cartera end id_tipo_cartera, ");
		stringSqlQuery.append(" 0 TOTAL_ETAPA_1, ");
		stringSqlQuery.append(" 0 CAPITAL_ETAPA_1, ");
		stringSqlQuery.append(" 0 INTERES_ETAPA_1, ");
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_1, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_1, ");
		stringSqlQuery.append(" round(sum(case when nvl(ria.meses_atraso, 0) between 0 and 1 then nvl(sdo.capital, 0) + nvl(sdo.interes, 0)  ");
		stringSqlQuery.append("           else 0 end), 0) SALDO_PROMEDIO_ETAPA_1, ");
		stringSqlQuery.append(" 0 TOTAL_ETAPA_2, ");
		stringSqlQuery.append(" 0 CAPITAL_ETAPA_2, ");
		stringSqlQuery.append(" 0 INTERES_ETAPA_2, ");
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_2, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_2, ");
		stringSqlQuery.append(" round(sum(case when nvl(ria.meses_atraso, 0) between 2 and 3 then nvl(sdo.capital, 0) + nvl(sdo.interes, 0)  ");
		stringSqlQuery.append("           else 0 end), 0) SALDO_PROMEDIO_ETAPA_2, ");
		stringSqlQuery.append(" 0 TOTAL_ETAPA_3, ");
		stringSqlQuery.append(" 0 CAPITAL_ETAPA_3, ");
		stringSqlQuery.append(" 0 INTERES_ETAPA_3, ");
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_3, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_3, ");
		stringSqlQuery.append(" round(sum(case when nvl(ria.meses_atraso, 0) > 3 then nvl(sdo.capital, 0) + nvl(sdo.interes, 0)  ");
		stringSqlQuery.append("           else 0 end), 0) SALDO_PROMEDIO_ETAPA_3 ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append(" left join (select slds.id_oper, ");
		stringSqlQuery.append("                   sum(nvl(slds.saldo_capital, 0)) capital, ");
		stringSqlQuery.append("                   sum(nvl(slds.saldo_interes, 0)) interes, ");
		stringSqlQuery.append("                   sum(nvl(slds.saldo_comision, 0)) comision ");
		stringSqlQuery.append("            from FMATF_T_CARTERA_SLDS_OP_CIERRE slds ");
		stringSqlQuery.append("            where slds.id_periodo = :periodo ");
		stringSqlQuery.append("            group by slds.id_oper) sdo on op.id_oper = sdo.id_oper ");
		stringSqlQuery.append(" left outer join (SELECT a.id_oper, ");
		stringSqlQuery.append("                         max(case when ROUND(NVL(cobros_a.importe, 0), 2) < ROUND(NVL(a.amortizacion, 0) + ");
		stringSqlQuery.append("                             NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append("                             MONTHS_BETWEEN(add_months(vfpc.Fecha_fin, 1), a.fecha_fin) > 0 then ");
		stringSqlQuery.append("                             MONTHS_BETWEEN(vfpc.Fecha_fin, a.fecha_fin) else 0 end) meses_atraso ");
		stringSqlQuery.append("                  FROM amortizaciones a ");
		stringSqlQuery.append("                  inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario = :propietario ");
		stringSqlQuery.append("                  inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                  and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("                  LEFT OUTER JOIN (SELECT ca.id_oper, ");
		stringSqlQuery.append("                                          ca.numero_recibo, ");
		stringSqlQuery.append("                                          max(c.fecha_cobro) ultima_fecha_cobro, ");
		stringSqlQuery.append("                                          SUM(NVL(ca.amortizacion, 0)) cobro_amort_capital, ");
		stringSqlQuery.append("                                          SUM(NVL(ca.interes, 0)) cobro_amort_interes, ");
		stringSqlQuery.append("                                          SUM(NVL(ca.iva, 0)) cobro_amort_iva, ");
		stringSqlQuery.append("                                          SUM(NVL(ca.amortizacion, 0) + ");
		stringSqlQuery.append("                                              NVL(ca.interes, 0) + ");
		stringSqlQuery.append("                                              NVL(ca.iva, 0)) importe ");
		stringSqlQuery.append("                                    FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                                    inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                                    left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("                                    inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("                                    and trunc(c.fecha_cobro) <= vfpc.Fecha_fin ");
		stringSqlQuery.append("                                    GROUP BY ca.id_oper, ca.numero_recibo) cobros_a ");
		stringSqlQuery.append("                   ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append("                   left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("                   where op.id_oper not in (select con.id_oper from fmatf_t_contingencia_detalle con) ");
		stringSqlQuery.append("                   group by a.id_oper ");
		stringSqlQuery.append("                   having max(case when ROUND(NVL(cobros_a.importe, 0), 2) < ");
		stringSqlQuery.append("                              ROUND(NVL(a.amortizacion, 0) + ");
		stringSqlQuery.append("                              NVL(a.interes, 0) + NVL(a.iva, 0) + ");
		stringSqlQuery.append("                              NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append("                              MONTHS_BETWEEN(add_months(vfpc.Fecha_fin, 1), a.fecha_fin) > 0 then ");
		stringSqlQuery.append("                              MONTHS_BETWEEN(vfpc.Fecha_fin, a.fecha_fin) else 0 end) > 0 ");
		stringSqlQuery.append("                   union all ");
		stringSqlQuery.append("                   select ec.id_oper, ");
		stringSqlQuery.append("                           min(nvl(ec.facturaciones_atrasadas, 0)) keep(dense_rank last order by ec.id_periodo) facturaciones_atrasadas ");
		stringSqlQuery.append("                   from FMATF_T_EPRC_CONSUMO ec ");
		stringSqlQuery.append("                   left join operaciones op on ec.id_oper = op.id_oper ");
		stringSqlQuery.append("                   left join FMATF_T_CONTINGENCIA_DETALLE cd on ec.id_oper = cd.id_oper ");
		stringSqlQuery.append("                   left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                   left join vw_fecha_periodo_conta vfpc on vfpc.ABIERTO = 'S' ");
		stringSqlQuery.append("                   where po.cve_status in (:carteraViva) and op.id_propietario = :propietario ");
		stringSqlQuery.append("                   and (cd.id_oper is not null) ");
		stringSqlQuery.append("                   group by ec.id_oper  ");
		stringSqlQuery.append("                   union all ");
		stringSqlQuery.append("                   select ecc.id_oper, ");
		stringSqlQuery.append("                          min(nvl(ecc.recibos_impagados, 0)) keep(dense_rank last order by ecc.id_periodo) facturaciones_atrasadas ");
		stringSqlQuery.append("                   from FMATF_T_EPRC_COMERCIAL ecc ");
		stringSqlQuery.append("                   left join operaciones op on ecc.id_oper = op.id_oper ");
		stringSqlQuery.append("                   left join FMATF_T_CONTINGENCIA_DETALLE cd on ecc.id_oper = cd.id_oper ");
		stringSqlQuery.append("                   left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                   left join vw_fecha_periodo_conta vfpc on vfpc.ABIERTO = 'S' ");
		stringSqlQuery.append("                   where po.cve_status in (:carteraViva) and op.id_propietario = :propietario ");
		stringSqlQuery.append("                   and (cd.id_oper is not null) ");
		stringSqlQuery.append("                   group by ecc.id_oper) ria on op.id_oper = ria.id_oper ");
		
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
		query.addEntity(SqlReporte4112.class);
	}

}
