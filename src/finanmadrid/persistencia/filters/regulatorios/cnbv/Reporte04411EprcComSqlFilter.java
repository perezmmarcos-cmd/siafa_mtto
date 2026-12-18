package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4114;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Reporte04411EprcComSqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte04411EprcComSqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" 2 ID_TIPO_CARTERA,  ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 1 then nvl(cor.saldo_cartera,0) ");
		stringSqlQuery.append("           else 0 end), 0) total_etapa_1, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 1 then nvl(sdo.capital,0) ");
		stringSqlQuery.append("           else 0 end), 0) capital_etapa_1, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 1 then nvl(sdo.interes,0) ");
		stringSqlQuery.append("           else 0 end), 0) interes_etapa_1, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 1 then nvl(cor.saldo_cartera,0) ");
//		stringSqlQuery.append("           else 0 end) total_etapa_1, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 1 then nvl(sdo.capital,0) ");
//		stringSqlQuery.append("           else 0 end) capital_etapa_1, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 1 then nvl(sdo.interes,0) ");
//		stringSqlQuery.append("           else 0 end) interes_etapa_1, ");		
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_1, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_1, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_1, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 2 then nvl(cor.saldo_cartera,0) ");
		stringSqlQuery.append("           else 0 end), 0) total_etapa_2, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 2 then nvl(sdo.capital,0) ");
		stringSqlQuery.append("           else 0 end), 0) capital_etapa_2, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 2 then nvl(sdo.interes,0) ");
		stringSqlQuery.append("           else 0 end), 0) interes_etapa_2, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 2 then nvl(cor.saldo_cartera,0) ");
//		stringSqlQuery.append("           else 0 end) total_etapa_2, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 2 then nvl(sdo.capital,0) ");
//		stringSqlQuery.append("           else 0 end) capital_etapa_2, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 2 then nvl(sdo.interes,0) ");
//		stringSqlQuery.append("           else 0 end) interes_etapa_2, ");		
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_2, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_2, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_2, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 3 then nvl(cor.saldo_cartera,0) ");
		stringSqlQuery.append("           else 0 end), 0) total_etapa_3, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 3 then nvl(sdo.capital,0) ");
		stringSqlQuery.append("           else 0 end), 0) capital_etapa_3, ");
		stringSqlQuery.append(" round(sum(case when cor.etapa_actual = 3 then nvl(sdo.interes,0) ");
		stringSqlQuery.append("           else 0 end), 0) interes_etapa_3, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 3 then nvl(cor.saldo_cartera,0) ");
//		stringSqlQuery.append("           else 0 end) total_etapa_3, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 3 then nvl(sdo.capital,0) ");
//		stringSqlQuery.append("           else 0 end) capital_etapa_3, ");
//		stringSqlQuery.append(" sum(case when cor.etapa_actual = 3 then nvl(sdo.interes,0) ");
//		stringSqlQuery.append("           else 0 end) interes_etapa_3, ");		
		stringSqlQuery.append(" 0 INTERES_DEL_MES_ETAPA_3, ");
		stringSqlQuery.append(" 0 COMISION_APERTURA_ETAPA_3, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_3  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_eprc_comercial cor ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append("    select ac.id_oper  ");
		stringSqlQuery.append("    , sum(nvl(case when ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital  ");
		stringSqlQuery.append("    , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,13720600,13720500) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes  ");
		stringSqlQuery.append("    , sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision ");
		stringSqlQuery.append("    from contabilidad co  ");
		stringSqlQuery.append("    inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("    where ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,13720600,13720500)   ");
		stringSqlQuery.append("    and co.id_periodo <= :periodo  ");
		stringSqlQuery.append("    group by ac.id_oper        ");
		stringSqlQuery.append("    ) sdo on cor.id_oper = sdo.id_oper  ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where cor.id_periodo = :periodo ");		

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
		query.addEntity(SqlReporte4114.class);
	}

}
