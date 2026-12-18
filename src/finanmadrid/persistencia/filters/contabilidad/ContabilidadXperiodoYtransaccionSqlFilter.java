package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class ContabilidadXperiodoYtransaccionSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long idTransaccion;
	
	public ContabilidadXperiodoYtransaccionSqlFilter(Long idPeriodo, Long idTransaccion) {
		super();
		this.idPeriodo = idPeriodo;
		this.idTransaccion = idTransaccion;
	}


	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT asie.id_contabilidad id_contabilidad ");

	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	  stringSqlQuery.append(" FROM ASIENTOS_CONTABLES asie ");
	  stringSqlQuery.append(" inner join contabilidad conta on asie.id_contabilidad = conta.id_contabilidad ");
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append(" where conta.id_periodo = :periodo and asie.id_transaccion = :transaccion and asie.reverso = 1 ");
		  stringSqlQuery.append(" group by asie.id_contabilidad ");
	}
	
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("periodo", idPeriodo);
		query.setParameter("transaccion", idTransaccion);
		
	}
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
	}
	
}
