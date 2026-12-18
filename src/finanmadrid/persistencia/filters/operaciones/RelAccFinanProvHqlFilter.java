package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;

public class RelAccFinanProvHqlFilter extends HqlFilter {

	private CatAccesoriosFinanciados acc;
	
	public RelAccFinanProvHqlFilter(){
		super();
	}
	
	public RelAccFinanProvHqlFilter(CatAccesoriosFinanciados acc) {
		super();
		this.acc = acc;
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("acc", acc);
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where rafp.id.catAccesoriosFinanciados = :acc and rafp.id.catProveedores.activo = 'S' ");
		
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select rafp ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from RelAccFinanProv as rafp ");
		
	}

}
