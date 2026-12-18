package finanmadrid.persistencia.filters.catalogos.tarifas;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * 
 * @author amarroqu
 * 
 * @since 20170913
 */
public final class CanalTarifasHqlFilter extends HqlFilter {
	
	private Long cveCanal;
	private Boolean existe;

	public CanalTarifasHqlFilter(final Long cveCanal, final Boolean existe) {
		super();
		this.cveCanal = cveCanal;
		this.existe = existe;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.comun.dominio.ClaveDescripcion (");
		stringHqlQuery.append(" ct.cveTarifa");
		stringHqlQuery.append(", ct.nombre ");
		stringHqlQuery.append(") ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatTarifas ct ");
		stringHqlQuery.append("where ct.fmatfTCatEstatusTarifa.idEstatus = 1 ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (cveCanal != null && existe) {
			stringHqlQuery.append("and ct.cveTarifa in ( select rtc.id.catTarifas from RelTarifaCanal rtc where rtc.id.catCanales.cveCanal = :cveCanal ) ");
			
		}
		
		if (cveCanal != null && !existe) {
			stringHqlQuery.append("and ct.cveTarifa not in ( select rtc.id.catTarifas from RelTarifaCanal rtc where rtc.id.catCanales.cveCanal = :cveCanal ) ");
			
		}
		
		stringHqlQuery.append("order by ct.nombre ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		if (cveCanal != null) {
			query.setParameter("cveCanal", cveCanal);
		}
		
	}
	
	
}
