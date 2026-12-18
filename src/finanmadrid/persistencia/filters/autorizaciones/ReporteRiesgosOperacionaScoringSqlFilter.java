package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptScoring;

public class ReporteRiesgosOperacionaScoringSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public ReporteRiesgosOperacionaScoringSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public ReporteRiesgosOperacionaScoringSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" oo.id_pros_oper ");
		stringSqlQuery.append(" ,oo.numero_contrato CONTRATO");
		stringSqlQuery.append(" ,bb.BC_SCORE BC_SCORE_TITULAR ");
		stringSqlQuery.append(" ,AVAL.BC_SCORE_AVAL ");
		stringSqlQuery.append(" ,case when bb.CAPACIDAD_PAGO >= 1000 then 999.00 ");
		stringSqlQuery.append(" when bb.CAPACIDAD_PAGO <= -1000 then -999.00 else bb.CAPACIDAD_PAGO end CAPACIDAD_PAGO_TITULAR ");
		stringSqlQuery.append(" ,case when AVAL.CAPACIDAD_PAGO_AVAL >= 1000 then 999.00 ");
		stringSqlQuery.append(" when AVAL.CAPACIDAD_PAGO_AVAL <= -1000 then -999.00 else AVAL.CAPACIDAD_PAGO_AVAL end CAPACIDAD_PAGO_AVAL ");
		stringSqlQuery.append(" ,aa.CAPACIDAD_PAGO CAPACIDAD_PAGO_MANCOMUNADO ");
		stringSqlQuery.append(" ,(((bb.ingresos)-(MENSU.suma_monto_cuentas))/(select capacidad_pago from FMATF_T_PARAMETROS_SCORING where ID_PARAM_SCORE=1)) mensualidad_sugerida ");
		stringSqlQuery.append(" ,fff.descripcion dictamen_anterior ");
		stringSqlQuery.append(" ,cc.descripcion dictamen_titular_final ");
		stringSqlQuery.append(" ,cc.descripcion dictamen_titular_inicial ");
		stringSqlQuery.append(" ,AVAL.dictamen_aval ");
		stringSqlQuery.append(" ,cccc.descripcion dictamen_final ");
		stringSqlQuery.append(" ,bb.id_scoring_individual ");

		stringSqlQuery.append(" ,USUARIO.usuario ");
		stringSqlQuery.append(" ,USUARIO.nombre_completo ");
		stringSqlQuery.append(" ,USUARIO.perfil ");

		
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones oo ");
		stringSqlQuery.append(" inner join prospecto_operaciones proo on oo.id_pros_oper = proo.id_pros_oper ");
		
		stringSqlQuery.append(" left join FMATF_T_NVO_SCORING_OPERACION aa on oo.id_pros_oper = aa.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_t_scoring_operacion fso on fso.id_pros_oper = oo.id_pros_oper  ");
		stringSqlQuery.append(" left join FMATF_T_CAT_DICTAMEN fff on fso.dictamen_final = fff.ID_DICTAMEN ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion kkk on oo.id_pros_oper = kkk.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones co on kkk.id_cotizacion   = co.id_cotizacion ");

		stringSqlQuery.append(" LEFT join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" aa.id_pros_oper ");
		stringSqlQuery.append(" ,bb.BC_SCORE BC_SCORE_AVAL ");
		stringSqlQuery.append(" ,bb.CAPACIDAD_PAGO CAPACIDAD_PAGO_AVAL ");
		stringSqlQuery.append(" ,cc.descripcion dictamen_aval ");
		stringSqlQuery.append(" from FMATF_T_NVO_SCORING_OPERACION aa ");
		stringSqlQuery.append(" inner join FMATF_T_SCORING_INDIVIDUAL bb on aa.id_scoring = bb.id_scoring_operacion and bb.id_rol = 2 ");
		stringSqlQuery.append(" left join FMATF_T_CAT_NVO_DICTAMEN cc on aa.dictamen = cc.id_dictamen ");
		stringSqlQuery.append(" )AVAL on aa.id_pros_oper = AVAL.id_pros_oper ");

		stringSqlQuery.append(" left join FMATF_T_SCORING_INDIVIDUAL bb on aa.id_scoring = bb.id_scoring_operacion and bb.id_rol = 1 ");
		stringSqlQuery.append(" left join FMATF_T_SCORING_INDIVIDUAL bbb on aa.id_scoring = bbb.id_scoring_operacion and bb.id_rol = 1 ");
		stringSqlQuery.append(" left join FMATF_T_CTAS_SCORING_INDIV  ii on bbb.id_scoring_individual = ii.id_scoring_individual and ii.id_credito = 1 ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" ii.id_scoring_individual ");
		stringSqlQuery.append(" ,sum(ii.monto_minimo) suma_monto_cuentas ");
		stringSqlQuery.append(" from FMATF_T_CTAS_SCORING_INDIV  ii ");
		stringSqlQuery.append(" group by id_scoring_individual ");
		stringSqlQuery.append(" )MENSU on bb.id_scoring_individual = MENSU.id_scoring_individual ");
		stringSqlQuery.append(" left join FMATF_T_CAT_NVO_DICTAMEN cc on aa.dictamen = cc.id_dictamen ");
		stringSqlQuery.append(" left join FMATF_T_CAT_NVO_DICTAMEN ccc on bbb.dictamen_inicial = ccc.id_dictamen ");
		stringSqlQuery.append(" left join FMATF_T_CAT_NVO_DICTAMEN cccc on aa.dictamen = cccc.id_dictamen ");
		
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,obs.usuario ");
		stringSqlQuery.append(" ,pern.nombre||' '||pern.paterno||' '||pern.materno nombre_completo ");
		stringSqlQuery.append(" ,catperfi.descripcion perfil ");
		stringSqlQuery.append(" ,max(obs.id_observacion_operacion)id_observacion_operacion ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION ");
		stringSqlQuery.append(" inner join cat_usuarios catu on obs.usuario = catu.usuario  ");
		stringSqlQuery.append(" inner join rel_usuario_nivel rela on catu.id_usuario = rela.id_usuario ");
		stringSqlQuery.append(" inner join Datos_per_niveles pern on rela.id_datos_per_nivel = pern.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join rel_usuario_perfiles perfi on catu.id_usuario = perfi.id_usuario ");
		stringSqlQuery.append(" inner join cat_perfiles catperfi on perfi.cve_perfil = catperfi.cve_perfil ");
		stringSqlQuery.append(" where pp.tipo_accesorio = 16 and pp.status_activo = 'S' and pp.id_rol = 1 ");
		stringSqlQuery.append(" and SUBSTR(obs.observacion,0,39) = 'LA SOLICITUD SE CALIFICO COMO: APROBADO' ");
		stringSqlQuery.append(" group by  ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,obs.usuario ");
		stringSqlQuery.append(" ,pern.nombre||' '||pern.paterno||' '||pern.materno ");
		stringSqlQuery.append(" ,catperfi.descripcion ");
		stringSqlQuery.append(" )USUARIO on oo.id_pros_oper = USUARIO.id_pros_oper ");
		
		
		stringSqlQuery.append("    where oo.fecha_activacion is not null ");
		stringSqlQuery.append("    and proo.cve_status in (7,8,9,18,19,21,25,58) ");
		stringSqlQuery.append("    and trunc(proo.fecha_entrada) >= to_date('"+fechaInicioreporteRiesgo+"','dd/mm/yyyy') and trunc(proo.fecha_entrada) <= to_date('"+fechaFinreporteRiesgo+"','dd/mm/yyyy')  ");	

		
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptScoring.class);
	}

}



