package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCuentasVencidoImpagado;

public class RptProvisionVencidosCuentasOrdenSqlFilter extends SqlFilter {
	private Long idPeriodo;
	private Long[] idPropietarios;
	
	public RptProvisionVencidosCuentasOrdenSqlFilter() {
	}
	
	public RptProvisionVencidosCuentasOrdenSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}
	
	public RptProvisionVencidosCuentasOrdenSqlFilter(Long idPeriodo, Long... idPropietarios) {
		super();
		this.idPeriodo = idPeriodo;
		this.idPropietarios = idPropietarios;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" a.id_oper     ");
		stringSqlQuery.append(" ,a.numero_recibo    ");
		stringSqlQuery.append(" ,(a.interes)                interes_tabla    ");
		stringSqlQuery.append(" ,(a.iva)                    iva_tabla    ");
		stringSqlQuery.append(" ,pro.descripcion            propietario    ");
		stringSqlQuery.append(" ,sum(nvl(cobro_interes,0))  interes_cobrado    ");
		stringSqlQuery.append(" ,sum(nvl(cobro_iva,0))      iva_cobrado    ");
		stringSqlQuery.append(" ,cts.descripcion            estatus    ");
		stringSqlQuery.append(" ,ORTEGA.interes_conta    ");
		stringSqlQuery.append(" ,ORTEGA.iva_conta    ");
		stringSqlQuery.append(" ,catt.descripcion estatus_cartera    ");
		stringSqlQuery.append(" ,a.id_oper             id_Oper_2    ");
		stringSqlQuery.append(" ,a.numero_recibo       NUMERO_RECIBO_2    ");
		stringSqlQuery.append(" ,tipo_aplicacion_cobro tipo_aplicacion2    ");
		stringSqlQuery.append(" ,o.numero_contrato    ");
		stringSqlQuery.append(" ,to_char(a.fecha_fin+1,'dd/mm/yyyy') fecha_vencimiento   ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from amortizaciones a      ");
		stringSqlQuery.append(" inner join operaciones o on a.id_oper = o.id_oper    ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper  and po.cve_status in (7,8,19,20,23,25)   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario pro on o.id_propietario = pro.id_propietario     ");
		stringSqlQuery.append(" inner join fmatf_t_cat_estatus_cartera catt on o.id_estatus_cartera = catt.id_estatus_cartera             ");
		stringSqlQuery.append(" inner join cat_status_operacion cts on po.cve_status = cts.cve_status    ");
		stringSqlQuery.append(" left join (      ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" ca.id_oper     ");
		stringSqlQuery.append(" , ca.numero_recibo     ");
		stringSqlQuery.append(" , sum(ca.amortizacion) cobro_amortizacion     ");
		stringSqlQuery.append(" , sum(ca.interes) cobro_interes     ");
		stringSqlQuery.append(" , sum(ca.iva) cobro_iva      ");
		stringSqlQuery.append(" , tipo.descripcion tipo_aplicacion_cobro   ");
		stringSqlQuery.append(" from cobros_amortizacion ca      ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo      ");
		stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro in (1,2,3,4, 5, 6, 10, 11, 12)    ");
		stringSqlQuery.append(" left join  cat_tipo_aplicacion_cobro tipo on dc.id_tipo_aplicacion_cobro = tipo.id_tipo_aplicacion_cobro and tipo.id_tipo_aplicacion_cobro not in(13)   ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo, tipo.descripcion     ");
		stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo      ");
		stringSqlQuery.append(" left join(    ");

		stringSqlQuery.append(" select asi.id_oper, asi.numero_recibo ");
		stringSqlQuery.append(" , min(vw.Fecha_fin) Fecha_fin_conta    ");
		stringSqlQuery.append(" , min(co.id_periodo) id_periodo ");
		stringSqlQuery.append(" , SUM(case when asi.id_cuenta in (51400000) then decode(asi.naturaleza,'D', -asi.importe,asi.importe) else 0 end) interes_conta     ");
		stringSqlQuery.append(" , SUM(case when asi.id_cuenta in (24030804) then decode(asi.naturaleza,'D', -asi.importe,asi.importe) else 0 end) iva_conta    ");
		stringSqlQuery.append(" from asientos_contables asi    ");
		stringSqlQuery.append(" left join contabilidad co on asi.id_contabilidad = co.id_contabilidad    ");
		stringSqlQuery.append(" left join VW_FECHA_PERIODO_CONTA vw on co.id_periodo = vw.ID_PERIODO    ");
		stringSqlQuery.append(" left join cat_transacciones tra on asi.id_transaccion = tra.id_transaccion ");
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append(" select asi.id_oper ");
		stringSqlQuery.append(" , asi.numero_recibo ");
		stringSqlQuery.append(" , SUM(case when asi.id_cuenta in (51400000) then decode(asi.naturaleza,'D', -asi.importe,asi.importe) else 0 end) interes_conta     ");
		stringSqlQuery.append(" , SUM(case when asi.id_cuenta in (24030804) then decode(asi.naturaleza,'D', -asi.importe,asi.importe) else 0 end) iva_conta    ");
		stringSqlQuery.append(" from asientos_contables asi    ");
		stringSqlQuery.append(" left join contabilidad co on asi.id_contabilidad = co.id_contabilidad    ");
		stringSqlQuery.append(" left join VW_FECHA_PERIODO_CONTA vw on co.id_periodo = vw.ID_PERIODO    ");
		stringSqlQuery.append(" left join cat_transacciones tra on asi.id_transaccion = tra.id_transaccion   ");
		stringSqlQuery.append(" where tra.id_proceso = 6 and asi.id_cuenta in(51400000,24030804)     ");
		stringSqlQuery.append(" group by  asi.id_oper, asi.numero_recibo ");
		stringSqlQuery.append(" )DATOS on asi.numero_recibo =  DATOS.numero_recibo and asi.id_oper = DATOS.id_oper ");
		stringSqlQuery.append(" where tra.id_proceso = 6 and asi.id_cuenta in(51400000,24030804)     ");
		stringSqlQuery.append(" group by  asi.id_oper, asi.numero_recibo ");

		stringSqlQuery.append(" )ORTEGA on a.numero_recibo = ORTEGA.numero_recibo  and a.id_oper = ORTEGA.id_oper    ");
		stringSqlQuery.append(" inner join ");
		stringSqlQuery.append(" (    ");
		stringSqlQuery.append(" select min(c.numero_recibo) numero_recibo_minimo_vencido      ");
		stringSqlQuery.append(" ,c.id_oper     ");
		stringSqlQuery.append(" from (    ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" op.id_oper      ");
		stringSqlQuery.append(" ,min(nvl(ac.numero_recibo,0))         numero_recibo    ");
		stringSqlQuery.append(" from asientos_contables ac      ");
		stringSqlQuery.append(" inner join operaciones op on ac.id_oper = op.id_oper      ");
		stringSqlQuery.append(" inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo <= "+idPeriodo+"   ");
		stringSqlQuery.append(" inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2,4,3,11,13,1,14)      ");
		stringSqlQuery.append(" left join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo       ");
		stringSqlQuery.append(" where ac.id_cuenta     ");
		stringSqlQuery.append(" in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,14030002,14030100,14030200,14040200,51400000, 14010309)      ");
		stringSqlQuery.append(" and ac.numero_recibo > 0 ");
		stringSqlQuery.append(" group by     ");
		stringSqlQuery.append(" op.id_oper    ");
		stringSqlQuery.append(" , ac.numero_recibo    ");
		stringSqlQuery.append(" , a.fecha_fin+1    ");
		stringSqlQuery.append(" , a.interes    ");
		stringSqlQuery.append(" , c.id_periodo    ");
		stringSqlQuery.append(" , ac.reverso    ");
		stringSqlQuery.append(" , c.fecha_contable    ");
		stringSqlQuery.append(" , ct.id_proceso      ");
		stringSqlQuery.append(" having sum(nvl(decode(ac.id_cuenta, 13720100, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) > 0    ");
		stringSqlQuery.append(" order by ac.numero_recibo asc    ");
		stringSqlQuery.append(" )c    ");
		stringSqlQuery.append(" group by c.id_oper               ");
		stringSqlQuery.append(" )MINIMO on a.id_oper = MINIMO.id_oper and a.numero_recibo >= MINIMO.numero_recibo_minimo_vencido    ");
		stringSqlQuery.append(" WHERE a.fecha_fin <= sysdate    ");
		if(idPropietarios != null){
			stringSqlQuery.append(" and o.id_estatus_cartera = 2 and o.id_propietario in(:idPropietarios)  ");
		}else{
			stringSqlQuery.append(" and o.id_estatus_cartera = 2 ");
		}
		stringSqlQuery.append(" group by     ");
		stringSqlQuery.append(" a.id_oper    ");
		stringSqlQuery.append(" ,cts.descripcion      ");
		stringSqlQuery.append(" ,ORTEGA.interes_conta    ");
		stringSqlQuery.append(" ,ORTEGA.iva_conta    ");
		stringSqlQuery.append(" ,ORTEGA.Fecha_fin_conta    ");
		stringSqlQuery.append(" ,a.numero_recibo    ");
		stringSqlQuery.append(" ,catt.descripcion    ");
		stringSqlQuery.append(" ,pro.descripcion    ");
		stringSqlQuery.append(" ,o.id_estatus_cartera    ");
		stringSqlQuery.append(" ,o.id_tipo_cartera    ");
		stringSqlQuery.append(" ,tipo_aplicacion_cobro    ");
		stringSqlQuery.append(" ,ORTEGA.id_periodo    ");
		stringSqlQuery.append(" ,a.interes   ");
		stringSqlQuery.append(" ,a.iva   ");
		stringSqlQuery.append(" ,o.numero_contrato   ");
		stringSqlQuery.append(" ,a.fecha_fin   ");
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idPropietarios != null){
			query.setParameterList("idPropietarios", idPropietarios);
		}
		
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCuentasVencidoImpagado.class);
	}

}
