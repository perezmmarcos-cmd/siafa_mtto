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
public class SubzonasHqlFilter extends HqlFilter {

	private Integer idEmpresasCartera;
	private Short idCartera;
	private boolean incluye = true;
	private Long[] cvesSubzonas;
	private Long cveZona;
	
	
	public SubzonasHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona) {
		this.idEmpresasCartera = idEmpresasCartera;
		this.idCartera = idCartera;
		this.cveZona = cveZona;
	}
	
	public SubzonasHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona, final Long... cvesSubzonas) {
		this.idEmpresasCartera = idEmpresasCartera;
		this.idCartera = idCartera;
		this.cveZona = cveZona;
		this.cvesSubzonas = cvesSubzonas;
	}

	public SubzonasHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona, final boolean incluye, final Long... cvesSubzonas){
		this.idEmpresasCartera = idEmpresasCartera;
		this.idCartera = idCartera;
		this.cveZona = cveZona;
		this.cvesSubzonas = cvesSubzonas;
		this.incluye = incluye;
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select cc ");
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from EmpresaCarteraSubzona ecs ");
		stringHqlQuery.append("left join ecs.id.catCiudades cc ");
		stringHqlQuery.append("where ecs.id.empresaCarteraZona.id.empresasCartera.idEmpresaCartera = :idEmpresasCartera ");
		stringHqlQuery.append("and ecs.id.empresaCarteraZona.id.cartera.idCartera = :idCartera ");
		stringHqlQuery.append("and ecs.id.empresaCarteraZona.id.catEstados.cveEstado = :cveEstado ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (cvesSubzonas != null && cvesSubzonas.length > 0){
			if (incluye){
				stringHqlQuery.append("id.catCiudades.cveCiudad in (:cvesSubzonas) ");
			} else {
				stringHqlQuery.append("id.catCiudades.cveCiudad not in (:cvesSubzonas) ");
			}
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idEmpresasCartera", idEmpresasCartera);
		query.setParameter("idCartera", idCartera);
		query.setParameter("cveEstado", cveZona);
		if (cvesSubzonas != null && cvesSubzonas.length > 0){
			query.setParameterList("cvesSubzonas", cvesSubzonas);
		}
	}

}
