package finanmadrid.persistencia.filters.operaciones.estadisticas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * 
 * @author amarroqu
 */
public class IncidenciasEnOperacionesSqlFilter extends SqlFilter {
	private Long idOper;

	public IncidenciasEnOperacionesSqlFilter(final Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select inc.id_oper ");
		stringSqlQuery.append(", inc.numero_recibo ");
		stringSqlQuery.append(", inc.fecha_vencimiento ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from ( ");
			stringSqlQuery.append("select a.id_oper ");
			stringSqlQuery.append(", a.numero_recibo ");
			stringSqlQuery.append(", a.fecha_fin + 1 fecha_vencimiento ");
			stringSqlQuery.append(", ccb.fecha_liquidacion ");
			stringSqlQuery.append(", nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) dias ");
			stringSqlQuery.append(", case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 then 1 else 0 end Se_pago_desp_gracia ");
			stringSqlQuery.append(", case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6 then 1 else 0 end Debe_menos_100_mas_30dias ");
			stringSqlQuery.append(", case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5 then 1 else 0 end Debe_mas_100_mas_5dias ");
			stringSqlQuery.append("from amortizaciones a ");
			stringSqlQuery.append("left outer join ( ");
				stringSqlQuery.append(" select cb.id_oper ");
				stringSqlQuery.append(", cb.numero_recibo ");
				stringSqlQuery.append(", sum(cb.amortizacion) cobro_amortizacion, sum(cb.interes) c_interes ");
				stringSqlQuery.append(", sum(cb.iva) c_Iva, max(cb.fecha_cobro) fecha_liquidacion ");
				stringSqlQuery.append("from vw_cobros_aplicados cb ");
				stringSqlQuery.append("group by cb.id_oper ");
				stringSqlQuery.append(", cb.numero_recibo ");
			stringSqlQuery.append(") ccb on a.id_oper = ccb.id_oper and a.numero_recibo = ccb.numero_recibo ");
			stringSqlQuery.append("where a.fecha_fin <= sysdate and ccb.fecha_liquidacion is not NULL ");
			stringSqlQuery.append("and a.id_oper = :idOper ");
			stringSqlQuery.append("and ( ");
				stringSqlQuery.append("(a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 ) ");
				stringSqlQuery.append("	 or  (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5) ");
				stringSqlQuery.append("	 or  (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6) ");
			stringSqlQuery.append(") ");
		stringSqlQuery.append(") inc ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper",idOper);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
	}
	
}
