/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * 
 * @author AMARROQU
 */
public class ZonasHqlFilter extends HqlFilter {

	private Integer idEmpresasCartera;
	private Short idCartera;
	private Long[] cvesZonas;
	
	public ZonasHqlFilter(final Integer idEmpresasCartera, final  Short idCartera) {
		this.idEmpresasCartera = idEmpresasCartera;
		this.idCartera = idCartera;
	}
	
	public ZonasHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long... cvesZonas) {
		this.idEmpresasCartera = idEmpresasCartera;
		this.idCartera = idCartera;
		this.cvesZonas = cvesZonas;
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idEmpresaCartera", idEmpresasCartera);
		query.setParameter("idCartera", idCartera);
		if (cvesZonas != null && cvesZonas.length > 0){
			query.setParameter("zonas", cvesZonas);
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (cvesZonas != null && cvesZonas.length > 0){
			stringHqlQuery.append("and ce.cveEstado = :zonas ");
		}
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append(" select ec ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from EmpresaCarteraZona ecz ");
		stringHqlQuery.append("left join ecz.id.catEstados ec ");
		stringHqlQuery.append("where ecz.id.empresasCartera.idEmpresaCartera = :idEmpresaCartera ");
		stringHqlQuery.append("and ecz.id.cartera.idCartera = :idCartera ");
	}

}
