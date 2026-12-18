package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptConciliacionSeguros;

/**
 * 
 * @author MCHAVEZ
 * @since 11/09/2017
 *
 */
public class RptConciliacionSegurosSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private Date fechaFinal;
//	private Float POR_UDI=(float) 0.4;
	
	public RptConciliacionSegurosSqlFilter() {
		super();
	}

	public RptConciliacionSegurosSqlFilter(Date fechaInicio, Date fechaFinal) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
//		this.POR_UDI=new Float(pct_UDI);
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	o.id_pros_oper     solicitud");
		stringSqlQuery.append("	,o.numero_contrato  contrato ");
		stringSqlQuery.append("	,to_char(o.fecha_activacion, 'YYYY/MM/DD') fecha_disposicion ");
		stringSqlQuery.append("	,vwp.nombre||' '||vwp.paterno||' '||vwp.materno titular ");
		stringSqlQuery.append("	,nvl(dpn1.nombre,'')||' '||nvl(dpn1.paterno,'')||' '||nvl(dpn1.materno,'') oficina ");
		stringSqlQuery.append("	,nvl(dpn2.nombre,'')||' '||nvl(dpn2.paterno,'')||' '||nvl(dpn2.materno,'') asesor_fmm     ");
		stringSqlQuery.append("	,case when seguro_ext.id_pros_oper is null then  ASEGURA.ASEGURADORA_AUTO_CERRO else aseg.descripcion end ASEGURADORA_AUTO_CERRO ");
		stringSqlQuery.append("	,pro.seguro_gratis ");
		stringSqlQuery.append("	,case when PAGO.F_PAGO is null then 'SEGURO GRATIS' else PAGO.F_PAGO end F_PAGO ");
		stringSqlQuery.append("	,case when AUTO_SEGURO.id_opcion_accesorio <> 8 then '' else 'SEGURO ESPECIAL' end SEGURO_ESPECIAL  ");
		stringSqlQuery.append("	,CASE WHEN pro.seguro_gratis IS NOT NULL   ");
		stringSqlQuery.append("	THEN pro.seguro_gratis  ");
		stringSqlQuery.append("	WHEN (select caf.descripcion  ");
		stringSqlQuery.append("	from residencia_movtos_cotizacion re, cat_opciones_accesorios coa, cat_accesorios_financiados caf  ");
		stringSqlQuery.append("	where re.id_cotizacion = co.id_cotizacion and re.id_opcion_accesorio = coa.id_opcion_accesorio  ");
		stringSqlQuery.append("	and coa.id_accesorio_financiado = caf.id_accesorio_financiado  ");
		stringSqlQuery.append("	and coa.id_accesorio_financiado = 8  ");
		stringSqlQuery.append("	and re.monto > 1) IS NOT NULL  ");
		stringSqlQuery.append("	THEN 'Seguro Especial'  ");
		stringSqlQuery.append("	ELSE 'FinanMadrid'  ");
		stringSqlQuery.append("	END ORIGEN      ");
		stringSqlQuery.append("	,case when AUTO_SEGURO.id_opcion_accesorio <> 3 or pro.seguro_gratis is not null then '' else brok.descripcion end tipo_broker ");
		stringSqlQuery.append("	,CASE WHEN (o.fecha_vencimiento_poliza - o.fecha_activacion) < 375   ");
		stringSqlQuery.append("	THEN 'ANUAL' ELSE 'MULTIANUAL'  ");
		stringSqlQuery.append("	END TIPO_POLIZA ");
		stringSqlQuery.append("	,case when  AUTO_SEGURO.id_forma_liquidacion = 2 then AUTO_SEGURO.monto else 0 end MONTO_SEGURO_CONTADO");
//		stringSqlQuery.append("	,case when  AUTO_SEGURO.id_forma_liquidacion = 1 then AUTO_SEGURO.monto else 0 end MONTO_SEGURO_FINANCIADO_AUTO ");
		stringSqlQuery.append("	,case when  AUTO_SEGURO.id_forma_liquidacion = 1 then fcs.prima_total else 0 end MONTO_SEGURO_FINANCIADO_AUTO ");
		//TODO: Validar factor IVA
//		stringSqlQuery.append("	,nvl(fcs.prima_total,0)/1.16 seguro_auto_sin_iva ");
		stringSqlQuery.append("	,nvl(fcs.prima_neta, 0)+nvl(fcs.derecho_poliza, 0) seguro_auto_sin_iva ");
//		stringSqlQuery.append("	,nvl(fcs.prima_total,0) - (nvl(fcs.prima_total,0)/1.16) seguro_auto_iva ");
		stringSqlQuery.append("	,nvl(fcs.iva, 0) seguro_auto_iva ");
//		stringSqlQuery.append("	,case when pro.seguro_gratis is null then 450 else 0 end derecho_poliza_auto ");
		stringSqlQuery.append("	,case when pro.seguro_gratis is null then nvl(fcs.derecho_poliza, 0) else 0 end derecho_poliza_auto ");
//		stringSqlQuery.append("	,case when pro.seguro_gratis is null then (nvl(fcs.prima_total,0)/1.16)-(450) else 0 end importe_prima_neta ");
		stringSqlQuery.append("	,case when pro.seguro_gratis is null then nvl(fcs.prima_neta, 0)  else 0 end importe_prima_neta ");
		stringSqlQuery.append("	,case when pro.seguro_gratis is null then (nvl(fcs.prima_neta, 0))*(0.27) else 0 end udi_auto");
		stringSqlQuery.append("	,o.poliza POLIZA_AUTO  ");
		stringSqlQuery.append("	,to_char(o.fecha_firma, 'YYYY/MM/DD') FECHA_INICIO_POLIZA  ");
		stringSqlQuery.append("	,to_char(o.fecha_vencimiento_poliza, 'YYYY/MM/DD') FECHA_VENCIMIENTO_POLIZA  ");
		stringSqlQuery.append("	,refere.ref_poliza POLIZA_VIDA ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("	,nvl(vwa.Seguro_Vida,0)  seguro_vida_monto ");
		stringSqlQuery.append("	,(nvl(vwa.Seguro_Vida,0))*(nvl(rcav.pct_comision,0)/100)  comision_porcentaje_vida ");
		stringSqlQuery.append("	,(nvl(vwa.Seguro_Vida,0))/1.16  seguro_vida_sin_iva ");
		stringSqlQuery.append("	,((nvl(vwa.Seguro_Vida,0))/1.16) *0.16  seguro_vida_iva  ");
		stringSqlQuery.append("	,(nvl(vwa.Seguro_Vida,0)*(nvl(rcav.pct_comision,0)/100))/1.16  comision_neta_vida ");
		stringSqlQuery.append("	,vw_fin.monto IMPORTE_FINANCIADO");
		stringSqlQuery.append(" ,(select pi.PLAZO_ACTUAL from FMATF_V_PAGOS_IMPAGOS pi where pi.id_oper = o.id_oper) PLAZO     ");
//		stringSqlQuery.append("	,co.plazo ");
		stringSqlQuery.append("	,ta.nombre producto ");
		stringSqlQuery.append("	,co.valor_vehiculo VALOR_FACTURA ");
		stringSqlQuery.append("	,case when AUTO_SEGURO.monto is null or AUTO_SEGURO.monto < 1 then pro.nombre_paquete else '' end PAQUETE ");
		stringSqlQuery.append("	,to_char(AMORTIZA.fecha_fin,'YYYY/MM/DD')  FECHA_FINAL_CONTRATO ");
		stringSqlQuery.append("	,vehi.serie ");
		stringSqlQuery.append("	,vw_fin.monto SALDO_TOTAL ");
		stringSqlQuery.append("	,o.mensualidad ");
		
		
		
		stringSqlQuery.append("	, nvl(vwa.asistencia_integral,0)       MONTO_BENEFICIA ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("	, nvl(vwa.asistencia_integral,0) - (nvl(vwa.asistencia_integral,0)/1.16)  IVA_MONTO_BENEFICIA  ");
		stringSqlQuery.append("	, nvl(vwa.asistencia_integral,0)/1.16  importe_sin_iva_beneficia     ");
		stringSqlQuery.append("	,(nvl(vwa.asistencia_integral,0)/1.16)*(0.20) COMISION_NETA_MONTO_BENEFICIA  ");
		
		
		stringSqlQuery.append("	, case when vwa.garantia_estetica > 1 then vwa.garantia_estetica else 0 end ESTETICA_PRIMA_TOTAL ");
		stringSqlQuery.append("	, case when vwa.garantia_estetica > 1 then (vwa.garantia_estetica/1.16) else 0 end ESTETICA_IMPORTE_NETO ");
		stringSqlQuery.append("	,case when vwa.garantia_estetica = TO_NUMBER((select nvl(valor,0) from cat_parametros where descripcion = 'MONTO_GARANTIA_ESTETICA'))  then TO_NUMBER((select valor from cat_parametros where descripcion = 'ESTETICA_COMISION_NETA')) ");
		stringSqlQuery.append("	      when vwa.garantia_estetica > 1  then TO_NUMBER((select valor from cat_parametros where descripcion = 'ESTETICA_COMISION_NETA_ANT'))  ");
		stringSqlQuery.append("	      else 0 end ESTETICA_COMISION_NETA ");
		
		stringSqlQuery.append("	,case when vwa.garantia_estetica = TO_NUMBER((select valor from cat_parametros where descripcion = 'MONTO_GARANTIA_ESTETICA')) then TO_NUMBER((select valor from cat_parametros where descripcion = 'ESTETICA_IVA_COMISION'))   ");
		stringSqlQuery.append("	      when vwa.garantia_estetica > 1  then TO_NUMBER((select valor from cat_parametros where descripcion = 'ESTETICA_IVA_COMISION_ANT'))   ");
		stringSqlQuery.append("	      else 0 end ESTETICA_IVA_COMISION   ");
					
		stringSqlQuery.append("	, nvl(vwa.plus_key,0) 																KEY_PRIMA_TOTAL ");
		stringSqlQuery.append("	, nvl(vwa.plus_key,0)/1.16 															KEY_PRIMA_NETA  ");
		stringSqlQuery.append("	, nvl(vwa.plus_key,0) - (nvl(vwa.plus_key,0)/1.16)									KEY_IVA    ");
		stringSqlQuery.append("	, (nvl(vwa.plus_key,0)/1.16)*(0.10)													KEY_COMISION    ");

		stringSqlQuery.append("	, nvl(vwa.cero_deducible,0) 														IMPORTE_CERO_DEDUCIBLE ");
		stringSqlQuery.append("	, decode(nvl(vwa.cero_deducible, 0),0,0,nvl(CERODED.importe_sin_iva, 0))			IMPORTE_SIN_IVA_CERO_DEDUCIBLE  ");
		stringSqlQuery.append("	, decode(nvl(vwa.cero_deducible, 0),0,0,nvl(CERODED.IVA_CERO_DEDUCIBLE, 0))			IVA_CERO_DEDUCIBLE    ");
		stringSqlQuery.append("	, decode(nvl(vwa.cero_deducible, 0),0,0,nvl((CERODED.comision_neta)/1.16, 0))       COMISION_NETA_CERO_DEDUCIBLE     ");
		
		stringSqlQuery.append("	, nvl(vwa.Localizador,0) 																IMPORTE_LOCALIZADOR ");
		stringSqlQuery.append("	, nvl(vwa.Localizador,0)/1.16 															IMPORTE_SIN_IVA_LOCALIZADOR  ");
		stringSqlQuery.append("	, nvl(vwa.Localizador,0) - (nvl(vwa.Localizador,0)/1.16)								IVA_LOCALIZADOR    ");
		stringSqlQuery.append("	, nvl(comloc.comision,0) 																COMISION_NETA_LOCALIZADOR    ");

		stringSqlQuery.append("	, nvl(vwa.llanta_rin,0) 														MONTO_LLANTA_RIN ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.llanta_rin,0) != 0 THEN vwa.llanta_rin/1.16 ELSE 0 END			MONTO_SIN_IVA_LLANTA_RIN ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.llanta_rin,0) != 0 THEN (vwa.llanta_rin/1.16)*0.16 ELSE 0 END			IVA_LLANTA_RIN    ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.llanta_rin,0) != 0 THEN vwa.llanta_rin/1.16*(nvl(rca.pct_comision,0)/100) ELSE 0 END               COMISION_NETA_LLANTA_RIN     ");		

		stringSqlQuery.append("	, nvl(vwa.asistencia_funeraria,0) 														MONTO_ASISTENCIA_FUNERARIA ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.asistencia_funeraria,0) != 0 THEN vwa.asistencia_funeraria/1.16 ELSE 0 END			MONTO_SIN_IVA_ASISTENCIA_FUNERARIA ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.asistencia_funeraria,0) != 0 THEN (vwa.asistencia_funeraria/1.16)*0.16 ELSE 0 END			IVA_ASISTENCIA_FUNERARIA    ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.asistencia_funeraria,0) != 0 THEN vwa.asistencia_funeraria/1.16*(nvl(rcaa.pct_comision,0)/100) ELSE 0 END               COMISION_NETA_ASISTENCIA_FUNERARIA     ");		

		stringSqlQuery.append("	, nvl(vwa.asistencia_funeraria,0) 														MONTO_ASISTENCIA_FUNERARIA ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.asistencia_funeraria,0) != 0 THEN vwa.asistencia_funeraria/1.16 ELSE 0 END			MONTO_SIN_IVA_ASISTENCIA_FUNERARIA ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.asistencia_funeraria,0) != 0 THEN (vwa.asistencia_funeraria/1.16)*0.16 ELSE 0 END			IVA_ASISTENCIA_FUNERARIA    ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.asistencia_funeraria,0) != 0 THEN vwa.asistencia_funeraria/1.16*(nvl(rcaa.pct_comision,0)/100) ELSE 0 END               COMISION_NETA_ASISTENCIA_FUNERARIA     ");
		
		stringSqlQuery.append("	, nvl(vwa.car_cover,0) 														MONTO_CARCOVER ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.car_cover,0) != 0 THEN vwa.car_cover/1.16 ELSE 0 END			MONTO_SIN_IVA_CARCOVER ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.car_cover,0) != 0 THEN (vwa.car_cover/1.16)*0.16 ELSE 0 END			IVA_CARCOVER    ");
		stringSqlQuery.append("	, CASE WHEN nvl(vwa.car_cover,0) != 0 THEN vwa.car_cover/1.16*(nvl(rccc.pct_comision,0)/100) ELSE 0 END               COMISION_NETA_CARCOVER     ");		
		
		stringSqlQuery.append("	,pro.rfc ");
		stringSqlQuery.append("	,telcasa.telefono celular ");
		stringSqlQuery.append("	,telcel.telefono ");
		stringSqlQuery.append("	,CASE WHEN fis.correo IS NOT NULL THEN fis.correo ELSE mor.correo END CORREO_ELECTRONICO ");
		stringSqlQuery.append("	,domicilio.estado ESTADO  ");
		stringSqlQuery.append("	,domicilio.ciudad MUNICIPIO  ");
		stringSqlQuery.append("	,domicilio.cp CP ");
		
		stringSqlQuery.append("	,case when resiauto.monto is not null then 'FINANMADRID' else origen_ext.descripcion end ORIGEN_2 ");
		stringSqlQuery.append("	,case when resiauto.monto is not null then brok.descripcion else broker_ext.descripcion end TIPO_BROKER_2 ");
		stringSqlQuery.append("	,case when pro.id_tipo_poliza = 3 then 'NIVELADA' else 'TRADICIONAL' end tipo_poliza_nivelada  ");
		stringSqlQuery.append(" ,case when nivela.modo_automatico_vida = 'S' then 'AUTOMATICO' else 'MANUAL' end MODO_RENOVACION_VIDA ");	
		stringSqlQuery.append(" ,case when nivela.modo_automatico_auto = 'S' then 'AUTOMATICO' else 'MANUAL' end MODO_RENOVACION_AUTO ");
		stringSqlQuery.append(" ,case when adelant.anualidades is null or vwp.tp = 2 then 0 else adelant.anualidades end anualidades_adelantadas_vida ");
		stringSqlQuery.append(" ,case when adelant.anualidades is null then 0 else adelant.anualidades end anualidades_adelantadas_auto ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join fmatf_t_cat_aseguradoras catase on o.id_aseguradora = catase.id_aseguradora ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario prop on o.id_propietario = prop.id_propietario ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper and pro.cve_status in(7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append(" left join fmatf_t_mensualidad_nivelada nivela on o.id_pros_oper = nivela.id_pros_oper  ");
		
		stringSqlQuery.append(" left join fmatf_t_seguro_externo seguro_ext on pro.id_pros_oper = seguro_ext.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_cat_origen_seguro_externo origen_ext on seguro_ext.id_origen_seguro_externo = origen_ext.id_origen_seguro_externo ");
		stringSqlQuery.append(" left join fmatf_cat_broker_seguro_externo broker_ext on seguro_ext.id_broker_seguro_externo = broker_ext.id_broker_seguro_externo ");
		stringSqlQuery.append(" left join FMATF_T_CAT_ASEGURADORAS aseg on seguro_ext.ID_ASEGURADORA = aseg.ID_ASEGURADORA ");

		stringSqlQuery.append(" left join fmatf_t_anuales_adelantados adelant on o.id_pros_oper = adelant.id_pros_oper ");
		
		stringSqlQuery.append(" inner join fmatf_t_cat_tipo_broker brok on pro.id_tipo_broker = brok.id_tipo_broker          ");
		stringSqlQuery.append(" inner join cat_status_operacion cate on pro.cve_status = cate.cve_status  ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on pro.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append(" inner join condiciones_tarifa condi on co.id_condicion = condi.id_condicion ");
		stringSqlQuery.append(" inner join cat_tarifas ta on condi.cve_tarifa = ta.cve_tarifa ");

		stringSqlQuery.append(" inner join residencia_movtos_cotizacion resi on co.id_cotizacion = resi.id_cotizacion and resi.id_opcion_accesorio = 1 ");
		stringSqlQuery.append(" left join residencia_movtos_cotizacion resiauto on co.id_cotizacion = resiauto.id_cotizacion and resiauto.id_opcion_accesorio = 3 ");
		stringSqlQuery.append(" inner join vw_pros_accesorios_financiados vwa on pro.id_pros_oper = vwa.id_pros_oper  ");
		stringSqlQuery.append(" inner join vw_monto_financiado vw_fin on pro.id_pros_oper = vw_fin.id_pros_oper  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vwp on pro.id_pros_oper = vwp.id_pros_oper  ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel     ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1     ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null     ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null     ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null     ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2     ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null     ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2     ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null     ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2     ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5     ");
		
		stringSqlQuery.append(" inner join VW_PROSPECTOS_DOMICILIO do on o.id_pros_oper = do.id_pros_oper ");
		stringSqlQuery.append(" inner join domicilios domi on do.id_domicilio = domi.id_domicilio ");
		stringSqlQuery.append(" left join( ");
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" resia.monto ");
		stringSqlQuery.append(" ,vwa.id_pros_oper  ");
		stringSqlQuery.append(" ,resia.id_forma_liquidacion ,resia.id_opcion_accesorio ");
		stringSqlQuery.append(" from vw_pros_vehiculo_cotizacion vwa ");
		stringSqlQuery.append(" inner join residencia_movtos_cotizacion resia on vwa.id_cotizacion = resia.id_cotizacion ");
		stringSqlQuery.append(" where resia.id_opcion_accesorio in (3,8) and resia.id_forma_liquidacion in (1,2) ");
		
		stringSqlQuery.append(" )AUTO_SEGURO on o.id_pros_oper = AUTO_SEGURO.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" resia.monto ");
		stringSqlQuery.append(" ,vwa.id_pros_oper    ");
		stringSqlQuery.append(" from vw_pros_vehiculo_cotizacion vwa ");
		stringSqlQuery.append(" inner join residencia_movtos_cotizacion resia on vwa.id_cotizacion = resia.id_cotizacion ");
		stringSqlQuery.append(" where resia.id_opcion_accesorio = 2 and resia.id_forma_liquidacion in (1,2) ");
		stringSqlQuery.append(" )VIDA_SEGURO on o.id_pros_oper = VIDA_SEGURO.id_pros_oper ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("  amort.id_oper  ");
		stringSqlQuery.append(" ,max(amort.fecha_fin)+1 fecha_fin ");
		stringSqlQuery.append(" from amortizaciones amort ");
		stringSqlQuery.append(" group by amort.id_oper ");
		stringSqlQuery.append(" )AMORTIZA on o.id_oper = AMORTIZA.id_oper ");
		
		stringSqlQuery.append(" left join (  ");
		
		stringSqlQuery.append(" select vwpt.id_pros_oper, min(tel.telefono) telefono  ");
		stringSqlQuery.append(" from VW_PROSPECTOS_TELEFONO vwpt  ");
		stringSqlQuery.append(" inner join telefonos tel on vwpt.id_telefono = tel.id_telefono and tel.cve_tipo_telefono = 1 ");
		stringSqlQuery.append(" group by vwpt.id_pros_oper    ");
		
		stringSqlQuery.append(" ) telcasa on telcasa.id_pros_oper = o.id_pros_oper  ");
		stringSqlQuery.append(" left join (  ");
		
		stringSqlQuery.append(" select vwpt.id_pros_oper, min(tel.telefono) telefono  ");
		stringSqlQuery.append(" from VW_PROSPECTOS_TELEFONO vwpt  ");
		stringSqlQuery.append(" inner join telefonos tel on vwpt.id_telefono = tel.id_telefono and tel.cve_tipo_telefono = 3 ");
		stringSqlQuery.append(" group by vwpt.id_pros_oper    ");
		
		stringSqlQuery.append(" ) telcel on telcel.id_pros_oper = o.id_pros_oper  ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append(" select prof.id_pros_oper, pf.correo   ");
		stringSqlQuery.append(" from prospectos_fisicos pf   ");
		stringSqlQuery.append(" inner join prospecto prof on prof.id_accesorio = pf.id_pros_fisico and prof.tipo_accesorio = 4 and prof.id_rol = 1 and prof.status_activo = 'S'  ");
		stringSqlQuery.append(" ) fis on fis.id_pros_oper = o.id_pros_oper  ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append(" select prom.id_pros_oper, pm.correo   ");
		stringSqlQuery.append(" from prospectos_morales pm   ");
		stringSqlQuery.append(" inner join prospecto prom on prom.id_accesorio = pm.id_pros_moral and prom.tipo_accesorio = 9 and prom.id_rol = 1 and prom.status_activo = 'S'  ");
		stringSqlQuery.append(" ) mor on mor.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select pp.id_pros_oper , domi.cp cp, cae.descripcion estado, cac.descripcion ciudad  ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join domicilios domi on pp.id_accesorio = domi.id_domicilio  ");
		stringSqlQuery.append(" inner join cat_estados cae on cae.cve_estado = domi.cve_estado  ");
		stringSqlQuery.append(" inner join cat_ciudades cac on cac.cve_ciudad = domi.cve_ciudad  ");
		stringSqlQuery.append(" where pp.tipo_accesorio = 1 and pp.id_rol = 1 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" ) domicilio on domicilio.id_pros_oper = o.id_pros_oper  ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" case when caf.descripcion is not null then asef.descripcion else proo.nombre_aseguradora end ASEGURADORA_AUTO_CERRO ");
		stringSqlQuery.append(" ,o.id_oper ");
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join fmatf_t_cat_aseguradoras asef on o.id_aseguradora = asef.id_aseguradora ");
		stringSqlQuery.append(" inner join prospecto_operaciones proo on o.id_pros_oper = proo.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vwwz on proo.id_pros_oper = vwwz.id_pros_oper  ");
		stringSqlQuery.append(" left join residencia_movtos_cotizacion ree on vwwz.id_cotizacion = ree.id_cotizacion and ree.id_opcion_accesorio = 8 ");
		stringSqlQuery.append(" left join cat_opciones_accesorios coa on ree.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append(" left join cat_accesorios_financiados caf on coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append(" )ASEGURA on o.id_oper = ASEGURA.id_oper ");
		
		stringSqlQuery.append(" LEFT join( ");

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.id_oper ");
		stringSqlQuery.append(" ,CASE resi.id_forma_liquidacion ");
		stringSqlQuery.append(" WHEN  1 THEN 'financiado'   ");
		stringSqlQuery.append(" when 2 THEN 'CONTADO' ");
		stringSqlQuery.append(" else  'SEGURO GRATIS' ");
		stringSqlQuery.append(" end F_PAGO ");
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vista on pro.id_pros_oper = vista.id_pros_oper  ");
		stringSqlQuery.append(" inner join residencia_movtos_cotizacion resi on vista.id_cotizacion = resi.id_cotizacion  ");
		stringSqlQuery.append(" where resi.id_opcion_accesorio in(3,8)  ");

		stringSqlQuery.append(" )PAGO on o.id_oper = PAGO.id_oper ");
		stringSqlQuery.append(" left join prospecto pr on pr.id_pros_oper = o.id_pros_oper and pr.status_activo = 'S' and pr.tipo_accesorio = 25  ");
		stringSqlQuery.append(" left join fmatf_t_cotizacion_seguro fcs on fcs.id_cotizacion_seguro = pr.id_accesorio  ");
		stringSqlQuery.append(" left join FMATF_T_REF_POLIZAS refere on vw.id_cotizacion = refere.id_cotizacion ");
		stringSqlQuery.append(" inner join vehiculos vehi on vw.id_vehiculo = vehi.id_vehiculo ");
		stringSqlQuery.append(" left join FMATF_T_CAT_CERO_DEDUCIBLE CERODED ON co.plazo = CERODED.ID_PLAZO AND DECODE(VEHI.USADO,'N',1,2) = CERODED.TIPO_AUTO "
				+ " and  trunc(o.fecha_activacion) between trunc(CERODED.fecha_ini_vig) and nvl(trunc(CERODED.fecha_fin_vig),sysdate+1)");

		stringSqlQuery.append(" left join residencia_movtos_cotizacion resllarin on co.id_cotizacion = resllarin.id_cotizacion and resllarin.id_opcion_accesorio = 13 ");
		stringSqlQuery.append(" left join FMATF_T_REL_COSTOS_ACCESORIOS rca on rca.id_opcion_accesorio = resllarin.id_opcion_accesorio  and to_char(o.fecha_activacion, 'YYYY/MM/DD') between "
				+ "   to_char(rca.fecha_ini_vig, 'YYYY/MM/DD') and  to_char(nvl(rca.fecha_fin_vig,sysdate), 'YYYY/MM/DD') ");
				//+ " and nvl(vwa.llanta_rin, 0)=rca.costo_total ");

		stringSqlQuery.append(" left join residencia_movtos_cotizacion resasfu on co.id_cotizacion = resasfu.id_cotizacion and resasfu.id_opcion_accesorio = 14 ");
		stringSqlQuery.append(" left join FMATF_T_REL_COSTOS_ACCESORIOS rcaa on rcaa.id_opcion_accesorio = resasfu.id_opcion_accesorio "
				+ " and nvl(vwa.asistencia_funeraria, 0)=rcaa.costo_total ");	

		stringSqlQuery.append(" left join residencia_movtos_cotizacion rescarc on co.id_cotizacion = rescarc.id_cotizacion and rescarc.id_opcion_accesorio = 15 ");
		stringSqlQuery.append(" left join FMATF_T_REL_COSTOS_ACCESORIOS rccc on rccc.id_opcion_accesorio = rescarc.id_opcion_accesorio "
				+ " and nvl(vwa.car_cover, 0)=rccc.costo_total ");			
		
		stringSqlQuery.append(" left join residencia_movtos_cotizacion res_vida on co.id_cotizacion = res_vida.id_cotizacion and res_vida.id_opcion_accesorio = 2 "
				          + "   left join FMATF_T_REL_COSTOS_ACCESORIOS rcav on rcav.id_opcion_accesorio = res_vida.id_opcion_accesorio and to_char(o.fecha_activacion, 'YYYY/MM/DD') between "
				          + "   to_char(rcav.fecha_ini_vig, 'YYYY/MM/DD') and  to_char(nvl(rcav.fecha_fin_vig,sysdate), 'YYYY/MM/DD') and nvl(vwa.Seguro_Vida,0)= rcav.costo_total ");
		
		stringSqlQuery.append(" left join FMATF_T_CAT_COMISION_LOCALIZADOR comloc on comloc.id_plazo_localizador in( ");

	  stringSqlQuery.append("         select to_number(substr(cpr.nombre, 0, 2))   ");
	  stringSqlQuery.append("            from cat_pagos_localizador plo,   ");
	  stringSqlQuery.append("                 cat_proveedores       cpr   ");
	  stringSqlQuery.append("            where plo.monto =nvl(vwa.Localizador, 0)   ");
	  stringSqlQuery.append("              and plo.id_proveedor = cpr.id_proveedor  ");
				
		stringSqlQuery.append(") ");
		
		
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(fechaInicio != null && fechaFinal != null && !fechaInicio.equals("") && !fechaFinal.equals("")){
			stringSqlQuery.append(" where to_char(o.fecha_activacion, 'YYYY/MM/DD') between to_char(:fechaInicio, 'YYYY/MM/DD') and  to_char(:fechaFinal, 'YYYY/MM/DD')");
		}else{
			stringSqlQuery.append(" where to_char(o.fecha_activacion, 'YYYY/MM') = to_char(sysdate, 'YYYY/MM') ");
			stringSqlQuery.append(" and to_char(o.fecha_activacion, 'YYYY/MM/DD') <= to_char(sysdate, 'YYYY/MM/DD') ");
		}
		

	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(fechaInicio != null && fechaFinal != null){
			query.setParameter("fechaInicio", fechaInicio);
			query.setParameter("fechaFinal", fechaFinal);
		}
//		query.setParameter("POR_UDI", POR_UDI);System.out.println("UDI:---------->"   +  POR_UDI);
		System.out.println("query conciliacion: " +query.getQueryString());
//		else{
//			query.setParameter("fechaInicio", "");
//			query.setParameter("fechaFinal", "");
//		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by to_char(o.fecha_activacion,'YYYY/MM/DD'), ASESOR_FMM ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(RptConciliacionSeguros.class);
		
	}
}

