package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class RangoCondicionesTarifaHqlFilter extends HqlFilter {

	private Long value;
	
	public RangoCondicionesTarifaHqlFilter(Long value){
		super();
		this.value = value;
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("value", value);
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where catTarifas.cveTarifa = :value ");
		
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select max(plazoFinal), min(plazoInicial) ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CondicionesTarifa ");
		
	}

}
