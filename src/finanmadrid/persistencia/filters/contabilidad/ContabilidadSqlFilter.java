package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Query del Saneamiento (D Macedo)
 * 
 *
 * @author amarroqu
 */
public class ContabilidadSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long idTransaccion;
	
	public ContabilidadSqlFilter(Long idPeriodo, Long idTransaccion) {
		super();
		this.idPeriodo = idPeriodo;
		this.idTransaccion = idTransaccion;
	}


	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select max(co.id_contabilidad) id_contabilidad ");

	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from contabilidad co ");
		stringSqlQuery.append("left outer join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("left outer join operaciones op on ac.id_oper = op.id_oper ");
		stringSqlQuery.append("left outer join cat_periodos_contables cpc on co.id_periodo = cpc.id_periodo ");
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where co.id_periodo = :periodo ");
		stringSqlQuery.append("and ac.id_transaccion = :transaccion ");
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
