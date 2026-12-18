package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptCiScore;


public class ReporteCiScoreSqlFilter extends SqlFilter {
	private String fechaInicio;
	private String fechaFin;
	
	
	
	
	public ReporteCiScoreSqlFilter(String fechaInicio, String fechaFin) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}


	public ReporteCiScoreSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.numero_contrato ");
		stringSqlQuery.append(" ,o.id_pros_oper solicitud ");
		stringSqlQuery.append(" ,to_char(o.fecha_firma,'dd/mm/yyyy') fecha_firma ");
		stringSqlQuery.append(" ,to_char(o.fecha_activacion ,'dd/mm/yyyy') fecha_activacion ");
		stringSqlQuery.append(" ,TO_CHAR(ENGA.enganche,'$9,999,999.99') monto_engache ");
		stringSqlQuery.append(" ,''||ROUND((((ENGA.enganche) * 100) / ENGA.valor_vehiculo), 2)||'%' porcentaje_enganche ");
		stringSqlQuery.append(" ,EMPLEOS.ANIOS_LABORADOS arraigo_laboral_anios ");
		stringSqlQuery.append(" ,EMPLEOS.meses_laborados arraigo_laboreal_meses ");
		stringSqlQuery.append(" ,AUTORI.CAPACIDAD_PAGO_OPERACION ");
		stringSqlQuery.append(" ,AUTORI.CAPACIDAD_PAGO_TITULAR ");
		stringSqlQuery.append(" ,AUTORI_AVAL.CAPACIDAD_PAGO_AVAL ");
		stringSqlQuery.append(" ,AUTORI.BC_SCORE_TITULAR ");
		stringSqlQuery.append(" ,AUTORI_AVAL.BC_SCORE_AVAL ");
		stringSqlQuery.append(" ,DOMI.estado ");
		stringSqlQuery.append(" ,EMPLEOS.tipo_empleo ");
		stringSqlQuery.append(" ,case when AVAL.conteo_aval >= 1 then 'SI' else 'NO' end AVALES  ");
		stringSqlQuery.append(" ,dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina ");
		stringSqlQuery.append(" ,COBRA.cartera_buck BUCKET_ACTUAL ");
		stringSqlQuery.append(" ,catt.DESCRIPCION estatus ");
		stringSqlQuery.append(" ,dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor  ");
		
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
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" left join fmatf_t_rechazos recha on o.id_pros_oper = recha.id_pros_oper  ");
		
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
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join EMPLEOS emp on pp.id_accesorio = emp.id_empleo ");
		stringSqlQuery.append(" left join  CAT_TIPOS_CONTRATO sec on emp.CVE_CONTRATO = sec.CVE_CONTRATO ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 3 ");
		stringSqlQuery.append(" )EMPLEOS on o.id_pros_oper = EMPLEOS.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" aa.id_pros_oper  ");
		stringSqlQuery.append(" ,bb.BC_SCORE         BC_SCORE_TITULAR ");
		stringSqlQuery.append(" ,aa.CAPACIDAD_PAGO   CAPACIDAD_PAGO_OPERACION ");
		stringSqlQuery.append(" ,bb.CAPACIDAD_PAGO   CAPACIDAD_PAGO_TITULAR ");
		stringSqlQuery.append(" ,cc.descripcion dictamen  ");
		stringSqlQuery.append(" from FMATF_T_NVO_SCORING_OPERACION aa  ");
		stringSqlQuery.append(" inner join operaciones oo on aa.id_pros_oper =oo.id_pros_oper ");
		stringSqlQuery.append(" inner join FMATF_T_SCORING_INDIVIDUAL bb on aa.id_scoring = bb.id_scoring_operacion and bb.id_rol = 1 ");
		stringSqlQuery.append(" left join FMATF_T_CAT_NVO_DICTAMEN cc on aa.dictamen = cc.id_dictamen  ");
		stringSqlQuery.append(" )AUTORI on o.id_pros_oper = AUTORI.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" aa.id_pros_oper  ");
		stringSqlQuery.append(" ,bb.BC_SCORE         BC_SCORE_AVAL ");
		stringSqlQuery.append(" ,bb.CAPACIDAD_PAGO   CAPACIDAD_PAGO_AVAL ");
		stringSqlQuery.append(" ,cc.descripcion dictamen  ");
		stringSqlQuery.append(" from FMATF_T_NVO_SCORING_OPERACION aa  ");
		stringSqlQuery.append(" inner join operaciones oo on aa.id_pros_oper =oo.id_pros_oper ");
		stringSqlQuery.append(" inner join FMATF_T_SCORING_INDIVIDUAL bb on aa.id_scoring = bb.id_scoring_operacion and bb.id_rol = 2 ");
		stringSqlQuery.append(" left join FMATF_T_CAT_NVO_DICTAMEN cc on aa.dictamen = cc.id_dictamen  ");
		stringSqlQuery.append(" )AUTORI_AVAL on o.id_pros_oper = AUTORI_AVAL.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,esta.descripcion estado ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join domicilios do on pp.id_accesorio = do.id_domicilio ");
		stringSqlQuery.append(" inner join cat_estados esta on do.cve_estado = esta.cve_estado ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 1 ");
		stringSqlQuery.append(" )DOMI on o.id_pros_oper = DOMI.id_pros_oper ");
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
		query.addEntity(SqlRptCiScore.class);

	}
	
}
