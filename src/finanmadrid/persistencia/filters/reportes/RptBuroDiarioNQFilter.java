/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.NQFilter;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class RptBuroDiarioNQFilter extends NQFilter {

	private String fecha;
	private String id_propietario;
	
	public RptBuroDiarioNQFilter(final String namedQuery, final String fecha, final String id_propietario){
		super(namedQuery);
		this.id_propietario = id_propietario;
		this.fecha = fecha;
		
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.NQFilter#addParameters(org.hibernate.Query)
	 */
	@Override
	protected void addParameters(Query query) {
		query.setParameter("dia", fecha);
		query.setParameter("id_propietario", id_propietario);

	}

}
