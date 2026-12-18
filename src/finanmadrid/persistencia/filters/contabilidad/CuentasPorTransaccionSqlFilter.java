package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCuentasPorTransaccion;

public class CuentasPorTransaccionSqlFilter extends SqlFilter {
	
	private Long idTransaccion;
	
	public CuentasPorTransaccionSqlFilter(final Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}
	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select distinct(s.id_cuenta) id_cuenta ");
		stringSqlQuery.append(" 	  ,cue.descripcion nombre_cuenta ");
	}
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from cat_guias s ");
		stringSqlQuery.append(" inner join cat_cuentas_contables cue on s.ID_CUENTA = cue.ID_CUENTA ");
		
	}
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where s.id_transaccion in(:idTransaccion)  ");
		stringSqlQuery.append(" order by cue.descripcion asc ");
		
	}
	
	protected void addOptionalParameters(Query query) {
		query.setParameter("idTransaccion", idTransaccion);
	}
	
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCuentasPorTransaccion.class);
	}
	
}
