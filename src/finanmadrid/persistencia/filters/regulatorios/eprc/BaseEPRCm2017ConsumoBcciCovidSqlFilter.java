package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;

/**
 * Extrae información base para el calculo de reservas preventicas EPRC
 *  
 * @author MCHAVEZ
 *
 */
public class BaseEPRCm2017ConsumoBcciCovidSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long idOper;
	private String fechaFin;
	
	public BaseEPRCm2017ConsumoBcciCovidSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}
	
	public BaseEPRCm2017ConsumoBcciCovidSqlFilter(Long idPeriodo, String fechaFin) {
		super();
		this.idPeriodo = idPeriodo;
		this.fechaFin = fechaFin;
	}	
	
	public BaseEPRCm2017ConsumoBcciCovidSqlFilter(Long idPeriodo, Long idOper) {
		super();
		this.idPeriodo = idPeriodo;
		this.idOper = idOper;
	}



	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("select op.id_oper, op.numero_contrato, op.id_propietario, op.id_tipo_cartera, op.Id_Estatus_Cartera, vcp.id_persona  ");
		stringSqlQuery.append(", nvl(vr.facturaciones_atrasadas,0) recibos_impagados  ");
		stringSqlQuery.append(", nvl(sdo.capital,0) + nvl(sdo.interes,0) saldo_credito  ");
		//stringSqlQuery.append(", nvl(sdo.capital,0) + nvl(sdo.comision,0) saldo_capital  ");
		stringSqlQuery.append(", nvl(sdo.capital,0) saldo_capital  ");
		stringSqlQuery.append(", nvl(sdo.interes,0) saldo_interes  ");
		stringSqlQuery.append(", case when nvl(ie.ingreso_bruto,0) > nvl(ie.ingreso_fijo,0) then nvl(ie.ingreso_bruto,0) else nvl(ie.ingreso_fijo,0) end + nvl(ie.ingreso_variable,0) + nvl(ie.otros_ingresos,0) ingresos  ");
		stringSqlQuery.append(", vr.CONSULTADO_EN_SICS  ");
		stringSqlQuery.append(", vr.insumo6AntiguedadAcreditado  ");
		stringSqlQuery.append(", vr.MESES_ULTIMO_ATRASO_BANCOS  ");
		stringSqlQuery.append(", vr.INSUMO2_MONTO_PAGAR_SICS  ");
		stringSqlQuery.append(", vr.fecha_creacion  ");
		stringSqlQuery.append(", vr.INFORMACION_SIC  ");
		stringSqlQuery.append(", null t4_exigible , null t4_exigible_mas_pendiente , null t4_pago , null t4_vol_pago , null t4_pendiente    ");
		stringSqlQuery.append(", vr.t3_exigible , vr.t3_exigible_mas_pendiente , vr.t3_pago , vr.t3_vol_pago , vr.t3_pendiente    ");
		stringSqlQuery.append(", vr.t2_exigible , vr.t2_exigible_mas_pendiente , vr.t2_pago , vr.t2_vol_pago , vr.t2_pendiente   ");
		stringSqlQuery.append(", vr.t1_exigible , vr.t1_exigible_mas_pendiente , vr.t1_pago , vr.t1_vol_pago , vr.t1_pendiente   ");
		stringSqlQuery.append(", vr.t0_exigible , vr.t0_exigible_mas_pendiente , vr.t0_pago , vr.t0_vol_pago , vr.t0_pendiente   ");
		stringSqlQuery.append(", vbf.Valor_Fact_Vehiculo + vbf.Localizador  + vbf.Garantia_Extendida  + vbf.Accesorios  vbf  ");
		stringSqlQuery.append(", gr.folio_electronico folio_rug   ");
		
		stringSqlQuery.append(", CASE WHEN nvl(vr.facturaciones_atrasadas, 0) between 0 and 1 THEN 1 ELSE ");
		stringSqlQuery.append("  CASE WHEN nvl(vr.facturaciones_atrasadas, 0) between 2 and 3 THEN 2 ELSE 3 END END etapa ");
		stringSqlQuery.append(", ct.tasa_base tasa_interes ");
		stringSqlQuery.append(", CASE WHEN cod.meses is null THEN add_months(add_months(amrt.FECHA_FIN+1,-1),cot.plazo) ELSE add_months(add_months(add_months(amrt.FECHA_FIN+1,-1),cot.plazo), cod.meses) END fecha_fin ");
		
		stringSqlQuery.append(", rias.fecha_vto_pago ria ");
		stringSqlQuery.append(", rias.dias_atraso ");
		stringSqlQuery.append(", amrtf.fecha_fin_actual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op  ");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left join VW_CLIENTES_PROSPECTO vcp ON po.id_pros_oper = vcp.id_pros_oper ");
		
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("inner join condiciones_tarifa ct on cot.id_condicion = ct.id_condicion ");
		
		stringSqlQuery.append("left join FMATF_T_GARANTIA_RUGM gr on op.id_oper = gr.id_oper and gr.status_garantia = 1 ");
		
		stringSqlQuery.append("left join (select a.fecha_fin fecha_fin, a.id_oper ");
		stringSqlQuery.append("		from amortizaciones a ");
		stringSqlQuery.append("     where a.numero_recibo = 1 ");
		stringSqlQuery.append(") amrt on amrt.id_oper = op.id_oper ");
		
		//FECHA ACTUAL VENCIMIENTO
		stringSqlQuery.append("left join (select max(a.fecha_fin) + 1 fecha_fin_actual, a.id_oper "); 
		stringSqlQuery.append("		from amortizaciones a "); 
		stringSqlQuery.append("		group by a.id_oper ");
		stringSqlQuery.append(") amrtf on amrtf.id_oper = op.id_oper "); 		
		
		//stringSqlQuery.append("LEFT JOIN Fmatf_t_Contingencia_Detalle cod on cod.id_oper = op.id_oper ");
		stringSqlQuery.append("LEFT JOIN (select co.*, row_number() over (partition by co.id_oper  order by co.fecha_fin desc) as seq_num ");
		stringSqlQuery.append("           from Fmatf_t_Contingencia_Detalle co  ");
		stringSqlQuery.append("           ) cod on cod.id_oper = op.id_oper and cod.seq_num = 1 ");
		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("        select ac.id_oper ");
		stringSqlQuery.append("        , sum(nvl(case when ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital   ");
		stringSqlQuery.append("        , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,13720600,13720500,13720700,13720800) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes  ");
		stringSqlQuery.append("        , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision   ");
		stringSqlQuery.append("        from contabilidad co ");
		stringSqlQuery.append("        left join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("        where ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,13720600,13720500,13720700,13720800) ");
		stringSqlQuery.append("        and co.id_periodo <= :periodo  ");
		stringSqlQuery.append("        group by ac.id_oper         ");
		stringSqlQuery.append(") sdo on op.id_oper = sdo.id_oper  ");
		stringSqlQuery.append("left join (       ");
		stringSqlQuery.append("         select p.id_pros_oper, p.id_rol  ");
		stringSqlQuery.append("         , p.id_persona  ");
		stringSqlQuery.append("         , max(nvl(ief.ingreso_bruto,0)) ingreso_bruto  ");
		stringSqlQuery.append("         , max(nvl(ief.ingreso_fijo,0)) ingreso_fijo  ");
		stringSqlQuery.append("         , max(nvl(ief.ingreso_bien_raiz,0)) ingreso_variable  ");
		stringSqlQuery.append("         , max(nvl(ief.otro_ingreso,0)) otros_ingresos  ");
		stringSqlQuery.append("         from prospecto p  ");
		stringSqlQuery.append("         left join inf_economica_fisica ief on p.id_accesorio = ief.id_ief  ");
		stringSqlQuery.append("         where p.status_activo = 'S' and  p.id_rol = 1 and p.tipo_accesorio = 6  ");
		stringSqlQuery.append("         group by p.id_pros_oper, p.id_rol, p.id_persona  ");
		//stringSqlQuery.append("         group by p.id_pros_oper, p.id_rol  ");
		stringSqlQuery.append("    ) ie on op.id_pros_oper = ie.id_pros_oper  ");
		stringSqlQuery.append("    left outer join (  ");
		stringSqlQuery.append("      select op.id_oper  ");
		stringSqlQuery.append("      , nvl(m.valor_vehiculo,0) Valor_Fact_Vehiculo  ");
		stringSqlQuery.append("      , nvl(m.Localizador,0) Localizador  ");
		stringSqlQuery.append("      , nvl(m.Garantia_Extendida,0) Garantia_Extendida  ");
		stringSqlQuery.append("      , nvl(m.Accesorios,0) Accesorios  ");
		stringSqlQuery.append("      , nvl(m.Otros_Gastos,0) Otros_Gastos  ");
		stringSqlQuery.append("      from operaciones op  ");
		stringSqlQuery.append("      inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25)            ");
		stringSqlQuery.append("      left join (  ");
		stringSqlQuery.append("            select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios,  ");
		stringSqlQuery.append("              sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) Otros_Gastos  ");
		stringSqlQuery.append("            from prospecto_operaciones po  ");
		stringSqlQuery.append("            inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper  ");
		stringSqlQuery.append("            left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append("            left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append("            group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo  ");
		stringSqlQuery.append("      ) m on op.id_pros_oper = m.id_pros_oper  ");
		stringSqlQuery.append("      where 1=1  ");
		stringSqlQuery.append("       and  op.id_propietario in (44)  ");
		stringSqlQuery.append(") vbf on op.id_oper = vbf.id_oper  ");

		//DIAS DE ATRASO Y RIA
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("			    SELECT opers.id_oper "); 
		stringSqlQuery.append("			    , riac.fecha_vencimiento_pago fecha_vto_pago ");
		stringSqlQuery.append("	    		, riac.meses_atraso ");
		//stringSqlQuery.append("			    , CASE WHEN riac.meses_atraso = 0 THEN 0 ELSE to_date(:fechaFin,'dd/MM/yyyy') - riac.fecha_vencimiento_pago END dias_atraso ");
		stringSqlQuery.append("			    , CASE WHEN riac.meses_atraso = 0 THEN 0 ELSE riac.meses_atraso*30 END dias_atraso ");
		stringSqlQuery.append("			    , tc.descripcion tipo_cartera ");
		stringSqlQuery.append("			    from operaciones opers ");
		stringSqlQuery.append("			    inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper "); 
		stringSqlQuery.append("			    inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera "); 
		stringSqlQuery.append("			    left outer join (SELECT a.id_oper ");
		stringSqlQuery.append("			                     ,max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("			                     ,min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(TO_DATE(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("			                     then a.fecha_fin else add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),-1) end)+1 fecha_vencimiento_pago  ");
		stringSqlQuery.append("			                     ,max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("			                     then MONTHS_BETWEEN(trunc(to_date(:fechaFin,'dd/MM/yyyy')),a.fecha_fin) else 0 end) meses_atraso   ");
		stringSqlQuery.append("			                     ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio  ");
		stringSqlQuery.append("			                     ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible  ");
		stringSqlQuery.append("			                     ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial ");
		stringSqlQuery.append("			                     ,sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
		stringSqlQuery.append("			                     FROM amortizaciones a ");
		stringSqlQuery.append("			                     LEFT OUTER JOIN (SELECT ca.id_oper ");  
		stringSqlQuery.append("			                                      ,ca.numero_recibo ");
		stringSqlQuery.append("			                                      ,max(c.fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");  
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.interes,0)) cobro_amort_interes ");
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.iva,0)) cobro_amort_iva ");
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");   
		stringSqlQuery.append("			                                      FROM cobros_amortizacion ca ");
		stringSqlQuery.append("			                                      inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");  
		stringSqlQuery.append("			                                      inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= TO_DATE(:fechaFin,'dd/MM/yyyy') ");  
		stringSqlQuery.append("			                                      GROUP BY ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("			                     ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");   
		stringSqlQuery.append("			                     group by a.id_oper ");
		stringSqlQuery.append("		) riac on opers.id_oper = riac.id_oper ");
		stringSqlQuery.append(") rias on op.id_oper = rias.id_oper ");
		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select tot.id_oper ");
		stringSqlQuery.append("    , ria.recibos_impagados facturaciones_atrasadas ");
		stringSqlQuery.append("    , case when cbc.id_oper is null then 0 else 1 end CONSULTADO_EN_SICS  ");
		stringSqlQuery.append("		, cbc.insumo6AntiguedadAcreditado  ");
		stringSqlQuery.append("		, cbc.MESES_ULTIMO_ATRASO_BANCOS  ");
		stringSqlQuery.append("		, cbc.INSUMO2_MONTO_PAGAR_SICS  ");
		stringSqlQuery.append("		, cbc.fecha_creacion  ");
		stringSqlQuery.append("		, cbc.INFORMACION_SIC  ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.exigible_mes else 0 end) t3_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t3_exigible_mas_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pago else 0 end) t3_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.voluntad_pago else 0 end) t3_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pendiente else 0 end) t3_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.exigible_mes else 0 end) t2_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t2_exigible_mas_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pago else 0 end) t2_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.voluntad_pago else 0 end) t2_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pendiente else 0 end) t2_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.exigible_mes else 0 end) t1_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t1_exigible_mas_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pago else 0 end) t1_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.voluntad_pago else 0 end) t1_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pendiente else 0 end) t1_pendiente ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) t0_exigible ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente   ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) t0_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago ");
		stringSqlQuery.append("    , max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) t0_pendiente ");
		stringSqlQuery.append("     from (  ");
		stringSqlQuery.append("          select t.id_oper, t.contrato , t.periodo , t.exigible_mes , t.monto_exigible monto_exigible_acumulado ");
		stringSqlQuery.append("          , t.pago , t.monto_exigible - t.pago pendiente ");
		stringSqlQuery.append("          , ROUND(CASE WHEN t.monto_exigible = 0 or to_date(t.periodo,'yyyymm')+1 between nvl(cd.fecha_inicio,to_date('01011900','ddmmyyyy')) and nvl(cd.fecha_fin,to_date('01011900','ddmmyyyy')) THEN 1  ELSE t.pago / t.monto_exigible END,6) voluntad_pago ");
		stringSqlQuery.append("          from ( ");
		stringSqlQuery.append("               select ov.contrato, ov.id_oper, ov.periodo , nvl(exg.mensualidad,0)  exigible_mes ");
		stringSqlQuery.append("               , nvl(cbr.pago,0) pago ");
		stringSqlQuery.append("               , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible ");
		stringSqlQuery.append("               from  ( ");
		stringSqlQuery.append("                     select v.periodo, op.id_oper, op.contrato ");
		stringSqlQuery.append("                     from ( ");
		stringSqlQuery.append("                            select o.id_oper, to_number(o.numero_contrato) contrato ");
		stringSqlQuery.append("                            from operaciones o ");
		stringSqlQuery.append("                            left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper   ");
		stringSqlQuery.append("                            left join FMATF_T_CONTINGENCIA_DETALLE cd on o.id_oper = cd.id_oper ");
		stringSqlQuery.append("                            left join vw_fecha_periodo_conta vfpc on vfpc.ABIERTO = 'S' ");
		stringSqlQuery.append("                            where po.cve_status in (7,8,19,20,23,25) and o.id_propietario = 44 and o.id_tipo_cartera = 1  ");
		stringSqlQuery.append("                            and (cd.id_oper is null or (cd.id_oper is not null and vfpc.Fecha_fin not between cd.fecha_inicio and cd.fecha_fin)) ");
		stringSqlQuery.append("                          ) op   ");
		stringSqlQuery.append("                       , (   ");
		stringSqlQuery.append("                            select v.ID_PERIODO, v.PERIODO ");
		stringSqlQuery.append("                            from vw_fecha_periodo_conta v ");
		stringSqlQuery.append("                            union ");
		stringSqlQuery.append("                            select 0 ID_PERIODO , '200806' periodo ");
		stringSqlQuery.append("                            from cat_periodos_contables cpc ");
		stringSqlQuery.append("                            where cpc.id_periodo = 1 ");
		stringSqlQuery.append("                        ) v ");
		stringSqlQuery.append("                ) ov left outer join ( ");
		stringSqlQuery.append("                     select a.id_oper ");
		stringSqlQuery.append("                     , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo ");
		//stringSqlQuery.append("                     , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva else 0 end) mensualidad ");
		stringSqlQuery.append("                     , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva + nvl(aa.comision,0) + nvl(aa.iva_comision,0) else 0 end) mensualidad ");
		stringSqlQuery.append("                     from  amortizaciones a ");
		
		stringSqlQuery.append("                     left join fmatf_t_bit_comision_interes aa on aa.id_oper = a.id_oper and aa.recibo = a.numero_recibo ");
		
		stringSqlQuery.append("                     group by a.id_oper   ");
		stringSqlQuery.append("                     , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') ");
		stringSqlQuery.append("                ) exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo ");
		stringSqlQuery.append("                left join ( ");
		stringSqlQuery.append("                     select ant.id_oper ");
		stringSqlQuery.append("                     , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo ");
		stringSqlQuery.append("                     , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago ");
		stringSqlQuery.append("                     from ( ");
		stringSqlQuery.append("                                select ca.id_oper   ");
		stringSqlQuery.append("                                , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1)   ");
		stringSqlQuery.append("                                                else ");
		stringSqlQuery.append("                                                     case when c.fecha_cobro > a.fecha_fin   ");
		stringSqlQuery.append("                                                          then add_months(c.fecha_cobro,-1)   ");
		stringSqlQuery.append("                                                          else c.fecha_cobro   ");
		stringSqlQuery.append("                                                     end ");
		stringSqlQuery.append("                                                end)  mes_aplicacion ");
		stringSqlQuery.append("                                , c.fecha_cobro                ");
		stringSqlQuery.append("                                , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro ");
		//stringSqlQuery.append("                                , nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0) cobro_disperso ");
		stringSqlQuery.append("                                , nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0) + nvl(sci.comision,0) + nvl(sci.iva_comision,0) cobro_disperso "); 
		stringSqlQuery.append("                                from cobros_amortizacion ca ");
		stringSqlQuery.append("                                left join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                                left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                                left join cobros c on dc.id_cobro = c.id_cobro   ");
		
		stringSqlQuery.append("                                left join ( ");
		stringSqlQuery.append("                                	        select aa.id_oper, aa.recibo, aa.id_det_cobro, sum(nvl(aa.comision,0)) comision, sum(nvl(aa.iva_comision,0)) iva_comision ");
		stringSqlQuery.append("                                	        from fmatf_t_saldo_comision_interes aa ");
		stringSqlQuery.append("                                	        group by aa.id_oper, aa.recibo, aa.id_det_cobro ");
		stringSqlQuery.append("                                	        ) sci on ca.id_oper = sci.id_oper and ca.numero_recibo = sci.recibo and ca.id_det_cobro = sci.id_det_cobro ");
		
		stringSqlQuery.append("                                left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo  ");
		stringSqlQuery.append("                                where trunc(c.fecha_cobro) <= cpc.fecha_fin   ");
		stringSqlQuery.append("                                order by c.fecha_cobro desc   ");
		stringSqlQuery.append("                      ) ant ");
		stringSqlQuery.append("                      group by ant.id_oper ");
		stringSqlQuery.append("                      , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') ");
		stringSqlQuery.append("                 ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo   ");
		stringSqlQuery.append("              ) t ");
		stringSqlQuery.append("              left join FMATF_T_CONTINGENCIA_DETALLE cd on t.id_oper = cd.id_oper ");
		stringSqlQuery.append("        ) tot ");
		stringSqlQuery.append("        left outer join (   ");
		stringSqlQuery.append("            SELECT a.id_oper  ");
		stringSqlQuery.append("            , sum(case when a.fecha_fin +1 not between nvl(cd.fecha_inicio,to_date('01011900','ddmmrrrr')) and nvl(cd.fecha_fin,to_date('01011900','ddmmrrrr')) then 1 else 0 end) recibos_impagados  ");
		stringSqlQuery.append("            FROM amortizaciones a  ");
		stringSqlQuery.append("            left join operaciones op on a.id_oper = op.id_oper  ");
		stringSqlQuery.append("            left join FMATF_T_CONTINGENCIA_DETALLE cd on op.id_oper = cd.id_oper  ");
		stringSqlQuery.append("            left join (   ");
		stringSqlQuery.append("                  SELECT ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe    ");
		stringSqlQuery.append("                  FROM cobros_amortizacion ca   ");
		stringSqlQuery.append("                  left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("                  left join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append("                  left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo  ");
		stringSqlQuery.append("                  where trunc(c.fecha_cobro) <= cpc.fecha_fin  ");
		stringSqlQuery.append("                  GROUP BY ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("            ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo    ");
		stringSqlQuery.append("            left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo  ");
		stringSqlQuery.append("            where ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)   ");
		stringSqlQuery.append("            and a.fecha_fin <= add_months(cpc.fecha_fin,-1)    ");
		stringSqlQuery.append("            and op.id_tipo_cartera = 1 and op.id_propietario = 44   ");
		stringSqlQuery.append("            group by a.id_oper  ");
		stringSqlQuery.append("      ) ria on tot.id_oper = ria.id_oper  ");
		stringSqlQuery.append("        left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo - 1          ");
		stringSqlQuery.append("        left join FMATF_T_CALIFICA_BURO_CONSUMO cbc on tot.id_oper = cbc.id_oper and cbc.id_periodo = :periodo ");
		//stringSqlQuery.append("        where tot.id_oper not in (39046) ");
		stringSqlQuery.append("        group by tot.id_oper ");
		stringSqlQuery.append("          , ria.recibos_impagados     ");
		stringSqlQuery.append("          , case when cbc.id_oper is null then 0 else 1 end  ");
		stringSqlQuery.append("          , cbc.insumo6AntiguedadAcreditado  ");
		stringSqlQuery.append("          , cbc.MESES_ULTIMO_ATRASO_BANCOS  ");
		stringSqlQuery.append("          , cbc.INSUMO2_MONTO_PAGAR_SICS  ");
		stringSqlQuery.append("          , cbc.fecha_creacion  ");
		stringSqlQuery.append("          , cbc.INFORMACION_SIC  ");
		stringSqlQuery.append("    union all     ");
		stringSqlQuery.append("     select ec.id_oper ");
		stringSqlQuery.append("    , min(nvl(ec.facturaciones_atrasadas,0)) keep (dense_rank last order by ec.id_periodo) facturaciones_atrasadas ");
		stringSqlQuery.append("    , min(case when ec.antiguedad_sics is not null or ec.meses_sics is not null or ec.monto_pagar_sics is not null then 1 else 0 end) keep (dense_rank last order by ec.id_periodo) CONSULTADO_EN_SICS ");
		stringSqlQuery.append("    , min(ec.antiguedad_sics) keep (dense_rank last order by ec.id_periodo) antiguedad_sics ");
		stringSqlQuery.append("    , min(ec.Meses_Sics) keep (dense_rank last order by ec.id_periodo) Meses_Sics ");
		stringSqlQuery.append("    , min(ec.MONTO_PAGAR_SICS) keep (dense_rank last order by ec.id_periodo) MONTO_PAGAR_SICS ");
		stringSqlQuery.append("    , min(ec.fecha_creacion) keep (dense_rank last order by ec.id_periodo) fecha_creacion ");
		stringSqlQuery.append("    , min(ec.informacion_sic) keep (dense_rank last order by ec.id_periodo) informacion_sic ");		
		stringSqlQuery.append("    , min(ec.exigible_t3) keep (dense_rank last order by ec.id_periodo) exigible_t3 ");
		stringSqlQuery.append("    , min(ec.exigible_sp_t3) keep (dense_rank last order by ec.id_periodo) exigible_sp_t3 ");
		stringSqlQuery.append("    , min(ec.pago_t3) keep (dense_rank last order by ec.id_periodo) pago_t3 ");
		stringSqlQuery.append("    , min(ec.vol_pago_t3) keep (dense_rank last order by ec.id_periodo) vol_pago_t3 ");
		stringSqlQuery.append("    , min(ec.pendiente_t3) keep (dense_rank last order by ec.id_periodo) pendiente_t3 ");
		stringSqlQuery.append("    , min(ec.exigible_t2) keep (dense_rank last order by ec.id_periodo) exigible_t2 ");
		stringSqlQuery.append("    , min(ec.exigible_sp_t2) keep (dense_rank last order by ec.id_periodo) exigible_sp_t2 ");
		stringSqlQuery.append("    , min(ec.pago_t2) keep (dense_rank last order by ec.id_periodo) pago_t2 ");
		stringSqlQuery.append("    , min(ec.vol_pago_t2) keep (dense_rank last order by ec.id_periodo) vol_pago_t2 ");
		stringSqlQuery.append("    , min(ec.pendiente_t2) keep (dense_rank last order by ec.id_periodo) pendiente_t2 ");
		stringSqlQuery.append("    , min(ec.exigible_t1) keep (dense_rank last order by ec.id_periodo) exigible_t1 ");
		stringSqlQuery.append("    , min(ec.exigible_sp_t1) keep (dense_rank last order by ec.id_periodo) exigible_sp_t1 ");
		stringSqlQuery.append("    , min(ec.pago_t1) keep (dense_rank last order by ec.id_periodo) pago_t1 ");
		stringSqlQuery.append("    , min(ec.vol_pago_t1) keep (dense_rank last order by ec.id_periodo) vol_pago_t1 ");
		stringSqlQuery.append("    , min(ec.pendiente_t1) keep (dense_rank last order by ec.id_periodo) pendiente_t1 ");
		stringSqlQuery.append("    , min(ec.exigible_t0) keep (dense_rank last order by ec.id_periodo) exigible_t0 ");
		stringSqlQuery.append("    , min(ec.exigible_sp_t0) keep (dense_rank last order by ec.id_periodo) exigible_sp_t0 ");
		stringSqlQuery.append("    , min(ec.pago_t0) keep (dense_rank last order by ec.id_periodo) pago_t0 ");
		stringSqlQuery.append("    , min(ec.vol_pago_t0) keep (dense_rank last order by ec.id_periodo) vol_pago_t0 ");
		stringSqlQuery.append("    , min(ec.pendiente_t0) keep (dense_rank last order by ec.id_periodo) pendiente_t0 ");
		stringSqlQuery.append("    from FMATF_T_EPRC_IPANCI_CONSUMO ec ");
		stringSqlQuery.append("    left join operaciones op on ec.id_oper = op.id_oper ");
		stringSqlQuery.append("    left join FMATF_T_CONTINGENCIA_DETALLE cd on ec.id_oper = cd.id_oper ");
		stringSqlQuery.append("    left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper   ");
		stringSqlQuery.append("    left join vw_fecha_periodo_conta vfpc on vfpc.ABIERTO = 'S' ");
		stringSqlQuery.append("    where po.cve_status in (7,8,19,20,23,25) and op.id_propietario = 44 and op.id_tipo_cartera = 1  ");
		stringSqlQuery.append("    and (cd.id_oper is not null and vfpc.Fecha_fin between cd.fecha_inicio and cd.fecha_fin) ");
		stringSqlQuery.append("    group by ec.id_oper ");
		stringSqlQuery.append(") vr on op.id_oper = vr.id_oper ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("and op.id_tipo_cartera = 1 ");
		stringSqlQuery.append("and op.id_propietario = 44 ");
		stringSqlQuery.append("order by vcp.id_persona, op.id_oper desc ");
		
		if (idOper != null) {
			stringSqlQuery.append("and op.id_oper = :idOper ");
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", idPeriodo);
		query.setParameter("fechaFin", fechaFin);
		
		if (idOper != null) {
			query.setParameter("idOper", idOper);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCm2017BaseConsumo.class);
	}


	



}
