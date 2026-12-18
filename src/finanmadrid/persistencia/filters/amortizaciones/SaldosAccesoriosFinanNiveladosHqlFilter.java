package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class SaldosAccesoriosFinanNiveladosHqlFilter extends HqlFilter {
	
	private Long idOper; 
	private Long numeroRecibo;
	
	
	public SaldosAccesoriosFinanNiveladosHqlFilter(Long idOper) {
		this.idOper = idOper;
	}
	
	public SaldosAccesoriosFinanNiveladosHqlFilter(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.persistencia.pojo.SqlSaldosVidaAutoNivelados(ad.id.idOper ");
		stringHqlQuery.append(", sum(case when ad.id.idAccesorio = 2 then ad.capital else 0 end)  ");
		stringHqlQuery.append(", sum(case when ad.id.idAccesorio = 3 then ad.capital else 0 end)  ");
		stringHqlQuery.append(") ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from FmatfTAmortizacionesDetalle ad ");
		stringHqlQuery.append("where ad.id.idOper = :idOper ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (numeroRecibo != null) {
			stringHqlQuery.append("and ad.id.numeroRecibo >= :numeroRecibo ");
		}
		
		stringHqlQuery.append("group by ad.id.idOper ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idOper", idOper);
		
		if (numeroRecibo != null) {
			query.setParameter("numeroRecibo", numeroRecibo);	
		}
		
	}
	
	
}
