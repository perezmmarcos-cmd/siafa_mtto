package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE1;


/**
 *
 * @author MCHAVEZ
 * @since 17/03/2025
 *
 */
public class Reporte04420424SaldoEntIntE1SqlFilter extends SqlFilter {
	
	private Long periodo;
	
	public Reporte04420424SaldoEntIntE1SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select CASE WHEN coc.tipo_cartera = 'CONSUMO' THEN 1 ELSE 2 END id_tipo_cartera, ");
		stringSqlQuery.append(" round(sum(coc.prov_interes),0) saldo_entradas ");				
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from FMATF_T_REPORTE_COBRANZA coc  ");
		stringSqlQuery.append(" where coc.id_periodo = :periodo and coc.id_propietario = 1 and coc.etapa_actual = 'ETAPA 1' and coc.etapa_anterior != 'ETAPA 1' and coc.tipo_cartera in ('CONSUMO','COMERCIAL') ");
		stringSqlQuery.append(" group by CASE WHEN coc.tipo_cartera = 'CONSUMO' THEN 1 ELSE 2 END ");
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

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte420424SEntIntE1.class);
	}

}
