package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRepProductividadCalidad;

public class RepProductividadCalidadSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public RepProductividadCalidadSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public RepProductividadCalidadSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {


		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pro.fecha_entrada fecha_ingreso ");
		stringSqlQuery.append(" ,null hora_ingreso ");
		stringSqlQuery.append(" ,o.id_pros_oper folio ");
		stringSqlQuery.append(" ,ta.NOMBRE tarifa ");
		stringSqlQuery.append(" ,nvl(vwpro.nombre,'')||''||nvl(vwpro.materno,'')||''||nvl(vwpro.paterno,'') nombre_concatenado ");
		stringSqlQuery.append(" ,dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina  ");
		stringSqlQuery.append(" ,dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor  ");
		stringSqlQuery.append(" ,case when NUEVO.conteo <= 1 then 'NUEVO' else 'VIEJO' end NUEVO ");
		stringSqlQuery.append(" ,dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor  ");
		stringSqlQuery.append(" ,cam.DESCRIPCION marca ");
		stringSqlQuery.append(" ,vwpro.rfc ");
		stringSqlQuery.append(" ,cuv.descripcion uso_vehiculo ");
		stringSqlQuery.append(" ,fi.fecha_nacimiento ");
		stringSqlQuery.append(" ,nvl(vwaval.nombre,'')  nombre_aval ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR_CASA ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR_OFICINA ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR_CELULAR ");
		stringSqlQuery.append(" ,DOMI_TITULAR.tipo_calle||' '||DOMI_TITULAR.calle||' '||DOMI_TITULAR.numero_ext||' '||DOMI_TITULAR.numero_int ");
		stringSqlQuery.append(" ,DOMI_TITULAR.anios_residencia||' '||DOMI_TITULAR.meses_residencia arraigo ");
		stringSqlQuery.append(" ,DOMI_TITULAR.tipo_domicilio tipo_vivienda ");
		stringSqlQuery.append(" ,empleo.puesto ");
		stringSqlQuery.append(" ,empleo.empresa ");
		stringSqlQuery.append(" ,empleo.giro ");
		stringSqlQuery.append(" ,empleo.tipo_contrato ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_PROS_VEHICULO_COTIZACION vpvc on o.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion    ");
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion    ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa    ");
		stringSqlQuery.append(" left join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo    ");
		stringSqlQuery.append(" left join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio    ");
		stringSqlQuery.append(" left join cat_marcas cam on ve.cve_marca = cam.cve_marca    ");
		stringSqlQuery.append(" left join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo   ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vwpro on o.id_pros_oper = vwpro.id_pros_oper ");
		stringSqlQuery.append(" left join vw_avales_prospecto vwaval on o.id_pros_oper = vwaval.id_pros_oper ");
		stringSqlQuery.append(" left join fisicas fi on  vwpro.id_persona = fi.id_persona ");

		stringSqlQuery.append(" left join Fmatf_t_Rel_Tarifa_Uso_Ramo rtu on rtu.cve_tarifa = ta.cve_tarifa  ");
		stringSqlQuery.append(" left join CAT_TIPOS_RAMO ctr on ctr.cve_ramo = rtu.cve_ramo ");
		stringSqlQuery.append(" left join cat_uso_vehiculo cuv on cuv.cve_uso_vehiculo = rtu.cve_uso_vehiculo ");

		stringSqlQuery.append(" left join ref_personales rp on p.id_persona = rp.id_ref_personales and p.id_rol = 9  ");
		stringSqlQuery.append(" left join cat_parentescos cp on rp.cve_parentesco = cp.cve_parentesco  ");

		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" count(pp.id_pros_oper) conteo ");
		stringSqlQuery.append(" ,pp.id_pros_oper ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio in(4,9) ");
		stringSqlQuery.append(" group by pp.id_pros_oper ");
		stringSqlQuery.append(" )NUEVO on o.id_pros_oper = NUEVO.id_pros_oper ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select tel.id_pros_oper       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.nombre else '' end) TITULAR       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.casa else '' end) TITULAR_CASA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.oficina else '' end) TITULAR_OFICINA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.celular else '' end) TITULAR_CELULAR       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.nombre else '' end) AVAL       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.casa else '' end) AVAL_CASA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.oficina else '' end) AVAL_OFICINA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.celular else '' end) AVAL_CELULAR           ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.nombre else '' end) REF_1       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.parentesco else '' end) REF_1_PARENTESCO       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.casa else '' end) REF_1_CASA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.oficina else '' end) REF_1_OFICINA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.celular else '' end) REF_1_CELULAR       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.nombre else '' end) REF_2       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.parentesco else '' end) REF_2_PARENTESCO       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.casa else '' end) REF_2_CASA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.oficina else '' end) REF_2_OFICINA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.celular else '' end) REF_2_CELULAR       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.nombre else '' end) REF_3       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.parentesco else '' end) REF_3_PARENTESCO       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.casa else '' end) REF_3_CASA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.oficina else '' end) REF_3_OFICINA       ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.celular else '' end) REF_3_CELULAR      ");
		stringSqlQuery.append(" from(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" op.id_pros_oper   ");
		stringSqlQuery.append(" , p.id_rol  ");
		stringSqlQuery.append(" , p.id_persona      ");
		stringSqlQuery.append(" , case  when p.id_rol = 1 then 1                    ");
		stringSqlQuery.append(" when p.id_rol = 2 then 2      ");
		stringSqlQuery.append(" when p.id_rol = 9 then ROW_NUMBER() OVER (partition by  op.id_pros_oper,p.id_rol order by p.id_persona) + 2       ");
		stringSqlQuery.append(" else 0 end numero_referencia       ");
		stringSqlQuery.append(" , max(case when p.id_rol = 1 then 'TITULAR'       ");
		stringSqlQuery.append(" when p.id_rol = 2 then 'AVAL'       ");
		stringSqlQuery.append(" else cp.descripcion end) PARENTESCO      ");
		stringSqlQuery.append(" , max(case when p.id_rol in (1,2) then per.nombre else rp.nombre || ' ' || rp.paterno || ' ' || rp.materno end) nombre      ");
		stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 1 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) casa      ");
		stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 2 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) oficina      ");
		stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 3 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) celular      ");
		stringSqlQuery.append(" from prospecto p      ");
		stringSqlQuery.append(" inner join prospecto_operaciones op on p.id_pros_oper = op.id_pros_oper      ");
		stringSqlQuery.append(" left join (            ");
		stringSqlQuery.append(" select f.id_persona, 1 tipo_persona      ");
		stringSqlQuery.append(" , f.nombre || ' ' || f.paterno || ' ' || f.materno nombre      ");
		stringSqlQuery.append(" from fisicas f       ");
		stringSqlQuery.append(" union all      ");
		stringSqlQuery.append(" select m.id_persona, 2 tipo_persona      ");
		stringSqlQuery.append(" , m.razon_social nombre      ");
		stringSqlQuery.append(" from morales m                      ");
		stringSqlQuery.append(" ) per on p.id_persona = per.id_persona and p.tipo_persona = per.tipo_persona      ");
		stringSqlQuery.append(" left join ref_personales rp on p.id_persona = rp.id_ref_personales and p.id_rol = 9      ");
		stringSqlQuery.append(" left join cat_parentescos cp on rp.cve_parentesco = cp.cve_parentesco      ");
		stringSqlQuery.append(" left join telefonos t on p.id_accesorio = t.id_telefono                        ");
		stringSqlQuery.append(" where p.tipo_accesorio = 2 and p.id_rol in (1,2,9)       ");
		stringSqlQuery.append(" group by op.id_pros_oper,p.id_rol, p.id_persona      ");
		stringSqlQuery.append(" )tel  ");
		stringSqlQuery.append(" group by tel.id_pros_oper  ");
		stringSqlQuery.append(" )TELEF_TIT on pro.id_pros_oper = TELEF_TIT.id_pros_oper  ");

		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,calle.descripcion tipo_calle  ");
		stringSqlQuery.append(" ,domi.calle  ");
		stringSqlQuery.append(" ,domi.numero_ext  ");
		stringSqlQuery.append(" ,domi.numero_int  ");
		stringSqlQuery.append(" ,CASE WHEN cc.asenta IS NOT NULL         ");
		stringSqlQuery.append(" THEN cc.asenta          ");
		stringSqlQuery.append(" ELSE domi.colonia         ");
		stringSqlQuery.append(" END colonia  ");
		stringSqlQuery.append(" ,ciu.descripcion ciudad  ");
		stringSqlQuery.append(" ,esta.descripcion estado  ");
		stringSqlQuery.append(" ,catdo.descripcion tipo_domicilio  ");
		stringSqlQuery.append(" ,domi.meses_residencia  ");
		stringSqlQuery.append(" ,domi.anios_residencia  ");
		stringSqlQuery.append(" ,cc.cp  ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_domi_titular  ");
		stringSqlQuery.append(" ,domi.cve_tipo_calle  ");
		stringSqlQuery.append(" ,domi.cve_ciudad  ");
		stringSqlQuery.append(" ,domi.cve_estado  ");
		stringSqlQuery.append(" ,domi.id_tipos_domicilios  ");
		stringSqlQuery.append(" from prospecto pp   ");
		stringSqlQuery.append(" inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio  ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios  ");
		stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle  ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad   ");
		stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado  ");
		stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)  ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 1 and pp.status_activo = 'S'   ");

		stringSqlQuery.append(" )DOMI_TITULAR on pro.id_pros_oper = DOMI_TITULAR.id_pros_oper ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,emple.descripcion empleado_finan  ");
		stringSqlQuery.append(" ,secto.descripcion sector  ");
		stringSqlQuery.append(" ,tipos.descripcion tipo_contrato  ");
		stringSqlQuery.append(" ,acti.descripcion  actividad  ");
		stringSqlQuery.append(" ,emp.puesto  ");
		stringSqlQuery.append(" ,emp.giro  ");
		stringSqlQuery.append(" ,emp.anios_laborados  ");
		stringSqlQuery.append(" ,emp.meses_laborados  ");
		stringSqlQuery.append(" ,emp.nombre_jefe_inmediato  ");
		stringSqlQuery.append(" ,pp.id_accesorio id_accesorio_empleo  ");
		stringSqlQuery.append(" ,emp.email  ");
		stringSqlQuery.append(" ,emp.pagina_web  ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_empleo  ");
		stringSqlQuery.append(" ,emp.nombre empresa  ");
		stringSqlQuery.append(" ,tipos.descripcion tipo_empleo  ");
		stringSqlQuery.append(" from prospecto pp   ");
		stringSqlQuery.append(" inner join empleos emp on  pp.id_accesorio = emp.id_empleo  ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_CLIENTE_EMPLEADO emple on emp.id_cliente_empleado =  emple.id_cliente_empleado   ");
		stringSqlQuery.append(" left join FMATF_T_CAT_SECTOR_EMPRESA secto on emp.id_cat_sector_empresa = secto.id_cat_sector_empresa   ");
		stringSqlQuery.append(" inner join CAT_TIPOS_CONTRATO tipos on  emp.cve_contrato = tipos.cve_contrato   ");
		stringSqlQuery.append(" inner join CAT_ACTIVIDADES acti on emp.cve_actividad = acti.cve_actividad   ");
		stringSqlQuery.append(" where  pp.id_rol = 1  and pp.tipo_accesorio = 3 and pp.status_activo = 'S'   ");

		stringSqlQuery.append(" )empleo  on pro.id_pros_oper = empleo.id_pros_oper and vw.id_persona = id_persona_empleo  ");

		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1        ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null        ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2        ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2        ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2        ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5        ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)      ");


		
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
		query.addEntity(SqlRepProductividadCalidad.class);
	}
	


}



