package finanmadrid.persistencia.filters.vehiculos;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class AniosHqlFilter extends HqlFilter {

	
	private Long cveRamo;
	
	
	public AniosHqlFilter(Long cveRamo) {
		super();
		this.cveRamo = cveRamo;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select distinct mod.id.anio ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatModelos as mod ");
		stringHqlQuery.append("left join mod.id.catTiposRamo as ramo ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where ramo.cveRamo = :cveRamo order by mod.id.anio desc");

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("cveRamo", cveRamo);
	}
}
