package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptMultivaMovimientosDiarios;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptMultivaMovimientosDiariosSqlFilter extends SqlFilter {

	private Long periodo;
	private Date fechaInicio;
	private Date fechaFin;
	
	public RptMultivaMovimientosDiariosSqlFilter(Long periodo,Date fechaInicio, Date fechaFin){
		this.fechaInicio = fechaInicio;
		this.periodo = periodo;
		this.fechaFin = fechaFin;
	}
	


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select  rownum id ");
		stringSqlQuery.append(", to_number(op.numero_contrato) no_credito ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente ");
		stringSqlQuery.append(", op.fecha_firma fecha_disposicion ");
		stringSqlQuery.append(", atc.ultimo_exigible fecha_vencimiento  ");
		stringSqlQuery.append(", ts.tasa_anual tasa_interes ");
		stringSqlQuery.append(", vmf.monto importe_credito ");
		stringSqlQuery.append(", atc.saldo_capital saldo ");
		stringSqlQuery.append(", nvl(atc.interes_exigible,0) + (nvl(atc.interes_prox_venc,0) * (EXTRACT(DAY FROM sysdate)/30) )interes ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(", case when nvl(pgs.pago_capital,0) > 0 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4 then pgs.fecha_aplicacion else null end fecha_app_capital ");
		stringSqlQuery.append(", case when nvl(pgs.pago_capital,0) > 0 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4 then pgs.fecha_cobro else null end fecha_cobro_capital ");
		stringSqlQuery.append(", case when fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4 then nvl(pgs.pago_capital,0) else 0 end monto_pago_capital ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.pago_interes,0) > 0 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4 then pgs.fecha_aplicacion else null end  fecha_app_interes ");
		stringSqlQuery.append(", case when nvl(pgs.pago_interes,0) > 0 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4 then pgs.fecha_cobro else null end fecha_cobro_interes ");
		stringSqlQuery.append(", case when fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4  then nvl(pgs.pago_interes,0) else 0 end monto_pago_interes ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.pago_iva,0) > 0 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4 then pgs.fecha_aplicacion else null end  fecha_app_iva ");
		stringSqlQuery.append(", case when nvl(pgs.pago_iva,0) > 0 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4  then pgs.fecha_cobro else null end fecha_cobro_iva ");
		stringSqlQuery.append(", case when fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 4 then nvl(pgs.pago_iva,0) else 0 end monto_pago_iva ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.Anticipado_capital,0) > 0 then pgs.fecha_aplicacion else null end  fecha_app_abono_capital ");
		stringSqlQuery.append(", case when nvl(pgs.Anticipado_capital,0) > 0 then pgs.fecha_cobro else null end fecha_abono_capital ");
		stringSqlQuery.append(", nvl(pgs.Anticipado_capital,0) monto_abono_capital ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.adelantado_capital,0) > 0 then pgs.fecha_aplicacion else null end fecha_app_capital_adela ");
		stringSqlQuery.append(", case when nvl(pgs.adelantado_capital,0) > 0 then pgs.fecha_cobro else null end fecha_capital_adela ");
		stringSqlQuery.append(", nvl(pgs.adelantado_capital,0) monto_capital_adela ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.adelantado_interes,0) > 0 then pgs.fecha_aplicacion else null end  fecha_app_interes_adela ");
		stringSqlQuery.append(", case when nvl(pgs.adelantado_interes,0) > 0 then pgs.fecha_cobro else null end fecha_interes_adela ");
		stringSqlQuery.append(", nvl(pgs.adelantado_interes,0) monto_interes_adela ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.adelantado_iva,0) > 0 then pgs.fecha_aplicacion else null end  fecha_app_iva_adela ");
		stringSqlQuery.append(", case when nvl(pgs.adelantado_iva,0) > 0 then pgs.fecha_cobro else null end fecha_iva_adela ");
		stringSqlQuery.append(", nvl(pgs.adelantado_iva,0) monto_iva_adela ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when po.cve_status in (9,18,21) then case when nvl(pgs.Liquidacion_capital,0) > 0 then pgs.fecha_aplicacion else null end  else null end fecha_app_liq_capital ");
		stringSqlQuery.append(", case when po.cve_status in (9,18,21) then case when nvl(pgs.Liquidacion_capital,0) > 0 then pgs.fecha_cobro else null end  else null end fecha_liq ");
		stringSqlQuery.append(", nvl(pgs.Liquidacion_capital,0) monto_liq_capital ");
		stringSqlQuery.append(", nvl(pgs.Liquidacion_interes,0) monto_liq_interes ");
		stringSqlQuery.append(", nvl(pgs.Liquidacion_iva,0) monto_liq_iva ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.vencido_pago_capital,0) > 0 or (fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_capital,0) > 0) then pgs.fecha_aplicacion else null end  fecha_app_capital_ven ");
		stringSqlQuery.append(", case when nvl(pgs.vencido_pago_capital,0) > 0 or (fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_capital,0) > 0) then pgs.fecha_cobro else null end fecha_capital_ven ");
		stringSqlQuery.append(", case when fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_capital,0) > 0 then nvl(pgs.pago_capital,0) else 0 end +  nvl(pgs.vencido_pago_capital,0) monto_capital_ven ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.vencido_pago_interes,0) > 0 or (fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_interes,0) > 0) then pgs.fecha_aplicacion else null end  fecha_app_interes_ven ");
		stringSqlQuery.append(", case when nvl(pgs.vencido_pago_interes,0) > 0 or (fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_interes,0) > 0) then pgs.fecha_cobro else null end fecha_interes_ven ");
		stringSqlQuery.append(", case when fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_interes,0) > 0 then nvl(pgs.pago_interes,0) else 0 end + nvl(pgs.vencido_pago_interes,0) monto_interes_ven ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.vencido_pago_iva,0) > 0 or (fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_iva,0) > 0) then pgs.fecha_aplicacion else null end  fecha_app_iva_interes ");
		stringSqlQuery.append(", case when nvl(pgs.vencido_pago_iva,0) > 0 or (fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 and nvl(pgs.pago_iva,0) > 0) then pgs.fecha_cobro else null end fecha_iva_interes ");
		stringSqlQuery.append(", case when fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 4 then nvl(pgs.pago_iva,0) else 0 end + nvl(pgs.vencido_pago_iva,0) monto_iva_interes ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.moratorio,0) > 0 then pgs.fecha_aplicacion else null end fecha_app_interes_mora ");
		stringSqlQuery.append(", case when nvl(pgs.moratorio,0) > 0 then pgs.fecha_cobro else null end fecha_interes_mora ");
		stringSqlQuery.append(", pgs.moratorio monto_interes_mora ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when nvl(pgs.moratorio_iva,0) > 0 then pgs.fecha_aplicacion else null end  fecha_app_iva_int_mora ");
		stringSqlQuery.append(", case when nvl(pgs.moratorio_iva,0) > 0 then pgs.fecha_cobro else null end fecha_iva_int_mora ");
		stringSqlQuery.append(", pgs.moratorio_iva monto_iva_int_mora ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", case when po.cve_status in (9,18,21) then 'LIQ'  ");
		stringSqlQuery.append("       when po.cve_status not in (9,18,21) and op.id_estatus_cartera = 1 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) <= 0 then 'VIG'                        ");
		stringSqlQuery.append("       when po.cve_status not in (9,18,21) and op.id_estatus_cartera = 1 and fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 0 then 'EXG'                        ");
		stringSqlQuery.append("       when po.cve_status not in (9,18,21) and (op.id_estatus_cartera = 2 or fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) > 90) then 'VEN'                                 ");
		stringSqlQuery.append("       else 'no definido' end situacion_credito ");
		stringSqlQuery.append("          ");
		stringSqlQuery.append(", fmatf_f_dias_atraso(pgs.fecha_cobro,atc.fecha_vencimiento_ria,po.cve_status) dias_atraso ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", nvl(atc.sig_cuota_capital,0) + nvl(atc.sig_cuota_interes,0) + nvl(atc.sig_cuota_iva,0) couta_T24 ");
		stringSqlQuery.append(", atc.fecha_prox_vencimiento fecha_proxima_amortiza ");
		stringSqlQuery.append(", nvl(atc.capital_prox_venc,0) principal ");
		stringSqlQuery.append(", nvl(atc.interes_prox_venc,0) interes ");
		stringSqlQuery.append(", nvl(atc.iva_prox_venc,0) iva ");
		stringSqlQuery.append(", nvl(atc.capital_exigible,0) capital_ven ");
		stringSqlQuery.append(", nvl(atc.interes_exigible,0) interes_ven ");
		stringSqlQuery.append(", nvl(atc.iva_exigible,0) iva_interes ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(", nvl(mora.importe,0) interes_mora ");
		stringSqlQuery.append(", nvl(mora.iva,0) iva_interes_mora ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("inner join vw_tasas_operaciones ts ON  op.id_pros_oper = ts.id_pros_oper ");
		stringSqlQuery.append("inner join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("inner join (  ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("      select cbr.contrato, cbr.estatus, cbr.fecha_cobro , cbr.fecha_aplicacion ");
		stringSqlQuery.append("       ");
		stringSqlQuery.append("      , sum(case when cbr.fecha_fin = vfpc.Fecha_inicio-1 then cbr.pago_capital else  0 end) pago_capital ");
		stringSqlQuery.append("      , sum(case when cbr.fecha_fin = vfpc.Fecha_inicio-1 then cbr.pago_interes else  0 end) pago_interes ");
		stringSqlQuery.append("      , sum(case when cbr.fecha_fin = vfpc.Fecha_inicio-1 then cbr.pago_iva else  0 end) pago_iva       ");
		stringSqlQuery.append("       ");
		stringSqlQuery.append("      , sum(case when cbr.fecha_fin < vfpc.Fecha_inicio-1 then cbr.pago_capital else  0 end) vencido_pago_capital ");
		stringSqlQuery.append("      , sum(case when cbr.fecha_fin < vfpc.Fecha_inicio-1 then cbr.pago_interes else  0 end) vencido_pago_interes ");
		stringSqlQuery.append("      , sum(case when cbr.fecha_fin < vfpc.Fecha_inicio-1 then cbr.pago_iva else  0 end) vencido_pago_iva       ");
		stringSqlQuery.append("       ");
		stringSqlQuery.append("       ");
		stringSqlQuery.append("      , sum(case when cbr.saldo_capital > 0 then cbr.Adelantado_capital + case when cbr.Anticipado > 0 and cbr.Adelantado > 0 then cbr.Anticipado_capital else 0 end else 0 end) adelantado_capital ");
		stringSqlQuery.append("      , sum(case when cbr.saldo_capital > 0 then cbr.Adelantado_interes + case when cbr.Anticipado > 0 and cbr.Adelantado > 0 then cbr.Anticipado_interes else 0 end else 0 end) adelantado_interes ");
		stringSqlQuery.append("      , sum(case when cbr.saldo_capital > 0 then cbr.Adelantado_iva + case when cbr.Anticipado > 0 and cbr.Adelantado > 0 then cbr.Anticipado_iva else 0 end else 0 end) adelantado_iva ");
		stringSqlQuery.append("             ");
		stringSqlQuery.append("      , sum(case when cbr.saldo_capital > 0 and cbr.Adelantado <= 0 then cbr.Anticipado_capital else 0 end) Anticipado_capital ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("             ");
		stringSqlQuery.append("      , sum(cbr.Liquidacion_capital) Liquidacion_capital ");
		stringSqlQuery.append("      , sum(cbr.Liquidacion_interes) Liquidacion_interes ");
		stringSqlQuery.append("      , sum(cbr.Liquidacion_iva) Liquidacion_iva ");
		stringSqlQuery.append("       ");
		stringSqlQuery.append("      , sum(cbr.moratorio) moratorio ");
		stringSqlQuery.append("      , sum(cbr.moratorio_iva) moratorio_iva ");
		stringSqlQuery.append("       ");
		//stringSqlQuery.append("     -- , sum(case when cbr.saldo_capital <= 0 and cbr.adelantado > 0 then cbr.adelantado else 0 end) aclaraciones_adelantado ");
		//stringSqlQuery.append("     -- , sum(case when cbr.saldo_capital <= 0 and cbr.Anticipado > 0 then cbr.Anticipado else 0 end) aclaraciones_anticipado ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("      from (                         ");
		stringSqlQuery.append("              select ");
		stringSqlQuery.append("                c.fecha_cobro, a.numero_recibo, a.fecha_fin, dc.id_det_cobro, dc.fecha_aplicacion ");
		stringSqlQuery.append("                ,to_number(op.numero_contrato) contrato, cso.descripcion Estatus ");
		stringSqlQuery.append("               ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 <= vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0) + nvl(cnt.interes,0) + nvl(cnt.iva,0) ");
		stringSqlQuery.append("                     else 0 end) exigibles  ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 <= vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0)  ");
		stringSqlQuery.append("                     else 0 end) pago_capital ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 <= vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.interes,0) ");
		stringSqlQuery.append("                     else 0 end) pago_interes ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 <= vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.iva,0) ");
		stringSqlQuery.append("                     else 0 end) pago_iva ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 > vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0) + nvl(cnt.interes,0) + nvl(cnt.iva,0)   ");
		stringSqlQuery.append("                     else 0 end) Adelantado                                                                      ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 > vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0)  ");
		stringSqlQuery.append("                     else 0 end) Adelantado_capital ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 > vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.interes,0) ");
		stringSqlQuery.append("                     else 0 end) Adelantado_interes ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 > vfpc.Fecha_inicio ");
		stringSqlQuery.append("                     then nvl(cnt.iva,0)  ");
		stringSqlQuery.append("                     else 0 end) Adelantado_iva                                             ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) <= 0 and dc.id_tipo_aplicacion_cobro not in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0) + nvl(cnt.interes,0) + nvl(cnt.iva,0)  ");
		stringSqlQuery.append("                     else 0 end) Anticipado                      ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) <= 0 and dc.id_tipo_aplicacion_cobro not in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0)  ");
		stringSqlQuery.append("                     else 0 end) Anticipado_capital ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) <= 0 and dc.id_tipo_aplicacion_cobro not in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.interes,0) ");
		stringSqlQuery.append("                     else 0 end) Anticipado_interes ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) <= 0 and dc.id_tipo_aplicacion_cobro not in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.iva,0)  ");
		stringSqlQuery.append("                     else 0 end) Anticipado_iva                                               ");
		stringSqlQuery.append("                      ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) > 0 and dc.id_tipo_aplicacion_cobro in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0) + nvl(cnt.interes,0) +nvl(cnt.iva,0)  ");
		stringSqlQuery.append("                     else  0 end) Liquidacion_Total                      ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) > 0 and dc.id_tipo_aplicacion_cobro in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.capital,0)  ");
		stringSqlQuery.append("                     else  0 end) Liquidacion_capital ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) > 0 and dc.id_tipo_aplicacion_cobro in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.interes,0) ");
		stringSqlQuery.append("                     else  0 end) Liquidacion_interes ");
		stringSqlQuery.append("              , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) > 0 and dc.id_tipo_aplicacion_cobro in (4,5,6) ");
		stringSqlQuery.append("                     then nvl(cnt.iva,0)  ");
		stringSqlQuery.append("                     else  0 end) Liquidacion_iva                        ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("              , sum(nvl(cnt.mora,0)) moratorio ");
		stringSqlQuery.append("              , sum(nvl(cnt.mora_iva,0)) moratorio_iva ");
		stringSqlQuery.append("               ");
		stringSqlQuery.append("              , max(sld.saldo_capital) saldo_capital                               ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("              from operaciones op  ");
		stringSqlQuery.append("              inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("              inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("              inner join ( ");
		stringSqlQuery.append("               ");
		stringSqlQuery.append("                    select ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("                    , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,14010309)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append("                    , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) interes     ");
		stringSqlQuery.append("                    , sum(nvl(case when (ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030804,24030806) and ac.id_transaccion = 225)) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) IVA ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("                    , sum(nvl(case when ac.id_cuenta in (51420000,51460000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) mora                     ");
		stringSqlQuery.append("                    , sum(nvl(case when ac.id_cuenta in (24030806) and ac.id_transaccion <> 225 and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) mora_iva ");
		stringSqlQuery.append("                     ");
		stringSqlQuery.append("                    from asientos_contables ac                      ");
		stringSqlQuery.append("                    inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("                    inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("                    inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 2 ");
		stringSqlQuery.append("                    where ac.id_cuenta in (24030806,51420000,51460000,13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030804,14010309) ");
		stringSqlQuery.append("                    group by ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("               ");
		stringSqlQuery.append("              ) cnt on op.id_oper = cnt.id_oper  ");
		stringSqlQuery.append("              inner join det_cobros dc on cnt.referencia  = dc.id_det_cobro  ");
		stringSqlQuery.append("              inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) between :fechaInicio and :fechaFin ");
		stringSqlQuery.append("              inner join amortizaciones a on cnt.id_oper = a.id_oper and cnt.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("              left join ( ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("                   select cnt.id_oper, cnt.numero_recibo, dc.id_det_cobro ");
		stringSqlQuery.append("                   	, a.insoluto ");
		stringSqlQuery.append("                    , nvl(cnt.capital,0) cobro_capital ");
		stringSqlQuery.append("                    , sum(nvl(cnt.capital,0)) over (partition by cnt.id_oper, cnt.numero_recibo, dc.id_det_cobro order by co.fecha_cobro asc rows unbounded preceding) cobro_capital_acum ");
		stringSqlQuery.append("                    , a.insoluto - sum(nvl(cnt.capital,0)) over (partition by cnt.id_oper, cnt.numero_recibo, dc.id_det_cobro order by co.fecha_cobro asc rows unbounded preceding) saldo_capital ");
		stringSqlQuery.append("                    from (         ");
		stringSqlQuery.append("                         select ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("                         , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,14010309)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append("                         from asientos_contables ac  ");
		stringSqlQuery.append("                         inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario in (:propietario)                          ");
		stringSqlQuery.append("                         inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("                         inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 2 ");
		stringSqlQuery.append("                         where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030806,14010309)                   ");
		stringSqlQuery.append("                         group by ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("                   ");
		stringSqlQuery.append("                    ) cnt  ");
		stringSqlQuery.append("                    inner join det_cobros dc on cnt.referencia = dc.id_det_cobro ");
		stringSqlQuery.append("                    inner join cobros co on co.id_cobro = dc.id_cobro and trunc(co.fecha_cobro) <= :fechaFin                       ");
		stringSqlQuery.append("                    inner join amortizaciones a on cnt.id_oper = a.id_oper and  cnt.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                    left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("                    group by cnt.id_oper, cnt.numero_recibo,dc.id_det_cobro, dc.fecha_aplicacion, co.fecha_cobro, a.insoluto, a.amortizacion, nvl(cnt.capital,0)                                       ");
		stringSqlQuery.append("             ");
		stringSqlQuery.append("             ) sld on a.id_oper = sld.id_oper and  a.numero_recibo = sld.numero_recibo and  dc.id_det_cobro = sld.id_det_cobro ");
		stringSqlQuery.append("             ");
		stringSqlQuery.append("             left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("            where op.id_propietario in (:propietario)  ");
		stringSqlQuery.append("            group by c.fecha_cobro, ");
		stringSqlQuery.append("            to_number(op.numero_contrato),sld.saldo_capital , cso.descripcion, a.numero_recibo, a.fecha_fin, dc.id_det_cobro, dc.fecha_aplicacion, c.fecha_cobro ");
		stringSqlQuery.append("            order by to_number(op.numero_contrato), c.fecha_cobro , a.numero_recibo    ");
		stringSqlQuery.append("            ");
		stringSqlQuery.append("       ) cbr ");
		stringSqlQuery.append("       left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("       group by cbr.contrato, cbr.estatus, cbr.fecha_cobro, cbr.fecha_aplicacion ");
		stringSqlQuery.append("       having  sum(cbr.exigibles) > 0 ");
		stringSqlQuery.append("       or sum(case when cbr.saldo_capital > 0 then cbr.Adelantado + case when cbr.Anticipado > 0 and cbr.Adelantado > 0 then cbr.Anticipado else 0 end else 0 end) > 0 ");
		stringSqlQuery.append("       or sum(case when cbr.saldo_capital > 0 and cbr.Adelantado <= 0 then cbr.Anticipado else 0 end) > 0 ");
		stringSqlQuery.append("       or sum(cbr.Liquidacion_Total) > 0 ");
		stringSqlQuery.append("       or sum(case when cbr.saldo_capital <= 0 and cbr.adelantado > 0 then cbr.adelantado else 0 end) > 0 ");
		stringSqlQuery.append("       or sum(case when cbr.saldo_capital <= 0 and cbr.Anticipado > 0 then cbr.Anticipado else 0 end) > 0 ");
		stringSqlQuery.append("       or sum(cbr.moratorio) > 0 ");
		stringSqlQuery.append("       or sum(cbr.moratorio_iva) > 0 ");
		stringSqlQuery.append("       order by cbr.contrato, cbr.fecha_cobro ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append(") pgs on to_number(op.numero_contrato) = pgs.contrato ");
		stringSqlQuery.append("left join fmatf_t_cat_estatus_cartera cec on op.id_estatus_cartera = cec.id_estatus_cartera ");
		stringSqlQuery.append("left outer join (      ");
		stringSqlQuery.append("      ");
		stringSqlQuery.append("  SELECT a.id_oper ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) saldo_capital ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) capital_exigible ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.interes,0) - nvl(cobros_a.interes,0) else 0 end) interes_exigible ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.iva,0) -  nvl(cobros_a.iva,0) else 0 end ) iva_exigible ");
		stringSqlQuery.append("      ");
		stringSqlQuery.append("      , max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");
		stringSqlQuery.append("      , min(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
		stringSqlQuery.append("                 then a.fecha_fin +1 else null end) fecha_vencimiento_ria                                                    ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("      , min(case when  a.interes > 0 ");
		stringSqlQuery.append("                       and a.fecha_fin >= vfpc.Fecha_fin ");
		stringSqlQuery.append("                 then a.fecha_fin else null end)+1 fecha_prox_vencimiento   ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("      , min(case when  (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) -NVL(cobros_a.importe,0) > 0 ");
		stringSqlQuery.append("                       and a.fecha_fin = vfpc.Fecha_fin ");
		stringSqlQuery.append("                       and a.interes > 0 ");
		stringSqlQuery.append("                 then (NVL(a.amortizacion,0) + NVL(a.extra,0)) - NVL(cobros_a.capital,0) else null end)  capital_prox_venc ");
		stringSqlQuery.append("                          ");
		stringSqlQuery.append("      , max (case when (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) -NVL(cobros_a.importe,0) > 0 ");
		stringSqlQuery.append("                       and a.fecha_fin = vfpc.Fecha_fin ");
		stringSqlQuery.append("                       and a.interes > 0 ");
		stringSqlQuery.append("                 then NVL(a.interes,0) - NVL(cobros_a.interes,0) else null end) interes_prox_venc ");
		stringSqlQuery.append("                          ");
		stringSqlQuery.append("      , max(case when  (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) -NVL(cobros_a.importe,0) > 0 ");
		stringSqlQuery.append("                       and a.fecha_fin = vfpc.Fecha_fin ");
		stringSqlQuery.append("                       and a.interes > 0 ");
		stringSqlQuery.append("                 then NVL(a.iva,0) - NVL(cobros_a.iva,0) else null end) iva_prox_venc                  ");
		stringSqlQuery.append("                    ");
		stringSqlQuery.append("      , max(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(vfpc.Fecha_fin,1),a.fecha_fin) > 0  ");
		stringSqlQuery.append("                 then MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) else 0 end) meses_atraso ");
		stringSqlQuery.append(" ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) > 0  ");
		stringSqlQuery.append("                 then 1 else 0 end) recibos_impagados         ");
		stringSqlQuery.append("                        ");
		stringSqlQuery.append("      , max(a.FECHA_FIN + 1) ultimo_exigible       ");
		stringSqlQuery.append("       ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.amortizacion,0) + nvl(a.extra,0) else 0 end) sig_cuota_capital ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.interes,0) else 0 end) sig_cuota_interes ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.iva,0) else 0 end) sig_cuota_iva ");
		stringSqlQuery.append("      FROM amortizaciones a  ");
		stringSqlQuery.append("      inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("      left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("      LEFT OUTER JOIN (  ");
		stringSqlQuery.append("          SELECT ca.id_oper ");
		stringSqlQuery.append("              ,ca.numero_recibo ");
		stringSqlQuery.append("              , max(co.fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0)) capital ");
		stringSqlQuery.append("              ,SUM(NVL(ca.interes,0)) interes ");
		stringSqlQuery.append("              ,SUM(NVL(ca.iva,0)) iva  ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe          ");
		stringSqlQuery.append("          FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("          inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("          inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("          inner join cobros co on co.id_cobro = dc.id_cobro and trunc(co.fecha_cobro) <= :fechaFin         	 ");
		stringSqlQuery.append("          GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("      ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo        ");
		stringSqlQuery.append("      group by a.id_oper      ");
		stringSqlQuery.append("               ");
		stringSqlQuery.append(") atc on op.id_oper = atc.id_oper ");
		stringSqlQuery.append("LEFT OUTER JOIN ( ");
		stringSqlQuery.append("         ");
		stringSqlQuery.append("         select p.id_oper ");
		stringSqlQuery.append("         , sum(nvl(p.importe,0) - nvl(cbr.importe,0)) importe ");
		stringSqlQuery.append("         , sum(nvl(p.iva,0) - nvl(cbr.iva,0)) iva ");
		stringSqlQuery.append("         from penalizaciones p             ");
		stringSqlQuery.append("         inner join operaciones op on p.id_oper = op.id_oper and op.id_propietario in (:propietario)   ");
		stringSqlQuery.append("         inner join ( ");
		stringSqlQuery.append("      ");
		stringSqlQuery.append("             select a.id_oper, a.numero_recibo ");
		stringSqlQuery.append("             FROM amortizaciones a  ");
		stringSqlQuery.append("             inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("             LEFT OUTER JOIN (  ");
		stringSqlQuery.append("                  SELECT ca.id_oper ");
		stringSqlQuery.append("                      ,ca.numero_recibo ");
		stringSqlQuery.append("                      ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe          ");
		stringSqlQuery.append("                  FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("                  inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("                  inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                  inner join cobros co on co.id_cobro = dc.id_cobro and trunc(co.fecha_cobro) <= :fechaFin               ");
		stringSqlQuery.append("                  GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("             ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo      ");
		stringSqlQuery.append("             left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("             where NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) ");
		stringSqlQuery.append("             and a.fecha_fin < vfpc.Fecha_fin ");
		stringSqlQuery.append("              ");
		stringSqlQuery.append("         ) imp on p.id_oper = imp.id_oper and p.aux_1 = imp.numero_recibo   ");
		stringSqlQuery.append("         left join ( ");
		stringSqlQuery.append("              select cp.id_penalizacion ");
		stringSqlQuery.append("              , sum(nvl(cp.importe,0)) importe ");
		stringSqlQuery.append("              , sum(nvl(cp.iva,0)) iva ");
		stringSqlQuery.append("              from cobros_penalizacion cp  ");
		stringSqlQuery.append("              inner join det_cobros dc on cp.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("              inner join operaciones op on dc.referencia = op.referencia_unica and op.id_propietario in (:propietario)   ");
		stringSqlQuery.append("              inner join cobros co on co.id_cobro = dc.id_cobro and trunc(co.fecha_cobro) <= :fechaFin ");
		stringSqlQuery.append("              group by cp.id_penalizacion ");
		stringSqlQuery.append("         ) cbr on p.id_penalizacion = cbr.id_penalizacion ");
		stringSqlQuery.append("         group by p.id_oper      ");
		stringSqlQuery.append("      ");
		stringSqlQuery.append(") mora on op.id_oper = mora.id_oper  ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameter("fechaInicio", fechaInicio);
		query.setParameter("fechaFin", fechaFin);
		query.setParameter("propietario", Propietario.MULTIVA.getId());
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptMultivaMovimientosDiarios.class);
		
	}
}
