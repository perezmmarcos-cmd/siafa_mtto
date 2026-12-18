package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteEvaluacionCiScore;


public class ReporteEvaluacionCiScoreSqlFilter extends SqlFilter {
	private String fechaInicio;
	private String fechaFin;
	private String repetitivo;
	
	
	
	
	public ReporteEvaluacionCiScoreSqlFilter(String fechaInicio, String fechaFin, String repetitivo) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.repetitivo = repetitivo;
	}


	public ReporteEvaluacionCiScoreSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" base.SOLICITUD  ");
		stringSqlQuery.append(" ,base.TITULAR  ");
		stringSqlQuery.append(" ,base.OFICINA  ");
		stringSqlQuery.append(" ,base.ASESOR_FMM  ");
		stringSqlQuery.append(" ,base.FECHA_ASIGNACION  ");
		stringSqlQuery.append(" ,base.IMPORTE_FINANCIADO  ");
		stringSqlQuery.append(" ,base.ESTATUS  ");
		stringSqlQuery.append(" ,COMPLEMENTO.fecha_captura  ");
		stringSqlQuery.append(" ,COMPLEMENTO.cliente  ");
		stringSqlQuery.append(" ,COMPLEMENTO.prescriptor  ");
		stringSqlQuery.append(" ,COMPLEMENTO.dictamen  ");
		stringSqlQuery.append(" ,COMPLEMENTO.marca  ");
		stringSqlQuery.append(" ,COMPLEMENTO.anio  ");
		stringSqlQuery.append(" ,COMPLEMENTO.modelo  ");
		stringSqlQuery.append(" ,COMPLEMENTO.tipo_vehiculo  ");
		stringSqlQuery.append(" ,COMPLEMENTO.uso  ");
		stringSqlQuery.append(" ,COMPLEMENTO.tasa  ");
		stringSqlQuery.append(" ,COMPLEMENTO.nombre  ");
		stringSqlQuery.append(" ,COMPLEMENTO.tipo_plan  ");
		stringSqlQuery.append(" ,COMPLEMENTO.estado  ");
		stringSqlQuery.append(" ,COMPLEMENTO.localidad  ");
		stringSqlQuery.append(" ,COMPLEMENTO.pr  ");
		stringSqlQuery.append(" ,COMPLEMENTO.vendedor  ");
		stringSqlQuery.append(" ,COMPLEMENTO.sucursal_ci  ");
		stringSqlQuery.append(" ,COMPLEMENTO.regional_ci  ");
		stringSqlQuery.append(" ,tripa.tipo_empleo ");
		stringSqlQuery.append(" ,tripa.tipo_empleo_puntos ");
		stringSqlQuery.append(" ,tripa.arraigo_laboral ");
		stringSqlQuery.append(" ,tripa.arraigo_laboral_puntos ");
		stringSqlQuery.append(" ,tripa.enganche ");
		stringSqlQuery.append(" ,tripa.enganche_puntos ");
		stringSqlQuery.append(" ,tripa.capacidad_pago ");
		stringSqlQuery.append(" ,tripa.capacidad_pago_puntos ");
		stringSqlQuery.append(" ,tripa.bc_score ");
		stringSqlQuery.append(" ,tripa.bc_score_puntos ");
		stringSqlQuery.append(" ,tripa.estado_domicilio ");
		stringSqlQuery.append(" ,tripa.estado_domicilio_puntos ");
		stringSqlQuery.append(" ,tripa.dictamen_CiScore_Titular ");
		stringSqlQuery.append(" ,tripa.puntos_score ");
		stringSqlQuery.append(" ,tripa.credito_arraigo_vivienda ");
		stringSqlQuery.append(" ,tripa.credito_arraigo_vivienda_puntos ");
		stringSqlQuery.append(" ,tripa.credito_arraigo_empleo ");
		stringSqlQuery.append(" ,tripa.credito_arraigo_empleo_puntos ");
		stringSqlQuery.append(" ,tripa.credito_edad ");
		stringSqlQuery.append(" ,tripa.credito_edad_puntos ");
		stringSqlQuery.append(" ,tripa.credito_comportamiento_bc ");
		stringSqlQuery.append(" ,tripa.credito_comportamiento_bc_puntos ");
		stringSqlQuery.append(" ,tripa.scoring_Variables_Credito_Titular ");
		stringSqlQuery.append(" ,tripa.semaforo_titular dictamen_semaforo_titular ");
		stringSqlQuery.append(" ,tripa.aval_credito_capacidad_pago ");
		stringSqlQuery.append(" ,tripa.aval_credito_capacidad_pago_puntos ");
		stringSqlQuery.append(" ,tripa.aval_credito_arraigo_vivienda ");
		stringSqlQuery.append(" ,tripa.aval_credito_arraigo_vivienda_puntos ");
		stringSqlQuery.append(" ,tripa.aval_credito_arraigo_empleo ");
		stringSqlQuery.append(" ,tripa.aval_credito_arraigo_empleo_puntos ");
		stringSqlQuery.append(" ,tripa.aval_credito_edad ");
		stringSqlQuery.append(" ,tripa.aval_credito_edad_puntos ");
		stringSqlQuery.append(" ,tripa.aval_credito_comportamiento_bc ");
		stringSqlQuery.append(" ,tripa.aval_credito_comportamiento_bc_puntos ");
		stringSqlQuery.append(" ,tripa.scoring_Variables_Credito_Aval ");
		stringSqlQuery.append(" ,COMPLEMENTO.proveedor ");
		
		stringSqlQuery.append(" ,case when recha.MAL_HISTORIAL_DE_CREDITO is not null then 'X' else '' end MAL_HISTORIAL_DE_CREDITO ");
		stringSqlQuery.append(" ,case when recha.DOCUMENTACION_INCONGRUENTE is not null then 'X' else '' end DOCUMENTACION_INCONGRUENTE  ");
		stringSqlQuery.append(" ,case when recha.ESTUDIO_NEGATIVO is not null then 'X' else '' end ESTUDIO_NEGATIVO  ");
		stringSqlQuery.append(" ,case when recha.VERIFICACION_DE_DATOS_NEGATIVO is not null then 'X' else '' end VERIFICACION_DE_DATOS_NEGATIVO  ");
		stringSqlQuery.append(" ,case when recha.SIN_CAPACIDAD_DE_PAGO is not null then 'X' else '' end SIN_CAPACIDAD_DE_PAGO  ");
		stringSqlQuery.append(" ,case when recha.USO_DE_VEHICULO is not null then 'X' else '' end USO_DE_VEHICULO  ");
		stringSqlQuery.append(" ,case when recha.ARRAIGO_MENOR_A_POLITICAS is not null then 'X' else '' end ARRAIGO_MENOR_A_POLITICAS  ");
		stringSqlQuery.append(" ,case when recha.FUERA_DE_POLITICAS is not null then 'X' else '' end FUERA_DE_POLITICAS  ");
		stringSqlQuery.append(" ,case when recha.ALTO_RIESGO_EXCESO_DE_CONSULTAS is not null then 'X' else '' end ALTO_RIESGO_EXCESO_DE_CONSULTAS  ");
		stringSqlQuery.append(" ,case when recha.ALTO_RIESGO_ALTO_PORCENTAJE_DE_UTILIZAION_EN_CUENTAS_REVOLVENTES is not null then 'X' else '' end ALTO_RIESGO_ALTO_PORCENTAJE_DE_UTILIZAION_EN_CUENTAS_REVOLVENTES  ");
		stringSqlQuery.append(" ,case when recha.ALTO_RIESGO_DIFERENTES_DOMICILIOS_Y_ACTIVIDADES_EN_BC is not null then 'X' else '' end  ALTO_RIESGO_DIFERENTES_DOMICILIOS_Y_ACTIVIDADES_EN_BC ");
		stringSqlQuery.append(" ,case when recha.ALTO_RIESGO_MULTIPLES_CUENTAS_DE_RECIENTE_APERTURA is not null then 'X' else '' end ALTO_RIESGO_MULTIPLES_CUENTAS_DE_RECIENTE_APERTURA  ");
		
		if("ACTIVO".equals(repetitivo)) {
			stringSqlQuery.append(" ,case when repe.id_pros_oper is not null then 'REPETITIVO' else null end repetitivo ");
			stringSqlQuery.append(" ,case when buen.id_pros_oper is not null then 'BUEN_PERFIL' else null end buen_perfil ");
			
		}else {
			stringSqlQuery.append(" ,null repetitivo ");
			stringSqlQuery.append(" ,null buen_perfil ");
		}
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


		stringSqlQuery.append(" from (  ");
		stringSqlQuery.append(" select asp.id_pros_oper SOLICITUD,   ");
		stringSqlQuery.append(" case when pr.tipo_accesorio = 9 then    ");
		stringSqlQuery.append(" (select mo.razon_social    ");
		stringSqlQuery.append(" from morales mo    ");
		stringSqlQuery.append(" where pr.id_persona = mo.id_persona)   ");
		stringSqlQuery.append(" else   ");
		stringSqlQuery.append(" (select trim(fi.nombre) || ' ' ||trim(fi.paterno) || ' ' || trim (fi.materno)    ");
		stringSqlQuery.append(" from fisicas fi    ");
		stringSqlQuery.append(" where pr.id_persona = fi.id_persona)   ");
		stringSqlQuery.append(" end TITULAR,   ");
		stringSqlQuery.append(" cn1.descripcion OFICINA,   ");
		stringSqlQuery.append(" (select dpn_a.nombre || ' ' || dpn_a.paterno || ' ' || dpn_a.materno   ");
		stringSqlQuery.append(" from datos_per_niveles dpn_a   ");
		stringSqlQuery.append(" where dpn_a.id_nivel_1 = dpn.id_nivel_1   ");
		stringSqlQuery.append(" and dpn_a.id_nivel_2 = dpn.id_nivel_2   ");
		stringSqlQuery.append(" and dpn_a.id_nivel_3 is null   ");
		stringSqlQuery.append(" ) ASESOR_FMM,   ");
		stringSqlQuery.append(" to_char(asp.fecha_asignacion,'YYYY/MM/DD') FECHA_ASIGNACION,   ");
		stringSqlQuery.append(" paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador +   ");
		stringSqlQuery.append(" paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA IMPORTE_FINANCIADO,   ");
		stringSqlQuery.append(" cso.descripcion ESTATUS    ");
		stringSqlQuery.append(" from ASIGNA_SOL_PRESCRIPTOR asp,    ");
		stringSqlQuery.append(" prospecto_operaciones pr_op,   ");
		stringSqlQuery.append(" prospecto pr,   ");
		stringSqlQuery.append(" datos_per_niveles dpn,   ");
		stringSqlQuery.append(" cat_nivel_1 cn1,   ");
		stringSqlQuery.append(" vw_pros_accesorios_financiados paf,   ");
		stringSqlQuery.append(" cat_status_operacion cso   ");
		stringSqlQuery.append(" WHERE asp.id_pros_oper = pr_op.id_pros_oper   ");
		stringSqlQuery.append(" and asp.id_pros_oper = pr.id_pros_oper   ");
		stringSqlQuery.append(" and pr.tipo_accesorio in (4,9)   ");
		stringSqlQuery.append(" and pr.id_rol = 1  ");
		stringSqlQuery.append(" and pr.status_activo = 'S'  ");
		stringSqlQuery.append(" and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel  ");
		stringSqlQuery.append(" and dpn.id_nivel_1 = cn1.id_nivel_1   ");
		stringSqlQuery.append(" and asp.id_pros_oper = paf.id_pros_oper (+)     ");
		stringSqlQuery.append(" and pr_op.cve_status = cso.cve_status   ");
		
		stringSqlQuery.append(" and asp.fecha_asignacion between to_date('"+fechaInicio+"','dd/mm/yyyy') and to_date('"+fechaFin+"','dd/mm/yyyy')  ");
		
		stringSqlQuery.append(" )base   ");
		stringSqlQuery.append(" LEFT outer JOIN(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" cam.descripcion as marca  ");
		stringSqlQuery.append(" ,ve.anio          as anio  ");
		stringSqlQuery.append(" ,camo.descripcion as  modelo  ");
		stringSqlQuery.append(" ,cati.descripcion as tipo_vehiculo  ");
		stringSqlQuery.append(" ,case when ve.usado= 'S' then 'USADO' else 'NUEVO' end uso  ");
		stringSqlQuery.append(" ,con.tasa_base as tasa  ");
		stringSqlQuery.append(" ,cat.nombre    ");
		stringSqlQuery.append(" ,ct.nombre  as tipo_plan  ");
		stringSqlQuery.append(" ,hh.id_pros_oper  ");
		stringSqlQuery.append(" ,datos.nombre||' '||datos.paterno||' '||datos.materno  prescriptor  ");
		stringSqlQuery.append(" ,pro.fecha_entrada fecha_captura  ");
		stringSqlQuery.append(" ,clie.nombre||' '||clie.paterno||' '||clie.materno cliente  ");
		stringSqlQuery.append(" ,cndi.descripcion dictamen  ");
		stringSqlQuery.append(" ,ce.descripcion estado  ");
		stringSqlQuery.append(" ,cc.descripcion localidad  ");
		stringSqlQuery.append(" ,prcat.descripcion pr  ");
		stringSqlQuery.append(" ,VENDEDOR.vendedor  ");
		stringSqlQuery.append(" ,VENDEDOR.sucursal_ci  ");
		stringSqlQuery.append(" ,VENDEDOR.regional_ci  ");
		stringSqlQuery.append(" ,cat.nombre proveedor  ");
		stringSqlQuery.append(" from vw_pros_vehiculo_cotizacion hh  ");
		stringSqlQuery.append(" left join prospecto_operaciones pro on hh.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append(" left join cotizaciones c on hh.id_cotizacion = c.id_cotizacion   ");
		stringSqlQuery.append(" left join vehiculos ve on hh.id_vehiculo = ve.id_vehiculo   ");
		stringSqlQuery.append(" left join cat_modelos camo on ve.cve_modelo =camo.cve_modelo   ");
		stringSqlQuery.append(" and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio   ");
		stringSqlQuery.append(" left join cat_marcas cam on ve.cve_marca = cam.cve_marca   ");
		stringSqlQuery.append(" left join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo   ");
		stringSqlQuery.append(" left join condiciones_tarifa con on c.id_condicion = con.id_condicion        ");
		stringSqlQuery.append(" left join REL_PAGO_PROVEEDOR rel on hh.id_cotizacion = rel.id_cotizacion and rel.id_opcion_accesorio = 1   ");
		stringSqlQuery.append(" left join cat_proveedores cat on rel.id_proveedor = cat.id_proveedor   ");
		stringSqlQuery.append(" left join CAT_TARIFAS CT on con.cve_tarifa = ct.cve_tarifa  ");
		stringSqlQuery.append(" left JOIN REL_TARIFA_VARIANTE RT ON RT.CVE_TARIFA = CT.CVE_TARIFA  ");
		stringSqlQuery.append(" left JOIN CAT_VARIANTES CV ON CV.ID_VARIANTE = RT.ID_VARIANTE  ");
		stringSqlQuery.append(" left join datos_per_niveles datos on pro.id_datos_per_nivel = datos.id_datos_per_nivel  ");
		stringSqlQuery.append(" left join vw_clientes_prospecto clie on hh.id_pros_oper = clie.ID_PROS_OPER  ");
		stringSqlQuery.append(" left join FMATF_T_NVO_SCORING_OPERACION sncop on hh.id_pros_oper = sncop.id_pros_oper  ");
		stringSqlQuery.append(" left join   FMATF_T_CAT_NVO_DICTAMEN cndi on sncop.dictamen = cndi.id_dictamen  ");
		stringSqlQuery.append(" left join prospecto prd on pro.id_pros_oper = prd.id_pros_oper and prd.tipo_accesorio = 1 and prd.id_rol = 1 and prd.status_activo = 'S'  ");
		stringSqlQuery.append(" left join domicilios dom on prd.id_accesorio = dom.id_domicilio   ");
		stringSqlQuery.append(" inner join cat_estados ce on dom.cve_estado = ce.cve_estado  ");
		stringSqlQuery.append(" inner join cat_ciudades cc on dom.cve_ciudad = cc.cve_ciudad  ");
		stringSqlQuery.append(" left join fmatf_t_pr prbase on pro.id_pros_oper = prbase.id_pros_oper  ");
		stringSqlQuery.append(" left join fmatf_cat_pr prcat on prbase.id_pr_cat = prcat.id_pr_cat  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" po.id_pros_oper   ");
		stringSqlQuery.append(" ,c.ejecutivo_ci vendedor  ");
		stringSqlQuery.append(" ,c.sucursal_ci  ");
		stringSqlQuery.append(" ,c.regional_ci  ");
		stringSqlQuery.append(" from prospecto_operaciones po  ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on po.ID_PROS_OPER = vpvc.id_pros_oper  ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel   ");
		stringSqlQuery.append(" left join datos_per_niveles ofi ON ofi.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ofi.ID_NIVEL_2 is null   ");
		stringSqlQuery.append(" where ofi.id_nivel_1 in(140)    ");
		stringSqlQuery.append(" )VENDEDOR on pro.id_pros_oper = VENDEDOR.id_pros_oper   ");
		stringSqlQuery.append(" )COMPLEMENTO ON   base.SOLICITUD = COMPLEMENTO.id_pros_oper  ");
		stringSqlQuery.append(" LEFT outer JOIN(  ");
		stringSqlQuery.append(" select ree.id_pros_oper from fmatf_t_rel_reestructurados ree  ");
		stringSqlQuery.append(" )REESTRUCTURA ON   base.SOLICITUD = REESTRUCTURA.id_pros_oper  ");
		stringSqlQuery.append(" inner JOIN(  ");
		stringSqlQuery.append("    select tripa.*,catalo.descripcion semaforo_titular, catalo_aval.descripcion semaforo_aval  ");
		stringSqlQuery.append("    from prospecto_operaciones o  ");
		stringSqlQuery.append("    left join fmatf_t_scoring_tripartito tripa on o.id_pros_oper= tripa.ID_PROS_OPER ");
		stringSqlQuery.append("    left join fmatf_cat_dictamen_tripartito catalo on tripa.id_dictamen_tripartito= catalo.id_dictamen_tripartito ");
		stringSqlQuery.append("    left join fmatf_cat_dictamen_tripartito catalo_aval on tripa.ID_DICTAMEN_TRIPARTITO_AVAL= catalo_aval.id_dictamen_tripartito ");
		stringSqlQuery.append(" )tripa ON   base.SOLICITUD = tripa.id_pros_oper  ");
		
		stringSqlQuery.append(" left join fmatf_t_rechazos recha on base.SOLICITUD = recha.id_pros_oper  ");
		
		if("ACTIVO".equals(repetitivo)) {
			
			stringSqlQuery.append(" inner join vw_clientes_prospecto vwpro on base.SOLICITUD = vwpro.id_pros_oper  ");
			stringSqlQuery.append(" left join fmatf_t_repetitivos repe on base.SOLICITUD = repe.id_pros_oper  and vwpro.id_persona = repe.id_persona  ");
			
			stringSqlQuery.append("   left join(  ");
			stringSqlQuery.append("   select aa.id_pros_oper,vw.id_persona  ");
			stringSqlQuery.append("   from fmatf_t_scoring_tripartito aa  ");
			stringSqlQuery.append("   inner join vw_clientes_prospecto vw on aa.id_pros_oper = vw.id_pros_oper  ");
			stringSqlQuery.append("   where aa.id_dictamen_tripartito = 1 and vw.tp = 1  ");
			stringSqlQuery.append("   )buen on base.SOLICITUD = buen.id_pros_oper  ");
			
			
		}		
		stringSqlQuery.append(" where REESTRUCTURA.id_pros_oper is null  ");
		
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
		query.addEntity(ReporteEvaluacionCiScore.class);

	}
	
}
