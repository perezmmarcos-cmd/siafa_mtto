package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class ComisionistaPorRfcOperacionSqlFilter extends SqlFilter {
	private Long idOper;
	private String rfc;
	
	public ComisionistaPorRfcOperacionSqlFilter(Long idOper, String rfc) {
		super();
		this.idOper = idOper;
		this.rfc = rfc;
	}


	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select catc.id_comisionista ");

	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	  stringSqlQuery.append(" from operaciones o ");
	  stringSqlQuery.append(" inner join REL_COMISIONISTA_OPERACIONES relc on o.id_oper = relc.id_oper ");
	  stringSqlQuery.append(" inner join CAT_COMISIONISTAS catc on relc.id_comisionista = catc.id_comisionista ");
	
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append(" where catc.com_rfc = :rfc and o.id_oper = :idOper ");
	}
	
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idOper", idOper);
		query.setParameter("rfc", rfc);
		
	}
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
	}
	
}
