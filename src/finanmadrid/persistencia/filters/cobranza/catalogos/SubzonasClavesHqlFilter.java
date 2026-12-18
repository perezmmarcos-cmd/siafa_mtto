/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;


/**
 * 
 * 
 * @author AMARROQU
 */
public class SubzonasClavesHqlFilter extends SubzonasHqlFilter {

	
	public SubzonasClavesHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona) {
		super(idEmpresasCartera, idCartera, cveZona);
	}
	
	public SubzonasClavesHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona, final Long... cvesSubzonas) {
		super(idEmpresasCartera, idCartera, cveZona, cvesSubzonas);
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select cc.cveCiudad ");
	}

}
