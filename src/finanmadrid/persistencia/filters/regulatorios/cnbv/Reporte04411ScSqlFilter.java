package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte4111;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class Reporte04411ScSqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte04411ScSqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" case when grouping(op.id_tipo_cartera) = 1 then 3 else op.id_tipo_cartera end id_tipo_cartera, ");
		stringSqlQuery.append(" 0 TOTAL_ETAPA_1, ");
		stringSqlQuery.append(" 0 CAPITAL_ETAPA_1, ");
		stringSqlQuery.append(" 0 INTERES_ETAPA_1, ");
		stringSqlQuery.append(" round(sum(case when rc.etapa_actual = 'ETAPA 1' THEN nvl(rc.prov_interes,0) + nvl(rc.intereses_moratorios,0) + nvl(rc.intereses_pena_liq_antic,0)  ");
		stringSqlQuery.append(" ELSE 0 END), 0) INTERES_DEL_MES_ETAPA_1, ");
		stringSqlQuery.append(" abs(round(sum(case when rc.etapa_actual = 'ETAPA 1' THEN nvl(rc.cobro_comision_mes_sin_iva,0) ");
		stringSqlQuery.append(" ELSE 0 END), 0)) COMISION_APERTURA_ETAPA_1, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_1, ");
		stringSqlQuery.append(" 0 TOTAL_ETAPA_2, ");
		stringSqlQuery.append(" 0 CAPITAL_ETAPA_2, ");
		stringSqlQuery.append(" 0 INTERES_ETAPA_2, ");
		stringSqlQuery.append(" round(sum(case when rc.etapa_actual = 'ETAPA 2' THEN nvl(rc.prov_interes,0) + nvl(rc.intereses_moratorios,0) + nvl(rc.intereses_pena_liq_antic,0)  ");
		stringSqlQuery.append(" ELSE 0 END), 0) INTERES_DEL_MES_ETAPA_2, ");
		stringSqlQuery.append(" abs(round(sum(case when rc.etapa_actual = 'ETAPA 2' THEN nvl(rc.cobro_comision_mes_sin_iva,0) ");
		stringSqlQuery.append(" ELSE 0 END), 0)) COMISION_APERTURA_ETAPA_2, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_2, ");
		stringSqlQuery.append(" 0 TOTAL_ETAPA_3, ");
		stringSqlQuery.append(" 0 CAPITAL_ETAPA_3, ");
		stringSqlQuery.append(" 0 INTERES_ETAPA_3, ");
		stringSqlQuery.append(" round(sum(case when rc.etapa_actual = 'ETAPA 3' or rc.etapa_actual is null  THEN nvl(rc.prov_interes,0) + nvl(rc.intereses_moratorios,0) + nvl(rc.intereses_pena_liq_antic,0)  ");
		stringSqlQuery.append(" ELSE 0 END), 0) INTERES_DEL_MES_ETAPA_3, ");
		stringSqlQuery.append(" abs(round(sum(case when rc.etapa_actual = 'ETAPA 3' or rc.etapa_actual is null  THEN nvl(rc.cobro_comision_mes_sin_iva,0) ");
		stringSqlQuery.append(" ELSE 0 END), 0)) COMISION_APERTURA_ETAPA_3, ");
		stringSqlQuery.append(" 0 SALDO_PROMEDIO_ETAPA_3 ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from FMATF_T_REPORTE_COBRANZA rc ");
		stringSqlQuery.append(" inner join operaciones op on op.id_oper = rc.id_oper ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where rc.id_periodo = :periodo and rc.id_propietario = :propietario ");		

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
		query.setParameter("propietario", Propietario.FINANMADRID.getId());
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by grouping sets((),( op.id_tipo_cartera)) ");
		stringSqlQuery.append("order by op.id_tipo_cartera desc");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte4111.class);
	}

}
