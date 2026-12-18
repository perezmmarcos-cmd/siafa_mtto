package finanmadrid.persistencia.filters.catalogos.tarifas;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * 
 * @author amarroqu
 * 
 * @since 20170914
 */
public final class TarifaCanalesHqlFilter extends HqlFilter {
	
	private Long cveTarifa;
	private Boolean existe;

	public TarifaCanalesHqlFilter(final Long cveTarifa, final Boolean existe) {
		super();
		this.cveTarifa = cveTarifa;
		this.existe = existe;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.comun.dominio.ClaveDescripcion (");
		stringHqlQuery.append(" cc.cveCanal");
		stringHqlQuery.append(", cc.descripcion ");
		stringHqlQuery.append(") ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatCanales cc ");
//		stringHqlQuery.append("left join cc.relTarifaCanals rtc ");
//		stringHqlQuery.append("left join rtc.id.catTarifas ct ");
		
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (cveTarifa != null && existe) {
//			stringHqlQuery.append("where ct.cveTarifa = :cveTarifa ");
			stringHqlQuery.append("where cc.cveCanal in ( select rtc.id.catCanales from RelTarifaCanal rtc where rtc.id.catTarifas.cveTarifa = :cveTarifa ) ");
		}
		
		if (cveTarifa != null && !existe) {
//			stringHqlQuery.append("where ct.cveTarifa is null or ct.cveTarifa <> :cveTarifa ");
			stringHqlQuery.append("where cc.cveCanal not in ( select rtc.id.catCanales from RelTarifaCanal rtc where rtc.id.catTarifas.cveTarifa = :cveTarifa ) ");
		}
		
		
		stringHqlQuery.append("group by cc.cveCanal, cc.descripcion ");
		stringHqlQuery.append("order by cc.descripcion ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		if (cveTarifa != null) {
			query.setParameter("cveTarifa", cveTarifa);
		}
		
	}
	
	
}
