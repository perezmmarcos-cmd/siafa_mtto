package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_6;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte044193SqlFilter extends SqlFilter{

	private Long periodo;

	public Reporte044193SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_tipo_cartera id_cartera ");
		stringSqlQuery.append(", po.cve_status estatus ");
		stringSqlQuery.append(", sum(nvl(cc.importe_reserva,0)) reserva_actual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_rpt_cobranza rc ");
		stringSqlQuery.append("inner join operaciones op on op.id_oper = rc.id_oper ");
		stringSqlQuery.append("inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("inner join fmatf_t_calificacion_cartera cc on cc.id_oper = rc.id_oper and cc.id_periodo = :periodo - 1 ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where rc.id_periodo = :periodo and po.cve_status in (58,24) and op.id_propietario = 1 ");

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by op.id_tipo_cartera, po.cve_status ");
		stringSqlQuery.append("order by op.id_tipo_cartera ");
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0419_6.class);
	}
	
}
