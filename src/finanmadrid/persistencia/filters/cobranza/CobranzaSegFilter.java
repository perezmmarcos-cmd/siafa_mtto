package finanmadrid.persistencia.filters.cobranza;

import java.util.Date;

import org.hibernate.SQLQuery;

import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;

public class CobranzaSegFilter extends CobranzaRptFilter 
{	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) 
	{	
		if(getTcarte() == null)
			setTcarte(new Date());
		stringSqlQuery.append(getProjection() + " " + SourceSqlParameters.segCobranzaRDAO.getMessage("fromFollowCar", getCobrosAmortizaWhen(), getCobrosPenaWhen()));
	}
	
	@Override
	protected void addEntidad(SQLQuery query) 
	{
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) 
	{
	}

}
