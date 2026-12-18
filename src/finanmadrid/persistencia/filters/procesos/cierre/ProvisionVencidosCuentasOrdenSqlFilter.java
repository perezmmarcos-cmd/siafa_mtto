package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlProvisionVencidosCuentasOrden;

public class ProvisionVencidosCuentasOrdenSqlFilter extends SqlFilter {
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" a.id_oper  ");
		stringSqlQuery.append(" ,sum(a.interes)             interes ");
		stringSqlQuery.append(" ,sum(a.iva)                 iva ");
		stringSqlQuery.append(" ,o.id_estatus_cartera ");
		stringSqlQuery.append(" ,o.id_tipo_cartera ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from amortizaciones a   ");
		stringSqlQuery.append(" inner join operaciones o on a.id_oper = o.id_oper ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario pro on o.id_propietario = pro.id_propietario  ");
		stringSqlQuery.append(" inner join fmatf_t_cat_estatus_cartera catt on o.id_estatus_cartera = catt.id_estatus_cartera    ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper  and po.cve_status in (7,8,19,20,23,25,18,21,9) ");
		stringSqlQuery.append(" inner join cat_status_operacion cts on po.cve_status = cts.cve_status ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" ca.id_oper  ");
		stringSqlQuery.append(" , ca.numero_recibo  ");
		stringSqlQuery.append(" , sum(ca.amortizacion) cobro_amortizacion  ");
		stringSqlQuery.append(" , sum(ca.interes) cobro_interes  ");
		stringSqlQuery.append(" , sum(ca.iva) cobro_iva   ");
		stringSqlQuery.append(" from cobros_amortizacion ca   ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro   ");
		stringSqlQuery.append(" in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" asi.id_oper ");
		stringSqlQuery.append(" ,co.id_periodo ");
		stringSqlQuery.append(" ,asi.numero_recibo ");
		stringSqlQuery.append(" ,SUM(case when asi.id_cuenta in (51400000) then asi.importe else 0 end) interes_conta  ");
		stringSqlQuery.append(" ,SUM(case when asi.id_cuenta in (24030804) then asi.importe else 0 end) iva_conta ");
		stringSqlQuery.append(" ,vw.Fecha_fin Fecha_fin_conta ");
		stringSqlQuery.append(" from asientos_contables asi ");
		stringSqlQuery.append(" inner join contabilidad co on asi.id_contabilidad = co.id_contabilidad ");
		stringSqlQuery.append(" inner join VW_FECHA_PERIODO_CONTA vw on co.id_periodo = vw.ID_PERIODO ");
		stringSqlQuery.append(" inner join cat_transacciones tra on asi.id_transaccion = tra.id_transaccion ");
		stringSqlQuery.append(" inner join cat_procesos pro on tra.id_proceso = pro.id_proceso ");
		stringSqlQuery.append(" left join operaciones o on asi.id_oper = o.id_oper ");
		stringSqlQuery.append(" left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper          ");
		stringSqlQuery.append(" where asi.id_transaccion in (109,110,111,112,113) ");
		stringSqlQuery.append(" and asi.id_cuenta in(14030200,13190800,14040200,13720200,14030002,13190500,24030804,14030100,51400000,13720100)  ");
		stringSqlQuery.append(" group by  asi.id_oper ");
		stringSqlQuery.append(" ,co.id_periodo ");
		stringSqlQuery.append(" ,asi.numero_recibo ");
		stringSqlQuery.append(" ,vw.Fecha_fin     ");
		stringSqlQuery.append(" )ORTEGA on a.numero_recibo = ORTEGA.numero_recibo  and a.id_oper = ORTEGA.id_oper ");
		stringSqlQuery.append(" where (a.amortizacion + a.extra + a.interes + a.iva > nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0))   ");
		stringSqlQuery.append(" and a.fecha_fin <= sysdate ");
		stringSqlQuery.append(" and o.id_estatus_cartera = 2 ");
		stringSqlQuery.append(" and ORTEGA.interes_conta is null  ");
		stringSqlQuery.append(" and ORTEGA.iva_conta is null ");
		stringSqlQuery.append(" group by  ");
		stringSqlQuery.append(" a.id_oper ");
		stringSqlQuery.append(" ,o.id_estatus_cartera ");
		stringSqlQuery.append(" ,o.id_tipo_cartera ");
		
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlProvisionVencidosCuentasOrden.class);
	}

}
