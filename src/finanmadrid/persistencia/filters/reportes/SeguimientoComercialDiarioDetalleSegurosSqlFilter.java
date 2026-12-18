package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioDetalleSeguros;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioDetalleSegurosSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioDetalleSegurosSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select oper.id_pros_oper SOLICITUD, ");
		stringSqlQuery.append(" to_char(oper.fecha_activacion,'YYYY/MM/DD') FECHA_ACTIVACION_CONTRATO, ");
		stringSqlQuery.append(" oper.numero_contrato CONTRATO, ");
		stringSqlQuery.append(" case when pr.tipo_accesorio = 9 then  ");
		stringSqlQuery.append(" (select mo.razon_social  ");
		stringSqlQuery.append(" from morales mo  ");
		stringSqlQuery.append(" where pr.id_persona = mo.id_persona) ");
		stringSqlQuery.append(" else ");
		stringSqlQuery.append(" (select trim(fi.nombre) || ' ' ||trim(fi.paterno) || ' ' || trim (fi.materno)  ");
		stringSqlQuery.append(" from fisicas fi  ");
		stringSqlQuery.append(" where pr.id_persona = fi.id_persona) ");
		stringSqlQuery.append(" end TITULAR, ");
		stringSqlQuery.append(" cn1.descripcion OFICINA, ");
		stringSqlQuery.append(" (select dpn_a.nombre || ' ' || dpn_a.paterno || ' ' || dpn_a.materno ");
		stringSqlQuery.append(" from datos_per_niveles dpn_a  ");
		stringSqlQuery.append(" where dpn_a.id_nivel_1 = dpn.id_nivel_1 ");
		stringSqlQuery.append(" and dpn_a.id_nivel_2 = dpn.id_nivel_2 ");
		stringSqlQuery.append(" and dpn_a.id_nivel_3 is null ");
		stringSqlQuery.append(" )ASESOR_FMM, ");
		
		
		stringSqlQuery.append(" case when seguro_ext.id_pros_oper is not null then ca_ext.descripcion else (  case when  SEGURO_EXTERNO.id_pros_oper is null then pr_op.nombre_aseguradora else ca.descripcion end  ) end ASEGURADORA_AUTO_CERRO, ");
		
//		stringSqlQuery.append(" case when (select caf.descripcion ");
//		stringSqlQuery.append(" from  residencia_movtos_cotizacion re,  ");
//		stringSqlQuery.append(" cat_opciones_accesorios coa, ");
//		stringSqlQuery.append(" cat_accesorios_financiados caf ");
//		stringSqlQuery.append(" where re.id_cotizacion =  ve_co.id_cotizacion ");
//		stringSqlQuery.append(" and re.id_opcion_accesorio = coa.id_opcion_accesorio ");
//		stringSqlQuery.append(" and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
//		stringSqlQuery.append(" and coa.id_accesorio_financiado = 8) is not null ");
//		stringSqlQuery.append(" then ca.descripcion ");
//		stringSqlQuery.append(" else pr_op.nombre_aseguradora ");
//		stringSqlQuery.append(" end ASEGURADORA_AUTO_CERRO, ");
		
		stringSqlQuery.append(" pr_op.seguro_gratis SEGURO_GRATIS, ");
		stringSqlQuery.append(" case when pr_op.seguro_gratis is not null ");
		stringSqlQuery.append(" then pr_op.seguro_gratis "); 
		stringSqlQuery.append(" when (select sum(rmc.monto) ");
		stringSqlQuery.append(" from residencia_movtos_cotizacion rmc  ");
		stringSqlQuery.append(" where rmc.id_cotizacion = ve_co.id_cotizacion  ");
		stringSqlQuery.append(" and rmc.id_forma_liquidacion = 2  ");
		stringSqlQuery.append(" and rmc.id_opcion_accesorio in(3,8)  ");
		stringSqlQuery.append(" ) is not null ");
		stringSqlQuery.append(" then 'CONTADO' ");
		stringSqlQuery.append(" else 'Financiado' ");
		stringSqlQuery.append(" end F_PAGO,  ");
		stringSqlQuery.append(" (select caf.descripcion ");
		stringSqlQuery.append(" from residencia_movtos_cotizacion re, "); 
		stringSqlQuery.append(" cat_opciones_accesorios coa, ");
		stringSqlQuery.append(" cat_accesorios_financiados caf ");
		stringSqlQuery.append(" where re.id_cotizacion =  ve_co.id_cotizacion "); 
		stringSqlQuery.append(" and re.id_opcion_accesorio = coa.id_opcion_accesorio ");   
		stringSqlQuery.append(" and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");   
		stringSqlQuery.append(" and coa.id_accesorio_financiado = 8 ");   
		stringSqlQuery.append(" ) SEGURO_ESPECIAL, ");
		stringSqlQuery.append(" case when pr_op.seguro_gratis is not null ");
		stringSqlQuery.append(" then pr_op.seguro_gratis "); 
		stringSqlQuery.append(" when (select caf.descripcion ");    
		stringSqlQuery.append(" from residencia_movtos_cotizacion re, "); 
		stringSqlQuery.append(" cat_opciones_accesorios coa, ");
		stringSqlQuery.append(" cat_accesorios_financiados caf ");
		stringSqlQuery.append(" where re.id_cotizacion =  ve_co.id_cotizacion "); 
		stringSqlQuery.append(" and re.id_opcion_accesorio = coa.id_opcion_accesorio ");   
		stringSqlQuery.append(" and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");   
		stringSqlQuery.append(" and coa.id_accesorio_financiado = 8 ");
		stringSqlQuery.append(" and re.monto > 1 ");   
		stringSqlQuery.append(" ) is not null "); 
		stringSqlQuery.append(" then 'Seguro Especial' ");
		stringSqlQuery.append(" else 'FinanMadrid' ");
		stringSqlQuery.append(" end ORIGEN, ");
		stringSqlQuery.append(" case when pr_op.seguro_gratis is not null ");
		stringSqlQuery.append(" or (select caf.descripcion ");    
		stringSqlQuery.append(" from residencia_movtos_cotizacion re, "); 
		stringSqlQuery.append(" cat_opciones_accesorios coa, ");
		stringSqlQuery.append(" cat_accesorios_financiados caf ");
		stringSqlQuery.append(" where re.id_cotizacion =  ve_co.id_cotizacion "); 
		stringSqlQuery.append(" and re.id_opcion_accesorio = coa.id_opcion_accesorio ");   
		stringSqlQuery.append(" and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");   
		stringSqlQuery.append(" and coa.id_accesorio_financiado = 8 ");
		stringSqlQuery.append(" and re.monto > 1 ");   
		stringSqlQuery.append(" ) is not null ");  
		stringSqlQuery.append(" then null ");
		stringSqlQuery.append(" else ctb.descripcion ");
		stringSqlQuery.append(" end TIPO_BROKER, ");
		stringSqlQuery.append(" CASE WHEN (oper.fecha_vencimiento_poliza - oper.fecha_activacion) < 375 THEN 'ANUAL'  ");
		stringSqlQuery.append(" else 'MULTIANUAL'  ");
		stringSqlQuery.append(" END TIPO_POLIZA, ");
		stringSqlQuery.append(" fcs.derecho_poliza DERECHO_POLIZA, ");
		stringSqlQuery.append(" fcs.prima_neta PRIMA_NETA, ");
		stringSqlQuery.append(" fcs.iva IVA_PRIMA_NETA, ");
		stringSqlQuery.append(" fcs.prima_total MONTO_SEGURO_FINANCIADO_AUTO, ");
		stringSqlQuery.append(" (select sum(rmc.monto) ");
		stringSqlQuery.append(" from residencia_movtos_cotizacion rmc  ");
		stringSqlQuery.append(" where rmc.id_cotizacion = ve_co.id_cotizacion  ");
		stringSqlQuery.append(" and rmc.id_forma_liquidacion = 2  ");
		stringSqlQuery.append(" and rmc.id_opcion_accesorio in(3,8)  ");
		stringSqlQuery.append(" ) MONTO_SEGURO_CONTADO, ");              
		stringSqlQuery.append(" oper.poliza POLIZA_AUTO, ");
		stringSqlQuery.append(" to_char(oper.fecha_firma,'YYYY/MM/DD') FECHA_INICIO_POLIZA, ");
		stringSqlQuery.append(" to_char(oper.fecha_vencimiento_poliza,'YYYY/MM/DD') FECHA_VENCIMIENTO_POLIZA,  ");   
		stringSqlQuery.append(" poliv.ref_poliza POLIZA_VIDA, ");
		stringSqlQuery.append(" paf.Seguro_Vida MONTO_SEGURO_VIDA, ");  
		stringSqlQuery.append(" paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append(" paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover IMPORTE_FINANCIADO, ");
		stringSqlQuery.append(" cot.plazo PLAZO, ");
		stringSqlQuery.append(" (select cat.nombre ");
		stringSqlQuery.append(" from condiciones_tarifa ct, cat_tarifas cat ");
		stringSqlQuery.append(" where ct.id_condicion = cot.id_condicion ");
		stringSqlQuery.append(" and ct.cve_tarifa = cat.cve_tarifa ");
		stringSqlQuery.append(" ) PRODUCTO, ");
		stringSqlQuery.append(" cot.valor_vehiculo VALOR_FACTURA,  ");
		stringSqlQuery.append(" case when pr_op.seguro_gratis is not null ");
		stringSqlQuery.append(" or (select caf.descripcion  ");
		stringSqlQuery.append(" from residencia_movtos_cotizacion re, "); 
		stringSqlQuery.append(" cat_opciones_accesorios coa, ");
		stringSqlQuery.append(" cat_accesorios_financiados caf ");
		stringSqlQuery.append(" where re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append(" and re.id_opcion_accesorio = coa.id_opcion_accesorio  ");
		stringSqlQuery.append(" and coa.id_accesorio_financiado = caf.id_accesorio_financiado  ");
		stringSqlQuery.append(" and coa.id_accesorio_financiado = 8 ");
		stringSqlQuery.append(" and re.monto > 1 ");
		stringSqlQuery.append(" ) is not null ");
		stringSqlQuery.append(" then null ");
		stringSqlQuery.append(" else pr_op.nombre_paquete  ");
		stringSqlQuery.append(" end PAQUETE, ");
		stringSqlQuery.append(" case when to_char(oper.fecha_firma,'DD') <= '25'  ");
		stringSqlQuery.append(" then to_char(ADD_MONTHS(LAST_DAY(oper.fecha_firma),cot.plazo),'YYYY/MM/DD') ");
		stringSqlQuery.append(" ELSE to_char(ADD_MONTHS(LAST_DAY(oper.fecha_firma),(cot.plazo+1)),'YYYY/MM/DD')  ");
		stringSqlQuery.append(" end FECHA_FINAL_CONTRATO,  ");
		stringSqlQuery.append(" ve.serie SERIE, ");
		
		stringSqlQuery.append("	origen_ext.descripcion ORIGEN_2, ");
		stringSqlQuery.append("	broker_ext.descripcion TIPO_BROKER_2 ");

		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

//		stringSqlQuery.append(" from operaciones oper, ");
//		stringSqlQuery.append(" prospecto_operaciones pr_op, ");
//		stringSqlQuery.append(" prospecto pr, ");
//		stringSqlQuery.append(" datos_per_niveles dpn, ");
//		stringSqlQuery.append(" cat_nivel_1 cn1, ");
//		stringSqlQuery.append(" fmatf_t_cat_aseguradoras ca, ");
//		stringSqlQuery.append(" fmatf_t_cat_tipo_broker ctb, ");
//		stringSqlQuery.append(" vw_pros_accesorios_financiados paf, ");
//		stringSqlQuery.append(" vw_pros_vehiculo_cotizacion ve_co, ");
//		stringSqlQuery.append(" vehiculos ve, ");
//		stringSqlQuery.append(" cotizaciones cot, ");
//		stringSqlQuery.append(" FMATF_T_REF_POLIZAS poliv ");
	
		
		stringSqlQuery.append(" from operaciones oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones pr_op on oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append(" inner join prospecto pr on oper.id_pros_oper = pr.id_pros_oper and pr.tipo_accesorio in (4,9) and pr.id_rol = 1 and pr.status_activo = 'S'   ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn on pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_nivel_1 cn1 on dpn.id_nivel_1 = cn1.id_nivel_1 ");
		stringSqlQuery.append(" inner join fmatf_t_cat_aseguradoras ca on oper.id_aseguradora = ca.id_aseguradora ");
		stringSqlQuery.append(" left join fmatf_t_cat_tipo_broker ctb on pr_op.id_tipo_broker = ctb.id_tipo_broker ");
		stringSqlQuery.append(" inner join vw_pros_accesorios_financiados paf on pr_op.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion ve_co on pr_op.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append(" inner join vehiculos ve on ve_co.id_vehiculo = ve.id_vehiculo ");
		stringSqlQuery.append(" inner join cotizaciones cot on cot.id_cotizacion = ve_co.id_cotizacion  ");
		stringSqlQuery.append(" left join FMATF_T_REF_POLIZAS poliv on ve_co.id_cotizacion = poliv.id_cotizacion ");
		
		stringSqlQuery.append(" left join fmatf_t_seguro_externo seguro_ext on pr_op.id_pros_oper = seguro_ext.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_cat_origen_seguro_externo origen_ext on seguro_ext.id_origen_seguro_externo = origen_ext.id_origen_seguro_externo ");
		stringSqlQuery.append(" left join fmatf_cat_broker_seguro_externo broker_ext on seguro_ext.id_broker_seguro_externo = broker_ext.id_broker_seguro_externo ");
		stringSqlQuery.append(" left join fmatf_t_cat_aseguradoras ca_ext on seguro_ext.id_aseguradora = ca_ext.id_aseguradora  ");
		stringSqlQuery.append(" left join prospecto prs on prs.id_pros_oper = oper.id_pros_oper and prs.status_activo = 'S' and prs.tipo_accesorio = 25 ");
				stringSqlQuery.append(" left join fmatf_t_cotizacion_seguro fcs on fcs.id_cotizacion_seguro = prs.id_accesorio ");
	
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" vw_pro.id_pros_oper ");
		stringSqlQuery.append(" ,pro.nombre_aseguradora ");
		stringSqlQuery.append(" from vw_pros_vehiculo_cotizacion vw_pro ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on vw_pro.id_pros_oper =pro.id_pros_oper ");
		stringSqlQuery.append(" left join residencia_movtos_cotizacion re on vw_pro.id_cotizacion = re.id_cotizacion  ");
		stringSqlQuery.append(" left join cat_opciones_accesorios coa on re.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append(" left join cat_accesorios_financiados caf on coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append(" where re.ID_OPCION_ACCESORIO = 8 ");
		stringSqlQuery.append(" )SEGURO_EXTERNO on oper.id_pros_oper = SEGURO_EXTERNO.id_pros_oper ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
//		stringSqlQuery.append(" where oper.id_pros_oper = pr_op.id_pros_oper ");
//		stringSqlQuery.append(" and oper.id_pros_oper = pr.id_pros_oper ");
//		stringSqlQuery.append(" and oper.id_aseguradora = ca.id_aseguradora ");
//		stringSqlQuery.append(" and pr_op.id_tipo_broker = ctb.id_tipo_broker (+) ");
//		stringSqlQuery.append(" and ve_co.id_cotizacion = poliv.id_cotizacion (+) ");
//		stringSqlQuery.append(" and ve_co.id_vehiculo = ve.id_vehiculo ");
//		stringSqlQuery.append(" and pr.tipo_accesorio in (4,9)  ");
//		stringSqlQuery.append(" and pr.id_rol = 1  ");
//		stringSqlQuery.append(" and pr.status_activo = 'S'  ");
//		stringSqlQuery.append(" and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
//		stringSqlQuery.append(" and dpn.id_nivel_1 = cn1.id_nivel_1  ");
//		stringSqlQuery.append(" and oper.id_pros_oper = paf.id_pros_oper  ");
//		stringSqlQuery.append(" and oper.id_pros_oper = ve_co.id_pros_oper ");
//		stringSqlQuery.append(" and cot.id_cotizacion = ve_co.id_cotizacion ");
//		stringSqlQuery.append(" and pr_op.cve_status not in (24,16)  ");
		
		stringSqlQuery.append(" where pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append(" and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append(" and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by to_char(oper.fecha_activacion,'YYYY/MM/DD'), cn1.descripcion, ASESOR_FMM ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioDetalleSeguros.class);
		
	}
}

