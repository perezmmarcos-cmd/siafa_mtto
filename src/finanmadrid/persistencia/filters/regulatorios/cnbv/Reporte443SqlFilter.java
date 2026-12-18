package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte443;

/**
 * 
 * @author RDIAZ	Nov-2013
 * @version 1.0 	Clase SqlFilter que almacena el query que se debe ejecutar para generar
 * 					el reporte Regulatorio 443.	
 */
public class Reporte443SqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	
	public Reporte443SqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    SELECT  443 Clave_Formulario      ");
		stringSqlQuery.append("    , ROWNUM Numero_Secuencia   ");
		
		stringSqlQuery.append("    , ope.id_oper ");
		stringSqlQuery.append("    , ope.id_propietario ");
		stringSqlQuery.append("    , vcp.id_persona || decode(vcp.tp,1,'F','M') Identificador_Acreditado      ");
		
		stringSqlQuery.append("    , vcp.id_persona || decode(vcp.tp,1,'F','M') Identificador_Acreditado      ");
		stringSqlQuery.append("    , decode(vcp.tp,2,'_','') || vcp.rfc RFC      ");
		stringSqlQuery.append("    , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END Nombre_Acreditado  ");
		stringSqlQuery.append("    , to_number(ope.numero_contrato) Identificador_Credito ");
		stringSqlQuery.append("    , trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then lpad(to_char(ope.consecutivo_cnbv),3,'0') else to_char(ope.consecutivo_cnbv) end  Ident_Credito_CNBV  ");
		stringSqlQuery.append("    , 0 Iden_Agrupacion      ");
		stringSqlQuery.append("    , 1 Num_Dispo_Credito       ");
		stringSqlQuery.append("    , to_char(ope.fecha_activacion,'yyyymm') Fecha_Dispo_Credito     ");
		stringSqlQuery.append("    , 0 Calif_Acreditado_MI      ");
		stringSqlQuery.append("    , 0 Calif_Acreditado_MI_PC      ");
		stringSqlQuery.append("    , 0 Calif_Acreditado_MI_PE      ");
		stringSqlQuery.append("    , null Calif_Equivalente_CNBV      ");
		stringSqlQuery.append("    , null Calif_Equivalente_CNBV_PC      ");
		stringSqlQuery.append("    , 0 Calif_Por_Operacion_CNBV      ");
		stringSqlQuery.append("    , ope.id_estatus_cartera Situacion_Credito     ");
		stringSqlQuery.append("    , round(case when ope.fecha_activacion < vfpc.Fecha_inicio then  nvl(r443_ant.saldo_principal_final_per,0) else 0 end,0)  Saldo_Principal_Inicio_Credito ");
		
		stringSqlQuery.append("    , NVL(cta.tasa_base, 0) Tasa_Int_Bruta_Per      ");
		
		stringSqlQuery.append("    , round( ");
		stringSqlQuery.append("     		case when ope.fecha_activacion >= vfpc.Fecha_inicio then nvl(sdo.capital_inicial,0) else  0 end  ");
		stringSqlQuery.append("             + case when nvl(cbr.cobro_principal,0) > 0 then nvl(cbr.cobro_principal,0) else 0 end "); //Incrementos por Impago
		stringSqlQuery.append("             + case when nvl(r443_ant.saldo_principal_final_per,0) > 0 then nvl(cbr.nuevas_disposciones,0) else 0 end "); // Incremento por renovacion de seguros
		stringSqlQuery.append("    	    ,0) Monto_Cred_Dispuesto      ");
		
//		stringSqlQuery.append("    , round(case when ope.id_propietario = 1 then nvl(ria.exigible,0) else 0 end,0) Monto_Pag_Exig ");
		stringSqlQuery.append("    , round(case when ope.id_propietario = 1 then nvl(tes.t0_exigible_mas_pendiente,0) else 0 end,0) Monto_Pag_Exig ");
		
		stringSqlQuery.append("    , round(case when ope.id_propietario = 1 then case when nvl(cbr.cobro_principal,0) <= 0 then (nvl(cbr.cobro_principal,0)*-1) else 0 end + nvl(sdo.interes_cobrado,0) else case when ope.fecha_activacion < vfpc.Fecha_inicio then  nvl(r443_ant.saldo_principal_final_per,0) else 0 end  end,0) Monto_Efec_Pagado  ");
		stringSqlQuery.append("    , round(case when ope.id_propietario = 1 then nvl(sdo.interes_cobrado,0) else 0 end,0) Monto_Interes_Pagado      ");
		stringSqlQuery.append("    , 0 Monto_Comis_Deven ");
		stringSqlQuery.append("    , nvl(ria.dias_atraso,0) Num_Dias_Vdos ");
		stringSqlQuery.append("    , round(case when ope.id_propietario = 1 then case when nvl(sdo.capital,0) > 0 then nvl(sdo.capital,0) else nvl(sdo.capital,0) end  else 0 end,0) Saldo_Principal_Final_Per      ");
		stringSqlQuery.append("    , round(case when ope.id_propietario = 1 then nvl(sdo.capital,0) + nvl(sdo.interes,0) else 0 end,0) Respons_Total_Final_Per ");
		stringSqlQuery.append("    , case when ope.id_propietario = 1 then 0 else 5 end Tipo_Baja_credito ");
		stringSqlQuery.append("    , 0 Monto_Reconocido_Quebranto ");
		stringSqlQuery.append("    , 9999 Producto_Comercial ");

	}


	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    FROM (  ");
		stringSqlQuery.append("          select op.id_oper  ");
		stringSqlQuery.append("          from operaciones op  ");
		stringSqlQuery.append("          INNER JOIN prospecto_operaciones poo ON op.id_pros_oper = poo.id_pros_oper and poo.cve_status in (:carteraViva)  ");
		stringSqlQuery.append("          inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER   ");
		stringSqlQuery.append("          LEFT JOIN fisicas fis ON vcp.id_persona = fis.id_persona and vcp.tp = 1  ");
		stringSqlQuery.append("          left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo   ");
		stringSqlQuery.append("          where op.id_propietario = :idPropietario and op.id_tipo_cartera = :tipoCartera and trunc(op.fecha_activacion) <= cpc.fecha_fin  ");
		stringSqlQuery.append("          union   ");
		stringSqlQuery.append("          select r443.id_oper  ");
		stringSqlQuery.append("          from fmatf_t_443 r443  ");
		stringSqlQuery.append("          where r443.id_periodo = :periodo - 1 and r443.respons_total_final_per > 0  ");
		stringSqlQuery.append("          and r443.id_propietario = :idPropietario  ");
		stringSqlQuery.append("    ) u  ");
		stringSqlQuery.append("    inner join operaciones ope on u.id_oper = ope.id_oper  ");
		stringSqlQuery.append("    inner join vw_clientes_prospecto vcp on ope.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("    inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo ");
		stringSqlQuery.append("    inner join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("    inner join vw_pros_accesorios_financiados vpaf on ope.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append("    inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("    inner join condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion ");
		stringSqlQuery.append("    left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("    left join ( ");
		stringSqlQuery.append("              select ac.id_oper ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital  ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes  ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision  ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) and ct.id_proceso = 1 then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital_inicial  ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) and co.id_periodo = :periodo and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) capital_cobrado  ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000) and co.id_periodo = :periodo  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) interes_cobrado  ");
		stringSqlQuery.append("              from contabilidad co  ");
		stringSqlQuery.append("              inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad     ");
		stringSqlQuery.append("              inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario = :idPropietario ");
		stringSqlQuery.append("              inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion  ");
		stringSqlQuery.append("              where ac.id_cuenta in (14080200,14080201,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100)   ");
		stringSqlQuery.append("              and co.id_periodo <= :periodo  ");
		stringSqlQuery.append("              group by ac.id_oper ");
		stringSqlQuery.append("    ) sdo on u.id_oper = sdo.id_oper  ");
		stringSqlQuery.append("left outer join ( ");
		
		stringSqlQuery.append("     SELECT a.id_oper ");
		stringSqlQuery.append("         ,  min(case when  MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) > 0 and NVL(cobros_a.importe,0) < NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0) ");
		stringSqlQuery.append("                    then a.fecha_fin +1 ");
		stringSqlQuery.append("                    else null end) vencimiento_ria ");
		stringSqlQuery.append("         , max(case when  MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) > 0 and NVL(cobros_a.importe,0) < NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0) ");
		stringSqlQuery.append("                    then vfpc.Fecha_fin - a.fecha_fin ");
		stringSqlQuery.append("                    else 0 end) dias_atraso ");
		stringSqlQuery.append("         , sum(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0) - case when cobros_a.ultima_fecha_cobro < vfpc.Fecha_inicio  ");
		stringSqlQuery.append("                                                                                               then NVL(cobros_a.importe,0) ");
		stringSqlQuery.append("                                                                                               else 0 end) exigible ");
		stringSqlQuery.append("      FROM amortizaciones a  ");
		stringSqlQuery.append("      left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("      LEFT OUTER JOIN (  ");
		stringSqlQuery.append("          SELECT ca.id_oper ");
		stringSqlQuery.append("              ,ca.numero_recibo ");
		stringSqlQuery.append("              , max(c.fecha_cobro) ultima_fecha_cobro ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");
		stringSqlQuery.append("              ,SUM(NVL(ca.interes,0)) cobro_amort_interes ");
		stringSqlQuery.append("              ,SUM(NVL(ca.iva,0)) cobro_amort_iva ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");
		stringSqlQuery.append("          FROM cobros_amortizacion ca ");		
		stringSqlQuery.append("          inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("          inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("          GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("      ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo  ");
		stringSqlQuery.append("      where a.fecha_fin + 1 <= vfpc.Fecha_inicio ");
		stringSqlQuery.append("      group by a.id_oper ");
		
		stringSqlQuery.append(") ria on ope.id_oper = ria.id_oper ");
		stringSqlQuery.append("left join fmatf_t_443 r443_ant on ope.id_oper = r443_ant.id_oper and r443_ant.id_periodo = :periodo - 1  ");
		stringSqlQuery.append("left join (  ");		
		stringSqlQuery.append("     select tot.contrato  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.voluntad_pago else 0 end) t1_vol_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pendiente else 0 end) t1_pendiente  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) t0_exigible  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) t0_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) t0_vol_pago  ");
		stringSqlQuery.append("     , max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) t0_pendiente  ");
		stringSqlQuery.append("      from (  ");		
		stringSqlQuery.append("           select t.contrato , t.periodo , t.exigible_mes , t.monto_exigible monto_exigible_acumulado  ");
		stringSqlQuery.append("           , t.pago , t.monto_exigible - t.pago pendiente  ");
		stringSqlQuery.append("           , ROUND(CASE WHEN t.monto_exigible = 0 THEN 1  ELSE t.pago / t.monto_exigible END,2) voluntad_pago  ");
		stringSqlQuery.append("           from (  ");
		stringSqlQuery.append("                select ov.contrato , ov.periodo , nvl(exg.mensualidad,0)  exigible_mes  ");
		stringSqlQuery.append("                , nvl(cbr.pago,0) pago  ");
		stringSqlQuery.append("                , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible  ");
		stringSqlQuery.append("                from  (  ");
		stringSqlQuery.append("                      select v.periodo, op.id_oper, op.contrato  ");
		stringSqlQuery.append("                      from (  ");
		stringSqlQuery.append("                           select o.id_oper, to_number(o.numero_contrato) contrato  ");
		stringSqlQuery.append("                           from operaciones o  ");
		stringSqlQuery.append("                           inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("                           inner join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER");
		stringSqlQuery.append("                           where o.id_propietario in (:idPropietario) ");
		stringSqlQuery.append("						      and o.id_tipo_cartera in (:tipoCartera) ");		
		stringSqlQuery.append("                           ) op , ( select v.ID_PERIODO, v.PERIODO  ");
		stringSqlQuery.append("                                   from vw_fecha_periodo_conta v  ");
		stringSqlQuery.append("                                   union  ");
		stringSqlQuery.append("                                   select 0 ID_PERIODO , '200806' periodo  ");
		stringSqlQuery.append("                                   from cat_periodos_contables cpc  ");
		stringSqlQuery.append("                                   where cpc.id_periodo = 1  ) v  ");
		stringSqlQuery.append("                 ) ov left outer join (  ");
		stringSqlQuery.append("                      select a.id_oper  ");
		stringSqlQuery.append("                      , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo  ");
		stringSqlQuery.append("                      , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva else 0 end) mensualidad  ");
		stringSqlQuery.append("                      from  amortizaciones a  ");
		stringSqlQuery.append("                      group by a.id_oper ");
		stringSqlQuery.append("                      , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')  ");
		stringSqlQuery.append("                 ) exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo  ");
		stringSqlQuery.append("                 left join (  ");
		stringSqlQuery.append("                      select ant.id_oper  ");
		stringSqlQuery.append("                      , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo  ");
		stringSqlQuery.append("                      , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago  ");
		stringSqlQuery.append("                      from (  ");
		stringSqlQuery.append("                                 select ca.id_oper ");
		stringSqlQuery.append("                                 , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1) ");
		stringSqlQuery.append("                                                 else  ");
		stringSqlQuery.append("                                                      case when c.fecha_cobro > a.fecha_fin ");
		stringSqlQuery.append("                                                           then add_months(c.fecha_cobro,-1) ");
		stringSqlQuery.append("                                                           else c.fecha_cobro ");
		stringSqlQuery.append("                                                      end  ");
		stringSqlQuery.append("                                                 end)  mes_aplicacion  ");
		stringSqlQuery.append("                                 , c.fecha_cobro                 ");
		stringSqlQuery.append("                                 , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro  ");
		stringSqlQuery.append("                                 , nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0) cobro_disperso  ");
		stringSqlQuery.append("                                 from cobros_amortizacion ca  ");
		stringSqlQuery.append("                                 inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("                                 inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("                                 left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("                                 inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= cpc.fecha_fin ");
		stringSqlQuery.append("                                 order by c.fecha_cobro desc ");
		stringSqlQuery.append("                       ) ant  ");
		stringSqlQuery.append("                       group by ant.id_oper  ");
		stringSqlQuery.append("                       , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm')  ");
		stringSqlQuery.append("                  ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo ");
		stringSqlQuery.append("               ) t  ");
		stringSqlQuery.append("         ) tot  ");
		stringSqlQuery.append("         left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo - 1   ");
		stringSqlQuery.append("         group by tot.contrato  ");
		stringSqlQuery.append(") tes on to_number(ope.numero_contrato) = tes.contrato ");
//		stringSqlQuery.append("ORDER BY ope.fecha_activacion  ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}	
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", idPeriodo);
		query.setParameter("idPropietario", Propietario.FINANMADRID.getId());
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		query.setParameter("tipoCartera", TipoCartera.COMERCIAL.getId());
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte443.class);

	}
}
