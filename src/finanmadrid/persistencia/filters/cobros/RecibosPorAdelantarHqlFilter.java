package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosPorAdelantarHqlFilter extends HqlFilter {

	private Long idOper;
	private Date fechaCobro;
	private Integer numAdelantos;
	
	public RecibosPorAdelantarHqlFilter(Long idOper, Date fechaCobro) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
	}

	public RecibosPorAdelantarHqlFilter(Long idOper, Date fechaCobro, Integer numAdelantos) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
		this.numAdelantos = numAdelantos;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("	select new finanmadrid.persistencia.pojo.amortizacion.SqlRecibo( a.id.operaciones.idOper ");
		stringHqlQuery.append("	, a.id.numeroRecibo ");
		stringHqlQuery.append("	, a.fechaInicio ");
		stringHqlQuery.append("	, a.fechaFin ");
		stringHqlQuery.append("	, max(a.insoluto) ");
		stringHqlQuery.append("	, max(a.amortizacion) + max(a.extra) - sum(case when ca.amortizacion is null then 0 else ca.amortizacion end)  ");
		stringHqlQuery.append("	, max(a.interes) - sum(case when ca.interes is null then 0 else ca.interes end)  ");
		stringHqlQuery.append("	, max(a.iva) - sum(case when ca.iva is null then 0 else ca.iva end)  ");
		stringHqlQuery.append("	, max(a.amortizacion) + max(a.interes) +max(a.iva) ");
		
		stringHqlQuery.append("	) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Amortizaciones as a ");
		stringHqlQuery.append("left join a.cobrosAmortizacions as ca ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where a.id.operaciones.idOper = :idOper ");
		
		if (numAdelantos != null) {
			stringHqlQuery.append("and a.fechaFin >= add_months(last_day(trunc(:fechaCobro)),:numAdelantos-1) ");
		} else {
			stringHqlQuery.append("and a.fechaFin >= last_day(trunc(:fechaCobro)) ");
		}

		stringHqlQuery.append("group by a.id.operaciones.idOper, a.id.numeroRecibo, a.fechaInicio, a.fechaFin ");
		
		stringHqlQuery.append("having (max(a.amortizacion) + max(a.extra) + max(a.interes) + max(a.iva)) ");
		stringHqlQuery.append("- (sum(case when ca.amortizacion is null then 0 else ca.amortizacion end) ");
		stringHqlQuery.append("+ sum(case when ca.interes is null then 0 else ca.interes end) ");
		stringHqlQuery.append("+ sum(case when ca.iva is null then 0 else ca.iva end)) > 0.01 ");
		stringHqlQuery.append("order by a.id.numeroRecibo asc ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		 query.setParameter("idOper",idOper);
		 query.setParameter("fechaCobro",fechaCobro);
		 
		 if (numAdelantos != null) {
			 query.setParameter("numAdelantos",numAdelantos);
		 }
		 
	}

}
