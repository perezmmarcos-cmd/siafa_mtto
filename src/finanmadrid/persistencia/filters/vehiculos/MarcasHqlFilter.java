package finanmadrid.persistencia.filters.vehiculos;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 * @author mchavez 31/01/2014
 */
public class MarcasHqlFilter extends HqlFilter {

	
	private Long cveRamo;
	private Long anio;
	
	
	public MarcasHqlFilter(Long cveRamo) {
		super();
		this.cveRamo = cveRamo;
	}
	
	public MarcasHqlFilter(Long cveRamo, Long anio) {
		super();
		this.cveRamo = cveRamo;
		this.anio = anio;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select distinct cm ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatMarcas as cm ");
		stringHqlQuery.append("left join cm.catModeloses as mods ");
		stringHqlQuery.append("left join mods.id.catTiposRamo as ramo ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where ramo.cveRamo = :cveRamo ");

		if (anio != null){
			stringHqlQuery.append("and mods.id.anio = :anio ");
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("cveRamo", cveRamo);
		
		if (anio != null){
			query.setParameter("anio", anio);
		}
	}
}
