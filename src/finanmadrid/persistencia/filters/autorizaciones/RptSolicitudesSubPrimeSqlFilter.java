package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSolicitudesSubPrime;

public class RptSolicitudesSubPrimeSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public RptSolicitudesSubPrimeSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public RptSolicitudesSubPrimeSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pro.id_pros_oper solicitud ");
		stringSqlQuery.append(" ,to_char(pro.FECHA_ENTRADA,'dd/mm/yyyy') fecha_captura_sistema ");
		stringSqlQuery.append(" ,to_char(asp.fecha_asignacion,'dd/mm/yyyy') fecha_asignacion_analisis  ");
		stringSqlQuery.append(" ,vw.rfc  ");
		stringSqlQuery.append(" ,vw.nombre||' '||vw.paterno||' '||' '||vw.materno cliente ");
		stringSqlQuery.append(" ,case when dpnPre.Paterno is null then dpnPre.Nombre else dpnPre.Nombre || ' ' ||dpnPre.Paterno || ' ' ||dpnPre.materno end prescriptor  ");
		stringSqlQuery.append(" , ASESOR.oficina ");
		stringSqlQuery.append(" , ASESOR.asesor ");
		stringSqlQuery.append(" , TO_CHAR(vwm.monto,'$9,999,999.99') importe_financiado ");
		stringSqlQuery.append(" , cate.descripcion estatus_solicitud  ");
		stringSqlQuery.append(" , cam.descripcion marca  ");
		stringSqlQuery.append(" , camo.descripcion unidad ");
		stringSqlQuery.append(" , ve.anio  modelo ");
		stringSqlQuery.append(" , c.plazo ");
		stringSqlQuery.append(" ,ROUND((((c.enganche) * 100) / c.valor_vehiculo), 2)||'%' porcentaje_enganche  ");
		stringSqlQuery.append(" ,cat.nombre proveedor ");
		
		stringSqlQuery.append("  ,case when fi.actividad_empresarial = 2 then 'PF' else 'PFAE' end tipo_personalidad ");
		stringSqlQuery.append("  ,TO_CHAR(c.valor_vehiculo,'$9,999,999.99') valor_vehiculo   ");
		stringSqlQuery.append(" ,tari.nombre plan_tarifa ");
		stringSqlQuery.append(" ,TO_CHAR(condi.tasa_base,'9,999,999.99')||'%' tasa  ");
		stringSqlQuery.append(" ,case when vwfinan.seguro_auto > 0 then TO_CHAR(vwfinan.seguro_auto,'$9,999,999.99') else TO_CHAR(vwfinan.otros_gastos,'$9,999,999.99') end costo_seguro ");
		stringSqlQuery.append(" ,tipo.descripcion tipo_seguro ");
		stringSqlQuery.append(" ,case when vwfinan.seguro_auto > 0 then 'FINANCIADO' else 'CONTADO' end forma_pago ");
		stringSqlQuery.append(" ,nvl(pro.nombre_aseguradora,'') nombre_aseguradora ");
		stringSqlQuery.append(" ,'ADMISIONES' area_interna ");

		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from prospecto_operaciones pro ");
		stringSqlQuery.append(" left join FMATF_T_CAT_TIPO_POLIZA tipo on pro.id_tipo_poliza = tipo.id_tipo_poliza ");
		stringSqlQuery.append(" left outer join asigna_sol_prescriptor asp on pro.id_pros_oper = asp.id_pros_oper ");
		stringSqlQuery.append(" inner join Datos_Per_Niveles dpnPre on pro.id_datos_per_nivel =  dpnPre.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion hh on pro.id_pros_oper = hh.id_pros_oper  ");
		stringSqlQuery.append(" inner join cotizaciones c on hh.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append(" left join REL_PAGO_PROVEEDOR rel on hh.id_cotizacion = rel.id_cotizacion and rel.id_opcion_accesorio = 1    ");
		stringSqlQuery.append(" left join cat_proveedores cat on rel.id_proveedor = cat.id_proveedor    ");
		stringSqlQuery.append(" inner join vehiculos ve on hh.id_vehiculo = ve.id_vehiculo  ");
		stringSqlQuery.append(" inner join cat_modelos camo on ve.cve_modelo =camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio  ");
		stringSqlQuery.append(" inner join cat_marcas cam on ve.cve_marca = cam.cve_marca  ");
		stringSqlQuery.append(" inner join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo  ");
		stringSqlQuery.append(" inner join CAT_STATUS_OPERACION cate on pro.cve_status = cate.cve_status ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vw on pro.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO vwm on pro.id_pros_oper = vwm.id_pros_oper   ");
		
		stringSqlQuery.append(" inner join CONDICIONES_TARIFA condi on c.id_condicion = condi.id_condicion ");
		stringSqlQuery.append(" inner join cat_tarifas tari on condi.cve_tarifa = tari.cve_tarifa ");
		stringSqlQuery.append(" inner join REL_TARIFA_CANAL cana on tari.cve_tarifa = cana.cve_tarifa ");
		
		stringSqlQuery.append(" left join VW_PROS_ACCESORIOS_FINANCIADOS vwfinan on pro.id_pros_oper = vwfinan.id_pros_oper ");
		stringSqlQuery.append(" left outer join fisicas fi on vw.id_persona = fi.id_persona ");
		stringSqlQuery.append(" left join REL_PAGO_PROVEEDOR rel on hh.id_cotizacion = rel.id_cotizacion and rel.id_opcion_accesorio = 1  ");
		stringSqlQuery.append("	left join cat_proveedores cat on rel.id_proveedor = cat.id_proveedor ");
		
		
		stringSqlQuery.append(" inner join(   ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pro.id_pros_oper  ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina     ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor    ");
		stringSqlQuery.append(" from prospecto_operaciones pro   ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1       ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null       ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5       ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)      ");
		stringSqlQuery.append(" )ASESOR on   pro.id_pros_oper = ASESOR.id_pros_oper   ");
		stringSqlQuery.append(" where pro.FECHA_ENTRADA between to_date('"+fechaInicioreporteRiesgo+"','dd/mm/yyyy') and to_date('"+fechaFinreporteRiesgo+"','dd/mm/yyyy')  and cana.cve_canal = 4   order by pro.id_pros_oper asc  ");
		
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
		query.addEntity(SqlSolicitudesSubPrime.class);
	}
	


}



