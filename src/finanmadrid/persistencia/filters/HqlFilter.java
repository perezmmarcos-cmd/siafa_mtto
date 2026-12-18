package finanmadrid.persistencia.filters;

import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.comun.dominio.catalogos.StringUtils;

/**
 * Esquema para la construccion de Filtros de consulta. Utilizando DetachedCriteria.
 * 
 * @author amarroqu
 */
public abstract class HqlFilter extends Filter{

	
	/**
	 * Regresa un Query, método principal que construye la consulta del total de registros.
	 * 
	 * @param session
	 * @return
	 */
	public Query construirUniqueHqlQuery(Session session) {
		StringBuilder stringHqlQuery = new StringBuilder();		
		addProjectionUniqueResult(stringHqlQuery);
		addRequiredRestrictions(stringHqlQuery);
		addOptionalRestrictions(stringHqlQuery);
		Query query = session.createQuery(stringHqlQuery.toString());
		addOptionalParameters(query);
		return query;
	}
	
	/**
	 * Regresa un Query, método principal que construye la consulta de registros.
	 * 
	 * @param session
	 * @return
	 */
	public Query construirHqlQuery(Session session) {
		StringBuilder stringHqlQuery = new StringBuilder();		
		addProjection(stringHqlQuery);
		addRequiredRestrictions(stringHqlQuery);
		addOptionalRestrictions(stringHqlQuery);
		addSort(stringHqlQuery);
		Query query = session.createQuery(stringHqlQuery.toString());		
		addOptionalParameters(query);
		return query;
	}
	
	/**
	 * Agrega la proyección de la consulta
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addProjection(StringBuilder stringHqlQuery);
	
	/**
	 * Restriccion(es) requerida(s) de la consulta. Una ves fijada la(s) restriccion(es) no podrá cambiar.
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addRequiredRestrictions(StringBuilder stringHqlQuery);

	/**
	 * Restricion(es) opcional(es) de la consulta. Utilizada para filtrar en tiempo de ejecucion el resultado.
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addOptionalRestrictions(StringBuilder stringHqlQuery);
	
	/**
	 * Se asignan los parametros que fueron declarados en las restricciones opcionales.
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addOptionalParameters(Query query);
	
	/**
	 * Define la proyección según la operación indicada en UniqueOperation
	 * 
	 * @param stringHqlQuery
	 */
	private void addProjectionUniqueResult(StringBuilder stringHqlQuery) {
		switch (getUniqueOperation().getOperacion()) {
		case SUM:
			stringHqlQuery.append("select sum(" + getUniqueOperation().getProperty() + ") ");
			break;
		case COUNT:
			if (StringUtils.isEmpty(getUniqueOperation().getProperty())){
				stringHqlQuery.append("select count(*) ");
			}else{
				stringHqlQuery.append("select count(" + getUniqueOperation().getProperty() + ") ");
			}
			break;

		case AVERAGE:
			stringHqlQuery.append("select avg(" + getUniqueOperation().getProperty() + ") ");
			break;
		case SINGLE:
		case SINGLE_PROJECTION:
			addProjection(stringHqlQuery);
			break;
		}
	}
	
	/**
	 * Agrega el orden en el que será presentada la información y con que campo.
	 * 
	 * @param stringHqlQuery
	 */
	private void addSort(StringBuilder stringHqlQuery) {
		if (getSortField() != null && getSortDirection() != null) {
			stringHqlQuery.append("order by "+ getSortField() + " ");
			switch (getSortDirection()) {
			case ASCENDENTE:
				stringHqlQuery.append("asc ");				
				break;
			case DESCENDENTE:
				stringHqlQuery.append("desc ");
				break;
			}
		}
	}

}
