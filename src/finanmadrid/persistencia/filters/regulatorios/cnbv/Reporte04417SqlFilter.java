package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0417;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte04417SqlFilter extends SqlFilter{

	private Long periodo;

	public Reporte04417SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_tipo_cartera id_cartera ");
		stringSqlQuery.append(", CASE WHEN op.id_tipo_cartera = 1 THEN con.etapa_actual ELSE come.etapa_actual END ETAPA ");
		stringSqlQuery.append(", round(sum(nvl(cc.capital_valor,0))) capital_valor ");
		stringSqlQuery.append(", round(sum(nvl(cc.intereses_devengados,0))) intereses_devengados ");
		stringSqlQuery.append(", round(sum(nvl(cc.intereses_devengados,0) + (nvl(cc.capital_valor,0)))) total ");
//		stringSqlQuery.append(", round(sum(nvl(cc.intereses_devengados,0)),0) + round(sum(nvl(cc.capital_valor,0)),0) total ");
		stringSqlQuery.append(", cc.calificacion_cartera calificacion ");
		stringSqlQuery.append(", round(sum(nvl(cc.importe_reserva*-1,0))) importe_reserva ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_calificacion_cartera cc ");
		stringSqlQuery.append("inner join operaciones op on op.id_oper = cc.id_oper ");
		stringSqlQuery.append("left join fmatf_t_eprc_consumo con on con.id_oper = cc.id_oper and con.id_periodo = :periodo ");
		stringSqlQuery.append("left join fmatf_t_eprc_comercial come on come.id_oper = cc.id_oper and come.id_periodo = :periodo ");
				   
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where cc.id_periodo = :periodo ");		

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by op.id_tipo_cartera, cc.calificacion_cartera, con.etapa_actual, come.etapa_actual ");
		stringSqlQuery.append("order by op.id_tipo_cartera");
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0417.class);
	}
	
}
