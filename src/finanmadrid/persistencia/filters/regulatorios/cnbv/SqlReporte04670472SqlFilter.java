package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04670472;

/**
 * 
 * @author MCHAVEZ
 *
 */

public class SqlReporte04670472SqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long reporte;

	public SqlReporte04670472SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	public SqlReporte04670472SqlFilter(Long periodo, Long reporte) {
		super();
		this.periodo = periodo;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(reporte.equals(67L)){
			stringSqlQuery.append(" select 467 REPORTE ");
		}else if(reporte.equals(72L)){
			stringSqlQuery.append(" select 472 REPORTE ");
		}
		stringSqlQuery.append("       ,rownum NUMERO_SECUENCIA ");
		stringSqlQuery.append("       ,trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then ");
		stringSqlQuery.append("           lpad(to_char(ope.consecutivo_cnbv), 3, '0') ");
		stringSqlQuery.append("           else to_char(ope.consecutivo_cnbv) ");
		stringSqlQuery.append("        end ID_CREDITO_ASIGNADO ");
		stringSqlQuery.append("       ,132 TIPO_BAJA_CREDITO ");
		stringSqlQuery.append("       ,round(case when ope.fecha_activacion < vfpc.Fecha_inicio then ");
		stringSqlQuery.append("           nvl(r443_ant.saldo_principal_final_per, 0) ");
		stringSqlQuery.append("           else 0 end, 0) SALDO_DEL_PRINCIPAL ");
		stringSqlQuery.append("       ,round(case when ope.fecha_activacion < vfpc.Fecha_inicio then ");
		stringSqlQuery.append("           nvl(r443_ant.saldo_principal_final_per + sdo.interes, 0) ");
		stringSqlQuery.append("           else 0 end, 0) SALDO_INSOLUTO ");
		stringSqlQuery.append("       ,round(case when ope.id_propietario = 1 then ");
		stringSqlQuery.append("                case when nvl(cbr.cobro_principal, 0) <= 0 then ");
		stringSqlQuery.append("                   (nvl(cbr.cobro_principal, 0) * -1) else 0 ");
		stringSqlQuery.append("                end + nvl(sdo.interes_cobrado, 0) else ");
		stringSqlQuery.append("                case when ope.fecha_activacion < vfpc.Fecha_inicio then ");
		stringSqlQuery.append("                   nvl(r443_ant.saldo_principal_final_per, 0) ");
		stringSqlQuery.append("                  else 0 end end, 0) MONTO_TOTAL_PAGADO ");
		stringSqlQuery.append("       ,case when poo.cve_status = 58 then fall.reserva_actual else 0 end MONTO_RECONOCIDO_CAST ");
		stringSqlQuery.append("       ,0 MONTO_RECONOCIDO_COND ");
		stringSqlQuery.append("       ,case when poo.cve_status = 58 then fall.reserva_actual else 0 end MONTO_RECONOCIDO_QUITA ");
		stringSqlQuery.append("       ,0 MONTO_RECONOCIDO_BONI ");
		stringSqlQuery.append("       ,0 MONTO_RECONOCIDO_DCTOS ");
		stringSqlQuery.append("       ,0 MONTO_RECONOCIDO_RECIB ");
		stringSqlQuery.append("       ,fall.reserva_actual * -1 RESERVAS_DERIVADAS_CAN ");
		stringSqlQuery.append("       ,0 RESERVAS_ADICIONALES_CAN ");		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   from operaciones ope ");
		//stringSqlQuery.append("   inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("   inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (9, 18, 21, 24, 58) ");
		stringSqlQuery.append("   left join fisicas fis ON TRIM(poo.rfc) = TRIM(fis.rfc) AND fis.actividad_empresarial = 1 ");
		stringSqlQuery.append("   inner join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1)) ");
		stringSqlQuery.append("   inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("   left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("   left join fmatf_t_443 r443_ant on ope.id_oper = r443_ant.id_oper and r443_ant.id_periodo = :periodo - 1 ");   
		stringSqlQuery.append("   left join (select ac.id_oper, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) then ");
		stringSqlQuery.append("                              case ac.naturaleza when 'C' then -ac.importe else ac.importe end ");
		stringSqlQuery.append("                              else 0 end, 0)) capital, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100) then ");
		stringSqlQuery.append("                              case ac.naturaleza when 'C' then ac.importe * -1 ");
		stringSqlQuery.append("                              else ac.importe end else 0 end, 0)) interes, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (14080200, 14080201) then ");
		stringSqlQuery.append("                              case when ac.naturaleza = 'D' then ac.importe ");
		stringSqlQuery.append("                              else -1 * ac.importe end else 0 end,0)) comision, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and ct.id_proceso = 1 then ");
		stringSqlQuery.append("                              case ac.naturaleza when 'C' then -ac.importe ");
		stringSqlQuery.append("                              else ac.importe end else 0 end,0)) capital_inicial, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                              case ac.naturaleza when 'C' then ac.importe ");
		stringSqlQuery.append("                              else -ac.importe end else 0 end,0)) capital_cobrado, ");
		stringSqlQuery.append("                    sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100, 51400000) and co.id_periodo = :periodo and ct.id_proceso = 2 then ");
		stringSqlQuery.append("                              case ac.naturaleza when 'C' then ac.importe ");
		stringSqlQuery.append("                              else -ac.importe end else 0 end,0)) interes_cobrado ");
		stringSqlQuery.append("              from contabilidad co ");
		stringSqlQuery.append("              inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("              inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = 1 ");
		stringSqlQuery.append("              inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("              where ac.id_cuenta in (14080200,14080201,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) ");
		stringSqlQuery.append("              and co.id_periodo <= :periodo - 1 ");
		stringSqlQuery.append("              group by ac.id_oper) sdo ");
		stringSqlQuery.append("   on ope.id_oper = sdo.id_oper ");
		//stringSqlQuery.append("   inner join fmatf_t_eprc_comercial eco on eco.id_persona = vcp.id_persona ");
		stringSqlQuery.append("   left join( ");
		stringSqlQuery.append("        select op.id_tipo_cartera id_cartera "); 
		stringSqlQuery.append("        , po.cve_status estatus  ");
		stringSqlQuery.append("        , cc.id_oper ");
		stringSqlQuery.append("        , cc.importe_reserva reserva_actual  ");
		stringSqlQuery.append("        from fmatf_t_rpt_cobranza rc  ");
		stringSqlQuery.append("        inner join operaciones op on op.id_oper = rc.id_oper "); 
		stringSqlQuery.append("        inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper "); 
		stringSqlQuery.append("        inner join fmatf_t_calificacion_cartera cc on cc.id_oper = rc.id_oper and cc.id_periodo = :periodo - 1 "); 
		stringSqlQuery.append("        where rc.id_periodo = :periodo and po.cve_status in (9,18,21,24,58)  ");
		stringSqlQuery.append("   )fall on fall.id_oper = ope.id_oper ");
		stringSqlQuery.append("   left join ( ");
		stringSqlQuery.append("        select ef.id_persona, ef.tipo_persona ");  
		stringSqlQuery.append("        , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");  
		stringSqlQuery.append("        from fmatf_t_edos_financieros ef ");   
		stringSqlQuery.append("        where ef.id_periodo <= :periodo   ");
		stringSqlQuery.append("        group by  ef.id_persona, ef.tipo_persona "); 
		stringSqlQuery.append("   ) edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select last_day(mcv.fecha_cotizacion) fecha_ult_cot ");
		stringSqlQuery.append("    , max(mcv.valor) keep (dense_rank last order by mcv.fecha_cotizacion) valor  ");
		stringSqlQuery.append("    from fmatf_t_mercado_cambi_val mcv  ");
		stringSqlQuery.append("    where mcv.id_indicador = 3  ");
		stringSqlQuery.append("    group by last_day(mcv.fecha_cotizacion) ");
		stringSqlQuery.append(") udi on vfpc.fecha_fin = udi.fecha_ult_cot ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where ope.id_propietario = 1 ");
		if(reporte.equals(67L)){
			stringSqlQuery.append(" and (nvl(edf.VENTAS_ANUALES,0) / udi.valor) < 14000000 ");
		}else if(reporte.equals(72L)){
			stringSqlQuery.append(" and (nvl(edf.VENTAS_ANUALES,0) / udi.valor) >= 14000000 ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
//		query.setParameter("valor", valor);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte04670472.class);
	}

}
