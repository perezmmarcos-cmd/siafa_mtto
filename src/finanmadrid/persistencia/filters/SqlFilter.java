package finanmadrid.persistencia.filters;

import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.PagerBean;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.UniqueOperation.Operation;


/**
 * Esquema para la construccion de Filtros de consulta. Utilizando DetachedCriteria.
 * 
 * @author amarroqu
 */
public abstract class SqlFilter extends Filter 
{
	/**
	 * Regresa un Query, método principal que construye la consulta del total de registros.
	 * 
	 * @param session
	 * @return
	 */
	public Query construirUniqueResultSqlQuery(Session session) {
		StringBuilder stringSqlQuery = new StringBuilder();		
		addProjectionUniqueResult(stringSqlQuery);
		addRequiredRestrictions(stringSqlQuery);
		addOptionalRestrictions(stringSqlQuery);
		addGrouping(stringSqlQuery);
		SQLQuery query = session.createSQLQuery(stringSqlQuery.toString());
		addOptionalParameters(query);
		if (Operation.SINGLE.equals(getUniqueOperation().getOperacion()) || Operation.SINGLE_PROJECTION.equals(getUniqueOperation().getOperacion())) {
			addEntidad(query);
		}
		
		return query;
	}
	
	/**
	 * Regresa un Query, método principal que construye la consulta de registros.
	 * 
	 * @param session
	 * @return
	 */
	public Query construirSqlQuery(Session session) {
		StringBuilder stringSqlQuery = new StringBuilder();		
		addProjection(stringSqlQuery);
		addRequiredRestrictions(stringSqlQuery);
		addOptionalRestrictions(stringSqlQuery);
		addGrouping(stringSqlQuery);
		addSort(stringSqlQuery);
		SQLQuery query = session.createSQLQuery(stringSqlQuery.toString());
		addOptionalParameters(query);	
		addEntidad(query);
		return query;
	}
	
	/**
	 * Regresa un PagerBean, método principal que construye el pager.
	 * 
	 * @param session
	 * @return
	 * @see PagerBean
	 */
	public PagerBean construirSqlPager( Session session, Class<?> entity) 
	{
		HqlFactory factory =new HqlFactory();
		StringBuilder stringSqlQuery = new StringBuilder();		
		addProjection(stringSqlQuery);
		addRequiredRestrictions(stringSqlQuery);
		addOptionalRestrictions(stringSqlQuery);
		addGrouping(stringSqlQuery);
		addSort(stringSqlQuery);
		return factory.pager(stringSqlQuery.toString(), session, entity);
		//addOptionalParameters(query);	
		//addEntidad(query);
		//return query;
	}
	
	
	/**
	 * Agrega la proyección de la consulta
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addProjection(StringBuilder stringSqlQuery);
	
	/**
	 * Restriccion(es) requerida(s) de la consulta. Una ves fijada la(s) restriccion(es) no podrá cambiar.
	 * 
	 * @param stringSqlQuery
	 */
	protected abstract void addRequiredRestrictions(StringBuilder stringSqlQuery);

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
	
	
	/**
	 * Agrega reglas de agrupamiento a la consulta (Group By)
	 * 
	 * @param stringHqlQuery
	 */
	protected abstract void addGrouping(StringBuilder stringSqlQuery);
	
	/**
	 * Agrega la Entidad relacionada a la consulta
	 * 
	 * @param query
	 * @return query
	 */
	protected abstract void addEntidad(SQLQuery query);
	
	/**
	 * Define la proyección según la operación indicada en UniqueOperation
	 * 
	 * @param stringSqlQuery
	 */
	private void addProjectionUniqueResult(StringBuilder stringSqlQuery) {
		switch (getUniqueOperation().getOperacion()) 
		{
			case SUM:
				stringSqlQuery.append("select nvl(sum(" + getUniqueOperation().getProperty() + "),0) ");
				break;
			case COUNT:
				if (StringUtils.isEmpty(getUniqueOperation().getProperty()))
				{
					stringSqlQuery.append("select nvl(count(*),0) ");
				}else{
					stringSqlQuery.append("select nvl(count(" + getUniqueOperation().getProperty() + "),0) ");
				}
				break;

			case AVERAGE:
				stringSqlQuery.append("select nvl(avg(" + getUniqueOperation().getProperty() + "),0) ");
				break;

			case SINGLE:
			case SINGLE_PROJECTION:
				addProjection(stringSqlQuery);
				break;
		}
	}
	
	/**
	 * Agrega el orden en el que será presentada la información y con que campo.
	 * 
	 * @param stringSqlQuery
	 */
	protected void addSort(StringBuilder stringSqlQuery) {
		if (getSortField() != null && getSortDirection() != null) {
			stringSqlQuery.append(" order by "+ getSortField() + " ");
			switch (getSortDirection()) {
			case ASCENDENTE:
				stringSqlQuery.append("asc ");				
				break;
			case DESCENDENTE:
				stringSqlQuery.append("desc ");
				break;
			}
		}
	}

}
