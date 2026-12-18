package finanmadrid.persistencia.filters.reportes.contabilidad;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasNoVendidos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CifrasCobrosInteresNoVendidoSqlFilter extends SqlFilter {
	
	private Long periodo;
	
	public CifrasCobrosInteresNoVendidoSqlFilter(Long periodo){
		this.periodo = periodo;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select to_number(op.numero_contrato) contrato ");
		stringSqlQuery.append(", cnt.PROV_INTERES_1506 ");
		stringSqlQuery.append(", cnt.INTERES_1506 ");
		stringSqlQuery.append(", cnt.PROV_INTERES_1511 ");
		stringSqlQuery.append(", cnt.INTERES_1511 ");
		stringSqlQuery.append(", cnt.PROV_INTERES_1512 ");
		stringSqlQuery.append(", cnt.INTERES_1512 ");
		stringSqlQuery.append(", cnt.PROV_INTERES_1607 ");
		stringSqlQuery.append(", cnt.INTERES_1607 ");
		stringSqlQuery.append(", cnt.PROV_INTERES_1612 ");
		stringSqlQuery.append(", cnt.INTERES_1612 ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join ( ");
		stringSqlQuery.append("      select ac.id_oper ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 7 and a.fecha_fin between to_date('01062015','ddmmrrrr') and to_date('30062015','ddmmrrrr') and ac.id_cuenta in (51400000) and ct.id_proceso in (2,6)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes_1506 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 7 and a.fecha_fin between to_date('01062015','ddmmrrrr') and to_date('30062015','ddmmrrrr') and ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_1506 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 8 and a.fecha_fin between to_date('01112015','ddmmrrrr') and to_date('30112015','ddmmrrrr') and ac.id_cuenta in (51400000) and ct.id_proceso in (2,6)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes_1511 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 8 and a.fecha_fin between to_date('01112015','ddmmrrrr') and to_date('30112015','ddmmrrrr') and ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_1511 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 9 and a.fecha_fin between to_date('01122015','ddmmrrrr') and to_date('31122015','ddmmrrrr') and ac.id_cuenta in (51400000) and ct.id_proceso in (2,6)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes_1512 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 9 and a.fecha_fin between to_date('01122015','ddmmrrrr') and to_date('31122015','ddmmrrrr') and ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_1512 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 10 and a.fecha_fin between to_date('01072016','ddmmrrrr') and to_date('31072016','ddmmrrrr') and ac.id_cuenta in (51400000) and ct.id_proceso in (2,6)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes_1607 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 10 and a.fecha_fin between to_date('01072016','ddmmrrrr') and to_date('31072016','ddmmrrrr') and ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_1607 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 11 and a.fecha_fin between to_date('01122016','ddmmrrrr') and to_date('31122016','ddmmrrrr') and ac.id_cuenta in (51400000) and ct.id_proceso in (2,6)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes_1612 ");
		stringSqlQuery.append("      , sum(nvl(case when op.id_propietario = 11 and a.fecha_fin between to_date('01122016','ddmmrrrr') and to_date('31122016','ddmmrrrr') and ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_1612 ");
		stringSqlQuery.append("      from asientos_contables ac       ");
		stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario in (7,8,9,10,11) ");
		stringSqlQuery.append("      inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2) ");
		stringSqlQuery.append("      inner join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("                                     and ( ");
		stringSqlQuery.append("                                            a.fecha_fin between to_date('01062015','ddmmrrrr') and to_date('30062015','ddmmrrrr')  ");
		stringSqlQuery.append("                                         or a.fecha_fin between to_date('01112015','ddmmrrrr') and to_date('30112015','ddmmrrrr') ");
		stringSqlQuery.append("                                         or a.fecha_fin between to_date('01122015','ddmmrrrr') and to_date('31122015','ddmmrrrr') ");
		stringSqlQuery.append("                                         or a.fecha_fin between to_date('01072016','ddmmrrrr') and to_date('31072016','ddmmrrrr') ");
		stringSqlQuery.append("                                         or a.fecha_fin between to_date('01122016','ddmmrrrr') and to_date('31122016','ddmmrrrr') ");
		stringSqlQuery.append("                                         ) ");
		stringSqlQuery.append("      where ac.id_cuenta in (51400000,13190500,13720200,13190800,13720100) ");
		stringSqlQuery.append("      group by ac.id_oper ");
		stringSqlQuery.append(") cnt on op.id_oper = cnt.id_oper  ");
		stringSqlQuery.append("where op.id_propietario in (7,8,9,10,11) ");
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
		query.addEntity(SqlCifrasNoVendidos.class);
	}

}
