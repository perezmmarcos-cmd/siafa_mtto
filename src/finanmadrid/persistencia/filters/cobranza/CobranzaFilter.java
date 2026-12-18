package finanmadrid.persistencia.filters.cobranza;

import java.util.Date;

import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.ParamFilter;
import finanmadrid.persistencia.pojo.VwConsultaCobranza;

public class CobranzaFilter extends ParamFilter
{

	public enum DatosOper{ SI, NO; }
	//private List<SqlBean> params;
	private Date tcarte; 
	@Override
	protected void addEntidad(SQLQuery query) 
	{
		query.addEntity(VwConsultaCobranza.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) 
	{
		stringSqlQuery.append(SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("groupCarteraCobra"));
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) 
	{	
		if(tcarte == null)
			tcarte = new Date();
		stringSqlQuery.append(SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("selectCarteraCobra") + " " +
			SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("fromCarteraCobra", getCobrosAmortizaWhen(), getCobrosPenaWhen()));
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) 
	{			
	}

	public Date getTcarte() {
		return tcarte;
	}

	public void setTcarte(Date tcarte) {
		this.tcarte = tcarte;
	}

	protected String getCobrosAmortizaWhen()
	{
		if(tcarte == null)
			tcarte = new Date();
		return SourceSqlParameters.cobrosRDAO.getMessage("cobrosAmortizaWhen", SourceSqlParameters.cobrosRDAO.getMessage("detailCobro")).
			replaceAll(":tamortiza", "to_date('" +Parser.shDate(tcarte)+"','dd/mm/rrrr')");
	}
	
	protected String getCobrosPenaWhen()
	{
		if(tcarte == null)
			tcarte = new Date();
		return SourceSqlParameters.cobrosRDAO.getMessage("cobrosPenaWhen", SourceSqlParameters.cobrosRDAO.getMessage("detailCobro")).
			replaceAll(":tpena", "to_date('" +Parser.shDate(tcarte)+"','dd/mm/rrrr')");
	}
}
