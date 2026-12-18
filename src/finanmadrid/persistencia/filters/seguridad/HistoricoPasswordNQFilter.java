package finanmadrid.persistencia.filters.seguridad;


import org.hibernate.Query;

import finanmadrid.persistencia.filters.NQFilter;

/**
 * 
 * @author MPM
 *
 */
public class HistoricoPasswordNQFilter extends NQFilter {
	

	private Long idUsuario;
	
	public HistoricoPasswordNQFilter(final String namedQuery,Long idUsuario ) {
		super(namedQuery);
		this.idUsuario = idUsuario;
	}

	@Override
	protected void addParameters(Query query) {
		query.setParameter("idUsuario", idUsuario);
	}
	
}
