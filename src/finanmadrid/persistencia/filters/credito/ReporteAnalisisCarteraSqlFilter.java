package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptAnalisisCartera;

public class ReporteAnalisisCarteraSqlFilter extends SqlFilter {
	private String fechaInicio;
	private String fechaFin;
	
	
	public ReporteAnalisisCarteraSqlFilter(String fechaInicio, String fechaFin) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}


	public ReporteAnalisisCarteraSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("   dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor  ");
		stringSqlQuery.append(" , catt.descripcion estatus ");
		stringSqlQuery.append(" , o.id_pros_oper solicitud ");
		stringSqlQuery.append(" , to_char(pro.fecha_entrada,'dd/mm/yyyy hh:mi:ss') fecha_captura ");
		stringSqlQuery.append(" , to_char(o.fecha_activacion,'dd/mm/yyyy hh:mi:ss') fecha_activacion ");
		stringSqlQuery.append(" , case when vw.tp = 2 then 'Persona Moral' else (case when fii.actividad_Empresarial = 2 then 'Persona Fisica' else 'Persona Fisica AE' end)  end PERSONALIDAD_JURIDICA  ");
		stringSqlQuery.append(" , nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre_titular ");
		stringSqlQuery.append(" ,vw.rfc ");
		stringSqlQuery.append(" ,case when PROS_FISI.sexo is null then '' else (case when PROS_FISI.sexo = 'M' then 'Masculino' else 'Femenino' end) end genero ");
		stringSqlQuery.append(" ,PROS_FISI.estado_civil ");
		stringSqlQuery.append(" ,PROS_FISI.edad ");
		stringSqlQuery.append(" ,PROS_FISI_AVAL.RFC_AVAL ");
		stringSqlQuery.append(" ,DOCU_TITULAR.identificacion_titular ");
		stringSqlQuery.append(" ,DOCU_AVAL.identificacion_aval ");
		stringSqlQuery.append(" ,PROS_FISI.vivienda tipo_domicilio ");
		stringSqlQuery.append(" ,DOMI.arraigo_anios ");
		stringSqlQuery.append(" ,DOMI.arraigo_meses ");
		stringSqlQuery.append(" ,DOMI.ciudad ");
		stringSqlQuery.append(" ,DOMI.estado ");
		stringSqlQuery.append(" ,EMPLEOS.ANIOS_LABORADOS arraigo_laboral_anios ");
		stringSqlQuery.append(" ,EMPLEOS.meses_laborados arraigo_laboreal_meses ");
		stringSqlQuery.append(" ,EMPLEOS.puesto puesto_titular ");
		stringSqlQuery.append(" ,EMPLEOS.tipo_empleo tipo_contrato ");
		stringSqlQuery.append(" ,EMPLEOS.nombre_empresa ");
		stringSqlQuery.append(" ,DOMI_AVAL.arraigo_empleo_anios_aval ");
		stringSqlQuery.append(" ,DOMI_AVAL.arraigo_empleo_meses_aval ");
		stringSqlQuery.append(" ,DOMI_AVAL.estado_aval ");
		stringSqlQuery.append(" ,DOMI_AVAL.ciudad_aval ");

		stringSqlQuery.append(" ,INFO_ECO_TITULAR.ingreso_fijo ");
		stringSqlQuery.append(" ,INFO_ECO_TITULAR.ingreso_bien_raiz ");
		stringSqlQuery.append(" ,INFO_ECO_TITULAR.otro_ingreso ");
		stringSqlQuery.append(" ,INFO_ECO_TITULAR.patrimonio ");
		stringSqlQuery.append(" ,INFO_ECO_TITULAR.ingreso_bruto ");
		stringSqlQuery.append(" ,INFO_ECO_TITULAR.total_ingresos ");

		stringSqlQuery.append(" ,AUTORI.CAPACIDAD_PAGO_TITULAR ");
		stringSqlQuery.append(" ,EMPLEOS_AVAL.puesto_aval ");
		
		stringSqlQuery.append(" ,INFO_ECO_AVAL.ingreso_fijo_aval ");
		stringSqlQuery.append(" ,INFO_ECO_AVAL.ingreso_bien_raiz_aval ");
		stringSqlQuery.append(" ,INFO_ECO_AVAL.otro_ingreso_aval ");
		stringSqlQuery.append(" ,INFO_ECO_AVAL.patrimonio_aval ");
		stringSqlQuery.append(" ,INFO_ECO_AVAL.ingreso_bruto_aval ");
		stringSqlQuery.append(" ,INFO_ECO_AVAL.total_ingresos_aval ");
		
		stringSqlQuery.append(" ,AUTORI_AVAL.CAPACIDAD_PAGO_AVAL ");
		stringSqlQuery.append(" ,AUTORI_AVAL.ingresos_mancomunados ");
		stringSqlQuery.append(" ,carro.marca ");
		stringSqlQuery.append(" ,carro.modelo ");
		stringSqlQuery.append(" ,carro.usado ");
		stringSqlQuery.append(" ,carro.nombre_proveedor ");
		stringSqlQuery.append(" ,carro.valor_vehiculo ");
		stringSqlQuery.append(" ,carro.monto ");
		stringSqlQuery.append(" ,'( '||ROUND((((ENGA.enganche) * 100) / ENGA.valor_vehiculo), 2)||'%)' porcentaje_enganche ");
		stringSqlQuery.append(" ,carro.mensualidad ");
		stringSqlQuery.append(" ,carro.tarifa ");
		stringSqlQuery.append(" ,carro.TASA_BASE ");
		stringSqlQuery.append(" ,carro.plazo ");
		stringSqlQuery.append(" ,case when ee.LOCALIZADOR = 0.0 then 'NO' else 'SI' end localizador ");
		stringSqlQuery.append(" ,nvl(EXCEP.Uso_de_la_Unidad,'')      Uso_de_la_Unidad                                                             ");
		stringSqlQuery.append(" ,nvl(EXCEP.BC_Score_menor_612,'')    BC_Score_menor_612                                                                ");
		stringSqlQuery.append(" ,nvl(EXCEP.Cap_de_Pago_menor_2_5,'')  Cap_de_Pago_menor_2_5                                                                 ");
		stringSqlQuery.append(" ,nvl(EXCEP.Ant_Empleo_menor_1_ANIO,'')  Ant_Empleo_menor_1_ANIO                                                            ");
		stringSqlQuery.append(" ,nvl(EXCEP.Ant_Domicilio_menor_1_ANIO,'')  Ant_Domicilio_menor_1_ANIO                                                                ");
		stringSqlQuery.append(" ,nvl(EXCEP.Accesorios_menor_20,'')   Accesorios_menor_20                                                                ");
		stringSqlQuery.append(" ,nvl(EXCEP.Historial_Crediticio,'')  Historial_Crediticio    ");
		stringSqlQuery.append(" ,nvl(AUTORI.dictamen_titular_inicial,'') dictamen_titular_inicial ");
		stringSqlQuery.append(" ,nvl(AUTORI_AVAL.dictamen_aval_inicial,'') dictamen_aval_inicial ");
		stringSqlQuery.append(" ,nvl(AUTORI.dictamen_titular_final,'') dictamen_titular_final ");
		stringSqlQuery.append(" ,nvl(AUTORI_AVAL.dictamen_aval_final,'') dictamen_aval_final ");
		stringSqlQuery.append(" ,AUTORI.dictamen_operacion ");

		stringSqlQuery.append(" ,o.numero_contrato ");
		stringSqlQuery.append(" ,catt.DESCRIPCION estatus_credito ");
		stringSqlQuery.append(" ,COBRA.cartera_buck cartera_actual ");
		stringSqlQuery.append(" ,OBSER.usuario ");
		stringSqlQuery.append(" ,OBSER.firma_facultada ");
		stringSqlQuery.append(" ,OBSER.nombre_funcionario ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join VW_PROS_ACCESORIOS_FINANCIADOS ee on o.id_pros_oper = ee.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join fisicas fii on vw.id_persona = fii.id_persona ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper =pro.id_pros_oper ");
		stringSqlQuery.append(" inner join cat_status_operacion catt on pro.cve_status = catt.cve_status ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" vw.id_pros_oper ");
		stringSqlQuery.append(" ,co.ENGANCHE ");
		stringSqlQuery.append(" ,co.valor_vehiculo ");
		stringSqlQuery.append(" from VW_PROS_VEHICULO_COTIZACION vw ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append(" )ENGA on o.id_pros_oper = ENGA.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,emp.ANIOS_LABORADOS ");
		stringSqlQuery.append(" ,emp.meses_laborados ");
		stringSqlQuery.append(" ,sec.DESCRIPCION tipo_empleo ");
		stringSqlQuery.append(" ,emp.nombre nombre_empresa ");
		stringSqlQuery.append(" ,emp.puesto puesto ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join EMPLEOS emp on pp.id_accesorio = emp.id_empleo ");
		stringSqlQuery.append(" left join  CAT_TIPOS_CONTRATO sec on emp.CVE_CONTRATO = sec.CVE_CONTRATO ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 3 ");
		stringSqlQuery.append(" )EMPLEOS on o.id_pros_oper = EMPLEOS.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,emp.ANIOS_LABORADOS ANIOS_LABORADOS_aval ");
		stringSqlQuery.append(" ,emp.meses_laborados meses_laborados_aval ");
		stringSqlQuery.append(" ,sec.DESCRIPCION tipo_empleo_aval ");
		stringSqlQuery.append(" ,emp.nombre nombre_empresa_aval ");
		stringSqlQuery.append(" ,emp.puesto puesto_aval ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join EMPLEOS emp on pp.id_accesorio = emp.id_empleo ");
		stringSqlQuery.append(" left join  CAT_TIPOS_CONTRATO sec on emp.CVE_CONTRATO = sec.CVE_CONTRATO ");
		stringSqlQuery.append(" where pp.id_rol = 2 and pp.status_activo = 'S' and pp.tipo_accesorio = 3 ");
		stringSqlQuery.append(" )EMPLEOS_AVAL on o.id_pros_oper = EMPLEOS_AVAL.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pr.id_pros_oper ");
		stringSqlQuery.append(" ,ftc.descripcion      dictamen_operacion ");
		stringSqlQuery.append(" ,ftc2.descripcion     dictamen_titular_inicial ");
		stringSqlQuery.append(" ,ftc33.descripcion    dictamen_titular_final ");
		stringSqlQuery.append(" ,fsi.BC_SCORE         BC_SCORE_TITULAR ");
		stringSqlQuery.append(" ,fsi.CAPACIDAD_PAGO   CAPACIDAD_PAGO_TITULAR  ");
		stringSqlQuery.append(" ,ftn.CAPACIDAD_PAGO   CAPACIDAD_PAGO_OPERACION ");
		stringSqlQuery.append(" from operaciones pr ");
		stringSqlQuery.append(" left join fmatf_t_scoring_operacion fso on fso.id_pros_oper = pr.id_pros_oper  ");
		stringSqlQuery.append(" left join fmatf_t_cat_dictamen cd on cd.id_dictamen = fso.dictamen_final  ");
		stringSqlQuery.append(" left join FMATF_T_NVO_SCORING_OPERACION ftn on ftn.id_pros_oper = pr.id_pros_oper  ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc on ftc.id_dictamen = ftn.dictamen  ");
		stringSqlQuery.append(" left join fmatf_t_scoring_individual fsi on fsi.id_scoring_operacion = ftn.id_scoring and fsi.id_rol = 1 ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc2 on ftc2.id_dictamen = fsi.dictamen_inicial  ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc33 on ftc33.id_dictamen = fsi.dictamen ");
		stringSqlQuery.append(" )AUTORI on o.id_pros_oper = AUTORI.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pr.id_pros_oper ");
		stringSqlQuery.append(" ,ftc.descripcion      dictamen_operacion ");
		stringSqlQuery.append(" ,ftc2.descripcion     dictamen_aval_inicial ");
		stringSqlQuery.append(" ,ftc33.descripcion    dictamen_aval_final ");
		stringSqlQuery.append(" ,fsi.BC_SCORE         BC_SCORE_AVAL ");
		stringSqlQuery.append(" ,fsi.CAPACIDAD_PAGO   CAPACIDAD_PAGO_AVAL  ");
		stringSqlQuery.append(" ,ftn.CAPACIDAD_PAGO   CAPACIDAD_PAGO_OPERACION ");
		stringSqlQuery.append(" ,fsi.ingresos         ingresos_mancomunados ");
		stringSqlQuery.append(" from operaciones pr ");
		stringSqlQuery.append(" left join fmatf_t_scoring_operacion fso on fso.id_pros_oper = pr.id_pros_oper  ");
		stringSqlQuery.append(" left join fmatf_t_cat_dictamen cd on cd.id_dictamen = fso.dictamen_final  ");
		stringSqlQuery.append(" left join FMATF_T_NVO_SCORING_OPERACION ftn on ftn.id_pros_oper = pr.id_pros_oper  ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc on ftc.id_dictamen = ftn.dictamen  ");
		stringSqlQuery.append(" left join fmatf_t_scoring_individual fsi on fsi.id_scoring_operacion = ftn.id_scoring and fsi.id_rol = 2 ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc2 on ftc2.id_dictamen = fsi.dictamen_inicial  ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc33 on ftc33.id_dictamen = fsi.dictamen ");

		stringSqlQuery.append(" )AUTORI_AVAL on o.id_pros_oper = AUTORI_AVAL.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,esta.descripcion estado ");
		stringSqlQuery.append(" ,do.ANIOS_RESIDENCIA arraigo_anios ");
		stringSqlQuery.append(" ,do.MESES_RESIDENCIA arraigo_meses ");
		stringSqlQuery.append(" ,ciu.descripcion ciudad ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join domicilios do on pp.id_accesorio = do.id_domicilio ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios tip on do.id_tipos_domicilios = tip.id_tipos_domicilios ");
		stringSqlQuery.append(" inner join cat_estados esta on do.cve_estado = esta.cve_estado ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on do.CVE_CIUDAD = ciu.CVE_CIUDAD ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 1 ");
		stringSqlQuery.append(" )DOMI on o.id_pros_oper = DOMI.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,esta.descripcion estado_aval ");
		stringSqlQuery.append(" ,do.ANIOS_RESIDENCIA arraigo_empleo_anios_aval ");
		stringSqlQuery.append(" ,do.MESES_RESIDENCIA arraigo_empleo_meses_aval ");
		stringSqlQuery.append(" ,ciu.descripcion ciudad_aval ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join domicilios do on pp.id_accesorio = do.id_domicilio ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios tip on do.id_tipos_domicilios = tip.id_tipos_domicilios ");
		stringSqlQuery.append(" inner join cat_estados esta on do.cve_estado = esta.cve_estado ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on do.CVE_CIUDAD = ciu.CVE_CIUDAD ");
		stringSqlQuery.append(" where pp.id_rol =  2 and pp.status_activo = 'S' and pp.tipo_accesorio = 1 ");
		stringSqlQuery.append(" )DOMI_AVAL on o.id_pros_oper = DOMI_AVAL.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,count(pp.id_pros_oper) conteo_aval ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" where pp.id_rol =  2 and pp.status_activo = 'S' and pp.tipo_accesorio in(4,9) ");
		stringSqlQuery.append(" group by pp.id_pros_oper ");
		stringSqlQuery.append(" )AVAL on o.id_pros_oper = AVAL.id_pros_oper ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" oo.id_pros_oper ");
		stringSqlQuery.append(" ,ca.DESCRIPCION cartera_buck ");
		stringSqlQuery.append(" FROM      detalle_cartera              dc  ");
		stringSqlQuery.append(" inner join operaciones oo on dc.id_oper = oo.id_oper ");
		stringSqlQuery.append(" inner join CARTERA ca on dc.id_cartera =ca.id_cartera ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_historico_cartera    hc    ON  dc.id_cobranza             =  hc.id_cobranza     ");
		stringSqlQuery.append(" where hc.activa = 'S' ");
		stringSqlQuery.append(" )COBRA on o.id_pros_oper = COBRA.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,pf.sexo ");
		stringSqlQuery.append(" ,vivi.descripcion vivienda ");
		stringSqlQuery.append(" ,trunc(months_between(pro.fecha_entrada,fiii.fecha_nacimiento)/12)EDAD  ");
		stringSqlQuery.append(" ,esta.descripcion estado_civil ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on pp.id_pros_oper  =pro.id_pros_oper ");
		stringSqlQuery.append(" inner join fisicas fiii on pp.id_persona = fiii.id_persona ");
		stringSqlQuery.append(" inner join prospectos_fisicos pf on pp.id_accesorio = pf.ID_PROS_FISICO ");
		stringSqlQuery.append(" inner join cat_estados_civil esta on pf.CVE_EDO_CIVIL = esta.CVE_EDO_CIVIL ");
		stringSqlQuery.append(" inner join CAT_SITUACION_VIVIENDA vivi on pf.cve_vivienda = vivi.cve_vivienda ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo  = 'S' and pp.tipo_accesorio in(4)  ");
		stringSqlQuery.append(" )PROS_FISI on o.id_pros_oper = PROS_FISI.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,pf.sexo ");
		stringSqlQuery.append(" ,esta.descripcion estado_civil_aval ");
		stringSqlQuery.append(" ,trunc(months_between(pro.fecha_entrada,fiii.fecha_nacimiento)/12)EDAD  ");
		stringSqlQuery.append(" ,fiii.rfc rfc_aval ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on pp.id_pros_oper  =pro.id_pros_oper ");
		stringSqlQuery.append(" inner join fisicas fiii on pp.id_persona = fiii.id_persona ");
		stringSqlQuery.append(" inner join prospectos_fisicos pf on pp.id_accesorio = pf.ID_PROS_FISICO ");
		stringSqlQuery.append(" inner join cat_estados_civil esta on pf.CVE_EDO_CIVIL = esta.CVE_EDO_CIVIL ");
		stringSqlQuery.append(" where pp.id_rol = 2 and pp.status_activo  = 'S' and pp.tipo_accesorio in(4)  ");
		stringSqlQuery.append(" )PROS_FISI_AVAL on o.id_pros_oper = PROS_FISI_AVAL.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,docu.descripcion identificacion_aval ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento ");
		stringSqlQuery.append(" where pp.id_rol =  2 and pp.status_activo = 'S' and pp.tipo_accesorio = 10  and docu.tipo_documento = 3 ");
		stringSqlQuery.append(" )DOCU_AVAL  on o.id_pros_oper = DOCU_AVAL.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,docu.descripcion identificacion_titular ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 10  and docu.tipo_documento = 3 ");
		stringSqlQuery.append(" )DOCU_TITULAR  on o.id_pros_oper = DOCU_TITULAR.id_pros_oper ");
		
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,info.ingreso_fijo        ");
		stringSqlQuery.append(" ,info.ingreso_bien_raiz   ");
		stringSqlQuery.append(" ,info.otro_ingreso        ");
		stringSqlQuery.append(" ,info.patrimonio          ");
		stringSqlQuery.append(" ,info.ingreso_bruto       ");
		stringSqlQuery.append(" ,nvl(info.ingreso_fijo,0.0)+nvl(info.ingreso_bien_raiz,0.0)+nvl(info.otro_ingreso,0.0)+nvl(info.patrimonio,0.0)+nvl(info.ingreso_bruto,0.0)   total_ingresos ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief ");
		stringSqlQuery.append(" where pp.id_rol = 1 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" /*and pp.id_pros_oper in(185384,185924)*/ ");
		stringSqlQuery.append(" )INFO_ECO_TITULAR on o.id_pros_oper = INFO_ECO_TITULAR.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,info.ingreso_fijo       ingreso_fijo_aval ");
		stringSqlQuery.append(" ,info.ingreso_bien_raiz  ingreso_bien_raiz_aval ");
		stringSqlQuery.append(" ,info.otro_ingreso       otro_ingreso_aval ");
		stringSqlQuery.append(" ,info.patrimonio         patrimonio_aval ");
		stringSqlQuery.append(" ,info.ingreso_bruto      ingreso_bruto_aval ");
		stringSqlQuery.append(" ,nvl(info.ingreso_fijo,0.0)+nvl(info.ingreso_bien_raiz,0.0)+nvl(info.otro_ingreso,0.0)+nvl(info.patrimonio,0.0)+nvl(info.ingreso_bruto,0.0)   total_ingresos_aval ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief ");
		stringSqlQuery.append(" where pp.id_rol = 2 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" /*and pp.id_pros_oper in(185384,185924)*/ ");
		stringSqlQuery.append(" )INFO_ECO_AVAL on o.id_pros_oper = INFO_ECO_AVAL.id_pros_oper ");
		
		
//		stringSqlQuery.append(" inner join( ");
//		stringSqlQuery.append(" select  ");
//		stringSqlQuery.append(" pp.id_pros_oper ");
//		stringSqlQuery.append(" ,info.ingreso_fijo ");
//		stringSqlQuery.append(" ,info.ingreso_bien_raiz ");
//		stringSqlQuery.append(" ,info.ingreso_otro_concepto ");
//		stringSqlQuery.append(" ,info.ingreso_bien_raiz_concepto ");
//		stringSqlQuery.append(" ,nvl(info.ingreso_fijo,0.0)+nvl(info.ingreso_bien_raiz,0.0)+nvl(info.ingreso_otro_concepto,0.0)+nvl(info.ingreso_bien_raiz_concepto,0.0) total_ingresos ");
//		stringSqlQuery.append(" from prospecto pp ");
//		stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief ");
//		stringSqlQuery.append(" where pp.id_rol = 1 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
//		stringSqlQuery.append(" )INFO_ECO_TITULAR on o.id_pros_oper = INFO_ECO_TITULAR.id_pros_oper ");
//		stringSqlQuery.append(" inner join( ");
//		stringSqlQuery.append(" select  ");
//		stringSqlQuery.append(" pp.id_pros_oper ");
//		stringSqlQuery.append(" ,info.ingreso_fijo ingreso_fijo_aval ");
//		stringSqlQuery.append(" ,info.ingreso_bien_raiz ingreso_bien_raiz_aval ");
//		stringSqlQuery.append(" ,info.ingreso_otro_concepto ingreso_otro_concepto_aval ");
//		stringSqlQuery.append(" ,info.ingreso_bien_raiz_concepto ingreso_bien_raiz_concepto_aval ");
//		stringSqlQuery.append(" ,nvl(info.ingreso_fijo,0.0)+nvl(info.ingreso_bien_raiz,0.0)+nvl(info.ingreso_otro_concepto,0.0)+nvl(info.ingreso_bien_raiz_concepto,0.0) total_ingresos_aval ");
//		stringSqlQuery.append(" from prospecto pp ");
//		stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief ");
//		stringSqlQuery.append(" where pp.id_rol = 2 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
//		stringSqlQuery.append(" )INFO_ECO_AVAL on o.id_pros_oper = INFO_ECO_AVAL.id_pros_oper ");
		
		
		
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" vw.ID_PROS_OPER   ");
		stringSqlQuery.append(" ,cpp.nombre nombre_proveedor   ");
		stringSqlQuery.append(" ,camo.descripcion modelo   ");
		stringSqlQuery.append(" ,cam.descripcion marca   ");
		stringSqlQuery.append(" ,camo.anio   ");
		stringSqlQuery.append(" ,ve.usado   ");
		stringSqlQuery.append(" ,c.vendedor   ");
		stringSqlQuery.append(" ,c.valor_vehiculo   ");
		stringSqlQuery.append(" ,c.enganche   ");
		stringSqlQuery.append(" ,financ.monto ");
		stringSqlQuery.append(" ,c.plazo   ");
		stringSqlQuery.append(" ,ta.nombre tarifa   ");
		stringSqlQuery.append(" ,c.id_cotizacion   ");
		stringSqlQuery.append(" ,c.mensualidad   ");
		stringSqlQuery.append(" ,c.num_cuenta   ");
		stringSqlQuery.append(" ,cat.nombre proveedor   ");
		stringSqlQuery.append(" ,con.TASA_BASE ");
		stringSqlQuery.append(" from vw_clientes_prospecto vw   ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO financ on vw.ID_PROS_OPER = financ.id_pros_oper   ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on vw.ID_PROS_OPER = vpvc.id_pros_oper     ");
		stringSqlQuery.append(" left join REL_PAGO_PROVEEDOR rel on vpvc.id_cotizacion = rel.id_cotizacion and rel.id_opcion_accesorio = 1     ");
		stringSqlQuery.append(" left join cat_proveedores cat on rel.id_proveedor = cat.id_proveedor     ");
		stringSqlQuery.append(" left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion     ");
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion     ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa     ");
		stringSqlQuery.append(" left join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo     ");
		stringSqlQuery.append(" left join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio     ");
		stringSqlQuery.append(" left join cat_marcas cam on ve.cve_marca = cam.cve_marca     ");
		stringSqlQuery.append(" left join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo     ");
		stringSqlQuery.append(" left join prospecto_operaciones po on vw.id_pros_oper = po.id_pros_oper     ");
		stringSqlQuery.append(" left join vw_prospecto_proveedor vpp on vw.id_pros_oper = vpp.id_pros_oper     ");
		stringSqlQuery.append(" left join cat_proveedores cpp on vpp.id_proveedor = cpp.id_proveedor     ");
		stringSqlQuery.append(" where vpp.id_opcion_accesorio = 1   ");
		stringSqlQuery.append(" )carro on pro.id_pros_oper = carro.id_pros_oper   ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" OPE.NUMERO_CONTRATO CONTRATO ");
		stringSqlQuery.append(" ,ope.id_pros_oper ");
		stringSqlQuery.append(" ,fpc.ID_PERIODO ");
		stringSqlQuery.append(" ,EXCEPCIONES.usu usuario ");
		stringSqlQuery.append(" ,to_char(OPE.fecha_activacion,'dd/mm/yyyy') FEC_DISPOSICION, ");
		stringSqlQuery.append(" CASE                                                                               ");
		stringSqlQuery.append(" WHEN VWCP.TP = '1' THEN                                                          ");
		stringSqlQuery.append(" VWCP.nombre || ' ' || VWCP.paterno || ' ' || VWCP.materno                       ");
		stringSqlQuery.append(" ELSE                                                                             ");
		stringSqlQuery.append(" VWCP.nombre                                                                     ");
		stringSqlQuery.append(" END nOMBRE_cLIENTE,                                                                ");
		stringSqlQuery.append(" EXCEPCIONES.UNO Uso_de_la_Unidad,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.DOS BC_Score_menor_612,                                                                    ");
		stringSqlQuery.append(" EXCEPCIONES.TRES Cap_de_Pago_menor_2_5,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.CUATRO Ant_Empleo_menor_1_ANIO,                                                                 ");
		stringSqlQuery.append(" EXCEPCIONES.CINCO Ant_Domicilio_menor_1_ANIO,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.SEIS Accesorios_menor_20,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.SIETE Historial_Crediticio,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.OCHO,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.NUEVE,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.DIEZ,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.ONCE,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.DOCE,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.TRECE,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.CATORCE,                                                                ");
		stringSqlQuery.append(" EXCEPCIONES.QUINCE Sin_Referencias,                                                                 ");
		stringSqlQuery.append(" EXCEPCIONES.DIEZYSEIS Otras_Excepciones,                                                              ");
		stringSqlQuery.append(" excepciones.perf_excepcion,                                                         ");
		stringSqlQuery.append(" ofi.nombre oficina,                                                                ");
		stringSqlQuery.append(" datos_asesor.nombre || ' ' || datos_asesor.paterno || ' ' ||                       ");
		stringSqlQuery.append(" datos_asesor.materno ASESOR_FMM,                                                   ");
		stringSqlQuery.append(" mcot.monto MONTO_AUTORIZADO                                                        ");
		stringSqlQuery.append(" FROM PROSPECTO_OPERACIONES PO                                                           ");
		stringSqlQuery.append(" INNER JOIN OPERACIONES OPE                                                               ");
		stringSqlQuery.append(" ON PO.ID_PROS_OPER = OPE.ID_PROS_OPER                                                 ");
		stringSqlQuery.append(" LEFT outer JOIN( select ree.id_pros_oper  from fmatf_t_rel_reestructurados ree )REESTRUCTURA ON   OPE.id_pros_oper = REESTRUCTURA.id_pros_oper  ");
		stringSqlQuery.append(" INNER JOIN VW_CLIENTES_PROSPECTO VWCP ");
		stringSqlQuery.append(" ON VWCP.ID_PROS_OPER = PO.ID_PROS_OPER and REESTRUCTURA.id_pros_oper is  null ");
		stringSqlQuery.append(" LEFT JOIN vw_monto_financiado mcot                                                      ");
		stringSqlQuery.append(" ON mcot.id_pros_oper = po.id_pros_oper                                                ");
		stringSqlQuery.append(" left outer join Datos_Per_Niveles dpnPre                                                ");
		stringSqlQuery.append(" on po.id_datos_per_nivel = dpnPre.id_datos_per_nivel                                  ");
		stringSqlQuery.append(" left outer join (select dp.id_datos_per_nivel,                                          ");
		stringSqlQuery.append(" dp.id_nivel_1,                                                  ");
		stringSqlQuery.append(" dp.id_nivel_2,                                                  ");
		stringSqlQuery.append(" dp.nombre,                                                      ");
		stringSqlQuery.append(" dp.paterno,                                                     ");
		stringSqlQuery.append(" dp.materno                                                      ");
		stringSqlQuery.append(" from Datos_Per_Niveles dp                                            ");
		stringSqlQuery.append(" where dp.id_nivel_1 is not null                                       ");
		stringSqlQuery.append(" and dp.id_nivel_2 is not null                                       ");
		stringSqlQuery.append(" and dp.id_nivel_3 is null                                           ");
		stringSqlQuery.append(" and dp.id_nivel_4 is null) datos_asesor                             ");
		stringSqlQuery.append(" on datos_asesor.id_nivel_1 = dpnPre.id_nivel_1                                        ");
		stringSqlQuery.append(" and datos_asesor.id_nivel_2 = dpnPre.Id_Nivel_2                                        ");
		stringSqlQuery.append(" left outer join (select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre                 ");
		stringSqlQuery.append(" from Datos_Per_Niveles dp                                            ");
		stringSqlQuery.append(" where dp.id_nivel_2 is null                                           ");
		stringSqlQuery.append(" and dp.id_nivel_3 is null                                           ");
		stringSqlQuery.append(" and dp.id_nivel_4 is null                                           ");
		stringSqlQuery.append(" and dp.id_nivel_5 is null) ofi                                      ");
		stringSqlQuery.append(" on ofi.id_nivel_1 = dpnPre.id_nivel_1                                                 ");
		stringSqlQuery.append(" left join vw_fecha_periodo_conta fpc                                                    ");
		stringSqlQuery.append(" on trunc(OPE.fecha_activacion) between  trunc(fpc.Fecha_inicio) and trunc(fpc.Fecha_fin)   ");
		stringSqlQuery.append(" LEFT JOIN (select t.id_pros_oper id_pros_oper,                                          ");
		stringSqlQuery.append(" pe.perfil_excepcion perf_excepcion,                                   ");
		stringSqlQuery.append(" CU.USUARIO usu,                                                       ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '1' THEN                                  ");
		stringSqlQuery.append(" 'X'                                                            ");
		stringSqlQuery.append(" END) UNO,                                                         ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '2' THEN                                  ");
		stringSqlQuery.append(" 'X'                                                            ");
		stringSqlQuery.append(" END) DOS,                                                         ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '3' THEN                                  ");
		stringSqlQuery.append(" 'X'                                                            ");
		stringSqlQuery.append(" END) TRES,                                                        ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '4' THEN                                  ");
		stringSqlQuery.append(" 'X'                                                            ");
		stringSqlQuery.append(" END) CUATRO,                                                      ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '5' THEN                                  ");
		stringSqlQuery.append(" 'X'                                                            ");
		stringSqlQuery.append(" END) CINCO,                                                       ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '6' THEN                                  ");
		stringSqlQuery.append(" 'X'                                                            ");
		stringSqlQuery.append(" END) SEIS,                                                        ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '7' THEN                                  ");
		stringSqlQuery.append(" 'X'                                                            ");
		stringSqlQuery.append(" END) SIETE,                                                       ");
		stringSqlQuery.append(" MAX(CASE                                                              ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '8' THEN                                    ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) OCHO,                                                        ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '9' THEN                                    ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) NUEVE,                                                       ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '10' THEN                                   ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) DIEZ,                                                  ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '11' THEN                                   ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) ONCE,                                                        ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '12' THEN                           ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) DOCE,                                                        ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '13' THEN                                   ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) TRECE,                                                       ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '14' THEN                                   ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) CATORCE,                                                     ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '15' THEN                                   ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) QUINCE,                                                      ");
		stringSqlQuery.append(" MAX(CASE                                                          ");
		stringSqlQuery.append(" WHEN T.ID_EXCEPCION = '16' THEN                                   ");
		stringSqlQuery.append(" 'X'                                                               ");
		stringSqlQuery.append(" END) DIEZYSEIS                                                    ");
		stringSqlQuery.append(" from FMATF_T_REGISTRO_EXCEPCIONES t                                        ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_PERFIL_EXCEPCION pe on pe.id_perf_excepcion = t.id_perf_excepcion                            ");
		stringSqlQuery.append(" INNER JOIN CAT_USUARIOS CU ON CU.ID_USUARIO = t.id_usuario                                          ");
		stringSqlQuery.append(" GROUP BY t.id_pros_oper, pe.perfil_excepcion, CU.USUARIO) EXCEPCIONES       ");
		stringSqlQuery.append(" ON PO.ID_PROS_OPER = EXCEPCIONES.ID_PROS_OPER                                         ");
		stringSqlQuery.append(" where fpc.ID_PERIODO = 158                                                       ");
		stringSqlQuery.append(" and ope.fecha_activacion is not null                                                  ");
		stringSqlQuery.append(" and po.cve_status in (7,8,9,10,18,19,20,21,23,25,58)  ");
		stringSqlQuery.append(" and VWCP.tp = 1                                                     ");
		stringSqlQuery.append(" )EXCEP on pro.id_pros_oper = EXCEP.id_pros_oper ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" catt.usuario ");
		stringSqlQuery.append(" ,catp.descripcion firma_facultada ");
		stringSqlQuery.append(" ,pern.nombre||' '||pern.paterno||' '||pern.materno nombre_funcionario ");
		stringSqlQuery.append(" ,PASO2.id_pros_oper ");
		stringSqlQuery.append(" from cat_usuarios catt ");
		stringSqlQuery.append(" inner join REL_USUARIO_PERFILES perf on catt.id_usuario = perf.id_usuario ");
		stringSqlQuery.append(" inner join cat_perfiles catp on perf.cve_perfil = catp.cve_perfil ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL relni on catt.id_usuario = relni.id_usuario ");
		stringSqlQuery.append(" inner join DATOS_PER_NIVELES pern on relni.id_datos_per_nivel = pern.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" obs.usuario ");
		stringSqlQuery.append(" ,PASO.id_pros_oper ");
		stringSqlQuery.append(" from OBSERVACION_OPERACIONES obs  ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,max(obs.id_observacion_operacion) id_observacion_operacion  ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION  ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio = 16   ");
		stringSqlQuery.append(" and SUBSTR(obs.observacion,0,39)  = 'LA SOLICITUD SE CALIFICO COMO: APROBADO'  ");
		stringSqlQuery.append(" group by pp.id_pros_oper  ");
		stringSqlQuery.append(" )PASO on obs.id_observacion_operacion = PASO.id_observacion_operacion ");
		stringSqlQuery.append(" )PASO2 on catt.usuario = PASO2.usuario ");
		stringSqlQuery.append(" )OBSER on pro.id_pros_oper = OBSER.id_pros_oper  ");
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
		stringSqlQuery.append(" and o.fecha_activacion between to_date('"+fechaInicio+"','dd/mm/yyyy') and to_date('"+fechaFin+"','dd/mm/yyyy')  ");
		
		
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
		query.addEntity(SqlRptAnalisisCartera.class);

	}
	
}
