package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte432;

/**
 * @author MCHAVEZ
 * @since 17/05/2024
 */

public class SqlReporte432SqlFilter extends SqlFilter {
	
	private Long periodo;

	public SqlReporte432SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 432 REPORTE, ");
		stringSqlQuery.append("        rownum NUMERO_SECUENCIA, ");
		stringSqlQuery.append("        vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("        CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END NOMBRE_ACREDITADO,        ");
		stringSqlQuery.append("        decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO,        ");
		stringSqlQuery.append("        trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then lpad(to_char(ope.consecutivo_cnbv), 3, '0') else ");
		stringSqlQuery.append("        to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIGNADO, ");
		stringSqlQuery.append("        501 TIPO_BAJA_CREDITO, ");
		stringSqlQuery.append("        0 OTRO_TIPO_BAJA_CREDITO, ");
		stringSqlQuery.append("        case when ope.fecha_activacion < vfpc.Fecha_inicio then TO_CHAR(nvl(r443_ant.saldo_principal_inicio_credito + sdo.interes, 0),'fm9999999990.00') ");
		stringSqlQuery.append("        else '0.00' end SALDO_INSOLUTO, ");
		stringSqlQuery.append("        case when ope.id_propietario = 1 then case when nvl(cbr.cobro_principal, 0) <= 0 then (nvl(cbr.cobro_principal, 0) * -1) ");
		stringSqlQuery.append("        else 0 end + nvl(sdo.interes_cobrado, 0) else case when ope.fecha_activacion < vfpc.Fecha_inicio  ");
		stringSqlQuery.append("        then nvl(r443_ant.saldo_principal_final_per, 0) else 0.00 end end MONTO_TOTAL_PAGADO, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_COND,              ");
		stringSqlQuery.append("        case when poo.cve_status = 58 then TO_CHAR(fall.reserva_actual,'fm9999999990.00') else '0.00' end MONTO_RECONOCIDO_QUITA,        ");
		stringSqlQuery.append("        case when poo.cve_status = 58 then TO_CHAR(fall.reserva_actual,'fm9999999990.00') else '0.00' end MONTO_RECONOCIDO_CAST, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_BONI, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_DCTOS, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_RECIB ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  from operaciones ope ");
		stringSqlQuery.append("  inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (9, 18, 21, 24, 58) ");
		stringSqlQuery.append("  left join fisicas fis ON TRIM(poo.rfc) = TRIM(fis.rfc) AND fis.actividad_empresarial = 1 ");
		stringSqlQuery.append("  inner join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1)) ");
		stringSqlQuery.append("  inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo -1 ");
		stringSqlQuery.append("  left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("  left join fmatf_t_443 r443_ant on ope.id_oper = r443_ant.id_oper and r443_ant.id_periodo = :periodo -1 ");
		stringSqlQuery.append("  left join (select ac.id_oper, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100) then  ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) interes, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (14080200, 14080201) then  ");
		stringSqlQuery.append("                            case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end, 0)) comision, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and ct.id_proceso = 1 then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital_inicial, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then ac.importe else - ac.importe end else 0 end, 0)) capital_cobrado, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100, 51400000) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then ac.importe else - ac.importe end else 0 end, 0)) interes_cobrado ");
		stringSqlQuery.append("               from contabilidad co ");
		stringSqlQuery.append("               inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("               inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 1 ");
		stringSqlQuery.append("               inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("               where ac.id_cuenta in (14080200, 14080201, 13120200, 13533200, 13120100, 13530300, 13190500, 13720200, 13190800, 13720100) ");
		stringSqlQuery.append("               and co.id_periodo <= :periodo - 1 ");
		stringSqlQuery.append("               group by ac.id_oper) sdo on ope.id_oper = sdo.id_oper ");
		stringSqlQuery.append("   inner join (select op.id_tipo_cartera  ");
		stringSqlQuery.append("                      id_cartera, ");
		stringSqlQuery.append("                      po.cve_status estatus, ");
		stringSqlQuery.append("                      cc.id_oper, ");
		stringSqlQuery.append("                      cc.importe_reserva reserva_actual ");
		stringSqlQuery.append("              from fmatf_t_rpt_cobranza rc ");
		stringSqlQuery.append("              inner join operaciones op on op.id_oper = rc.id_oper ");
		stringSqlQuery.append("              inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("              inner join fmatf_t_calificacion_cartera cc on cc.id_oper = rc.id_oper and cc.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("              where rc.id_periodo = :periodo and po.cve_status in (9, 18, 21, 24, 58)) fall on fall.id_oper = ope.id_oper ");
		stringSqlQuery.append("   left join (select min(ec.cve_clasificacion) keep(dense_rank last order by ec.id_periodo) clasificacion, ");
		stringSqlQuery.append("                     o.id_oper ");
		stringSqlQuery.append("              from fmatf_t_eprc_comercial ec ");
		stringSqlQuery.append("              left join operaciones o on o.id_oper = ec.id_oper ");
		stringSqlQuery.append("              where ec.id_periodo <= :periodo ");
		stringSqlQuery.append("              group by o.id_oper) edf on edf.id_oper = ope.id_oper ");
		stringSqlQuery.append("   left join (select last_day(mcv.fecha_cotizacion) fecha_ult_cot, ");
		stringSqlQuery.append("                     max(mcv.valor) keep(dense_rank last order by mcv.fecha_cotizacion) valor ");
		stringSqlQuery.append("              from fmatf_t_mercado_cambi_val mcv ");
		stringSqlQuery.append("              where mcv.id_indicador = 3 ");
		stringSqlQuery.append("              group by last_day(mcv.fecha_cotizacion)) udi on vfpc.fecha_fin = udi.fecha_ult_cot ");
		stringSqlQuery.append("  where ope.id_propietario = 1	  ");
		
		//VENTA DE CARTERA
		stringSqlQuery.append(" UNION ALL ");
		stringSqlQuery.append(" select 432 REPORTE, ");
		stringSqlQuery.append("        rownum + 1 NUMERO_SECUENCIA, ");
		stringSqlQuery.append("        vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("        CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) ");
		stringSqlQuery.append("        END NOMBRE_ACREDITADO, ");
		stringSqlQuery.append("        decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append("        trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then ");
		stringSqlQuery.append("        lpad(to_char(ope.consecutivo_cnbv), 3, '0') else to_char(ope.consecutivo_cnbv) ");
		stringSqlQuery.append("        end ID_CREDITO_ASIGNADO, ");
		stringSqlQuery.append("        504 TIPO_BAJA_CREDITO, ");
		stringSqlQuery.append("        0 OTRO_TIPO_BAJA_CREDITO, ");
		stringSqlQuery.append("        case when ope.fecha_activacion < vfpc.Fecha_inicio then TO_CHAR(nvl(r443_ant.saldo_principal_inicio_credito + sdo.interes, 0), 'fm9999999990.00') ");
		stringSqlQuery.append("        else '0.00' end SALDO_INSOLUTO, ");
		stringSqlQuery.append("        case when ope.id_propietario = 38 then ");
		stringSqlQuery.append("        case when nvl(cbr.cobro_principal, 0) <= 0 then (nvl(cbr.cobro_principal, 0) * -1) else 0 ");
		stringSqlQuery.append("        end + nvl(sdo.interes_cobrado, 0) else ");
		stringSqlQuery.append("        case when ope.fecha_activacion < vfpc.Fecha_inicio then nvl(r443_ant.saldo_principal_final_per, 0) else 0.00 end end MONTO_TOTAL_PAGADO, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_COND, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_QUITA,  ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_CAST, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_BONI, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_DCTOS, ");
		stringSqlQuery.append("        '0.00' MONTO_RECONOCIDO_RECIB ");
		stringSqlQuery.append("   from operaciones ope ");
		stringSqlQuery.append("  inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append("  left join fisicas fis ON TRIM(poo.rfc) = TRIM(fis.rfc) AND fis.actividad_empresarial = 1 ");
		stringSqlQuery.append("  inner join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1)) ");
		stringSqlQuery.append("  inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo -1 ");
		stringSqlQuery.append("  left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("  left join fmatf_t_443 r443_ant on ope.id_oper = r443_ant.id_oper and r443_ant.id_periodo = :periodo -1 ");
		stringSqlQuery.append("  left join (select ac.id_oper, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100) then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) interes, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (14080200, 14080201) then  ");
		stringSqlQuery.append("                            case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end, 0)) comision, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and ct.id_proceso = 1 then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital_inicial, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then ac.importe else -ac.importe end else 0 end, 0)) capital_cobrado, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100, 51400000) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                            case ac.naturaleza when 'C' then ac.importe else -ac.importe end else 0 end, 0)) interes_cobrado ");
		stringSqlQuery.append("               from contabilidad co ");
		stringSqlQuery.append("               inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("               inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 38 ");
		stringSqlQuery.append("               inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("               where ac.id_cuenta in (14080200, 14080201, 13120200, 13533200, 13120100, 13530300, 13190500, 13720200, 13190800, 13720100) ");
		stringSqlQuery.append("               and co.id_periodo <= :periodo -1 ");
		stringSqlQuery.append("               group by ac.id_oper) sdo on ope.id_oper = sdo.id_oper ");
		stringSqlQuery.append("   left join (select min(ec.cve_clasificacion) keep(dense_rank last order by ec.id_periodo) clasificacion, o.id_oper ");
		stringSqlQuery.append("              from fmatf_t_eprc_comercial ec ");
		stringSqlQuery.append("              left join operaciones o on o.id_oper = ec.id_oper ");
		stringSqlQuery.append("              where ec.id_periodo <= :periodo ");
		stringSqlQuery.append("              group by o.id_oper) edf on edf.id_oper = ope.id_oper ");
		stringSqlQuery.append("   left join (select last_day(mcv.fecha_cotizacion) fecha_ult_cot, ");
		stringSqlQuery.append("                     max(mcv.valor) keep(dense_rank last order by mcv.fecha_cotizacion) valor ");
		stringSqlQuery.append("              from fmatf_t_mercado_cambi_val mcv ");
		stringSqlQuery.append("              where mcv.id_indicador = 3 ");
		stringSqlQuery.append("              group by last_day(mcv.fecha_cotizacion)) udi on vfpc.fecha_fin = udi.fecha_ult_cot ");
		stringSqlQuery.append("   where ope.id_propietario = 38 and ope.id_oper not in (46603) ");		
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
		query.addEntity(SqlReporte432.class);
	}

}
