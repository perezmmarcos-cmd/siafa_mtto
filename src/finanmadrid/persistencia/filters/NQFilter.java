package finanmadrid.persistencia.filters;

import org.hibernate.Query;
import org.hibernate.Session;


/**
 * Esquema para la construccion de Filtros de consulta. Utilizando NamedQuery.
 * 
 * @author amarroqu
 */
public abstract class NQFilter extends Filter {
	
	private String namedQuery;
	
	
	public NQFilter(String namedQuery) {
		super();
		this.namedQuery = namedQuery;
	}

	/**
	 * Regresa un Query, método principal que construye el named Query de hibernate.
	 * 
	 * @param session
	 * @return
	 */
	public Query construirNQQuery(Session session) {
		Query query = session.getNamedQuery(namedQuery);
		addParameters(query);	
		return query;
	}
	
	/**
	 * Se asignan los parametros que fueron declarados o definidos en las restricciones.
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addParameters(Query query);
	

}
