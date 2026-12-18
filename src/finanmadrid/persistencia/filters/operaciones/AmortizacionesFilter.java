package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.ParamFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;

public class AmortizacionesFilter extends ParamFilter {

	@Override
	protected void addEntidad(SQLQuery query) 
	{
		query.addEntity(Amortizaciones.class);		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) 
	{
		stringSqlQuery.append(" from Amortizaciones ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) 
	{	
	}

}
