package finanmadrid.persistencia.filters.vehiculos;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 * @author mchavez 31/01/2014
 */
public class MarcasBrokerHqlFilter extends HqlFilter {

	
	private Long cveRamo;
	private Long anio;
	private Integer broker;
	
	
	public MarcasBrokerHqlFilter(Long cveRamo) {
		super();
		this.cveRamo = cveRamo;
	}
	public MarcasBrokerHqlFilter(Long cveRamo, Integer broker) {
		super();
		this.cveRamo = cveRamo;
		this.broker = broker;
	}
	
	public MarcasBrokerHqlFilter(Long cveRamo, Long anio) {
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
		if(broker != null){
			stringHqlQuery.append(" and mods.id.fmatfTCatTipoBroker.idTipoBroker =:broker ");
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("cveRamo", cveRamo);
		
		if (anio != null){
			query.setParameter("anio", anio);
		}
		if(broker != null){
			query.setParameter("broker",broker);
		}
	}
}
