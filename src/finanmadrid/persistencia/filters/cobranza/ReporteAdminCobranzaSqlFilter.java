package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteAdminCobranza;

public class ReporteAdminCobranzaSqlFilter extends SqlFilter {
	
	private boolean fallidos;
	
	public ReporteAdminCobranzaSqlFilter(boolean fallidos) {
		super();
		this.fallidos = fallidos;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select   ");
		stringSqlQuery.append("  o.ID_OPER ");
		stringSqlQuery.append(", o.numero_contrato ");
		stringSqlQuery.append(", catp.descripcion propietario ");
		stringSqlQuery.append(", cats.descripcion estatus_credito ");
		stringSqlQuery.append(", vwc.nombre||' '||vwc.paterno||' '||vwc.materno nombre_cliente ");
		stringSqlQuery.append(", pro.rfc rfc_cliente ");
		stringSqlQuery.append(", EJECUTIVO.nombre||' '||EJECUTIVO.paterno||' '||EJECUTIVO.materno NOMBRE_EJECUTIVO ");
		stringSqlQuery.append(", AGENCIA.nombre nombre_agencia ");
		stringSqlQuery.append(", catm.descripcion    auto_garantia ");
		stringSqlQuery.append(", catmm.descripcion   sub_marca_version ");
		stringSqlQuery.append(", ve.anio             modelo ");
		stringSqlQuery.append(", co.valor_vehiculo   valor_garantia ");
		stringSqlQuery.append(", vwt.NOMBRE tipo_plan ");
		stringSqlQuery.append(", co.plazo  ");
		stringSqlQuery.append(", to_char(cott.tasa_base, '99.99') || '%'    tasa_interes ");
		stringSqlQuery.append(", nvl(vw_monto.monto,0.0) total_a_financiar ");
		stringSqlQuery.append(", ACC_FINAN.Comision_Apertura  ");
		stringSqlQuery.append(", to_char(o.fecha_activacion,'dd/mm/yyyy') fecha_inicio  ");
		stringSqlQuery.append(", FECHA.fecha_fin  FECHA_TERMINO  ");
		stringSqlQuery.append(", SALDOS.saldo_insoluto ");
		stringSqlQuery.append(", SALDOS.fecha_sig_pago  ");
		stringSqlQuery.append(", SALDOS.monto_sig_pago  ");
		stringSqlQuery.append(", SALDOS.total_vencido  ");
		stringSqlQuery.append(", SALDOS.moratorios  ");
		stringSqlQuery.append(", SALDOS.dias_de_impago  ");
		stringSqlQuery.append(", SALDOS.int_devengado_mes         ");
		stringSqlQuery.append(", SALDOS.saldo_total_a_liquidar  ");
		stringSqlQuery.append(", ac.fecha            fecha_ult_gestion  ");
		stringSqlQuery.append(", catr.descripcion    resultado_gestion  ");
		stringSqlQuery.append(", TEL.casa telefono_casa  ");
		stringSqlQuery.append(", TEL.OFICINA telefono_oficina  ");
		stringSqlQuery.append(", TEL.CELULAR telefono_celular  ");
		stringSqlQuery.append(", TEL.NEXTEL telefono_nextel   ");
		stringSqlQuery.append(", TEL.OTROS telefono_otros   ");
		stringSqlQuery.append(", titular.correo ");
		stringSqlQuery.append(", MULTIVA.NO_CREDITO  ");
		stringSqlQuery.append(", MULTIVA.ESTATUS  ");
		stringSqlQuery.append(", MULTIVA.TASA_DE_INTERES  ");
		stringSqlQuery.append(", MULTIVA.CAPITAL_VIGENTE  ");
		stringSqlQuery.append(", MULTIVA.INTERES_VIGENTE  ");
		stringSqlQuery.append(", MULTIVA.IVA_VIGENTE  ");
		stringSqlQuery.append(", MULTIVA.CAPITAL_VENCIDO  ");
		stringSqlQuery.append(", MULTIVA.INTERES_VENCIDO  ");
		stringSqlQuery.append(", MULTIVA.IVA_VENCIDO  ");
		stringSqlQuery.append(", MULTIVA.MORATORIOS MORATORIOS_1  ");
		stringSqlQuery.append(", MULTIVA.IVA_MORATORIO  ");
		stringSqlQuery.append(", MULTIVA.capital_1_30  ");
		stringSqlQuery.append(", MULTIVA.interes_1_30  ");
		stringSqlQuery.append(", MULTIVA.iva_1_30  ");
		stringSqlQuery.append(", MULTIVA.capital_31_60  ");
		stringSqlQuery.append(", MULTIVA.interes_31_60  ");
		stringSqlQuery.append(", MULTIVA.iva_31_60  ");
		stringSqlQuery.append(", MULTIVA.capital_61_90  ");
		stringSqlQuery.append(", MULTIVA.interes_61_90  ");
		stringSqlQuery.append(", MULTIVA.iva_61_90  ");
		stringSqlQuery.append(", MULTIVA.capital_91_120  ");
		stringSqlQuery.append(", MULTIVA.interes_91_120  ");
		stringSqlQuery.append(", MULTIVA.iva_91_120  ");
		stringSqlQuery.append(", MULTIVA.capital_121_150  ");
		stringSqlQuery.append(", MULTIVA.interes_121_150  ");
		stringSqlQuery.append(", MULTIVA.iva_121_150  ");
		stringSqlQuery.append(", MULTIVA.capital_151_180  ");
		stringSqlQuery.append(", MULTIVA.interes_151_180  ");
		stringSqlQuery.append(", MULTIVA.iva_151_180  ");
		stringSqlQuery.append(", MULTIVA.capital_181_210  ");
		stringSqlQuery.append(", MULTIVA.interes_181_210  ");
		stringSqlQuery.append(", MULTIVA.iva_181_210  ");
		stringSqlQuery.append(", MULTIVA.capital_221  ");
		stringSqlQuery.append(", MULTIVA.interes_221  ");
		stringSqlQuery.append(", MULTIVA.iva_221  ");
		stringSqlQuery.append(", MULTIVA.TOTAL  ");		
		stringSqlQuery.append(", COVID.total_vencido_covid ");		
		stringSqlQuery.append(", COVID_TOTAL.deuda_total_covid ");	
	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones o  ");
		stringSqlQuery.append("left join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append("left join fmatf_t_cat_propietario catp on o.id_propietario = catp.id_propietario  ");
		stringSqlQuery.append("left join cat_status_operacion cats on pro.cve_status = cats.cve_status  ");
		stringSqlQuery.append("left join vw_clientes_prospecto vwc on o.id_pros_oper = vwc.ID_PROS_OPER  ");
		stringSqlQuery.append("left JOIN datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel   ");
		stringSqlQuery.append("left join datos_per_niveles EJECUTIVO ON EJECUTIVO.ID_NIVEL_1 = dpn.ID_NIVEL_1 and EJECUTIVO.ID_NIVEL_2 =dpn.ID_NIVEL_2 and EJECUTIVO.ID_NIVEL_3 is null ");
		stringSqlQuery.append("left join VW_PROSPECTO_PROVEEDOR a on o.id_pros_oper =  a.id_pros_oper and a.id_opcion_accesorio = 1   ");
		stringSqlQuery.append("left join cat_proveedores AGENCIA on a.id_proveedor = AGENCIA.id_proveedor ");
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion vwp on o.id_pros_oper = vwp.id_pros_oper  ");
		stringSqlQuery.append("left join cotizaciones co on vwp.id_cotizacion = co.id_cotizacion  ");
		stringSqlQuery.append("left join condiciones_tarifa cott on co.id_condicion = cott.id_condicion  ");
		stringSqlQuery.append("left join vw_tarifas vwt on cott.cve_tarifa = vwt.CVE_TARIFA  ");
		stringSqlQuery.append("left join vehiculos ve on  vwp.id_vehiculo = ve.id_vehiculo  ");
		stringSqlQuery.append("left join cat_modelos catmm on ve.cve_modelo = catmm.cve_modelo and ve.cve_marca = catmm.cve_marca and ve.cve_ramo = catmm.cve_ramo and ve.anio = catmm.anio  ");
		stringSqlQuery.append("left join cat_marcas catm on ve.cve_marca = catm.cve_marca  ");
		
		stringSqlQuery.append(" left join(   ");
	    
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" oo.id_oper ");
		stringSqlQuery.append(" ,SUM((DEBER.comision - nvl(PAGO.comision,0.0)) + (DEBER.iva_comision - nvl(PAGO.iva_comision,0.0))) total_vencido_covid  ");
		stringSqlQuery.append(" from operaciones oo   ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" a.numero_recibo ");
		stringSqlQuery.append(" ,a.id_oper  ");
		stringSqlQuery.append(" from amortizaciones a ");
		stringSqlQuery.append(" where trunc(sysdate) >= trunc(a.fecha_fin)+1  ");
		stringSqlQuery.append(" )RECIBO on oo.id_oper = RECIBO.id_oper ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" bb.id_pros_oper   ");
		stringSqlQuery.append(" , bb.recibo   ");
		stringSqlQuery.append(" , bb.id_oper   ");
		stringSqlQuery.append("    ");
		stringSqlQuery.append(" , nvl(sum(bb.comision),0) comision   ");
		stringSqlQuery.append(" , nvl(sum(bb.iva_comision),0)  iva_comision    ");
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes bb    ");
		stringSqlQuery.append(" group by bb.id_pros_oper, bb.recibo, bb.id_oper   ");
		stringSqlQuery.append(" )PAGO on oo.id_pros_oper = PAGO.id_pros_oper and RECIBO.numero_recibo = PAGO.recibo   ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" aa.id_oper ");
		stringSqlQuery.append(" ,aa.recibo ");
		stringSqlQuery.append(" ,SUM(nvl(aa.comision,0.0)) comision ");
		stringSqlQuery.append(" ,SUM(nvl(aa.iva_comision,0.0)) iva_comision ");
		stringSqlQuery.append(" from fmatf_t_bit_comision_interes aa   ");
		stringSqlQuery.append(" group by  aa.id_oper,aa.recibo ");
		stringSqlQuery.append(" )DEBER on oo.id_oper = DEBER.id_oper and RECIBO.numero_recibo = DEBER.recibo  ");
		stringSqlQuery.append(" and (nvl(DEBER.comision,0) +nvl(DEBER.iva_comision,0)) - (nvl(PAGO.comision,0) +nvl(PAGO.iva_comision,0) )  > 1   ");
		stringSqlQuery.append(" group by oo.id_oper ");
		
		stringSqlQuery.append(" )COVID on o.id_oper = COVID.id_oper   ");
		
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" o.id_oper  ");
		stringSqlQuery.append(" ,( nvl(co.original_comision_interes,0) + nvl(co.original_comision_iva,0) ) - (PAGO.comision+PAGO.iva_comision) deuda_total_covid  ");
		stringSqlQuery.append(" from vw_pros_vehiculo_cotizacion vw  ");
		stringSqlQuery.append(" inner join operaciones o on vw.id_pros_oper =o.id_pros_oper  ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion  ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" bb.id_pros_oper     ");
		stringSqlQuery.append(" , bb.id_oper     ");
		stringSqlQuery.append(" , nvl(sum(bb.comision),0) comision     ");
		stringSqlQuery.append(" , nvl(sum(bb.iva_comision),0)  iva_comision      ");
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes bb      ");
		stringSqlQuery.append(" group by bb.id_pros_oper, bb.id_oper   ");
		stringSqlQuery.append(" )PAGO on o.id_pros_oper = PAGO.id_pros_oper   ");
		stringSqlQuery.append(" )COVID_TOTAL on o.id_oper = COVID_TOTAL.id_oper  ");
		
		
		
		
		
		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("      select vpt.id_pros_oper ");
		stringSqlQuery.append("       , max(case when tel.cve_tipo_telefono = 1 then tel.telefono else null end) casa ");
		stringSqlQuery.append("       , max(case when tel.cve_tipo_telefono = 2 then tel.telefono else null end) oficina ");
		stringSqlQuery.append("       , max(case when tel.cve_tipo_telefono = 3 then tel.telefono else null end) celular ");
		stringSqlQuery.append("       , max(case when tel.cve_tipo_telefono = 4 then tel.telefono else null end) nextel ");
		stringSqlQuery.append("       , max(case when tel.cve_tipo_telefono = 5 then tel.telefono else null end) otros ");
		stringSqlQuery.append("    	  from prospecto_operaciones po ");
		stringSqlQuery.append("       left join VW_PROSPECTOS_TELEFONO vpt on po.id_pros_oper = vpt.id_pros_oper ");		
		stringSqlQuery.append("       left join telefonos tel on vpt.id_telefono = tel.id_telefono ");
		stringSqlQuery.append("       where po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append("       group by vpt.id_pros_oper ");
		stringSqlQuery.append(") TEL on o.id_pros_oper = TEL.id_pros_oper ");
		stringSqlQuery.append("left join(  ");
		stringSqlQuery.append("    select pro.id_pros_oper ");
		stringSqlQuery.append("    , case when pro.tipo_accesorio = 4 then prof.correo  ");
		stringSqlQuery.append("           when pro.tipo_accesorio = 9 then prof.correo  ");
		stringSqlQuery.append("           else '' end correo ");
		stringSqlQuery.append("    from prospecto_operaciones po ");
		stringSqlQuery.append("    left join prospecto pro on po.id_pros_oper = pro.id_pros_oper ");				
		stringSqlQuery.append("    left join prospectos_fisicos prof on pro.id_accesorio = prof.id_pros_fisico and pro.tipo_accesorio = 4  ");
		stringSqlQuery.append("    left join prospectos_morales prom on pro.id_accesorio = prom.id_pros_moral and pro.tipo_accesorio = 9  ");
		stringSqlQuery.append("    where pro.id_rol = 1 and pro.status_activo = 'S' and pro.tipo_accesorio in (9,4) ");
		stringSqlQuery.append("    and po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append(") titular ON o.id_pros_oper = titular.id_pros_oper  ");
		stringSqlQuery.append("left join (   ");
		stringSqlQuery.append("      select aa.id_oper, max(aa.fecha_fin) fecha_fin  ");
		stringSqlQuery.append("      from amortizaciones aa  ");
		stringSqlQuery.append("      group by aa.id_oper    ");
		stringSqlQuery.append(") FECHA on o.id_oper = FECHA.id_oper  ");
		stringSqlQuery.append(" left join vw_monto_financiado vw_monto on pro.id_pros_oper = vw_monto.id_pros_oper  ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("      select vwacc.id_pros_oper, vwacc.Comision_Apertura  ");
		stringSqlQuery.append("      from prospecto_operaciones po ");
		stringSqlQuery.append("      left join vw_pros_accesorios_financiados vwacc on po.id_pros_oper = vwacc.id_pros_oper  ");
		stringSqlQuery.append("      where po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append("      group by vwacc.id_pros_oper, vwacc.Comision_Apertura  ");
		stringSqlQuery.append(") ACC_FINAN on o.id_pros_oper = ACC_FINAN.id_pros_oper  ");
		stringSqlQuery.append("left join (     ");
		stringSqlQuery.append("           SELECT  op.numero_contrato, a.id_oper  ");
		stringSqlQuery.append("           , sum(case when ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin >= last_day(trunc(sysdate))   ");
		stringSqlQuery.append("                      then ROUND(nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.cobro_amort_capital,0),2)  ");
		stringSqlQuery.append("                      else 0 end) saldo_insoluto   ");
		stringSqlQuery.append("           , max(case when a.fecha_fin = last_day(trunc(sysdate)) and a.interes > 0   ");
		stringSqlQuery.append("                      then a.fecha_fin+1   ");
		stringSqlQuery.append("                      else null end) fecha_sig_pago  ");
		stringSqlQuery.append("           , max(case when a.fecha_fin = last_day(trunc(sysdate)) and a.interes > 0   ");
		stringSqlQuery.append("                      then ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0) - NVL(cobros_a.importe,0),2)   ");
		stringSqlQuery.append("                      else 0 end) monto_sig_pago  ");
		stringSqlQuery.append("           , sum(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
		stringSqlQuery.append("                      then  ROUND(nvl(a.amortizacion,0)  + nvl(a.extra,0) + nvl(a.interes,0)+ nvl(a.iva,0) - nvl(cobros_a.importe,0) +  nvl(mora.importe,0),2)   ");
		stringSqlQuery.append("                      else 0 end) total_vencido   ");
		stringSqlQuery.append("           , sum(nvl(mora.importe,0)) moratorios              ");
		stringSqlQuery.append("           , max(case when ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) +  NVL(a.extra,0),2) and a.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
		stringSqlQuery.append("                      then trunc(sysdate) - a.fecha_fin  ");
		stringSqlQuery.append("                      else 0 end) dias_de_impago ");
		stringSqlQuery.append("           , max(case when a.fecha_fin = last_day(trunc(sysdate)) and a.interes > 0   ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("                      then ROUND(NVL(a.interes,0) * decode(EXTRACT(day FROM sysdate),EXTRACT(day FROM last_day(sysdate)),1, (EXTRACT(day FROM sysdate)/30)),2)   ");
		stringSqlQuery.append("                      else 0 end * (1+ ci.valor)) int_devengado_mes   ");
		stringSqlQuery.append("           , sum(case when ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin >= last_day(trunc(sysdate))   ");
		stringSqlQuery.append("                      then  nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.cobro_amort_capital,0)  ");
		stringSqlQuery.append("                      else 0 end)  ");
		stringSqlQuery.append("           + sum(case when ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
		stringSqlQuery.append("                      then nvl(a.amortizacion,0)  + nvl(a.extra,0) + nvl(a.interes,0)+ nvl(a.iva,0) - nvl(cobros_a.importe,0) +  nvl(mora.importe,0)  ");
		stringSqlQuery.append("                      else 0 end)   ");
		stringSqlQuery.append("           + max(case when a.fecha_fin = last_day(trunc(sysdate)) and a.interes > 0   ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("                      then NVL(a.interes,0) * decode(EXTRACT(day FROM sysdate),EXTRACT(day FROM last_day(sysdate)),1, (EXTRACT(day FROM sysdate)/30))  ");
		stringSqlQuery.append("                      else 0 end * (1+ ci.valor)) saldo_total_a_liquidar  ");
		stringSqlQuery.append("           FROM amortizaciones a ");
		stringSqlQuery.append("           left join operaciones op on a.id_oper = op.id_oper ");
		stringSqlQuery.append("           left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("           left join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper  ");
		stringSqlQuery.append("           left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion  ");
		stringSqlQuery.append("           left join cat_iva ci on cot.cve_iva = ci.cve_iva  ");
		stringSqlQuery.append("           left join (  ");
		stringSqlQuery.append("                 select p.id_oper, p.aux_1 numero_recibo,p.id_penalizacion  ");
		stringSqlQuery.append("                 , sum(nvl(p.importe,0) + nvl(p.iva,0) - nvl(cbr.importe,0)) importe  ");
		stringSqlQuery.append("                 from penalizaciones p  ");
		stringSqlQuery.append("                 left join (  ");
		stringSqlQuery.append("                       select cp.id_penalizacion, sum(nvl(cp.importe,0) + nvl(cp.iva,0)) importe  ");
		stringSqlQuery.append("                       from cobros_penalizacion cp   ");
		stringSqlQuery.append("                       group by cp.id_penalizacion  ");
		stringSqlQuery.append("                 ) cbr on p.id_penalizacion = cbr.id_penalizacion   ");
		stringSqlQuery.append("                 group by p.id_oper, p.aux_1,p.id_penalizacion            ");
		stringSqlQuery.append("           ) mora on a.id_oper = mora.id_oper and a.numero_recibo = mora.numero_recibo   ");
		stringSqlQuery.append("           LEFT OUTER JOIN (    ");
		stringSqlQuery.append("                 SELECT ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("                 , max(c.fecha_cobro) ultima_fecha_cobro   ");
		stringSqlQuery.append("                 , SUM(NVL(ca.amortizacion,0)) cobro_amort_capital   ");
		stringSqlQuery.append("                 , SUM(NVL(ca.interes,0)) cobro_amort_interes   ");
		stringSqlQuery.append("                 , SUM(NVL(ca.iva,0)) cobro_amort_iva    ");
		stringSqlQuery.append("                 , SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("                 FROM cobros_amortizacion ca      ");
		stringSqlQuery.append("        	   		inner join operaciones op on ca.id_oper = op.id_oper ");
		stringSqlQuery.append("        	   		inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:estatusCartera) ");		
		stringSqlQuery.append("                 left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro    ");
		stringSqlQuery.append("                 left join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append("                 GROUP BY ca.id_oper, ca.numero_recibo    ");
		stringSqlQuery.append("           ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo     ");
		stringSqlQuery.append("           where po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append("           group by op.numero_contrato, a.id_oper  ");
		stringSqlQuery.append(") SALDOS on o.id_oper = SALDOS.id_oper   ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("        select ac.id_acccion_cobranza, dc.id_oper  ");
		stringSqlQuery.append("        from detalle_cartera dc   ");
		stringSqlQuery.append("        inner join operaciones op on dc.id_oper = op.id_oper and dc.id_cartera <> 34 ");
		stringSqlQuery.append("        inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append("        inner join REL_DETALLE_CARTERA rdc on dc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper      ");
		stringSqlQuery.append("        inner join ACCIONES_COBRANZA ac on  rdc.ID_REL_DETALLE_CARTERA = ac.ID_REL_DETALLE_CARTERA and ac.id_resp_cliente is not null and ac.id_seguimiento is not null and ac.comentario is not null   ");
		stringSqlQuery.append("        inner join (  ");
		stringSqlQuery.append("            select dc.id_oper, max(ac.fecha) fecha ");
		stringSqlQuery.append("            from detalle_cartera dc ");
		stringSqlQuery.append("        	   inner join operaciones op on dc.id_oper = op.id_oper ");
		stringSqlQuery.append("        	   inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:estatusCartera) ");		
		stringSqlQuery.append("            inner join REL_DETALLE_CARTERA rdc on dc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper      ");
		stringSqlQuery.append("            inner join ACCIONES_COBRANZA ac on  rdc.ID_REL_DETALLE_CARTERA = ac.ID_REL_DETALLE_CARTERA and ac.id_resp_cliente is not null and ac.id_seguimiento is not null and ac.comentario is not null   ");
		stringSqlQuery.append("            group by dc.id_oper  ");
		stringSqlQuery.append("        ) COBRA on dc.id_oper = COBRA.id_oper and ac.fecha = COBRA.fecha  ");
		stringSqlQuery.append(") COBRANZA on o.id_oper = COBRANZA.id_oper    ");
		stringSqlQuery.append("left join ACCIONES_COBRANZA ac on COBRANZA.id_acccion_cobranza = ac.id_acccion_cobranza  and ac.id_resp_cliente is not null and ac.id_seguimiento is not null and ac.comentario is not null   ");
		stringSqlQuery.append("left join cat_respuesta_cliente catr on ac.id_resp_cliente = catr.id_resp_cliente  ");
		stringSqlQuery.append("left join (   ");
		stringSqlQuery.append("                select to_number(op.numero_contrato) NO_CREDITO   ");
		stringSqlQuery.append("                , op.id_oper   ");
		stringSqlQuery.append("                , cso.descripcion                     ESTATUS   ");
		stringSqlQuery.append("                , ts.tasa_anual                       TASA_DE_INTERES    ");
		stringSqlQuery.append("                , sum(nvl(atc.capital_no_exigible,0)) CAPITAL_VIGENTE  ");
		stringSqlQuery.append("                , max(nvl(atc.sig_cuota_interes,0)) * (EXTRACT(DAY FROM sysdate)/30) INTERES_VIGENTE  ");
		stringSqlQuery.append("                , max(nvl(atc.sig_cuota_iva,0)) * (EXTRACT(DAY FROM sysdate)/30)     IVA_VIGENTE  ");
		stringSqlQuery.append("                , sum(nvl(atc.capital_exigible,0))                                   CAPITAL_VENCIDO  ");
		stringSqlQuery.append("                , sum(nvl(atc.interes_exigible,0))                                   INTERES_VENCIDO  ");
		stringSqlQuery.append("                , sum(nvl(atc.iva_exigible,0))                                       IVA_VENCIDO  ");
		stringSqlQuery.append("                , sum(nvl(atc.moratorio,0))                                          MORATORIOS  ");
		stringSqlQuery.append("                , sum(nvl(atc.iva_moratorio,0))                                      IVA_MORATORIO  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 1 and 30 then nvl(atc.capital_exigible,0) else 0 end)  capital_1_30  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 1 and 30 then nvl(atc.interes_exigible,0) else 0 end)  interes_1_30  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 1 and 30 then nvl(atc.iva_exigible,0) else 0 end)      iva_1_30  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 31 and 60 then nvl(atc.capital_exigible,0) else 0 end) capital_31_60  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 31 and 60 then nvl(atc.interes_exigible,0) else 0 end) interes_31_60  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 31 and 60 then nvl(atc.iva_exigible,0) else 0 end)     iva_31_60  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 61 and 90 then nvl(atc.capital_exigible,0) else 0 end) capital_61_90  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 61 and 90 then nvl(atc.interes_exigible,0) else 0 end) interes_61_90  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 61 and 90 then nvl(atc.iva_exigible,0) else 0 end)     iva_61_90  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 91 and 120 then nvl(atc.capital_exigible,0) else 0 end) capital_91_120  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 91 and 120 then nvl(atc.interes_exigible,0) else 0 end) interes_91_120  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 91 and 120 then nvl(atc.iva_exigible,0) else 0 end)     iva_91_120  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 121 and 150 then nvl(atc.capital_exigible,0) else 0 end) capital_121_150  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 121 and 150 then nvl(atc.interes_exigible,0) else 0 end) interes_121_150  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 121 and 150 then nvl(atc.iva_exigible,0) else 0 end)     iva_121_150  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 151 and 180 then nvl(atc.capital_exigible,0) else 0 end) capital_151_180  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 151 and 180 then nvl(atc.interes_exigible,0) else 0 end) interes_151_180  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 151 and 180 then nvl(atc.iva_exigible,0) else 0 end)     iva_151_180  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 181 and 210 then nvl(atc.capital_exigible,0) else 0 end) capital_181_210  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 181 and 210 then nvl(atc.interes_exigible,0) else 0 end) interes_181_210  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento between 181 and 210 then nvl(atc.iva_exigible,0) else 0 end)     iva_181_210  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento > 210 then nvl(atc.capital_exigible,0) else 0 end) capital_221  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento > 210 then nvl(atc.interes_exigible,0) else 0 end) interes_221  ");
		stringSqlQuery.append("                , sum(case when atc.dias_vencimiento > 210 then nvl(atc.iva_exigible,0) else 0 end)     iva_221  ");
		stringSqlQuery.append("                , sum(nvl(atc.capital_no_exigible,0))   ");
		stringSqlQuery.append("                + max(nvl(atc.sig_cuota_interes,0)) * (EXTRACT(DAY FROM sysdate)/30)   ");
		stringSqlQuery.append("                + max(nvl(atc.sig_cuota_iva,0)) * (EXTRACT(DAY FROM sysdate)/30)  ");
		stringSqlQuery.append("                + sum(nvl(atc.capital_exigible,0))   ");
		stringSqlQuery.append("                + sum(nvl(atc.interes_exigible,0))   ");
		stringSqlQuery.append("                + sum(nvl(atc.iva_exigible,0))   ");
		stringSqlQuery.append("                + sum(nvl(atc.moratorio,0))   ");
		stringSqlQuery.append("                + sum(nvl(atc.iva_moratorio,0)) TOTAL  ");
		stringSqlQuery.append("                from operaciones op  ");
		stringSqlQuery.append("                left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("                left join cat_status_operacion cso on po.cve_status = cso.cve_status  ");
		stringSqlQuery.append("                left join vw_tasas_operaciones ts ON  op.id_pros_oper = ts.id_pros_oper  ");
		stringSqlQuery.append("                left join (  ");
		stringSqlQuery.append("                        SELECT a.id_oper,a.fecha_fin+1 fecha_vencimiento  ");
		stringSqlQuery.append("                        , case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then trunc(sysdate) - a.fecha_fin else 0 end dias_vencimiento      ");
		stringSqlQuery.append("                        , sum(case when a.fecha_fin >= vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) capital_no_exigible  ");
		stringSqlQuery.append("                        , max(case when a.fecha_fin = vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.interes,0) else 0 end) sig_cuota_interes  ");
		stringSqlQuery.append("                        , max(case when a.fecha_fin = vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.iva,0) else 0 end) sig_cuota_iva  ");
		stringSqlQuery.append("                        , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) capital_exigible  ");
		stringSqlQuery.append("                        , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.interes,0) - nvl(cobros_a.interes,0) else 0 end) interes_exigible  ");
		stringSqlQuery.append("                        , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.iva,0) -  nvl(cobros_a.iva,0) else 0 end ) iva_exigible          ");
		stringSqlQuery.append("                        , max(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(mora.importe,0) else 0 end) moratorio   ");
		stringSqlQuery.append("                        , max(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(mora.iva,0) else 0 end) iva_moratorio         ");
		stringSqlQuery.append("                        FROM amortizaciones a   ");
		stringSqlQuery.append("                        inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario = 80  ");
		stringSqlQuery.append("                        left join vw_fecha_periodo_conta vfpc on vfpc.abierto = 'S' ");
		stringSqlQuery.append("                        LEFT OUTER JOIN (   ");
		stringSqlQuery.append("                              SELECT ca.id_oper  ");
		stringSqlQuery.append("                              ,ca.numero_recibo  ");
		stringSqlQuery.append("                              , max(c.fecha_cobro) ultima_fecha_cobro   ");
		stringSqlQuery.append("                              ,SUM(NVL(ca.amortizacion,0)) capital  ");
		stringSqlQuery.append("                              ,SUM(NVL(ca.interes,0)) interes  ");
		stringSqlQuery.append("                              ,SUM(NVL(ca.iva,0)) iva   ");
		stringSqlQuery.append("                              ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe           ");
		stringSqlQuery.append("                              FROM cobros_amortizacion ca   ");
		stringSqlQuery.append("                              inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario = 80  ");
		stringSqlQuery.append("                              left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("                              left join cobros c on dc.id_cobro = c.id_cobro            ");
		stringSqlQuery.append("                              GROUP BY ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("                        ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo         ");
		stringSqlQuery.append("                        left join (  ");
		stringSqlQuery.append("                              select p.id_oper,p.aux_1 numero_recibo  ");
		stringSqlQuery.append("                              , sum(nvl(p.importe,0) - nvl(cbr.importe,0)) importe  ");
		stringSqlQuery.append("                              , sum(nvl(p.iva,0) - nvl(cbr.iva,0)) iva  ");
		stringSqlQuery.append("                              from penalizaciones p   ");
		stringSqlQuery.append("                              inner join operaciones op on p.id_oper = op.id_oper and op.id_propietario = 80  ");
		stringSqlQuery.append("                              left join (  ");
		stringSqlQuery.append("                                    select cp.id_penalizacion, cp.id_det_cobro  ");
		stringSqlQuery.append("                                    , sum(nvl(cp.importe,0)) importe  ");
		stringSqlQuery.append("                                    , sum(nvl(cp.iva,0)) iva  ");
		stringSqlQuery.append("                                    from cobros_penalizacion cp   ");
		stringSqlQuery.append("                                    group by cp.id_penalizacion, cp.id_det_cobro  ");
		stringSqlQuery.append("                              ) cbr on p.id_penalizacion = cbr.id_penalizacion  ");
		stringSqlQuery.append("                              group by p.id_oper, p.aux_1  ");
		stringSqlQuery.append("                        ) mora on a.id_oper = mora.id_oper AND a.numero_recibo = mora.numero_recibo  ");
		stringSqlQuery.append("                        where a.fecha_fin  > a.Fecha_inicio and a.interes > 0  ");
		stringSqlQuery.append("                        group by a.id_oper,a.fecha_fin +1, trunc(sysdate) - a.fecha_fin       ");
		stringSqlQuery.append("                        , case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then trunc(sysdate) - a.fecha_fin else 0 end  ");
		stringSqlQuery.append("                ) atc on op.id_oper = atc.id_oper   ");
		stringSqlQuery.append("                where op.id_propietario = 80  ");
		stringSqlQuery.append("                and po.cve_status in (:estatusCartera)  ");
		stringSqlQuery.append("                group by to_number(op.numero_contrato), cso.descripcion, ts.tasa_anual,op.id_oper  ");
		stringSqlQuery.append(") MULTIVA on o.id_oper = MULTIVA.id_oper  ");	
		stringSqlQuery.append("where pro.cve_status in (:estatusCartera)  ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(fallidos) {
			query.setParameterList("estatusCartera", ConstantesContable.QUEBRANTOS);			
		} else {
			query.setParameterList("estatusCartera", ConstantesContable.CARTERA_VIVA);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteAdminCobranza.class);
	}

}
