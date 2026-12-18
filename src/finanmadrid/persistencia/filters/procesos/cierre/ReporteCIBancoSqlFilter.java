package finanmadrid.persistencia.filters.procesos.cierre;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo;

/**
 * Extrae información base para el calculo de reservas preventicas EPRC
 *  
 * @author amarroqu
 *
 */
@Deprecated
public class ReporteCIBancoSqlFilter extends SqlFilter {
	
	private Date fechaFinPeriodo;
	private Long idPropietario;
	private Long tipoPersona;

	public ReporteCIBancoSqlFilter(Date fechaFinPeriodo, Long idPropietario, Long tipoPersona) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
		this.idPropietario = idPropietario;
		this.tipoPersona = tipoPersona;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

			
		stringSqlQuery.append("select  ");
		stringSqlQuery.append(" ope.id_propietario, vcp.tp tipo_persona");
		stringSqlQuery.append(", trunc(ope.fecha_firma) fecha_registro");
		stringSqlQuery.append(", trunc(ope.fecha_activacion) fecha_activacion ");
		stringSqlQuery.append(", add_months(ria.fecha_inicio,cot.vigencia) fecha_vencimiento ");
		
		stringSqlQuery.append(", to_number(ope.numero_contrato) numero_contrato "); 
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente "); 
		stringSqlQuery.append(", vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end) numero_cliente "); 
								
		stringSqlQuery.append(", nvl(sc.saldo_capital,0) saldo_capital ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(", nvl(coma.pendiente,0)* (1+cot.IVA) comision_apertura ");
		stringSqlQuery.append(", nvl(si.interes_devengado,0) interes_devengado ");
								
		stringSqlQuery.append(", add_months(ria.fecha_inicio,cot.vigencia) vto_contrato "); 
		stringSqlQuery.append(", cot.valor_factura ");
		stringSqlQuery.append(", ria.insoluto_inicial - cot.COMISION_APERTURA  importe_financiado "); 
		stringSqlQuery.append(", cot.vigencia "); 
 	
		stringSqlQuery.append(", case when trunc(ria.primer_exigible) >= trunc(vfpc.Fecha_fin + 1) then trunc(vfpc.Fecha_fin + 1) ");
				stringSqlQuery.append("else  case when ria.ultima_fecha_cobro is not null then ria.ultima_fecha_cobro ");
				stringSqlQuery.append("else trunc(ria.primer_exigible) ");
				stringSqlQuery.append("end ");
		stringSqlQuery.append("end fecha_pago ");                 
		stringSqlQuery.append(", vfpc.Fecha_fin + 1 vto_periodo_actual "); 
		stringSqlQuery.append(", nvl(ria.meses_atraso,0) meses_atraso_ria ");
		
		stringSqlQuery.append(", tes.t4_exigible , tes.t4_exigible_mas_pendiente , tes.t4_pago , tes.t4_vol_pago , tes.t4_pendiente ");  
		stringSqlQuery.append(", tes.t3_exigible , tes.t3_exigible_mas_pendiente , tes.t3_pago , tes.t3_vol_pago , tes.t3_pendiente ");
		stringSqlQuery.append(", tes.t2_exigible , tes.t2_exigible_mas_pendiente , tes.t2_pago , tes.t2_vol_pago , tes.t2_pendiente ");
		stringSqlQuery.append(", tes.t1_exigible , tes.t1_exigible_mas_pendiente , tes.t1_pago , tes.t1_vol_pago , tes.t1_pendiente ");
		stringSqlQuery.append(", tes.t0_exigible , tes.t0_exigible_mas_pendiente , tes.t0_pago , tes.t0_vol_pago , tes.t0_pendiente ");
		
		stringSqlQuery.append(", ria.ppa ppa , cot.vbf ");    
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones ope "); 
		stringSqlQuery.append("inner join prospecto_operaciones po on ope.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("inner join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER and vcp.tp = :tipoPersona ");
		stringSqlQuery.append("LEFT JOIN VW_FECHA_PERIODO_CONTA vfpc ON vfpc.fecha_fin = add_months(:fechaFinPeriodo,-1) ");
		
		stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("select tot.contrato ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.exigible_mes else 0 end) t4_exigible ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t4_exigible_mas_pendiente "); 
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pago else 0 end) t4_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.voluntad_pago else 0 end) t4_vol_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pendiente else 0 end) t4_pendiente ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.exigible_mes else 0 end) t3_exigible ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t3_exigible_mas_pendiente "); 
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pago else 0 end) t3_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.voluntad_pago else 0 end) t3_vol_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pendiente else 0 end) t3_pendiente ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.exigible_mes else 0 end) t2_exigible ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t2_exigible_mas_pendiente "); 
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pago else 0 end) t2_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.voluntad_pago else 0 end) t2_vol_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pendiente else 0 end) t2_pendiente ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.exigible_mes else 0 end) t1_exigible ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t1_exigible_mas_pendiente "); 
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pago else 0 end) t1_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.voluntad_pago else 0 end) t1_vol_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pendiente else 0 end) t1_pendiente "); 
			stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) t0_exigible ");
			stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente ");
			stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) t0_pago ");
			stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago "); 
			stringSqlQuery.append(", max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) t0_pendiente "); 
			stringSqlQuery.append("from ( "); 
				stringSqlQuery.append("select t.contrato , t.periodo , t.exigible_mes , t.monto_exigible monto_exigible_acumulado "); 
				stringSqlQuery.append(", t.pago , t.monto_exigible - t.pago pendiente ");
				stringSqlQuery.append(", ROUND(CASE WHEN t.monto_exigible = 0 THEN 1  ELSE t.pago / t.monto_exigible END,2) voluntad_pago "); 
				stringSqlQuery.append("from ( "); 
					stringSqlQuery.append("select ov.contrato , ov.periodo , nvl(exg.mensualidad,0)  exigible_mes "); 
					stringSqlQuery.append(", nvl(cbr.pago,0) pago "); 
					stringSqlQuery.append(", nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible "); 
					stringSqlQuery.append("from  ( "); 
						stringSqlQuery.append("select v.periodo, op.id_oper, op.contrato "); 
						stringSqlQuery.append("from ( ");
							stringSqlQuery.append("select o.id_oper, to_number(o.numero_contrato) contrato "); 
							stringSqlQuery.append("from operaciones o "); 
							stringSqlQuery.append("inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
							stringSqlQuery.append("inner join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER and vcp.tp = :tipoPersona "); 
							stringSqlQuery.append("and o.id_propietario = :propietario ");
							stringSqlQuery.append(") op , ( select v.ID_PERIODO, v.PERIODO "); 
								stringSqlQuery.append("from vw_fecha_periodo_conta v "); 
								stringSqlQuery.append("union "); 
								stringSqlQuery.append("select 0 ID_PERIODO , '200806' periodo "); 
								stringSqlQuery.append("from cat_periodos_contables cpc "); 
								stringSqlQuery.append("where cpc.id_periodo = 1  ) v "); 
							stringSqlQuery.append(") ov ");
							stringSqlQuery.append("left outer join ( "); 
								stringSqlQuery.append("select a.id_oper ");
								stringSqlQuery.append(", to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo "); 
								stringSqlQuery.append(", sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva else 0 end) mensualidad "); 
								stringSqlQuery.append("from  amortizaciones a "); 
								stringSqlQuery.append("group by a.id_oper ");
								stringSqlQuery.append(", to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') "); 
						    stringSqlQuery.append(") exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo "); 
						    stringSqlQuery.append("left join ( ");
						    	stringSqlQuery.append("select ant.id_oper ");
						    	stringSqlQuery.append(", to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo "); 
						    	stringSqlQuery.append(", sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago "); 
						    	stringSqlQuery.append("from ( ");
						    		stringSqlQuery.append("select ca.id_oper ");
						    		stringSqlQuery.append(", last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1) "); 
							    			stringSqlQuery.append("else ");             
							    			stringSqlQuery.append("case when c.fecha_cobro > a.fecha_fin ");
							    				 stringSqlQuery.append("then add_months(c.fecha_cobro,-1) ");                                                            
							    				 stringSqlQuery.append("else c.fecha_cobro "); 
							    				 stringSqlQuery.append("end ");
							    		    stringSqlQuery.append("end)  mes_aplicacion "); 
							        stringSqlQuery.append(", c.fecha_cobro ");
							        stringSqlQuery.append(", case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro "); 
							        stringSqlQuery.append(", nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0) cobro_disperso "); 
							        stringSqlQuery.append("from cobros_amortizacion ca ");
							        stringSqlQuery.append("inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo "); 
							        stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
							        stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
							        stringSqlQuery.append("order by c.fecha_cobro desc ");
							   stringSqlQuery.append(") ant ");
							   stringSqlQuery.append("group by ant.id_oper ");
							   stringSqlQuery.append(", to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') "); 
				           stringSqlQuery.append(") cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo ");
			           stringSqlQuery.append(") t "); 
		           stringSqlQuery.append(") tot ");
		           stringSqlQuery.append("left join VW_FECHA_PERIODO_CONTA cpc on trunc(cpc.fecha_fin) = add_months(:fechaFinPeriodo,-1) ");   
		           stringSqlQuery.append("group by tot.contrato ");
           stringSqlQuery.append(") tes on to_number(ope.numero_contrato) = tes.contrato ");
           
           stringSqlQuery.append("left outer join ( ");
           		stringSqlQuery.append("select vpvc.id_pros_oper ");
           		stringSqlQuery.append(", cot.VALOR_VEHICULO valor_factura ");
           		stringSqlQuery.append(", vw_pros_acc.COMISION_APERTURA ");
           		stringSqlQuery.append(", cot.PLAZO vigencia ");
           		stringSqlQuery.append(", cot.VALOR_VEHICULO vbf ");
           		stringSqlQuery.append(", ci.valor iva ");
           		stringSqlQuery.append("from vw_pros_vehiculo_cotizacion vpvc ");
           		stringSqlQuery.append("inner join prospecto_operaciones po on vpvc.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
           		stringSqlQuery.append("inner join operaciones op on po.id_pros_oper = op.id_pros_oper and op.id_propietario = :propietario ");
           		stringSqlQuery.append("inner join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER and vcp.tp = :tipoPersona ");     
           		stringSqlQuery.append("inner join COTIZACIONES cot ON vpvc.id_cotizacion  = cot.ID_COTIZACION "); 
           		stringSqlQuery.append("inner join cat_iva ci on cot.cve_iva = ci.cve_iva ");
           		stringSqlQuery.append("inner join VW_PROS_ACCESORIOS_FINANCIADOS vw_pros_acc ON po.id_pros_oper = vw_pros_acc.ID_PROS_OPER ");     
   		stringSqlQuery.append(") cot on ope.id_pros_oper = cot.id_pros_oper ");
   		
   		stringSqlQuery.append("left join ( "); 
   				stringSqlQuery.append("select a.id_oper ");
   				stringSqlQuery.append(", sum(nvl(a.amortizacion,0)  + nvl(a.extra,0))  - sum(nvl(cobros_a.capital,0)) saldo_capital "); 
   				stringSqlQuery.append("from amortizaciones a "); 
   				stringSqlQuery.append("left join ( ");
   					stringSqlQuery.append("select ca.id_oper, ca.numero_recibo "); 
   					stringSqlQuery.append(", sum(ca.amortizacion) capital "); 
   					stringSqlQuery.append(", sum(ca.interes) interes "); 
   					stringSqlQuery.append(", sum(ca.iva) iva "); 
   					stringSqlQuery.append("from cobros_amortizacion ca ");
   					stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro "); 
   					stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
   					stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo ");
				stringSqlQuery.append(") cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
				stringSqlQuery.append("where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) "); 
				stringSqlQuery.append("group by a.id_oper ");
		stringSqlQuery.append(") sc on ope.id_oper = sc.id_oper "); 
		
		stringSqlQuery.append("left join ( ");
				stringSqlQuery.append("select iniac.id_oper ");
				stringSqlQuery.append(", sum(pendiente)  pendiente ");
				stringSqlQuery.append("from ( ");
					stringSqlQuery.append("select ac.id_oper ");
					stringSqlQuery.append(",c.id_periodo ");
					stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente ");           
					stringSqlQuery.append("from contabilidad c ");
					stringSqlQuery.append("inner join asientos_contables ac on c.id_contabilidad = ac.id_contabilidad ");
					stringSqlQuery.append("inner join VW_FECHA_PERIODO_CONTA vfpc ON  c.id_periodo =  vfpc.ID_PERIODO and vfpc.fecha_fin <= add_months(:fechaFinPeriodo,1) ");
					stringSqlQuery.append("where ac.id_cuenta in (14080200) ");
					stringSqlQuery.append("group by ac.id_oper, c.id_periodo ");
					stringSqlQuery.append("union all ");
					stringSqlQuery.append("select sid.id_oper ");
					stringSqlQuery.append(", 0 id_periodo ");
					stringSqlQuery.append(", nvl(sid.c_14080200,0) pendiente ");
					stringSqlQuery.append("from saldos_iniciales_diciembre sid ");
				stringSqlQuery.append(") iniac ");
				stringSqlQuery.append("group by iniac.id_oper ");
		stringSqlQuery.append(") coma on ope.id_oper = coma.id_oper ");
		
		stringSqlQuery.append("left join ( "); 
			stringSqlQuery.append("select a.id_oper ");
			stringSqlQuery.append(", sum(nvl(a.interes,0)) - sum(nvl(cobros_a.interes,0)) interes_devengado "); 
			stringSqlQuery.append("from amortizaciones a "); 
			stringSqlQuery.append("left join ( ");
				stringSqlQuery.append("select ca.id_oper, ca.numero_recibo "); 
				stringSqlQuery.append(", sum(ca.amortizacion) capital "); 
				stringSqlQuery.append(", sum(ca.interes) interes "); 
				stringSqlQuery.append(", sum(ca.iva) iva ");
				stringSqlQuery.append("from cobros_amortizacion ca ");
				stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
				stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
				stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo ");
			stringSqlQuery.append(") cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo "); 
			stringSqlQuery.append("left join ( ");
				stringSqlQuery.append("select a.id_oper ");
				stringSqlQuery.append(", min(a.numero_recibo) numero ");            
				stringSqlQuery.append(", min(a.fecha_fin + 1) fecha_exigibilidad "); 
				stringSqlQuery.append("from  amortizaciones a "); 
				stringSqlQuery.append("left join ( "); 
					stringSqlQuery.append("select ca.id_oper, ca.numero_recibo "); 
					stringSqlQuery.append(", sum(ca.amortizacion) capital "); 
					stringSqlQuery.append(", sum(ca.interes) interes "); 
					stringSqlQuery.append(", sum(ca.iva) iva ");
					stringSqlQuery.append("from cobros_amortizacion ca ");
					stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
					stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
					stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo ");
				stringSqlQuery.append(") cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
				stringSqlQuery.append("where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) ");
				stringSqlQuery.append("group by a.id_oper ");
			stringSqlQuery.append(") ria on a.id_oper = ria.id_oper ");
			stringSqlQuery.append("where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) and a.fecha_fin+1 <= add_months(ria.fecha_exigibilidad,+3) "); 
			stringSqlQuery.append("and trunc(a.fecha_fin) <= :fechaFinPeriodo ");
			stringSqlQuery.append("group by a.id_oper ");      		      
		stringSqlQuery.append(") si  on ope.id_oper = si.id_oper ");
		
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("SELECT a.id_oper ");
			stringSqlQuery.append(", max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");
			stringSqlQuery.append(", max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(to_date('31/01/2013','dd/mm/rrrr'),1),a.fecha_fin) > 0 "); 
				stringSqlQuery.append("then MONTHS_BETWEEN(trunc(:fechaFinPeriodo),a.fecha_fin) else 0 end) meses_atraso ");          
			stringSqlQuery.append(", max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio "); 
			stringSqlQuery.append(", max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible ");
			stringSqlQuery.append(", max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial ");          
			stringSqlQuery.append(", sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
			stringSqlQuery.append("FROM amortizaciones a "); 
			stringSqlQuery.append("LEFT OUTER JOIN ( ");
				stringSqlQuery.append("SELECT ca.id_oper ");
				stringSqlQuery.append(",ca.numero_recibo ");
				stringSqlQuery.append(", max(c.fecha_cobro) ultima_fecha_cobro ");
				stringSqlQuery.append(",SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");
				stringSqlQuery.append(",SUM(NVL(ca.interes,0)) cobro_amort_interes ");
				stringSqlQuery.append(",SUM(NVL(ca.iva,0)) cobro_amort_iva ");
				stringSqlQuery.append(",SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe "); 
				stringSqlQuery.append("FROM cobros_amortizacion ca ");
				stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
				stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo ");
				stringSqlQuery.append("GROUP BY ca.id_oper, ca.numero_recibo ");
			stringSqlQuery.append(") cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo "); 
			stringSqlQuery.append("group by a.id_oper ");
		stringSqlQuery.append(") ria on ope.id_oper = ria.id_oper ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("where ope.id_propietario = :propietario and  ope.fecha_activacion < :fechaFinPeriodo+1 "); 
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		query.setParameter("propietario", idPropietario);
		query.setParameter("fechaFinPeriodo", fechaFinPeriodo);
		query.setParameter("tipoPersona", tipoPersona);		
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCBaseConsumo.class);
	}


	



}
