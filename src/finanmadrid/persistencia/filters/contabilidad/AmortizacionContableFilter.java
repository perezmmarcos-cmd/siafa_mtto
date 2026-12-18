package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAmortizacionContable;

public class AmortizacionContableFilter extends SqlFilter{
	private Long id_oper;
	
	public AmortizacionContableFilter(Long id_oper) {
		super();
		this.id_oper = id_oper;
	}


	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select sid.id_oper, 0 numero_Recibo, 0 insoluto, 0 amortizacion, 0 interes, 0 iva, ");
		stringSqlQuery.append(" nvl(c_13120200,0) + nvl(c_13533200,0) + nvl(c_13530300,0) + nvl(c_13120100,0) c_capital, ");
		stringSqlQuery.append(" nvl(c_13190500,0) + nvl(c_13190800,0) + nvl(c_13720100,0) + nvl(c_13720200,0) c_interes, ");
		stringSqlQuery.append(" nvl(c_14030100,0) + nvl(c_14030002,0) + nvl(c_14030200,0) + nvl(c_14040200,0) c_iva, ");
		stringSqlQuery.append(" nvl(c_51400000,0) si_provision_interes, ");
		stringSqlQuery.append(" nvl(c_24030804,0) si_provision_iva ");
	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from saldos_iniciales_diciembre sid ");
		stringSqlQuery.append(" where sid.id_oper =:id_oper ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select a.id_oper, a.numero_Recibo, a.insoluto, a.amortizacion + a.extra amortizacion, a.interes, a.iva,  ");
		stringSqlQuery.append(" nvl(ac.saldo_amortizacion,0) saldo_amortizacion,  ");
		stringSqlQuery.append(" nvl(ac.saldo_interes,0) saldo_interes,  ");
		stringSqlQuery.append(" nvl(ac.saldo_iva,0) saldo_iva, ");
		stringSqlQuery.append(" nvl(ac.provision_interes,0) saldo_provision_interes, ");
		stringSqlQuery.append(" nvl(ac.provision_iva,0) saldo_provision_iva ");
		stringSqlQuery.append(" from amortizaciones a ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select ac.id_oper, ac.numero_Recibo,  ");
		stringSqlQuery.append(" sum(case when ac.id_cuenta in (13120200,13533200,13530300,13120100)  ");
		stringSqlQuery.append(" then case when ac.naturaleza = 'D' then ac.importe else -ac.importe  ");
		stringSqlQuery.append(" end else 0 end) saldo_amortizacion, ");
		stringSqlQuery.append(" sum(case when ac.id_cuenta in (13190500,13190800,13720100,13720200) ");
		stringSqlQuery.append(" then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end ");
		stringSqlQuery.append(" else 0 end) saldo_interes, ");
		stringSqlQuery.append(" sum(case when ac.id_cuenta in (14030100,14030002,14030200,14040200) ");
		stringSqlQuery.append(" then case when ac.naturaleza = 'D' then ac.importe else -ac.importe  ");
		stringSqlQuery.append(" end else 0 end) saldo_iva, ");
		stringSqlQuery.append(" sum(case when ac.id_cuenta in (51400000) then case when ac.naturaleza = 'D' ");
		stringSqlQuery.append(" then ac.importe else -ac.importe end else 0 end) provision_interes, ");
		stringSqlQuery.append(" sum(case when ac.id_cuenta in (24030804,24030806) then case when ac.naturaleza = 'D' ");
		stringSqlQuery.append(" then ac.importe else -ac.importe end else 0 end) provision_iva ");
		stringSqlQuery.append(" from asientos_contables ac ");
		stringSqlQuery.append(" where ac.id_cuenta in (13120200,13533200,13530300,13120100, 13190500,13190800,13720100, ");
		stringSqlQuery.append(" 13720200,14030100,14030002,14030200,14040200,51400000,24030804,24030806) ");
		stringSqlQuery.append(" group by ac.numero_Recibo, ac.id_oper ");
		stringSqlQuery.append(" )ac on a.id_oper = ac.id_oper and a.numero_Recibo = ac.numero_recibo ");
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where a.id_oper =:id_oper ");
		stringSqlQuery.append(" order by 2 ");
	}
	
	protected void addOptionalParameters(Query query) {
		query.setParameter("id_oper", id_oper);
		
	}
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAmortizacionContable.class);
	}
	
	
}
