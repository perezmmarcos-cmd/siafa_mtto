package finanmadrid.persistencia.dml;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;


/**
 * Esquema para la construccion de scripts para actualizar tablas en base de datos.
 * 
 * @author AMARROQUIN 
 * 
 */
public abstract class Updater {
	
	
	/**
	 * Regresa un Query, método principal que construye la consulta de registros.
	 * 
	 * @param session
	 * @return
	 */
	public Query construirUpdate(Session session) {
		StringBuilder stringUpdate = new StringBuilder();	
		addUpdateTable(stringUpdate);
		addSet(stringUpdate);
		addOptionalRestrictions(stringUpdate);
		SQLQuery query = session.createSQLQuery(stringUpdate.toString());
		addOptionalParameters(query);	
		return query;
	}
	
	/**
	 * Agrega la proyección de la consulta
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addUpdateTable(StringBuilder stringSqlQuery);
	
	/**
	 * Restriccion(es) requerida(s) de la consulta. Una ves fijada la(s) restriccion(es) no podrá cambiar.
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addSet(StringBuilder stringSqlQuery);

	/**
	 * Restricion(es) opcional(es) de la consulta. Utilizada para filtrar en tiempo de ejecucion el resultado.
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addOptionalRestrictions(StringBuilder stringSqlQuery);
	
	/**
	 * Se asignan los parametros que fueron declarados en las restricciones opcionales.
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addOptionalParameters(Query query);
	
	
	
	

}
