package finanmadrid.persistencia.filters;

import hildebrando.framework.util.hql.SqlBean;

import java.util.ArrayList;

import org.apache.struts.util.MessageResources;
import org.hibernate.SQLQuery;

public class SqlFilterProperties extends ParamFilter
{
	private Class<?> entity;
	private MessageResources sqlProperty;
	private String message;	
	
	/**
	 * constructor
	 * @param entity
	 * @param sqlProperty
	 * @param message
	 */
	public SqlFilterProperties(Class<?> entity, MessageResources sqlProperty, String message)
	{
		setOptional(new ArrayList<SqlBean>());
		setDefined(new ArrayList<SqlBean>());
		this.entity = entity;
		this.sqlProperty = sqlProperty;
		this.message = message;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) 
	{
		stringSqlQuery.append(sqlProperty.getMessage(message));
	}
	
	@Override
	protected void addEntidad(SQLQuery query) 
	{
		if(entity != null)
		{
			query.addEntity(entity);
		}
	}
	
	public Class<?> getEntity() {
		return entity;
	}

	public void setEntity(Class<?> entity) {
		this.entity = entity;
	}

	public MessageResources getSqlProperty() {
		return sqlProperty;
	}

	public void setSqlProperty(MessageResources sqlProperty) {
		this.sqlProperty = sqlProperty;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery){}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery){}
}
