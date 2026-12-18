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
public abstract class Inserter {
	
	
	/**
	 * Regresa un Query, método principal que construye la consulta de registros.
	 * 
	 * @param session
	 * @return
	 */
	public Query construirInsert(Session session) {
		StringBuilder stringUpdate = new StringBuilder();	
		addInsert(stringUpdate);
		addProjetion(stringUpdate);
		addUniverse(stringUpdate);
		addOptionalRestriccions(stringUpdate);
		SQLQuery query = session.createSQLQuery(stringUpdate.toString());
		addOptionalParameters(query);	
		return query;
	}
	
	/**
	 * se agrega la clausua insert y los campos que serón afectados en la inserción de información
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addInsert(StringBuilder stringSqlQuery);
	
	/**
	 * Conjunto de columnas que conformaran el resultado del query.
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addProjetion(StringBuilder stringSqlQuery);

	/**
	 * Configura el conjuto de tablas y/o subqueries que formaran el universo final de columnas que pueden ser elejidas el la proyeccion. 
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addUniverse(StringBuilder stringSqlQuery);
	
	
	/**
	 * Define el conjunto de restricciones que delimitarán la selección de filas que serán incluidas en el resultado del query.
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addOptionalRestriccions(StringBuilder stringSqlQuery);
	
	
	/**
	 * Se asignan los parametros que fueron declarados en las restricciones opcionales.
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addOptionalParameters(Query query);
	
	
	
	

}
