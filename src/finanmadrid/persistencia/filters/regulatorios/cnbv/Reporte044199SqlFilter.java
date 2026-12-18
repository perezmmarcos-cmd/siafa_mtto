package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte044199SqlFilter extends SqlFilter{

	private Long periodo;

	public Reporte044199SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select o.id_tipo_cartera id_cartera, ");
		stringSqlQuery.append(" round(sum(CASE WHEN c.id_periodo = :periodo - 1 THEN nvl(c.importe_reserva * -1, 0) ELSE 0 END),0) reserva_anterior, ");
		stringSqlQuery.append(" round(sum(CASE WHEN c.id_periodo = :periodo THEN nvl(c.importe_reserva * -1, 0) ELSE 0 END),0) reserva_actual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_calificacion_cartera c ");
		stringSqlQuery.append("inner join operaciones o on o.id_oper = c.id_oper ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on cp.id_propietario = o.id_propietario ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		//stringSqlQuery.append("where cc.id_periodo = :periodo ");		

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by o.id_tipo_cartera ");
		stringSqlQuery.append("order by o.id_tipo_cartera ");
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0419.class);
	}
	
}
