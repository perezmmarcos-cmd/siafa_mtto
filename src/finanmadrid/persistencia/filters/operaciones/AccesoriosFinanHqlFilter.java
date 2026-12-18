package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author MCHAVEZ
 */
public class AccesoriosFinanHqlFilter extends HqlFilter{

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		
		
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select caf ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatAccesoriosFinanciados as caf  order by caf.idAccesorioFinanciado asc");
		
	}

}
