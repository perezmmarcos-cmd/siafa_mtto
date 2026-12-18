/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;


/**
 * Regresa una colección de ClaveDescripcion. Filtrando la consulta con los parametros introducidos desde el constructor.
 * 
 * @author AMARROQU
 */
public class ZonasCDHqlFilter extends ZonasHqlFilter {

	
	public ZonasCDHqlFilter(final Integer idEmpresasCartera, final  Short idCartera) {
		super(idEmpresasCartera, idCartera);
	}
	
	public ZonasCDHqlFilter(final Integer idEmpresasCartera, final  Short idCartera, final Long... cvesZonas) {
		super(idEmpresasCartera, idCartera, cvesZonas);
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append(" select new finanmadrid.comun.dominio.ClaveDescripcion(ec.cveEstado,ec.descripcion) ");
	}

}
