package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class EncontrarAnioHqlFilter extends HqlFilter {

	private Long ini;
	private Long fin;
	private Long ramo;
	
	public EncontrarAnioHqlFilter(Long ini, Long fin, Long ramo){
		super();
		this.ini = ini;
		this.fin = fin;
		this.ramo = ramo;
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("ini", ini);
		query.setParameter("fin", fin);
		query.setParameter("ramo", ramo);
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where modelo.id.anio>=:ini and modelo.id.anio<=:fin and modelo.id.catTiposRamo.cveRamo=:ramo order by id.anio");
		
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select distinct modelo.id.anio ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatModelos as modelo ");
		
	}

}
