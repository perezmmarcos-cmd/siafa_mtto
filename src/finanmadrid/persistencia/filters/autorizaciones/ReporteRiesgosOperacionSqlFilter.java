package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteRiesgosOperacion;

public class ReporteRiesgosOperacionSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public ReporteRiesgosOperacionSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public ReporteRiesgosOperacionSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pro.id_pros_oper solicitud   ");
		stringSqlQuery.append(" , vw.id_persona   ");
		stringSqlQuery.append(" , oo.numero_contrato   ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina     ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor    ");
		stringSqlQuery.append(" , kk.descripcion estatus ");
		stringSqlQuery.append(" , pro.fecha_entrada ");
		stringSqlQuery.append(" , rio.fecha_observacion fecha_aprobacion ");
		stringSqlQuery.append(" , oo.fecha_activacion ");
		stringSqlQuery.append(" , case when vw.tp = 1 then 'FISICA' else 'MORAL' end personalidad_juridica ");
		stringSqlQuery.append(" , vw.nombre||' '||vw.paterno||' '||vw.materno nombre_titular ");
		stringSqlQuery.append(" , vw.rfc   ");
		stringSqlQuery.append(" , case when FISICAS.sexo = 'F' then 'Femenino' else 'Masculino' end genero   ");
		stringSqlQuery.append(" , trunc(months_between(pro.fecha_entrada,FISICAS.fecha_nacimiento)/12)EDAD   ");
		stringSqlQuery.append(" , DOCU.documento  tipo_identificacion ");
		stringSqlQuery.append(" , DOMI_TITULAR.tipo_calle   ");
		stringSqlQuery.append(" , DOMI_TITULAR.calle   ");
		stringSqlQuery.append(" , DOMI_TITULAR.numero_ext   ");
		stringSqlQuery.append(" , DOMI_TITULAR.numero_int   ");
		stringSqlQuery.append(" , DOMI_TITULAR.colonia   ");
		stringSqlQuery.append(" , DOMI_TITULAR.ciudad   ");
		stringSqlQuery.append(" , DOMI_TITULAR.estado   ");
		//stringSqlQuery.append(" , DOMI_TITULAR.tipo_domicilio   ");
		stringSqlQuery.append(" , DOMI_TITULAR.meses_residencia   ");
		stringSqlQuery.append(" , DOMI_TITULAR.anios_residencia   ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR  telefono_titular    ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR_CASA telefono_titular_casa    ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR_OFICINA telefono_titular_oficina       ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR_CELULAR telefono_titular_celular       ");
		stringSqlQuery.append(" ,FISICAS.estado_civil   ");
		stringSqlQuery.append(" ,case when FISICAS.numero_identificacion is not null then FISICAS.numero_identificacion else MORALES.numero_identificacion end numero_identificacion  ");
		stringSqlQuery.append(" ,case when FISICAS.fecha_identificacion_expirada  is not null then FISICAS.fecha_identificacion_expirada else MORALES.fecha_identificacion_expirada end fecha_identificacion_expirada ");
		stringSqlQuery.append(" ,carro.plazo   ");
		stringSqlQuery.append(" ,carro.tarifa   ");
		stringSqlQuery.append(" ,carro.nombre_proveedor   ");
		stringSqlQuery.append(" ,carro.modelo   ");
		stringSqlQuery.append(" ,carro.marca   ");
		stringSqlQuery.append(" ,carro.anio   ");
		stringSqlQuery.append(" ,carro.usado   ");
		stringSqlQuery.append(" ,carro.vendedor   ");
		stringSqlQuery.append(" ,carro.valor_vehiculo   ");
		stringSqlQuery.append(" ,carro.enganche   ");
		stringSqlQuery.append(" ,carro.monto   ");
		stringSqlQuery.append(" ,carro.proveedor   ");
		stringSqlQuery.append(" ,carro.mensualidad    ");
		stringSqlQuery.append(" ,carro.num_cuenta    ");
		stringSqlQuery.append(" ,TELEF_TIT.TITULAR_CASA   ");
		stringSqlQuery.append(" ,case when FISICAS.correo is not null then FISICAS.correo else MORALES.correo end correo  ");
		stringSqlQuery.append(" ,DOMI_TITULAR.cp   ");
		stringSqlQuery.append(" ,DOMI_TITULAR.cve_tipo_calle   ");
		stringSqlQuery.append(" ,DOMI_TITULAR.cve_ciudad   ");
		stringSqlQuery.append(" ,DOMI_TITULAR.cve_estado   ");
		stringSqlQuery.append(" ,DOMI_TITULAR.id_tipos_domicilios   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.tipo_calle_ante   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.calle_ante   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.numero_ext_ante   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.numero_int_ante   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.colonia_ante   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.ciudad_ante   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.estado_ante   ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.tipo_domicilio_ante    ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.meses_residencia_ante    ");
		stringSqlQuery.append(" ,DOMI_TITULAR_ANTE.cp_ante  ");
		stringSqlQuery.append(" ,empleo.empleado_finan   ");
		stringSqlQuery.append(" ,empleo.sector   ");
		stringSqlQuery.append(" ,empleo.tipo_contrato   ");
		stringSqlQuery.append(" ,empleo.actividad   ");
		stringSqlQuery.append(" ,empleo.puesto   ");
		stringSqlQuery.append(" ,empleo.giro   ");
		stringSqlQuery.append(" ,empleo.meses_laborados   ");
		stringSqlQuery.append(" ,empleo.nombre_jefe_inmediato   ");
		stringSqlQuery.append(" ,empleo.empresa   ");
		stringSqlQuery.append(" ,empleo.tipo_empleo   ");
		stringSqlQuery.append(" ,empleo.email email_empleo    ");
		stringSqlQuery.append(" ,empleo.pagina_web  ");
		stringSqlQuery.append(" ,empleo.anios_laborados    ");
		stringSqlQuery.append(" ,domi_empleo.tipo_calle tipo_calle_empl   ");
		stringSqlQuery.append(" ,domi_empleo.calle calle_empl   ");
		stringSqlQuery.append(" ,domi_empleo.numero_ext numero_ext_empl   ");
		stringSqlQuery.append(" ,domi_empleo.numero_int numero_int_empl   ");
		stringSqlQuery.append(" ,domi_empleo.colonia colonia_empl   ");
		stringSqlQuery.append(" ,domi_empleo.ciudad ciudad_empl   ");
		stringSqlQuery.append(" ,domi_empleo.estado estado_empl   ");
		stringSqlQuery.append(" ,domi_empleo.tipo_domicilio tipo_domicilio_empl   ");
		stringSqlQuery.append(" ,domi_empleo.meses_residencia meses_residencia_empl   ");
		stringSqlQuery.append(" ,domi_empleo.cp cp_empl   ");
		stringSqlQuery.append(" ,info_econo.egreso_bien_raiz     ");
		stringSqlQuery.append(" ,info_econo.egreso_fijo     ");
		stringSqlQuery.append(" ,info_econo.ingreso_fijo     ");
		stringSqlQuery.append(" ,info_econo.ingreso_bien_raiz    ");
		stringSqlQuery.append(" ,nvl(info_econo.ingreso_bruto,0) + nvl(info_econo.ingreso_fijo,0) + nvl(info_econo.ingreso_bien_raiz,0) total_ingresos ");
		
		stringSqlQuery.append(" ,info_econo.otro_ingreso     ");
		stringSqlQuery.append(" ,info_econo.patrimonio     ");
		stringSqlQuery.append(" ,info_econo.ingreso_bruto     ");
		stringSqlQuery.append(" ,info_econo.patrimonio_concepto   ");
		stringSqlQuery.append(" ,acces.auto ");
		stringSqlQuery.append(" ,acces.seguro_vida ");
		stringSqlQuery.append(" ,acces.seguro_auto ");
		stringSqlQuery.append(" ,acces.comision_apertura ");
		stringSqlQuery.append(" ,acces.localizador ");
		stringSqlQuery.append(" ,acces.garantia_extendida ");
		stringSqlQuery.append(" ,acces.accesorios ");
		stringSqlQuery.append(" ,acces.otros_gastos ");
		stringSqlQuery.append(" ,acces.asistencia_integral ");
		stringSqlQuery.append(" ,acces.garantia_estetica ");
		stringSqlQuery.append(" ,acces.plus_key ");
		
		stringSqlQuery.append(" ,null total_financiado ");
		stringSqlQuery.append(" ,null tasa_base ");
		stringSqlQuery.append(" ,null seguro_finan_si_no ");

		stringSqlQuery.append(" ,FISICAS.situacion_vivienda tipo_domicilio ");
		
		stringSqlQuery.append(" ,null enganche_porcentaje ");
		stringSqlQuery.append(" ,null comision_apertura_porcentaje ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from prospecto_operaciones pro   ");
		stringSqlQuery.append(" inner join VW_PROS_ACCESORIOS_FINANCIADOS acces on pro.id_pros_oper = acces.id_pros_oper and pro.cve_status in (7,8,9,18,19,21,25,58) ");

		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" 		  select  ");
		stringSqlQuery.append(" 		 pp.id_pros_oper ");
		stringSqlQuery.append(" 		 ,max(obs.fecha_observacion) fecha_observacion ");
		stringSqlQuery.append(" 		from prospecto pp ");
		stringSqlQuery.append(" 		inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION ");
		stringSqlQuery.append(" 		where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio = 16  ");
		stringSqlQuery.append(" 		and SUBSTR(obs.observacion,0,39)  = 'LA SOLICITUD SE CALIFICO COMO: APROBADO' ");
		stringSqlQuery.append(" 		group by pp.id_pros_oper ");
		stringSqlQuery.append(" )RIO on pro.id_pros_oper = RIO.id_pros_oper    ");
		stringSqlQuery.append(" inner join cat_status_operacion kk on pro.cve_status = kk.cve_status ");
		stringSqlQuery.append(" left join operaciones oo on pro.id_pros_oper = oo.id_pros_oper    ");
		
		
		
		
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,fi.fecha_nacimiento ");
		stringSqlQuery.append(" ,prof.sexo ");
		stringSqlQuery.append(" ,prof.numero_identificacion ");
		stringSqlQuery.append(" ,prof.fecha_identificacion_expirada ");
		stringSqlQuery.append(" ,prof.correo ");
		stringSqlQuery.append(" ,civi.descripcion estado_civil ");
		stringSqlQuery.append(" ,catsi.descripcion situacion_vivienda ");
		
		stringSqlQuery.append(" from prospecto_operaciones  pro ");
		stringSqlQuery.append(" inner join prospecto pp on pro.id_pros_oper = pp.id_pros_oper     ");
		stringSqlQuery.append(" and pp.id_rol = 1 and pp.tipo_accesorio = 4 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" inner join fisicas fi on pp.id_persona = fi.id_persona      ");
		stringSqlQuery.append(" inner join prospectos_fisicos prof on pp.id_accesorio = prof.id_pros_fisico    ");

		stringSqlQuery.append(" inner join CAT_SITUACION_VIVIENDA catsi on prof.cve_vivienda = catsi.cve_vivienda      ");

		stringSqlQuery.append(" inner join cat_nacionalidades dades on prof.cve_nacionalidad = dades.cve_nacionalidad    ");
		stringSqlQuery.append(" inner join cat_estados tados on prof.cve_lugar_nacimiento = tados.cve_estado    ");
		stringSqlQuery.append(" inner join CAT_ESTADOS_CIVIL civi on prof.cve_edo_civil = civi.cve_edo_civil    ");
		stringSqlQuery.append(" )FISICAS on pro.id_pros_oper = FISICAS.id_pros_oper ");
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,null fecha_nacimiento ");
		stringSqlQuery.append(" ,null sexo ");
		stringSqlQuery.append(" ,prof.numero_identificacion ");
		stringSqlQuery.append(" ,prof.fecha_identificacion_expirada ");
		stringSqlQuery.append(" ,prof.correo ");
		stringSqlQuery.append(" ,null estado_civil ");
		stringSqlQuery.append(" from prospecto_operaciones  pro ");
		stringSqlQuery.append(" inner join prospecto pp on pro.id_pros_oper = pp.id_pros_oper     ");
		stringSqlQuery.append(" and pp.id_rol = 1 and pp.tipo_accesorio = 9 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" inner join morales mo on pp.id_persona = mo.id_persona      ");
		stringSqlQuery.append(" inner join prospectos_morales prof on pp.id_accesorio = prof.id_pros_moral    ");
		stringSqlQuery.append(" )MORALES on pro.id_pros_oper = MORALES.id_pros_oper ");
		
		
		
		
//		stringSqlQuery.append(" inner join prospecto pp on pro.id_pros_oper = pp.id_pros_oper    ");
//		stringSqlQuery.append(" and pp.id_rol = 1 and pp.tipo_accesorio = 4 and pp.status_activo = 'S' ");
//		
//		stringSqlQuery.append(" inner join fisicas fi on pp.id_persona = fi.id_persona     ");
//		stringSqlQuery.append(" inner join prospectos_fisicos prof on pp.id_accesorio = prof.id_pros_fisico   ");
//		stringSqlQuery.append(" inner join cat_nacionalidades dades on prof.cve_nacionalidad = dades.cve_nacionalidad   ");
//		stringSqlQuery.append(" inner join cat_estados tados on prof.cve_lugar_nacimiento = tados.cve_estado   ");
//		stringSqlQuery.append(" inner join CAT_ESTADOS_CIVIL civi on prof.cve_edo_civil = civi.cve_edo_civil   ");
		
		
		
		
		
		
		
		
			stringSqlQuery.append(" inner join vw_clientes_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER  ");
		
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,docu.descripcion documento   ");
		stringSqlQuery.append(" ,docu.id_documento   ");
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento   ");
		
			stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 10 and pp.status_activo = 'S' and docu.tipo_documento = 3 ");
		
		stringSqlQuery.append(" )DOCU on pro.id_pros_oper = DOCU.id_pros_oper   ");
		stringSqlQuery.append(" inner join ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,calle.descripcion tipo_calle   ");
		stringSqlQuery.append(" ,domi.calle   ");
		stringSqlQuery.append(" ,domi.numero_ext   ");
		stringSqlQuery.append(" ,domi.numero_int   ");
		stringSqlQuery.append(" ,CASE WHEN cc.asenta IS NOT NULL         THEN cc.asenta          ELSE domi.colonia         END colonia   ");
		stringSqlQuery.append(" ,ciu.descripcion ciudad   ");
		stringSqlQuery.append(" ,esta.descripcion estado   ");
		stringSqlQuery.append(" ,catdo.descripcion tipo_domicilio   ");
		stringSqlQuery.append(" ,domi.meses_residencia   ");
		stringSqlQuery.append(" ,domi.anios_residencia   ");
		stringSqlQuery.append(" ,cc.cp   ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_domi_titular   ");
		stringSqlQuery.append(" ,domi.cve_tipo_calle   ");
		stringSqlQuery.append(" ,domi.cve_ciudad   ");
		stringSqlQuery.append(" ,domi.cve_estado   ");
		stringSqlQuery.append(" ,domi.id_tipos_domicilios   ");
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios   ");
		stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle   ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad    ");
		stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado   ");
		stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)   ");
		
		
			stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 1 and pp.status_activo = 'S'  ");
		
		
		stringSqlQuery.append(" )DOMI_TITULAR on pro.id_pros_oper = DOMI_TITULAR.id_pros_oper and vw.id_persona = DOMI_TITULAR.id_persona_domi_titular   ");
		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,calle.descripcion tipo_calle_ante   ");
		stringSqlQuery.append(" ,domi.calle calle_ante   ");
		stringSqlQuery.append(" ,domi.numero_ext numero_ext_ante   ");
		stringSqlQuery.append(" ,domi.numero_int numero_int_ante   ");
		stringSqlQuery.append(" ,CASE WHEN cc.asenta IS NOT NULL         THEN cc.asenta          ELSE domi.colonia         END colonia_ante   ");
		stringSqlQuery.append(" ,ciu.descripcion ciudad_ante   ");
		stringSqlQuery.append(" ,esta.descripcion estado_ante   ");
		stringSqlQuery.append(" ,catdo.descripcion tipo_domicilio_ante   ");
		stringSqlQuery.append(" ,domi.meses_residencia meses_residencia_ante   ");
		stringSqlQuery.append(" ,cc.cp cp_ante   ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_domi_titu_ante   ");
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios   ");
		stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle   ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad    ");
		stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado   ");
		stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)   ");
		
		
			stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 1 and pp.status_activo = 'N' ");
		
		
		stringSqlQuery.append(" )DOMI_TITULAR_ANTE on pro.id_pros_oper = DOMI_TITULAR_ANTE.id_pros_oper and vw.id_persona = DOMI_TITULAR_ANTE.id_persona_domi_titu_ante   ");
		stringSqlQuery.append(" inner join  ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select tel.id_pros_oper        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.nombre else '' end) TITULAR        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.casa else '' end) TITULAR_CASA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.oficina else '' end) TITULAR_OFICINA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 1 then tel.celular else '' end) TITULAR_CELULAR        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.nombre else '' end) AVAL        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.casa else '' end) AVAL_CASA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.oficina else '' end) AVAL_OFICINA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 2 then tel.celular else '' end) AVAL_CELULAR            ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.nombre else '' end) REF_1        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.parentesco else '' end) REF_1_PARENTESCO        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.casa else '' end) REF_1_CASA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.oficina else '' end) REF_1_OFICINA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 3 then tel.celular else '' end) REF_1_CELULAR        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.nombre else '' end) REF_2        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.parentesco else '' end) REF_2_PARENTESCO        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.casa else '' end) REF_2_CASA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.oficina else '' end) REF_2_OFICINA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 4 then tel.celular else '' end) REF_2_CELULAR        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.nombre else '' end) REF_3        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.parentesco else '' end) REF_3_PARENTESCO        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.casa else '' end) REF_3_CASA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.oficina else '' end) REF_3_OFICINA        ");
		stringSqlQuery.append(" , max(case when tel.numero_referencia = 5 then tel.celular else '' end) REF_3_CELULAR      ");
		stringSqlQuery.append(" from ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select   op.id_pros_oper    ");
		stringSqlQuery.append(" , p.id_rol  , p.id_persona       ");
		stringSqlQuery.append(" , case  when p.id_rol = 1 then 1                    when p.id_rol = 2 then 2      when p.id_rol = 9 then ROW_NUMBER() OVER (partition by  op.id_pros_oper,p.id_rol order by p.id_persona) + 2        ");
		stringSqlQuery.append(" else 0 end numero_referencia        ");
		stringSqlQuery.append(" , max(case when p.id_rol = 1 then 'TITULAR'       when p.id_rol = 2 then 'AVAL'       else cp.descripcion end) PARENTESCO       ");
		stringSqlQuery.append(" , max(case when p.id_rol in (1,2) then per.nombre else rp.nombre || ' ' || rp.paterno || ' ' || rp.materno end) nombre       ");
		stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 1 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) casa       ");
		stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 2 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) oficina       ");
		stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 3 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) celular      from prospecto p       ");
		stringSqlQuery.append(" inner join prospecto_operaciones op on p.id_pros_oper = op.id_pros_oper      left join (            select f.id_persona, 1 tipo_persona       ");
		stringSqlQuery.append(" , f.nombre || ' ' || f.paterno || ' ' || f.materno nombre      from fisicas f       union all      select m.id_persona, 2 tipo_persona      , m.razon_social nombre       ");
		stringSqlQuery.append(" from morales m                      ) per on p.id_persona = per.id_persona and p.tipo_persona = per.tipo_persona       ");
		stringSqlQuery.append(" left join ref_personales rp on p.id_persona = rp.id_ref_personales and p.id_rol = 9       ");
		stringSqlQuery.append(" left join cat_parentescos cp on rp.cve_parentesco = cp.cve_parentesco       ");
		stringSqlQuery.append(" left join telefonos t on p.id_accesorio = t.id_telefono                         ");
		stringSqlQuery.append(" where p.tipo_accesorio = 2 and p.id_rol in (1,2,9)        ");
		stringSqlQuery.append(" group by op.id_pros_oper,p.id_rol, p.id_persona       ");
		stringSqlQuery.append(" )tel  group by tel.id_pros_oper  )TELEF_TIT on pro.id_pros_oper = TELEF_TIT.id_pros_oper   ");
		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper    ");
		stringSqlQuery.append(" ,emple.descripcion empleado_finan   ");
		stringSqlQuery.append(" ,secto.descripcion sector   ");
		stringSqlQuery.append(" ,tipos.descripcion tipo_contrato   ");
		stringSqlQuery.append(" ,acti.descripcion  actividad   ");
		stringSqlQuery.append(" ,emp.puesto   ");
		stringSqlQuery.append(" ,emp.giro   ");
		stringSqlQuery.append(" ,emp.anios_laborados   ");
		stringSqlQuery.append(" ,emp.meses_laborados   ");
		stringSqlQuery.append(" ,emp.nombre_jefe_inmediato   ");
		stringSqlQuery.append(" ,pp.id_accesorio id_accesorio_empleo   ");
		stringSqlQuery.append(" ,emp.email   ");
		stringSqlQuery.append(" ,emp.pagina_web   ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_empleo   ");
		stringSqlQuery.append(" ,emp.nombre empresa   ");
		stringSqlQuery.append(" ,tipos.descripcion tipo_empleo   ");
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join empleos emp on  pp.id_accesorio = emp.id_empleo   ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_CLIENTE_EMPLEADO emple on emp.id_cliente_empleado =  emple.id_cliente_empleado    ");
		stringSqlQuery.append(" left join FMATF_T_CAT_SECTOR_EMPRESA secto on emp.id_cat_sector_empresa = secto.id_cat_sector_empresa    ");
		stringSqlQuery.append(" inner join CAT_TIPOS_CONTRATO tipos on  emp.cve_contrato = tipos.cve_contrato    ");
		stringSqlQuery.append(" inner join CAT_ACTIVIDADES acti on emp.cve_actividad = acti.cve_actividad    ");
		
		
			stringSqlQuery.append(" where  pp.id_rol = 1  and pp.tipo_accesorio = 3 and pp.status_activo = 'S'  ");
		
		stringSqlQuery.append(" )empleo  on pro.id_pros_oper = empleo.id_pros_oper and vw.id_persona = id_persona_empleo   ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_empleo   ");
		stringSqlQuery.append(" ,calle.descripcion tipo_calle   ");
		stringSqlQuery.append(" ,domi.calle  ,domi.numero_ext   ");
		stringSqlQuery.append(" ,domi.numero_int  ,CASE WHEN cc.asenta IS NOT NULL         THEN cc.asenta          ELSE domi.colonia         END colonia  ,ciu.descripcion ciudad   ");
		stringSqlQuery.append(" ,esta.descripcion estado  ,catdo.descripcion tipo_domicilio  ,domi.meses_residencia   ");
		stringSqlQuery.append(" ,cc.cp  from prospecto pp   inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio   ");
		stringSqlQuery.append(" left join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios   ");
		stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle   ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad    ");
		stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado   ");
		stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)  ");
		
			stringSqlQuery.append(" where pp.id_rol = 6 and pp.tipo_accesorio = 1 and pp.status_activo = 'S'  ");
		
		
		stringSqlQuery.append(" )domi_empleo on pro.id_pros_oper = domi_empleo.id_pros_oper and empleo.id_accesorio_empleo = domi_empleo.id_persona_empleo   ");
		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" (  	        ");
		stringSqlQuery.append(" select    	      ");
		stringSqlQuery.append(" pp.id_pros_oper   	      ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_empleo_tel   	      ");
		stringSqlQuery.append(" ,tele.lada||' '||tele.telefono||' '||tele.extension telefono_empleo_tit  	      ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_tele_empl  	     from prospecto pp    	      ");
		stringSqlQuery.append(" inner join telefonos tele on  pp.id_accesorio = tele.id_telefono and tele.cve_tipo_telefono = 2  	      ");
		stringSqlQuery.append(" where pp.id_rol = 6 and pp.tipo_accesorio = 2 and pp.status_activo = 'S'    	   ");
		stringSqlQuery.append(" )telefono_emple on pro.id_pros_oper = telefono_emple.id_pros_oper and empleo.id_accesorio_empleo = telefono_emple.id_persona_empleo_tel   ");
		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper    ");
		stringSqlQuery.append(" ,emple.descripcion empleado_finan_ante   ");
		stringSqlQuery.append(" ,secto.descripcion sector_ante   ");
		stringSqlQuery.append(" ,tipos.descripcion tipo_contrato_ante   ");
		stringSqlQuery.append(" ,acti.descripcion  actividad_ante   ");
		stringSqlQuery.append(" ,emp.puesto puesto_ante  ,emp.giro giro_ante   ");
		stringSqlQuery.append(" ,emp.meses_laborados meses_laborados_ante   ,emp.nombre_jefe_inmediato nombre_jefe_inmediato_ante   ");
		stringSqlQuery.append(" ,pp.id_accesorio id_accesorio_empleo_ante  ,pp.id_persona id_persona_empleo_ante  ,emp.nombre empresa_anterior from prospecto pp    ");
		stringSqlQuery.append(" inner join empleos emp on  pp.id_accesorio = emp.id_empleo   ");
		stringSqlQuery.append(" left join FMATF_T_CAT_CLIENTE_EMPLEADO emple on emp.id_cliente_empleado =  emple.id_cliente_empleado    ");
		stringSqlQuery.append(" left join FMATF_T_CAT_SECTOR_EMPRESA secto on emp.id_cat_sector_empresa = secto.id_cat_sector_empresa    ");
		stringSqlQuery.append(" left join CAT_TIPOS_CONTRATO tipos on  emp.cve_contrato = tipos.cve_contrato    ");
		stringSqlQuery.append(" left join CAT_ACTIVIDADES acti on emp.cve_actividad = acti.cve_actividad    ");
		
			stringSqlQuery.append(" where  pp.id_rol = 1  and pp.tipo_accesorio = 3 and pp.status_activo = 'N'  ");
		
		stringSqlQuery.append(" )empleo_ante  on pro.id_pros_oper = empleo_ante.id_pros_oper and vw.id_persona = empleo_ante.id_persona_empleo_ante   ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ,pp.id_persona id_persona_empleo_ante    ");
		stringSqlQuery.append(" ,calle.descripcion tipo_calle_ante  ,domi.calle calle_ante  ,domi.numero_ext numero_ext_ante    ");
		stringSqlQuery.append(" ,domi.numero_int numero_int_ante  ,CASE WHEN cc.asenta IS NOT NULL         THEN cc.asenta          ELSE domi.colonia         END colonia_ante   ");
		stringSqlQuery.append(" ,ciu.descripcion ciudad_ante  ,esta.descripcion estado_ante  ,catdo.descripcion tipo_domicilio_ante  ,domi.meses_residencia meses_residencia_ante  ,cc.cp cp_ante   ");
		stringSqlQuery.append(" from prospecto pp    ");
		
		
			stringSqlQuery.append(" left join vw_clientes_prospecto vwww on pp.id_pros_oper = vwww.ID_PROS_OPER ");
		
		stringSqlQuery.append(" inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio   ");
		stringSqlQuery.append(" left join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios   ");
		stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle  inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad    ");
		stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado  left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)   ");
		
			stringSqlQuery.append(" where pp.id_rol = 6 and pp.tipo_accesorio = 1 and pp.status_activo = 'N'  ");
		
		stringSqlQuery.append(" )domi_empleo_ante on pro.id_pros_oper = domi_empleo_ante.id_pros_oper and empleo_ante.id_accesorio_empleo_ante = domi_empleo_ante.id_persona_empleo_ante     ");
		stringSqlQuery.append(" inner join ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select   pp.id_pros_oper  ,info.egreso_bien_raiz  ,info.egreso_fijo  ,info.ingreso_fijo  ,info.ingreso_bien_raiz  ,info.otro_ingreso   ");
		stringSqlQuery.append(" ,info.ingreso_otro_concepto  ,info.ingreso_bien_raiz_concepto  ,info.patrimonio  ,info.patrimonio_concepto   ");
		stringSqlQuery.append(" ,info.vehiculo_sn  ,info.id_origen_recursos  ,info.detalle_origen_otros  ,info.ingreso_bruto  ,null efirma   ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_inf_eco   ");
		stringSqlQuery.append(" from prospecto pp   ");
		stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief   ");
		
			stringSqlQuery.append(" where pp.id_rol = 1 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
		
		stringSqlQuery.append(" )info_econo on pro.id_pros_oper = info_econo.id_pros_oper and vw.id_persona = info_econo.id_persona_inf_eco   ");
		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select   vw.ID_PROS_OPER  ,cpp.nombre nombre_proveedor  ,camo.descripcion modelo   ");
		stringSqlQuery.append(" ,cam.descripcion marca  ,camo.anio  ,ve.usado  ,c.vendedor  ,c.valor_vehiculo   ");
		stringSqlQuery.append(" ,c.enganche  ,financ.monto ,c.plazo  ,ta.nombre tarifa  ,c.id_cotizacion   ");
		stringSqlQuery.append(" ,c.mensualidad  ,c.num_cuenta  ,cat.nombre proveedor   ");
		
			stringSqlQuery.append(" from vw_clientes_prospecto vw  ");
		
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO financ on vw.ID_PROS_OPER = financ.id_pros_oper   ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on vw.ID_PROS_OPER = vpvc.id_pros_oper     ");
		stringSqlQuery.append(" left join REL_PAGO_PROVEEDOR rel on vpvc.id_cotizacion = rel.id_cotizacion and rel.id_opcion_accesorio = 1     ");
		stringSqlQuery.append(" left join cat_proveedores cat on rel.id_proveedor = cat.id_proveedor     ");
		stringSqlQuery.append(" left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion     ");
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion     ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa     ");
		stringSqlQuery.append(" left join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo     ");
		stringSqlQuery.append(" left join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio     ");
		stringSqlQuery.append(" left join cat_marcas cam on ve.cve_marca = cam.cve_marca    left join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo     ");
		stringSqlQuery.append(" left join prospecto_operaciones po on vw.id_pros_oper = po.id_pros_oper    left join vw_prospecto_proveedor vpp on vw.id_pros_oper = vpp.id_pros_oper     ");
		stringSqlQuery.append(" left join cat_proveedores cpp on vpp.id_proveedor = cpp.id_proveedor     ");
		stringSqlQuery.append(" where vpp.id_opcion_accesorio = 1   ");
		stringSqlQuery.append(" )carro on pro.id_pros_oper = carro.id_pros_oper     ");
		stringSqlQuery.append(" inner join  ");
		stringSqlQuery.append(" (  		      ");
		stringSqlQuery.append(" select    		     pp.id_pros_oper   		     ,info.egreso_bien_raiz   		     ,info.egreso_fijo   		     ,info.ingreso_fijo   		      ");
		stringSqlQuery.append(" ,info.ingreso_bien_raiz   	     ,info.otro_ingreso   	     ,info.ingreso_otro_concepto   		      ");
		stringSqlQuery.append(" ,info.ingreso_bien_raiz_concepto   		     ,info.patrimonio   		     ,info.patrimonio_concepto   	      ");
		stringSqlQuery.append(" ,info.vehiculo_sn   	     ,info.id_origen_recursos   	     ,info.detalle_origen_otros        ,info.ingreso_bruto         ");
		stringSqlQuery.append(" ,pp.id_persona id_persona_info_econo    	      ");
		stringSqlQuery.append(" from prospecto pp   	      ");
		stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief    ");
		
		
			stringSqlQuery.append(" where pp.id_rol = 1 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
		
		stringSqlQuery.append(" )INFO_ECONO on pro.id_pros_oper = INFO_ECONO.id_pros_oper   and vw.id_persona = INFO_ECONO.id_persona_info_econo   ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select  pp.id_pros_oper    ,cat.descripcion banco  ,tipo.descripcion tipo_banco   ");
		stringSqlQuery.append(" ,banc.num_cuenta cuenta_banco  ,pp.id_persona id_persona_info_banco   ");
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join REF_BANCARIAS banc on pp.id_accesorio = banc.id_ref_bancaria   ");
		stringSqlQuery.append(" inner join cat_bancos cat on banc.id_banco = cat.id_banco   ");
		stringSqlQuery.append(" inner join cat_tipos_cuenta tipo on banc.cve_tipo_cuenta = tipo.cve_tipo_cuenta   ");
		
			stringSqlQuery.append(" where pp.id_rol = 1 and  pp.tipo_accesorio = 5 and pp.status_activo = 'S'  ");
		
		stringSqlQuery.append(" )INFO_BANCO on pro.id_pros_oper = INFO_BANCO.id_pros_oper  and vw.id_persona = INFO_BANCO.id_persona_info_banco   ");
		stringSqlQuery.append(" left join fmatf_t_pld_apertura plda on pro.id_pros_oper = plda.id_pros_oper   ");
		stringSqlQuery.append(" left join FMATF_T_CAT_PLD_ORIGEN_RECURSO dd on plda.id_origen_recursos = dd.id_origen_recursos     ");
		
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1       ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null       ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null      left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5       ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)     ");
		stringSqlQuery.append(" and trunc(pro.fecha_entrada) >= to_date('"+fechaInicioreporteRiesgo+"','dd/mm/yyyy') and trunc(pro.fecha_entrada) <= to_date('"+fechaFinreporteRiesgo+"','dd/mm/yyyy') ");
		stringSqlQuery.append(" order by pro.id_pros_oper  desc ");




		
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
		query.addEntity(SqlReporteRiesgosOperacion.class);
	}
	


}



