package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo;
//import finanmadrid.persistencia.pojo.reportes.SqlCargaEPRC;

public class RptEPRCConsumoSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long idTipoCartera;


	public RptEPRCConsumoSqlFilter(Long periodo, Long idTipoCartera) {
		super();
		this.periodo = periodo;
		this.idTipoCartera = idTipoCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select ope.id_reporte ID_REPORTE ");
		stringSqlQuery.append(" , p.descripcion ID_PROPIETARIO ");
		stringSqlQuery.append(" , ope.id_oper ");
		stringSqlQuery.append(" , ope.fecha_entrega FECHA_ENTREGA ");
		stringSqlQuery.append(" , ope.consecutivo CONSECUTIVO ");
		stringSqlQuery.append(" , ope.fecha_reg FECHA_REG ");
		stringSqlQuery.append(" , ope.fecha_vto FECHA_VTO ");
		stringSqlQuery.append(" , ope.num_contrato NUM_CONTRATO ");
		stringSqlQuery.append(" , ope.nombre_cte NOMBRE_CTE ");
		stringSqlQuery.append(" , ope.num_cte NUM_CTE  ");
		stringSqlQuery.append(" , ope.tipo_credito TIPO_CREDITO ");
		stringSqlQuery.append(" , ope.saldo_capital SALDO_CAPITAL ");
		stringSqlQuery.append(" , ope.intereses_dev INTERESES_DEV ");
		stringSqlQuery.append(" , ope.reserva reserva ");
		stringSqlQuery.append(" , ope.importe_financiado IMPORTE_FINANCIADO ");
		stringSqlQuery.append(" , ope.vigencia VIGENCIA ");
		stringSqlQuery.append(" , ope.fecha_pago FECHA_PAGO ");
		stringSqlQuery.append(" , ope.fecha_vto_pago FECHA_VTO_PAGO ");
		stringSqlQuery.append(" , ope.dias_atraso DIAS_ATRASO ");
		stringSqlQuery.append(" , ope.atr ATR ");
		stringSqlQuery.append(" , ope.exigible_t4 EXIGIBLE_T4 ");
		stringSqlQuery.append(" , ope.exigible_sp_t4 EXIGIBLE_SP_T4 ");
		stringSqlQuery.append(" , ope.pago_t4 PAGO_T4 ");
		stringSqlQuery.append(" , ope.exigible_t3 EXIGIBLE_T3 ");
		stringSqlQuery.append(" , ope.exigible_sp_t3 EXIGIBLE_SP_T3 ");
		stringSqlQuery.append(" , ope.pago_t4 PAGO_T3 ");
		stringSqlQuery.append(" , ope.exigible_t2 EXIGIBLE_T2 ");
		stringSqlQuery.append(" , ope.exigible_sp_t2 EXIGIBLE_SP_T2 ");
		stringSqlQuery.append(" , ope.pago_t2 PAGO_T2 ");
		stringSqlQuery.append(" , ope.exigible_t1 EXIGIBLE_T1 ");
		stringSqlQuery.append(" , ope.exigible_sp_t1 EXIGIBLE_SP_T1 ");
		stringSqlQuery.append(" , ope.pago_t1 PAGO_T1 ");
		stringSqlQuery.append(" , ope.exigible_t0 EXIGIBLE_T0 ");
		stringSqlQuery.append(" , ope.exigible_sp_t0 EXIGIBLE_SP_T0 ");
		stringSqlQuery.append(" , ope.pago_t0 PAGO_T0 ");
		stringSqlQuery.append(" , ope.porc_pago PORC_PAGO ");
		stringSqlQuery.append(" , ope.ppa PPA ");
		stringSqlQuery.append(" , ope.pi PI ");
		stringSqlQuery.append(" , ope.vbf VBF ");
		stringSqlQuery.append(" , ope.ei_cubierto EI_CUBIERTO ");
		stringSqlQuery.append(" , ope.monto_reserva MONTO_RESERVA ");
		stringSqlQuery.append(" , ope.sp SP ");
		stringSqlQuery.append(" , ope.id_periodo ID_PERIODO ");
		stringSqlQuery.append(" , ope.ei_expuesto EI_EXPUESTO ");
		stringSqlQuery.append(" , c.descripcion ID_TIPO_CARTERA ");
		stringSqlQuery.append(" , ope.estatus ESTATUS ");
		stringSqlQuery.append(" , ope.cartera_total CARTERA_TOTAL ");
		stringSqlQuery.append(" , ope.porcentaje_cubierto PORCENTAJE_CUBIERTO ");
		stringSqlQuery.append(" , ope.porcentaje_expuesto PORCENTAJE_EXPUESTO ");
		stringSqlQuery.append(" , ope.reserva_cubierta RESERVA_CUBIERTA ");
		stringSqlQuery.append(" , ope.reserva_expuesta RESERVA_EXPUESTA ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_est_reserv_prev ope ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario p on p.id_propietario = ope.id_propietario ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_TIPOS_CARTERA c on c.id_tipo_cartera = ope.id_tipo_cartera ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" where ope.id_periodo = :periodo and ope.id_tipo_cartera = :tipoCartera ");
		stringSqlQuery.append(" order by ope.consecutivo ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("tipoCartera", idTipoCartera);
		query.setParameter("periodo", periodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCConsumo.class);
	}

}
