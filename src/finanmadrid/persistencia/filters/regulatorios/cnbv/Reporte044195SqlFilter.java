package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_2;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte044195SqlFilter extends SqlFilter{

	private Long periodo;

	public Reporte044195SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select total.id_cartera ");
		//stringSqlQuery.append(", 0 reserva_anterior ");
		stringSqlQuery.append(", sum(nvl(total.reserva,0)) reserva_actual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("select op.id_tipo_cartera id_cartera, ");
		stringSqlQuery.append("c.id_oper operacion, ");
		stringSqlQuery.append("sum(CASE WHEN c.id_periodo = :periodo - 1 THEN ");
		stringSqlQuery.append("nvl(c.importe_reserva,0) ELSE 0 END) reserva_anterior, ");
		stringSqlQuery.append("sum(CASE WHEN c.id_periodo = :periodo THEN ");
		stringSqlQuery.append("nvl(c.importe_reserva,0) ELSE 0 END) reserva ");
		
		stringSqlQuery.append("from fmatf_t_calificacion_cartera c ");
		stringSqlQuery.append("inner join operaciones op on op.id_oper = c.id_oper ");
		stringSqlQuery.append("inner join Fmatf_t_Cat_Propietario cp on cp.id_propietario = op.id_propietario ");
		stringSqlQuery.append("having ");
		stringSqlQuery.append("sum(CASE WHEN c.id_periodo = :periodo - 1 THEN nvl(c.importe_reserva,0) ELSE 0 END) = 0 and ");
		stringSqlQuery.append("max(CASE WHEN c.id_periodo = :periodo - 1 THEN c.calificacion_cartera ELSE NULL END) is null ");
		stringSqlQuery.append("group by op.id_tipo_cartera, c.id_oper ");
		stringSqlQuery.append("order by op.id_tipo_cartera ");
		stringSqlQuery.append(") total ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by total.id_cartera ");
		stringSqlQuery.append("order by total.id_cartera ");
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0419_2.class);
	}
	
}
