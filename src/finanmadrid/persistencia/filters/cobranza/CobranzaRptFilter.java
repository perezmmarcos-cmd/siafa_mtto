package finanmadrid.persistencia.filters.cobranza;

import java.util.Date;

import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;

public class CobranzaRptFilter extends CobranzaFilter 
{
	private DatosOper datosOper;
	private String projection;
	private String group;

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) 
	{	
		if(getTcarte() == null)
			setTcarte(new Date());
		stringSqlQuery.append(projection + " " + SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("baseFromCDly", getCobrosAmortizaWhen(), getCobrosPenaWhen()));
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) 
	{
		switch(datosOper)
		{
			case SI:
				stringSqlQuery.append(" inner join ( " + SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("datoOper") + " )ox on o.id_oper = ox.id_oper ");
				break;
			case NO:
				break;
				
		}
		super.addOptionalRestrictions(stringSqlQuery);
	}

	public String getProjection() {
		return projection;
	}
	public void setProjection(String projection) {
		this.projection = projection;
	}

	public DatosOper getDatosOper() {
		return datosOper;
	}

	public void setDatosOper(DatosOper datosOper) {
		this.datosOper = datosOper;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) 
	{
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) 
	{
		if(Parser.isCad(group))
		{
			stringSqlQuery.append(group);
		}
	}

	public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}
}
