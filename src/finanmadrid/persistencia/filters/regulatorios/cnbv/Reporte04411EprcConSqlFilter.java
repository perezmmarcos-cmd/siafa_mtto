package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4113;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte04411EprcConSqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte04411EprcConSqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" 1 ID_TIPO_CARTERA, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 1 then nvl(con.cartera_total,0) ");
		stringSqlQuery.append("           else 0 end), 0) total_etapa_1, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 1 then nvl(con.saldo_capital,0) ");
		stringSqlQuery.append("           else 0 end), 0) capital_etapa_1, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 1 then nvl(con.intereses_dev,0) ");
		stringSqlQuery.append("           else 0 end), 0) interes_etapa_1, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 1 then nvl(con.cartera_total,0) ");
//		stringSqlQuery.append("           else 0 end) total_etapa_1, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 1 then nvl(con.saldo_capital,0) ");
//		stringSqlQuery.append("           else 0 end) capital_etapa_1, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 1 then nvl(con.intereses_dev,0) ");
//		stringSqlQuery.append("           else 0 end) interes_etapa_1, ");		
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_1, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_1, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_1, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 2 then nvl(con.cartera_total,0) ");
		stringSqlQuery.append("           else 0 end), 0) total_etapa_2, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 2 then nvl(con.saldo_capital,0) ");
		stringSqlQuery.append("           else 0 end), 0) capital_etapa_2, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 2 then nvl(con.intereses_dev,0) ");
		stringSqlQuery.append("           else 0 end), 0) interes_etapa_2, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 2 then nvl(con.cartera_total,0) ");
//		stringSqlQuery.append("           else 0 end) total_etapa_2, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 2 then nvl(con.saldo_capital,0) ");
//		stringSqlQuery.append("           else 0 end) capital_etapa_2, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 2 then nvl(con.intereses_dev,0) ");
//		stringSqlQuery.append("           else 0 end) interes_etapa_2, ");		
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_2, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_2, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_2, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 3 then nvl(con.cartera_total,0) ");
		stringSqlQuery.append("           else 0 end), 0) total_etapa_3, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 3 then nvl(con.saldo_capital,0) ");
		stringSqlQuery.append("           else 0 end), 0) capital_etapa_3, ");
		stringSqlQuery.append(" round(sum(case when con.etapa_actual = 3 then nvl(con.intereses_dev,0) ");
		stringSqlQuery.append("           else 0 end), 0) interes_etapa_3, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 3 then nvl(con.cartera_total,0) ");
//		stringSqlQuery.append("           else 0 end) total_etapa_3, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 3 then nvl(con.saldo_capital,0) ");
//		stringSqlQuery.append("           else 0 end) capital_etapa_3, ");
//		stringSqlQuery.append(" sum(case when con.etapa_actual = 3 then nvl(con.intereses_dev,0) ");
//		stringSqlQuery.append("           else 0 end) interes_etapa_3, ");		
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_3, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_3, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_3   ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_eprc_consumo con ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where con.id_periodo = :periodo ");		

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte4113.class);
	}

}
