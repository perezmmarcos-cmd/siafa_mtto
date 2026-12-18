package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class SaldoCapitalHqlFilter extends HqlFilter {

	private Long idOper;
	
	

	public SaldoCapitalHqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("	select ");
//		stringHqlQuery.append("	 sum(a.amortizacion + a.extra) ");
		stringHqlQuery.append("	 sum(a.amortizacion + a.extra) - (select max(nvl(ca.amortizacion,0)) from a.cobrosAmortizacions as ca)   ");
		//stringHqlQuery.append("	, sum((a.amortizacion) + max(a.extra) - sum(case when ca.amortizacion is null then 0 else ca.amortizacion end)  ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Amortizaciones as a ");
//		stringHqlQuery.append("left join a.cobrosAmortizacions as ca ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where a.id.operaciones.idOper = :idOper ");
//		stringHqlQuery.append("group by a.id.operaciones.idOper ");

		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		 query.setParameter("idOper",idOper);
		 
	}

}
