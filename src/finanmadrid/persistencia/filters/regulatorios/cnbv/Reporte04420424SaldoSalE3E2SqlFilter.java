package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E2;


/**
 *
 * @author MCHAVEZ
 * @since 17/03/2025
 *
 */
public class Reporte04420424SaldoSalE3E2SqlFilter extends SqlFilter {
	
	private Long periodo;
	
	public Reporte04420424SaldoSalE3E2SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 3 id_tipo_cartera,  ");
		stringSqlQuery.append(" round(nvl(sum(zz.cartera_total),0),0) + round(nvl(sum(yy.saldo_cartera),0),0) saldo_salidas ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" left join Fmatf_t_Eprc_Consumo zz on zz.id_oper = op.id_oper and zz.id_periodo = :periodo and zz.etapa_actual = 2 and zz.etapa_anterior = 3 ");
		stringSqlQuery.append(" left join Fmatf_t_Eprc_Comercial yy on yy.id_oper = op.id_oper and yy.id_periodo = :periodo and yy.etapa_actual = 2 and yy.etapa_anterior = 3 ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select 1 id_tipo_cartera, round(nvl(sum(z.cartera_total),0),0) saldo_salidas ");
		stringSqlQuery.append(" from Fmatf_t_Eprc_Consumo z ");
		stringSqlQuery.append(" where z.id_periodo = :periodo and z.etapa_actual = 2 and z.etapa_anterior = 3 ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select 2 id_tipo_cartera, round(nvl(sum(y.saldo_cartera),0),0) saldo_salidas  ");
		stringSqlQuery.append(" from Fmatf_t_Eprc_Comercial y ");
		stringSqlQuery.append(" where y.id_periodo = :periodo and y.etapa_actual = 2 and y.etapa_anterior = 3 ");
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
		query.addEntity(SqlReporte420424SSalE3E2.class);
	}

}
