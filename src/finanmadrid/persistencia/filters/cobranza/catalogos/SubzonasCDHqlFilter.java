/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;


/**
 * 
 * 
 * @author AMARROQU
 */
public class SubzonasCDHqlFilter extends SubzonasHqlFilter {

	
	public SubzonasCDHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona) {
		super(idEmpresasCartera, idCartera, cveZona);
	}
	
	public SubzonasCDHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona, final Long... cvesSubzonas) {
		super(idEmpresasCartera, idCartera, cveZona, cvesSubzonas);
	}
	
	public SubzonasCDHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona, final boolean incluye, final Long... cvesSubzonas) {
		super(idEmpresasCartera, idCartera, cveZona, cvesSubzonas);
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.comun.dominio.ClaveDescripcion(cc.cveCiudad, cc.descripcion) ");
	}

}
