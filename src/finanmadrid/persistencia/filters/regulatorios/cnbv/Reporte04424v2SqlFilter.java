package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0420;

/**
 * 
 * 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class Reporte04424v2SqlFilter extends SqlFilter {
	
	private Long periodo;
//	private Long idEstatusCartera;
	
	public Reporte04424v2SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
//		this.idEstatusCartera = idEstatusCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 1 id_estatus_cartera   ");
		stringSqlQuery.append(" , case when grouping(op.id_tipo_cartera) = 1 then 3 else op.id_tipo_cartera end id_tipo_cartera  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo - 1 and ((op.id_estatus_cartera = 1 and (bec.id_estatus_anterior = 1 or bec.id_estatus_anterior is null)) or (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2)) then nvl(csoc.saldo_capital,0) + nvl(csoc.saldo_interes,0) else 0 end)) saldo_inicial  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and ((op.id_estatus_cartera = 1 and bec.id_estatus_posterior is null) or (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2)) then nvl(csoc.devengo_interes,0) else 0 end)) interes_dev  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2) then nvl(csoc.saldo_capital,0) + nvl(csoc.saldo_interes,0) + nvl(csoc.ventas,0) else 0 end)) traspaso_vencido  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and (op.id_estatus_cartera = 1 or (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2)) then nvl(csoc.alta_capital,0) else 0 end)) altas  ");
		stringSqlQuery.append(" , 0 reversos  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and (op.id_estatus_cartera = 1 or (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2)) then nvl(csoc.incrementos,0) else 0 end)) incrementos  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and (op.id_estatus_cartera = 1 and bec.id_estatus_posterior = 1) then nvl(csoc.saldo_capital,0) + nvl(csoc.saldo_interes,0) + nvl(csoc.ventas,0) else 0 end)) traspaso_vigente  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and (op.id_estatus_cartera = 1 and (bec.id_estatus_posterior is null or bec.id_estatus_posterior = 1)) then nvl(csoc.ventas,0) else 0 end)) venta ");
		stringSqlQuery.append(" , 0 liquidaciones  ");
		stringSqlQuery.append(" , 0 reestructuras  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and (op.id_estatus_cartera = 1 or (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2)) then nvl(csoc.quebrantos,0) else 0 end)) fallidos  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and (op.id_estatus_cartera = 1 or (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2)) then nvl(csoc.anulados,0) else 0 end)) anulados  ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and ((op.id_estatus_cartera = 1 and (bec.id_estatus_anterior = 1 or bec.id_estatus_anterior is null)) or (op.id_estatus_cartera = 2 and bec.id_estatus_posterior = 2)) then nvl(csoc.cobranza_capital,0) + nvl(csoc.cobranza_interes,0)  else 0 end)) cobranza ");
		stringSqlQuery.append(" , round(sum(case when csoc.id_periodo = :periodo and op.id_estatus_cartera = 1 then nvl(csoc.saldo_capital,0) + nvl(csoc.saldo_interes,0) else 0 end)) saldo_final ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from  FMATF_T_CARTERA_SLDS_OP_CIERRE csoc ");
		stringSqlQuery.append("left join operaciones op on csoc.id_oper = op.id_oper ");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("left join FMATF_T_BIT_ESTATUS_CARTERA bec on csoc.id_oper = bec.id_oper and bec.id_periodo = :periodo ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where (op.id_propietario = 1 or (op.id_propietario > 1 and trunc(cp.fecha_venta) between vfpc.fecha_inicio and vfpc.fecha_fin)) ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
//		query.setParameterList("liquidados", ConstantesContable.LIQUIDADOS);
		query.setParameter("periodo", periodo);
//		query.setParameter("estatusCartera", idEstatusCartera);		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by grouping sets((),(op.id_tipo_cartera)) ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0420.class);
	}

}
