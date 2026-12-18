package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.ext.pojo.VwCartera;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 *  .
 *  
 * @author amarroqu
 */
public class InsertCarteraXXSqlFilter extends SqlFilter {
	


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("INSERT INTO fmatf_t_cartera_xx (id_oper,                     numero_contrato,              cierre,                                fecha_activacion,            mes_activacion, ");
		stringSqlQuery.append("                                           crfc, titular,               fecha_nacimiento,             monto_financiado,      enganche,                    porcentaje_enganche, ");
		stringSqlQuery.append("                                           comision_apertura,           porcentaje_com_apertura,      comision_cedida,       porcentaje_com_cedida,       importe_auto_financiado, ");
		stringSqlQuery.append("                                           importe_seguro_auto,         importe_seguro_vida,          importe_localizador,   importe_beneficia,          	garantia_extendida,		accesorios, ");
		stringSqlQuery.append("                                           otros_gastos,                mensualidad,                  capital_no_exigible,   interes_no_exigible,         iva_interes_no_exigible, ");
		stringSqlQuery.append("                                           capital_exigible,            interes_exigible,             iva_interes_exigible,  capital_vdo_no_exigible,     capital_vdo_exigible, ");
		stringSqlQuery.append("                                           interes_vdo_exigible,        iva_interes_vdo_exigible,     cuenta_orden,          cuenta_orden_2,              provision_especifica, ");
		stringSqlQuery.append("                                           fondo_de_provision,          fecha_ultimo_imp,             recibos_impagados,     saldo_impagados,             status, ");
		stringSqlQuery.append("                                           prescriptor,                 pres_rfc,                     plazo,                 tasa_anual,                  oficina, ");
		stringSqlQuery.append("                                           asesor,                      prescriptor_,                 agente,                importe_dudoso,              porc_aplicable, ");
		stringSqlQuery.append("                                           fondo_especifico_mes_anter,  fondo_especifico_mes_actual,  fondo_dife,            codigo_insolvencia,      proveedor, tipo_persona, "
				+ "cartera,garantia_estetica,plus_key,cero_deducible,llanta_rin, asistencia_funeraria, car_cover) ");
		
		stringSqlQuery.append("              SELECT distinct o.id_oper,   o.numero_contrato,   o.fecha_firma cierre,   o.fecha_activacion,   TO_CHAR(o.fecha_activacion, 'mm')  mes_activacion, ");
		stringSqlQuery.append("                     NVL(f.rfc, m.rfc) crfc,   NVL(f.nombre, m.razon_social) || ' ' || NVL(f.paterno, '') || ' ' || NVL(f.materno, '')  titular, ");
		stringSqlQuery.append("                     NVL(TO_CHAR(f.fecha_nacimiento, 'dd/mm/rrrr'), '')  fecha_nacimiento,   af.monto_financiado,   af.enganche enganche, ");
		stringSqlQuery.append("                     af.porcentaje_enganche  porcentaje_enganche,   af.comision_apertura,    af.com_aper  porcentaje_com_apertura, ");
		stringSqlQuery.append("                     NVL(cci.monto, 0)  comision_cedida,  af.com_pres  porcentaje_com_cedida,  paf.auto  importe_auto_financiado, ");
		stringSqlQuery.append("                     paf.seguro_auto  importe_seguro_auto,   paf.seguro_vida  importe_seguro_vida,   paf.localizador  importe_localizador, paf.asistencia_integral importe_beneficia, ");
		stringSqlQuery.append("                     paf.garantia_extendida  garantia_extendida,  paf.accesorios accesorios,   paf.otros_gastos  otros_gastos, ");
		stringSqlQuery.append("                     o.mensualidad,   sc.c_13120200  capital_no_exigible,  sc.c_13190800   interes_no_exigible,   sc.c_14030002  iva_interes_no_exigible, ");
		stringSqlQuery.append("                     sc.c_13120100  capital_exigible,   sc.c_13190500  interes_exigible,   sc.c_14030100  iva_interes_exigible,  sc.c_13533200  capital_vdo_no_exigible, ");
		stringSqlQuery.append("                     sc.c_13530300  capital_vdo_exigible,   sc.c_13720100  interes_vdo_exigible,   sc.c_14030200  iva_interes_vdo_exigible, ");
		stringSqlQuery.append("                     sc.c_78000305  cuenta_orden,   sc.c_78000306  cuenta_orden_2,  sc.c_62010000  provision_especifica,   sc.c_26010100  fondo_de_provision, ");
		stringSqlQuery.append("                     CASE WHEN po.cve_status IN (9, 18, 21, 24) THEN CAST(NULL AS DATE) ELSE cri.fecha_exigibilidad END fecha_ultimo_imp, ");
		stringSqlQuery.append("                     CASE WHEN po.cve_status IN (9, 18, 21, 24) THEN 0 ELSE NVL(cri.recibos_impagados, 0) END recibos_impagados, ");
		stringSqlQuery.append("                     CASE WHEN po.cve_status IN (9, 18, 21, 24) THEN 0 ELSE NVL(cri.impagados, 0) END saldo_impagados, ");
		stringSqlQuery.append("                     so.descripcion  status,   (dper.nombre ||' '|| dper.paterno ||' ' || dper.materno)  prescriptor,   dper.rfc  pres_rfc,   af.plazo,   (ts.tasa_anual*100 ||'%')  tasa_anual, ");
		stringSqlQuery.append("                     cn1.descripcion  oficina,   cn2.descripcion  asesor,  cn3.descripcion  prescriptor_,   cn4.descripcion  agente,   ns.insoluto  importe_dudoso,   ns.porcentaje  porc_aplicable, ");
		stringSqlQuery.append("                     ns.saldo_insolvencia  fondo_especifico_mes_anter,   ns.monto  fondo_especifico_mes_actual,   ns.monto - ns.saldo_insolvencia  fondo_dife,   ns.codigo_insolvencia,   proveedor ");
		stringSqlQuery.append("                    ,   case when vcp.tp = 1 and f.actividad_empresarial = 1 then 'FISICA AE' ");
		stringSqlQuery.append("                             when vcp.tp = 1 and (f.actividad_empresarial is null or f.actividad_empresarial = 2) then 'FISICA' ");
		stringSqlQuery.append("                             else 'MORAL' end tipo_persona    ");
		stringSqlQuery.append("                    ,   cpr.descripcion, paf.garantia_estetica , paf.plus_key, paf.cero_deducible, paf.llanta_rin, paf.asistencia_funeraria, paf.car_cover ");
	}

	
	
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("                FROM operaciones o ");
		stringSqlQuery.append("               INNER JOIN fmatf_t_cat_propietario         cpr  ON  o.id_propietario         =  cpr.id_propietario ");
		stringSqlQuery.append("               INNER JOIN prospecto_operaciones            po  ON  o.id_pros_oper           =  po.id_pros_oper ");
		stringSqlQuery.append("               inner join vw_clientes_prospecto vcp on o.id_pros_oper           =  vcp.id_pros_oper ");
		stringSqlQuery.append("                LEFT JOIN FISICAS                           F  ON  TRIM(PO.RFC)             =  TRIM(F.RFC) ");
		stringSqlQuery.append("                LEFT JOIN MORALES                           M  ON  TRIM(PO.RFC)             =  TRIM(M.RFC) ");
		stringSqlQuery.append("                LEFT JOIN cat_status_operacion             so  ON  po.cve_status            =  so.cve_status ");
		stringSqlQuery.append("                LEFT JOIN datos_per_niveles              dper  ON  dper.id_datos_per_nivel  =  po.id_datos_per_nivel ");
		stringSqlQuery.append("                LEFT JOIN vw_pros_accesorios_financiados  paf  ON  paf.id_pros_oper         =  o.id_pros_oper ");
		stringSqlQuery.append("                LEFT JOIN vw_tasas_operaciones             ts  ON  o.id_oper                =  ts.id_oper ");
		stringSqlQuery.append("                LEFT JOIN vw_saldos_cartera                sc  ON  o.id_oper                =  sc.id_oper ");
		stringSqlQuery.append("                LEFT JOIN (SELECT ta.id_oper, ");
		stringSqlQuery.append("                                  MIN(CASE WHEN ta.desc_status_recibo = 'Impagado' OR ta.desc_status_recibo = 'Parcial' ");
		stringSqlQuery.append("                                           THEN ta.fecha_fin + 1 ");
		stringSqlQuery.append("                                           ELSE CAST(NULL AS DATE) ");
		stringSqlQuery.append("                                      END)                                   fecha_exigibilidad, ");
		stringSqlQuery.append("                                  SUM(CASE WHEN ta.desc_status_recibo = 'Impagado' OR ta.desc_status_recibo = 'Parcial' ");
		stringSqlQuery.append("                                           THEN 1 ");
		stringSqlQuery.append("                                           ELSE 0 ");
		stringSqlQuery.append("                                      END)                                   recibos_impagados, ");
		stringSqlQuery.append("                                  SUM(CASE WHEN ta.desc_status_recibo = 'Impagado' OR ta.desc_status_recibo = 'Parcial' ");
		stringSqlQuery.append("                                           THEN ta.amortizacion + ta.extra + ta.interes + ta.iva - ta.Pago_Nominal  "); //-- Se agrega el campo ta.extra a la suma del adeudo
		stringSqlQuery.append("                                           ELSE 0 ");
		stringSqlQuery.append("                                      END)                                   impagados ");
		stringSqlQuery.append("                             FROM      vw_tabla_amortiza        ta ");
		stringSqlQuery.append("                            INNER JOIN vw_fecha_periodo_conta   pc  ON  ta.fecha_fin + 1 <= pc.fecha_fin AND pc.abierto = 'S' ");
		stringSqlQuery.append("                            GROUP BY ta.id_oper)          cri  ON  o.id_oper      = cri.id_oper ");
		stringSqlQuery.append("                LEFT JOIN vw_insolvencias                  ns  ON  o.id_oper      = ns.id_oper ");
		stringSqlQuery.append("                LEFT JOIN vw_comision_cedida_inicial      cci  ON  o.id_oper      = cci.id_oper ");
		
		stringSqlQuery.append("                LEFT JOIN cat_nivel_1                     cn1  ON  cn1.id_nivel_1 = dper.id_nivel_1 ");
		stringSqlQuery.append("                LEFT JOIN cat_nivel_2                     cn2  ON  cn2.id_nivel_1 = dper.id_nivel_1 and cn2.id_nivel_2 = dper.id_nivel_2 "); 
		stringSqlQuery.append("                LEFT JOIN cat_nivel_3                     cn3  ON  cn3.id_nivel_1 = dper.id_nivel_1 and cn3.id_nivel_2 = dper.id_nivel_2 and cn3.id_nivel_3 = dper.id_nivel_3 ");
		stringSqlQuery.append("                LEFT JOIN cat_nivel_4                     cn4  ON  cn4.id_nivel_1 = dper.id_nivel_1 and cn4.id_nivel_2 = dper.id_nivel_2 and cn4.id_nivel_3 = dper.id_nivel_3 and cn4.id_nivel_4 = dper.id_nivel_4 ");
		
		stringSqlQuery.append("                LEFT JOIN (SELECT pvc.id_pros_oper, ");
		stringSqlQuery.append("                                  tarif.comision_prescriptor || '%'   com_pres, ");
		stringSqlQuery.append("                                  tarif.comision_apertura||'%'        com_aper, ");
		stringSqlQuery.append("                                  SUM(rmc.monto)                      Monto_financiado, ");
		stringSqlQuery.append("                                  SUM(CASE WHEN rmc.id_opcion_accesorio = 4 ");
		stringSqlQuery.append("                                           THEN monto ");
		stringSqlQuery.append("                                           ELSE 0 ");
		stringSqlQuery.append("                                      END)                            Comision_Apertura, ");
		stringSqlQuery.append("                                  MAX(ct.plazo)                       plazo, ");
		stringSqlQuery.append("                                  ct.enganche, ");
		stringSqlQuery.append("                                  ROUND((((ct.enganche) * 100) / ct.valor_vehiculo), 2)||'%'   porcentaje_enganche, ");
		stringSqlQuery.append("                                  pr.nombre proveedor ");
		stringSqlQuery.append("                             FROM      vw_pros_vehiculo_cotizacion    pvc ");
		stringSqlQuery.append("                            INNER JOIN residencia_movtos_cotizacion   rmc  ON  pvc.id_cotizacion        =  rmc.id_cotizacion ");
		stringSqlQuery.append("                            INNER JOIN cotizaciones                    ct  ON  pvc.id_cotizacion        =  ct.id_cotizacion ");
		stringSqlQuery.append("                            INNER JOIN condiciones_tarifa           tarif  ON  tarif.id_condicion       =  ct.id_condicion ");
		stringSqlQuery.append("                            INNER JOIN rel_pago_proveedor             ppr  ON  ct.id_cotizacion         =  ppr.id_cotizacion ");
		stringSqlQuery.append("                                                                          AND  ppr.id_opcion_accesorio  =  1 ");
		stringSqlQuery.append("                            INNER JOIN cat_proveedores                 pr  ON  ppr.id_proveedor         =  pr.id_proveedor ");
		stringSqlQuery.append("                            WHERE rmc.id_forma_liquidacion  = 1 ");
		stringSqlQuery.append("                            GROUP BY pvc.id_pros_oper, ");
		stringSqlQuery.append("                                     tarif.comision_prescriptor, ");
		stringSqlQuery.append("                                     tarif.comision_apertura, ");
		stringSqlQuery.append("                                     ct.enganche, ct.enganche, ");
		stringSqlQuery.append("                                     ct.valor_vehiculo, ");
		stringSqlQuery.append("                                     pr.nombre) af ON o.id_pros_oper = af.id_pros_oper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwCartera.class);
	}
	

}
