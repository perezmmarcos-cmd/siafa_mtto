package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.model.nopersistente.credito.SqlSeparacionCobranza;
import finanmadrid.persistencia.filters.SqlFilter;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class BaseCobranzaCIBANCOSExtraSqlFilter extends SqlFilter {
	
	private Long periodo;
	
	public BaseCobranzaCIBANCOSExtraSqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("     select op.id_oper   ");
		  stringSqlQuery.append("     , ctc.descripcion tipo_cartera   ");
		  stringSqlQuery.append("     , to_number(op.numero_contrato) contrato   ");
		  stringSqlQuery.append("     , op.fecha_activacion   ");
		  stringSqlQuery.append("     , cso.descripcion estatus   ");
		  stringSqlQuery.append("     , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente    ");
		  stringSqlQuery.append("     , vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end) numero_cliente    ");
		  stringSqlQuery.append("     , case when trunc(op.fecha_activacion) <= to_date('19012017','ddmmrrrr') then nvl(sc.saldo_capital,0) + (nvl(coma.pendiente,0)* (1+ci.valor)) else  nvl(scd.saldo_capital,0) end  saldo_capital   ");
		  stringSqlQuery.append("     , nvl(cnt.incremento,0) incremento   ");
		  stringSqlQuery.append("     , nvl(si.interes_dev,0) interes_dev   ");
		  stringSqlQuery.append("     , nvl(si.interes_dev_hasta90dias,0) interes_dev_hasta90dias   ");
		  stringSqlQuery.append("     , nvl(si.iva_dev,0) iva_dev   ");
		  stringSqlQuery.append("     , nvl(si.iva_dev_hasta90dias,0) iva_dev_hasta90dias   ");
		  stringSqlQuery.append("     , nvl(cnt.prov_interes,0) prov_interes   ");
		  stringSqlQuery.append("     , nvl(cnt.capital,0) capital   ");
		  stringSqlQuery.append("     , nvl(cnt.comision,0) comision   ");
		  stringSqlQuery.append("     , nvl(cnt.interes,0) interes   ");
		  stringSqlQuery.append("     , nvl(cnt.IVA,0) IVA   ");
		  stringSqlQuery.append("     , nvl(cnt.com_provision,0) + nvl(cnt.com_provision_iva,0) comision_prov_mas_iva   ");
		  stringSqlQuery.append("     , nvl(cbrAnt.capital,0) capital_anticipado   ");
		  stringSqlQuery.append("     , nvl(cbrAnt.comision,0) comision_anticipada   ");
		  stringSqlQuery.append("     , nvl(cbrAnt.interes,0) interes_anticipado   ");
		  stringSqlQuery.append("     , nvl(cbrAnt.iva,0) iva_anticipado   ");
		  
		  stringSqlQuery.append("     , nvl(cbrAnt.comision_interes_conta, 0) comi_int_anticipado   ");
		  stringSqlQuery.append("     , nvl(cbrAnt.iva_comi_int_anticipado, 0) iva_comi_int_anticipado   ");
		  stringSqlQuery.append("     , nvl(cnt.comision_interes_cconta, 0) comision_interes_cconta   ");
		  stringSqlQuery.append("     , nvl(cnt.iva_comi_int_cantic, 0)  iva_comi_int_cconta   ");
		  
		  stringSqlQuery.append("     ,nvl(scd.Comision_total + scd.iva_Comision_total,0) - nvl(Comision_cobrado + "
		  		+ "iva_Comision_cobrado,0) comision_aper_pendiente_am   ");
		  stringSqlQuery.append("     ,nvl(sc.saldo_capital, 0) saldo_capital_plus_com   ");
		  
		  
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("     from operaciones op   ");
		  stringSqlQuery.append("     inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  
		  stringSqlQuery.append("     left join (   ");
		  stringSqlQuery.append("           select ac.id_oper    ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta in (13120200,13533200) and ct.id_proceso in (14) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) incremento   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta in (51400000) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) capital   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta in (14010309) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) comision   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000,13720500,51470000,13720600,13720700,13720800)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) interes   ");
		  stringSqlQuery.append("           , sum(nvl(case when (ac.id_cuenta in (14030002,14030100,14030200,14040200,14080206,14080205,14080207,14080208,24030810) or (ac.id_cuenta in (24030806) and ac.id_transaccion = 225) )  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) IVA   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta in (24030806) and ac.id_transaccion <> 225 and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) c_24030806   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta in (51420000,51460000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) c_51420000   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_pendiente   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta = 14080201 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_pendiente_iva   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta = 53050002 and ac.id_transaccion in (114,214) and c.id_periodo = :periodo then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_provision   ");
		  stringSqlQuery.append("           , sum(nvl(case when ac.id_cuenta = 24030702 and ac.id_transaccion in (114,214) and c.id_periodo = :periodo then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_provision_iva   ");
		  
		  stringSqlQuery.append("           , sum(nvl(case when (ac.id_cuenta in (13720600,13720500,13720700,13720800)) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else  ac.importe end else  0 end, 0)) comision_interes_cconta   ");
		  stringSqlQuery.append("           , sum(nvl(case when (ac.id_cuenta in (14080205,14080206,14080207,14080208)) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then  ac.importe * -1 else ac.importe end else 0 end, 0)) iva_comi_int_cantic   ");
		  
		  stringSqlQuery.append("           from asientos_contables ac   ");
		  stringSqlQuery.append("           inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("           inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo   ");
		  stringSqlQuery.append("           inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2,7,14)   ");
		  stringSqlQuery.append("           where ac.id_cuenta in (51400000,14010309,13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200,24030806,51420000,51460000,14080200,14080201,53050002,  ");
		  stringSqlQuery.append("           24030702,13720600,13720500,14080205,14080206,13720700,13720800,51470000,14080207,14080208,24030810)    ");
		  stringSqlQuery.append("           group by ac.id_oper    ");
		  stringSqlQuery.append("     ) cnt on op.id_oper = cnt.id_oper   ");
		  stringSqlQuery.append("     left join cat_status_operacion cso on po.cve_status = cso.cve_status   ");
		  stringSqlQuery.append("     left join fmatf_t_cat_tipos_cartera ctc on op.id_tipo_cartera = ctc.id_tipo_cartera   ");
		  stringSqlQuery.append("     left join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER   ");
		  stringSqlQuery.append("     left join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper   ");
		  stringSqlQuery.append("     left join COTIZACIONES cot ON vpvc.id_cotizacion  = cot.ID_COTIZACION    ");
		  stringSqlQuery.append("     left join cat_iva ci on cot.cve_iva = ci.cve_iva    ");
		  stringSqlQuery.append("     left join (   ");
		  stringSqlQuery.append("           select a.id_oper    ");
		  stringSqlQuery.append("           , sum(nvl(a.amortizacion,0)  + nvl(a.extra,0))  - sum(nvl(cobros_a.capital,0)) saldo_capital    ");
		  stringSqlQuery.append("           from amortizaciones a    ");
		  stringSqlQuery.append("           inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("           inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("           left join (    ");
		  stringSqlQuery.append("                     select ca.id_oper, ca.numero_recibo    ");
		  stringSqlQuery.append("                     , sum(ca.amortizacion) capital    ");
		  stringSqlQuery.append("                     , sum(ca.interes) interes    ");
		  stringSqlQuery.append("                     , sum(ca.iva) iva    ");
		  stringSqlQuery.append("                     from cobros_amortizacion ca    ");
		  stringSqlQuery.append("                     inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("                     inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                     inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro    ");
		  stringSqlQuery.append("                     inner join cobros c on dc.id_cobro = c.id_cobro    ");
		  stringSqlQuery.append("                     group by ca.id_oper, ca.numero_recibo    ");
		  stringSqlQuery.append("            ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo    ");
		  stringSqlQuery.append("            where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)    ");
		  stringSqlQuery.append("            group by a.id_oper            ");
		  stringSqlQuery.append("     ) sc on op.id_oper = sc.id_oper    ");
		  stringSqlQuery.append("     left join (   ");
		  stringSqlQuery.append("        Select Ad.Id_Oper         ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio not in (4,5) then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) saldo_capital         ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio not in (4,5) and op.id_estatus_cartera = 1 and ad.fecha_fin <= vfpc.fecha_inicio then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) Capital_vigente_exigible   ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio not in (4,5) and op.id_estatus_cartera = 1 and ad.fecha_fin > vfpc.fecha_inicio then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) Capital_vigente_no_exigible   ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio not in (4,5) and op.id_estatus_cartera = 2 and ad.fecha_fin <= vfpc.fecha_inicio then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) Capital_vencido_exigible   ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio not in (4,5) and op.id_estatus_cartera = 2 and ad.fecha_fin > vfpc.fecha_inicio then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) Capital_vencido_no_exigible               ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio = 4 then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0)  else 0 end) Comision_total   ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio = 5 then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0)  else 0 end) iva_Comision_total         ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio = 4 and ad.fecha_fin <= vfpc.fecha_fin then nvl(Cad.Capital,0) else 0 end) Comision_cobrado   ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio = 5 and ad.fecha_fin <= vfpc.fecha_fin then  nvl(Cad.Capital,0) else 0 end) iva_Comision_cobrado   ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio = 4 and ad.fecha_fin <= vfpc.fecha_fin then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) Comision_x_cobrar   ");
		  stringSqlQuery.append("           , Sum(case when Ad.Id_Accesorio = 5 and ad.fecha_fin <= vfpc.fecha_fin then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) iva_Comision_x_cobrar   ");
		  stringSqlQuery.append("           From Fmatf_T_Amortizaciones_Detalle Ad   ");
		  stringSqlQuery.append("           inner join operaciones op on ad.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("           inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,9,18,21,31)   ");
		  stringSqlQuery.append("           Left Join (         ");
		  stringSqlQuery.append("               Select C.Id_Oper, C.Numero_Recibo, C.Id_Accesorio   ");
		  stringSqlQuery.append("               , Sum(C.Capital) Capital   ");
		  stringSqlQuery.append("               , Sum(C.Interes) Interes   ");
		  stringSqlQuery.append("               , Sum(C.Iva) Iva   ");
		  stringSqlQuery.append("               From Fmatf_T_Cobro_Amortiza_Detalle C   ");
		  stringSqlQuery.append("               inner join operaciones op on c.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("               inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,9,18,21,31)   ");
		  stringSqlQuery.append("               group by C.Id_Oper, C.Numero_Recibo, C.Id_Accesorio             ");
		  stringSqlQuery.append("           ) cad On Ad.Id_Oper = Cad.Id_Oper And Ad.Numero_Recibo = Cad.Numero_Recibo And Ad.Id_Accesorio = Cad.Id_Accesorio         ");
		  stringSqlQuery.append("           left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo   ");
		  stringSqlQuery.append("           Group By Ad.Id_Oper    ");
		  stringSqlQuery.append("     ) scd on op.id_oper = scd.id_oper    ");
		  stringSqlQuery.append("     left join (    ");
		  
		  stringSqlQuery.append("           select a.id_oper   ");
		  stringSqlQuery.append("           , sum(case when a.fecha_fin+1 <= add_months(ria.fecha_exigibilidad,+3) then nvl(a.interes,0) - nvl(cobros_a.interes,0) else 0 end ) interes_dev_hasta90dias    ");
		  stringSqlQuery.append("           , sum(nvl(a.interes,0) - nvl(cobros_a.interes,0) ) interes_dev   ");
		  stringSqlQuery.append("           , sum(case when a.fecha_fin+1 <= add_months(ria.fecha_exigibilidad,+3) then nvl(a.iva,0) - nvl(cobros_a.iva,0) else 0 end ) iva_dev_hasta90dias    ");
		  stringSqlQuery.append("           , sum(nvl(a.iva,0) - nvl(cobros_a.iva,0) ) iva_dev   ");
		  stringSqlQuery.append("           from amortizaciones a    ");
		  stringSqlQuery.append("           inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("           inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("           left join (    ");
		  stringSqlQuery.append("                select ca.id_oper, ca.numero_recibo    ");
		  stringSqlQuery.append("                , sum(ca.amortizacion) capital    ");
		  stringSqlQuery.append("                , sum(ca.interes) interes    ");
		  stringSqlQuery.append("                , sum(ca.iva) iva    ");
		  stringSqlQuery.append("                from cobros_amortizacion ca    ");
		  stringSqlQuery.append("                inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("                inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro    ");
		  stringSqlQuery.append("                inner join cobros c on dc.id_cobro = c.id_cobro    ");
		  stringSqlQuery.append("                group by ca.id_oper, ca.numero_recibo    ");
		  stringSqlQuery.append("           ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo    ");
		  stringSqlQuery.append("           left join (    ");
		  stringSqlQuery.append("                select a.id_oper    ");
		  stringSqlQuery.append("                , min(a.numero_recibo) numero               ");
		  stringSqlQuery.append("                , min(a.fecha_fin + 1) fecha_exigibilidad    ");
		  stringSqlQuery.append("                from  amortizaciones a    ");
		  stringSqlQuery.append("                inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("                inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                left join (    ");
		  stringSqlQuery.append("                     select ca.id_oper, ca.numero_recibo    ");
		  stringSqlQuery.append("                     , sum(ca.amortizacion) capital    ");
		  stringSqlQuery.append("                     , sum(ca.interes) interes           ");
		  stringSqlQuery.append("                     , sum(ca.iva) iva    ");
		  stringSqlQuery.append("                     from cobros_amortizacion ca    ");
		  stringSqlQuery.append("                     inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("                     inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                     inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro    ");
		  stringSqlQuery.append("                     inner join cobros c on dc.id_cobro = c.id_cobro    ");
		  stringSqlQuery.append("                     group by ca.id_oper, ca.numero_recibo     ");
		  stringSqlQuery.append("                ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo    ");
		  stringSqlQuery.append("                where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)   ");
		  stringSqlQuery.append("                group by a.id_oper    ");
		  stringSqlQuery.append("           ) ria on a.id_oper = ria.id_oper    ");
		  stringSqlQuery.append("           left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo   ");
		  stringSqlQuery.append("           where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)          ");
		  stringSqlQuery.append("           and trunc(a.fecha_fin) < vfpc.fecha_fin + 1   ");
		  stringSqlQuery.append("           group by a.id_oper   ");
		  stringSqlQuery.append("     ) si  on op.id_oper = si.id_oper   ");
		  stringSqlQuery.append("     left join (   ");
		  stringSqlQuery.append("          select op.id_oper, a.id_periodo   ");
		  stringSqlQuery.append("           , nvl(a.apertura,0) apertura   ");
		  stringSqlQuery.append("           , nvl(a.provision,0) provision   ");
		  stringSqlQuery.append("           , sum(nvl(a.apertura,0) + nvl(a.provision,0)) over (partition by a.id_oper order by a.id_periodo rows unbounded preceding) pendiente   ");
		  stringSqlQuery.append("           from operaciones op    ");
		  stringSqlQuery.append("           inner join (   ");
		  stringSqlQuery.append("               select ac.id_oper     ");
		  stringSqlQuery.append("                 , co.ID_PERIODO                                               ");
		  stringSqlQuery.append("                 , nvl(sum(case when ac.id_cuenta in (14080200) and ac.id_transaccion in (100) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end),0)  apertura    ");
		  stringSqlQuery.append("                 , nvl(sum(case when ac.id_cuenta in (53050002) then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end),0)  provision   ");
		  stringSqlQuery.append("               from contabilidad co    ");
		  stringSqlQuery.append("               inner join asientos_contables ac on ac.id_contabilidad = co.id_contabilidad       ");
		  stringSqlQuery.append("               inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("               inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("               where ac.id_cuenta in (53050002,14080200)              ");
		  stringSqlQuery.append("               group by co.id_periodo, ac.id_oper   ");
		  stringSqlQuery.append("               union all    ");
		  stringSqlQuery.append("               select sid.id_oper    ");
		  stringSqlQuery.append("                 , 0 id_periodo   ");
		  stringSqlQuery.append("                 , nvl(sid.c_14080200,0) apertura    ");
		  stringSqlQuery.append("                 , nvl(sid.c_53050002,0) provision    ");
		  stringSqlQuery.append("               from saldos_iniciales_diciembre sid       ");
		  stringSqlQuery.append("               inner join operaciones op on sid.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("               inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)             ");
		  stringSqlQuery.append("           ) a on a.id_oper = op.id_oper    ");
		  stringSqlQuery.append("     ) coma on op.id_oper = coma.id_oper and coma.id_periodo = :periodo   ");
		  stringSqlQuery.append("     left join (   ");
		  stringSqlQuery.append("           select op.id_oper                        ");
		  stringSqlQuery.append("           , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(conta.capital,0) else 0 end)   ");
		  stringSqlQuery.append("           + sum(case when (trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and ((a.interes > 0 and ria.fecha_fin is null) or a.interes <= 0)) and ((ria.fecha_fin is null and atc.fecha_fin is not null) or ria.fecha_fin > vfpc.Fecha_fin) then nvl(conta.capital,0) else 0 end) capital   ");
		  stringSqlQuery.append("           , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(conta.comision,0) else 0 end)   ");
		  stringSqlQuery.append("           + sum(case when (trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and ((a.interes > 0 and ria.fecha_fin is null) or a.interes <= 0)) and ((ria.fecha_fin is null and atc.fecha_fin is not null) or ria.fecha_fin > vfpc.Fecha_fin) then nvl(conta.comision,0) else 0 end) comision       ");
		  stringSqlQuery.append("           , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(conta.interes,0) else 0 end)   ");
		  stringSqlQuery.append("           + sum(case when trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(conta.interes,0) else 0 end) interes   ");
		  stringSqlQuery.append("           , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(conta.iva,0) else 0 end)   ");
		  stringSqlQuery.append("           + sum(case when trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(conta.iva,0) else 0 end) iva    ");
		  stringSqlQuery.append("           , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin, -1) then nvl(conta.comision_interes_conta, 0) else 0 end)   ");
		  stringSqlQuery.append("           + sum(case when trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin, -1) then nvl(conta.comision_interes_conta, 0) else 0 end) comision_interes_conta   ");
		  
		  
		  stringSqlQuery.append("           , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin, -1) then nvl(conta.iva_comi_int_anticipado, 0) else 0  end)   ");
		  stringSqlQuery.append("           + sum(case when trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin, -1) then nvl(conta.iva_comi_int_anticipado, 0) else 0 end) iva_comi_int_anticipado   ");
		  
		  stringSqlQuery.append("           from operaciones op    ");
		  stringSqlQuery.append("           inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("           left join (   ");
		  stringSqlQuery.append("                   select ac.id_oper, ac.numero_recibo, ac.referencia,c.fecha_contable   ");
		  stringSqlQuery.append("                   , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300)  then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital   ");
		  stringSqlQuery.append("                   , sum(nvl(case when ac.id_cuenta in (14010309) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) comision   ");
		  stringSqlQuery.append("                   , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000,13720500,13720600,13720700,13720800)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes  ");
		  stringSqlQuery.append("                   , sum(nvl(case when (ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030806) and ac.id_transaccion = 225) )and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) IVA   ");
		  stringSqlQuery.append("                   , sum(nvl(case when (ac.id_cuenta in (13720500,13720600,13720700,13720800) or (ac.id_cuenta in (24030806) and ac.id_transaccion = 225)) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then  ac.importe * -1 else ac.importe end else 0 end, 0)) comision_interes_conta   ");
		  
		  stringSqlQuery.append("                   , sum(nvl(case when (ac.id_cuenta in (14080205,14080206,14080207,14080208)) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) iva_comi_int_anticipado  ");
		  
		  stringSqlQuery.append("                   from asientos_contables ac    ");
		  stringSqlQuery.append("                   inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario between 43 and 44                 ");
		  stringSqlQuery.append("                   inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                   inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo   ");
		  stringSqlQuery.append("                   inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 2   ");
		  stringSqlQuery.append("                   where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030806,14010309,13720500,13720600,13720700,13720800,14080205,14080206,14080207,14080208)   ");
		  stringSqlQuery.append("                   group by ac.id_oper, ac.numero_recibo, ac.referencia,c.fecha_contable   ");
		  stringSqlQuery.append("           ) conta on op.id_oper = conta.id_oper    ");
		  stringSqlQuery.append("           left outer join det_cobros dc on conta.referencia = dc.id_det_cobro   ");
		  stringSqlQuery.append("           left outer join cobros co on dc.id_cobro = co.id_cobro   ");
		  stringSqlQuery.append("           left outer join amortizaciones a on conta.id_oper = a.id_oper and conta.numero_recibo = a.numero_recibo   ");
		  stringSqlQuery.append("           left outer join (   ");
		  stringSqlQuery.append("                 select a.id_oper   ");
		  stringSqlQuery.append("                 , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 then a.fecha_fin else null end) fecha_fin   ");
		  stringSqlQuery.append("                 from amortizaciones a    ");
		  stringSqlQuery.append("                 inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("                 left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo   ");
		  stringSqlQuery.append("                 group by a.id_oper   ");
		  stringSqlQuery.append("           ) atc on op.id_oper = atc.id_oper    ");
		  stringSqlQuery.append("           left outer join (    ");
		  stringSqlQuery.append("                SELECT a.id_oper    ");
		  stringSqlQuery.append("                , min(a.fecha_fin) fecha_fin    ");
		  stringSqlQuery.append("                 FROM amortizaciones a    ");
		  stringSqlQuery.append("                 inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario between 43 and 44               ");
		  stringSqlQuery.append("                 inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                 LEFT OUTER JOIN (    ");
		  stringSqlQuery.append("                     SELECT ca.id_oper    ");
		  stringSqlQuery.append("                         ,ca.numero_recibo    ");
		  stringSqlQuery.append("                         , max(co.fecha_cobro) ultima_fecha_cobro    ");
		  stringSqlQuery.append("                         ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital    ");
		  stringSqlQuery.append("                         ,SUM(NVL(ca.interes,0)) cobro_amort_interes    ");
		  stringSqlQuery.append("                         ,SUM(NVL(ca.iva,0)) cobro_amort_iva    ");
		  stringSqlQuery.append("                         ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe    ");
		  stringSqlQuery.append("                     FROM cobros_amortizacion ca    ");
		  stringSqlQuery.append("                     inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario between 43 and 44   ");
		  stringSqlQuery.append("                     inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                     inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro    ");
		  stringSqlQuery.append("                     left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo   ");
		  stringSqlQuery.append("                     inner join cobros co on dc.id_cobro = co.id_cobro and co.fecha_cobro <= vfpc.Fecha_fin   ");
		  stringSqlQuery.append("                     GROUP BY ca.id_oper, ca.numero_recibo    ");
		  stringSqlQuery.append("                 ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo    ");
		  stringSqlQuery.append("                 where NVL(cobros_a.importe,0) <= 0    ");
		  stringSqlQuery.append("                 group by a.id_oper        ");
		  stringSqlQuery.append("           ) ria on op.id_oper = ria.id_oper   ");
		  stringSqlQuery.append("           left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo   ");
		  stringSqlQuery.append("           where op.id_propietario between 43 and 44    ");
		  stringSqlQuery.append("           group by op.id_oper   ");
		  stringSqlQuery.append("     ) cbrAnt on op.id_oper = cbrAnt.id_oper   ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("     where op.id_propietario between 43 and 44    ");
		  stringSqlQuery.append("      and    ");
		  stringSqlQuery.append("     ( nvl(sc.saldo_capital,0) > 0    ");
		  stringSqlQuery.append("       or cnt.prov_interes <> 0   ");
		  stringSqlQuery.append("       or cnt.capital <> 0   ");
		  stringSqlQuery.append("       or cnt.interes <> 0   ");
		  stringSqlQuery.append("       or cnt.IVA <> 0   ");
		  stringSqlQuery.append("       or cnt.c_24030806 <> 0   ");
		  stringSqlQuery.append("       or cnt.c_51420000 <> 0   ");
		  stringSqlQuery.append("       or cnt.com_provision <> 0   ");
		  stringSqlQuery.append("       or cnt.com_provision_iva <> 0   ");
		  stringSqlQuery.append("     )   ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("     order by op.id_propietario,op.fecha_activacion   ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSeparacionCobranza.class);		
	}

}
