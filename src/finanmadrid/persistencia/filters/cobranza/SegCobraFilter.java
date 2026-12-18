package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.SQLQuery;

import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.ParamFilter;
import finanmadrid.persistencia.pojo.SqlSegCobra;

/**
 * busqueda de operaciones a gestionar por tipo de cobranza
 * 
 * @param params
 * @return
 */
public class SegCobraFilter extends ParamFilter 
{
	private boolean admin;
	// private boolean pendientes;
	private String ptpCobra;
	//private Long tipoCobranza = 1L;

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSegCobra.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(SourceSqlParameters.cobranzaRDAO.getMessage("followCollect", ptpCobra != null ? ptpCobra : " "));
		// if(pendientes){stringSqlQuery.append(" or ac.fecha is null ");}
		setSort(" o.numero_contrato", SortDirection.ASCENDENTE);
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	}

	public String getPtpCobra() {
		return ptpCobra;
	}

	public void setPtpCobra(String ptpCobra) {
		this.ptpCobra = ptpCobra;
	}

	public boolean isAdmin() {
		return admin;
	}

	public void setAdmin(boolean admin) {
		this.admin = admin;
	}
}
