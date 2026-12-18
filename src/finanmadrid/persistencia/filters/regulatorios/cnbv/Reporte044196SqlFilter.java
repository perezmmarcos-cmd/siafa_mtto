package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_3;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte044196SqlFilter extends SqlFilter{

	private Long periodo;

	public Reporte044196SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select o.id_tipo_cartera id_cartera ");
		//stringSqlQuery.append(", 0 reserva_anterior ");
		stringSqlQuery.append(", sum(nvl(c.importe_reserva,0)) reserva_actual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_calificacion_cartera c ");
		stringSqlQuery.append("inner join operaciones o on o.id_oper = c.id_oper ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("select ac.id_oper ");
		stringSqlQuery.append(", max(co.id_periodo) p_liquidacion ");
		stringSqlQuery.append("from contabilidad co ");
		stringSqlQuery.append("inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 1 ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("where po.cve_status in (9,18,21) and ct.id_proceso = 2 ");
		stringSqlQuery.append("group by ac.id_oper ");
		stringSqlQuery.append(") lq on c.id_oper = lq.id_oper ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where lq.p_liquidacion = :periodo and c.id_periodo = :periodo - 1 ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by o.id_tipo_cartera, lq.p_liquidacion ");
		stringSqlQuery.append("order by o.id_tipo_cartera ");
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0419_3.class);
	}
	
}
