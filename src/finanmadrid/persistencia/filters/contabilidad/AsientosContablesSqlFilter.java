package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.AsientosContables;

/**
 * 
 * @author amarroqu
 */
public class AsientosContablesSqlFilter extends SqlFilter {
	
	private Long idOper;
	private Long idProceso;
	
	public AsientosContablesSqlFilter(final Long idOper,final Long idProceso) {
		this.idOper = idOper;
		this.idProceso = idProceso;
	}
	
	
	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select ac.* ");
	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from asientos_contables ac ");
		stringSqlQuery.append("left join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion "); 
		
		}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where ac.id_oper = :idOper and ct.id_proceso = :idProceso ");
	}
	
	
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		query.setParameter("idProceso", idProceso);
	}
	
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(AsientosContables.class);
	}
	
}
