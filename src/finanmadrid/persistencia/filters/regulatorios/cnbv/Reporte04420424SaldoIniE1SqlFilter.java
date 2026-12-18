package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE3;

/**
 *
 * @author MCHAVEZ
 * @since 19/03/2025
 *
 */
public class Reporte04420424SaldoIniE1SqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long etapaActual;
	
	public Reporte04420424SaldoIniE1SqlFilter(Long periodo, Long etapaActual) {
		super();
		this.periodo = periodo;
		this.etapaActual = etapaActual;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 3 id_tipo_cartera, 1 etapa, ");
		stringSqlQuery.append(" round(nvl(sum(eaa.cartera_total),0),0) + round(nvl(sum(ebb.saldo_cartera),0),0) saldo_inicial ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" left join Fmatf_t_Eprc_Consumo eaa on eaa.id_oper = op.id_oper and eaa.id_periodo = :periodo and eaa.etapa_actual = :etapaActual ");
		stringSqlQuery.append(" left join Fmatf_t_Eprc_Comercial ebb on ebb.id_oper = op.id_oper and ebb.id_periodo = :periodo and ebb.etapa_actual = :etapaActual ");
		stringSqlQuery.append(" union ");		
		stringSqlQuery.append(" select 1 id_tipo_cartera, :etapaActual etapa, ");
		stringSqlQuery.append(" round(nvl(sum(ea.cartera_total),0),0) saldo_inicial ");
		stringSqlQuery.append(" from Fmatf_t_Eprc_Consumo ea  ");
		stringSqlQuery.append(" where ea.id_periodo = :periodo and ea.etapa_actual = :etapaActual ");
		stringSqlQuery.append(" union  ");
		stringSqlQuery.append(" select 2 id_tipo_cartera, :etapaActual etapa, ");
		stringSqlQuery.append(" round(nvl(sum(eb.saldo_cartera),0),0) saldo_inicial ");
		stringSqlQuery.append(" from Fmatf_t_Eprc_Comercial eb ");
		stringSqlQuery.append(" where eb.id_periodo = :periodo and eb.etapa_actual = :etapaActual ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameter("etapaActual", etapaActual);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte420424SiE1.class);
	}

}
