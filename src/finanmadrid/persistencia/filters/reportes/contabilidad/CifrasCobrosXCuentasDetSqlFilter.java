package finanmadrid.persistencia.filters.reportes.contabilidad;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentas;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentasDet;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CifrasCobrosXCuentasDetSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long propietario;
	
	public CifrasCobrosXCuentasDetSqlFilter(Long periodo, Long propietario){
		this.periodo = periodo;
		this.propietario = propietario;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.id_tipo_cartera, op.id_oper ");
		
		stringSqlQuery.append(",sum(case when ac.id_cuenta = 51400000  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) c_51400000 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13120200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0))      ");
		stringSqlQuery.append("+ sum(nvl(decode(ac.id_cuenta, 14010309, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13120200     ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13120100, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13120100 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13533200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13533200       ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13530300, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13530300 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13190800, case when ac.naturaleza = 'C' then ac.importe * -1 else ac.importe end),0)) c_13190800     ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13190500, case when ac.naturaleza = 'C' then ac.importe * -1 else ac.importe end),0)) c_13190500 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13720200, case when ac.naturaleza = 'C' then ac.importe * -1 else ac.importe end),0)) c_13720200 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13720100, case when ac.naturaleza = 'C' then ac.importe * -1 else ac.importe end),0)) c_13720100       ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 14030002, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14030002 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 14030100, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14030100 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 14040200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14040200 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 14030200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14030200 ");
		

		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13720600, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720600 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13720500, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720500 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13720800, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720800 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 13720700, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720700 ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from asientos_contables ac ");
		stringSqlQuery.append("inner join operaciones op on ac.id_oper = op.id_oper  ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (2) and ac.id_transaccion not in (550) ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,14030002,14030100,14030200,14040200,51400000,14010309,13720600,13720500,13720800,13720700) ");
		stringSqlQuery.append("and op.id_propietario in (:propietario) ");
		
		if (!Propietario.FINANMADRID.equals(propietario)) {
			stringSqlQuery.append("and ac.id_contable not in ( ");
			stringSqlQuery.append("      select ac.id_contable ");
			stringSqlQuery.append("      from asientos_contables ac ");
			stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 7 ");
			stringSqlQuery.append("      inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
			stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2) ");
			stringSqlQuery.append("      inner join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo and a.fecha_fin between to_date('01062015','ddmmrrrr') and to_date('30062015','ddmmrrrr') ");
			stringSqlQuery.append("      where ac.id_cuenta in (51400000,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200)       ");
			stringSqlQuery.append(") ");
			stringSqlQuery.append("and ac.id_contable not in ( ");
			stringSqlQuery.append("      select ac.id_contable ");
			stringSqlQuery.append("      from asientos_contables ac       ");
			stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 8 ");
			stringSqlQuery.append("      inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
			stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2) ");
			stringSqlQuery.append("      inner join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo and a.fecha_fin between to_date('01112015','ddmmrrrr') and to_date('30112015','ddmmrrrr') ");
			stringSqlQuery.append("      where ac.id_cuenta in (51400000,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200)       ");
			stringSqlQuery.append(") ");
			stringSqlQuery.append("and ac.id_contable not in ( ");
			stringSqlQuery.append("      select ac.id_contable ");
			stringSqlQuery.append("      from asientos_contables ac       ");
			stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 9 ");
			stringSqlQuery.append("      inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
			stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2) ");
			stringSqlQuery.append("      inner join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo and a.fecha_fin between to_date('01122015','ddmmrrrr') and to_date('31122015','ddmmrrrr') ");
			stringSqlQuery.append("      where ac.id_cuenta in (51400000,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200)       ");
			stringSqlQuery.append(") ");
			stringSqlQuery.append("and ac.id_contable not in ( ");
			stringSqlQuery.append("      select ac.id_contable ");
			stringSqlQuery.append("      from asientos_contables ac       ");
			stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 10 ");
			stringSqlQuery.append("      inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
			stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2) ");
			stringSqlQuery.append("      inner join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo and a.fecha_fin between to_date('01072016','ddmmrrrr') and to_date('31072016','ddmmrrrr') ");
			stringSqlQuery.append("      where ac.id_cuenta in (51400000,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200)       ");
			stringSqlQuery.append(") ");
			stringSqlQuery.append("and ac.id_contable not in ( ");
			stringSqlQuery.append("      select ac.id_contable ");
			stringSqlQuery.append("      from asientos_contables ac       ");
			stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 11 ");
			stringSqlQuery.append("      inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
			stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2) ");
			stringSqlQuery.append("      inner join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo and a.fecha_fin between to_date('01122016','ddmmrrrr') and to_date('31122016','ddmmrrrr') ");
			stringSqlQuery.append("      where ac.id_cuenta in (51400000,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200)       ");
			stringSqlQuery.append(") ");
			
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameter("propietario", propietario);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by op.id_tipo_cartera,op.id_oper   ");
		stringSqlQuery.append("order by op.id_tipo_cartera  ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCifrasCuentasDet.class);
	}

}
