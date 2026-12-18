package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;

public class RelTarifaVarianteHqlFilter extends HqlFilter {

	private RelTarifaVariante rel;
	
	public RelTarifaVarianteHqlFilter(RelTarifaVariante rel){
		super();
		this.rel = rel;
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select model ");
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from RelTarifaVariante as model ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("rel", rel.getId().getCveTarifa());
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where model.id.cveTarifa = :rel");
		
	}

}
