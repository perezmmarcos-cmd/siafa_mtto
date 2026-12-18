package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRepProductividadAnalisis;

public class RepProductividadAnalisisSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public RepProductividadAnalisisSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public RepProductividadAnalisisSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pro.FECHA_ENTRADA ");
		stringSqlQuery.append(" ,null hora_entrada ");
		stringSqlQuery.append(" ,'MIS' FECHA_ENTRADA_AUT ");
		stringSqlQuery.append(" ,'MIS' HR_ENTRADA_AUT ");
		stringSqlQuery.append(" ,o.id_pros_oper folio  ");
		stringSqlQuery.append(" ,null tipo_solicitud ");
		stringSqlQuery.append(" ,cuv.descripcion uso_vehiculo ");
		stringSqlQuery.append(" ,ta.NOMBRE plan ");
		stringSqlQuery.append(" ,c.plazo ");
		stringSqlQuery.append(" ,case when vwacc.auto <> 0.0 then 'EXTERNO' else 'INTERNO' end seguro ");
		stringSqlQuery.append(" ,nvl(vwpro.nombre,'')  nombre ");
		stringSqlQuery.append(" ,nvl(vwpro.materno,'') paterno ");
		stringSqlQuery.append(" ,nvl(vwpro.paterno,'') materno ");
		stringSqlQuery.append(" ,vwpro.rfc tfc ");
		stringSqlQuery.append(" ,nvl(vwpro.nombre,'')||''||nvl(vwpro.materno,'')||''||nvl(vwpro.paterno,'') nombre_concatenado ");
		stringSqlQuery.append(" ,dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina  ");
		stringSqlQuery.append(" ,dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor ");
		stringSqlQuery.append(" ,USUARIO.fecha_observacion fecha_salida ");
		stringSqlQuery.append(" ,null hora_salida ");
		stringSqlQuery.append(" ,null coordinador ");
		stringSqlQuery.append(" ,catesta.descripcion dictamen_cibanco ");
		stringSqlQuery.append(" ,bb.BC_SCORE  ");
		stringSqlQuery.append(" ,'MIS' BC_EXPERTO ");
		stringSqlQuery.append(" ,cc.descripcion dictamen_siafa ");
		stringSqlQuery.append(" ,'MIS' CH_OS ");
		stringSqlQuery.append(" ,nvl(vwaval.nombre,'')  nombre_aval ");
		stringSqlQuery.append(" ,nvl(vwaval.materno,'') paterno_aval ");
		stringSqlQuery.append(" ,nvl(vwaval.paterno,'') materno_aval ");
		stringSqlQuery.append(" ,vwaval.rfc rfc_o ");
		stringSqlQuery.append(" ,nvl(vwpro.nombre,'')||''||nvl(vwpro.materno,'')||''||nvl(vwpro.paterno,'') nombre_concatenado ");
		stringSqlQuery.append(" ,RECHAZA.causa_rechazo ");
		stringSqlQuery.append(" ,CONDICIONADO.causa_condicionado ");
		stringSqlQuery.append(" ,null causa_obligado ");
		stringSqlQuery.append(" ,ROUND((((c.enganche) * 100) / c.valor_vehiculo), 2)||'%' porcentaje_enganche ");
		stringSqlQuery.append(" ,vwfinan.MONTO importe_financiar ");
		stringSqlQuery.append(" ,null excepcion_1 ");
		stringSqlQuery.append(" ,null excepcion_2 ");
		stringSqlQuery.append(" ,null excepcion_3 ");
		stringSqlQuery.append(" ,null perfil_titular ");
		stringSqlQuery.append(" ,null con_historial_limitado ");
		stringSqlQuery.append(" ,'MIS'OBSERVACIONES ");
		stringSqlQuery.append(" ,'MIS'OBSERVACIONES_2 ");
		stringSqlQuery.append(" ,null notas ");
		stringSqlQuery.append(" ,case when vwacc.localizador > 0 then 'TRUE' else 'FALSE' end  APROBADO_CON_LOCALIZADOR ");
		stringSqlQuery.append(" ,null ESTUDIO ");
		stringSqlQuery.append(" ,'MIS' CH_PR ");
		stringSqlQuery.append(" ,'MIS' FIRMA_FACULTADA  ");
		stringSqlQuery.append(" ,cam.descripcion marca ");
		stringSqlQuery.append(" ,null FILA_FINANMADRID ");
		stringSqlQuery.append(" ,null CH_FINAN	 ");
		stringSqlQuery.append(" ,SYSDATE FECHA_EXPORTACION ");
		stringSqlQuery.append(" ,null BROKER ");
		stringSqlQuery.append(" ,case when vwacc.asistencia_integral > 0 then 'EXISTE' else 'NO' end asistencia_integral ");
		stringSqlQuery.append(" ,case when vwacc.garantia_extendida > 0 then 'EXISTE' else 'NO' end garantia_extendida ");
		stringSqlQuery.append(" ,IFE.numero_identificacion ");
		stringSqlQuery.append(" ,cam.descripcion sub_marca ");
		stringSqlQuery.append(" ,AGENCIA.nombre agencia_comercial ");
		stringSqlQuery.append(" ,null CAUSA_RECHAZO_PERFIL	 ");
		stringSqlQuery.append(" ,null CAUSA_INCOMPLETO	 ");
		stringSqlQuery.append(" ,null QUIEN_RECOMIENDA	 ");
		stringSqlQuery.append(" ,null TIPO_ERROR_COMERCIAL	 ");
		stringSqlQuery.append(" ,null FACULTAD	 ");
		stringSqlQuery.append(" ,null FACULTAD2	 ");
		stringSqlQuery.append(" ,null FACULTAD3 ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" left join FMATF_T_NVO_SCORING_OPERACION aa on o.id_pros_oper = aa.id_pros_oper ");
		stringSqlQuery.append(" left join FMATF_T_SCORING_INDIVIDUAL bb on aa.id_scoring = bb.id_scoring_operacion and bb.id_rol = 1  ");
		stringSqlQuery.append(" left join FMATF_T_CAT_NVO_DICTAMEN cc on aa.dictamen = cc.id_dictamen ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" inner join CAT_STATUS_OPERACION catesta on pro.CVE_STATUS = catesta.CVE_STATUS ");
		stringSqlQuery.append(" inner join VW_PROS_VEHICULO_COTIZACION vpvc on o.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_PROS_ACCESORIOS_FINANCIADOS vwacc on o.id_pros_oper = vwacc.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vwpro on o.id_pros_oper = vwpro.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_t_pld pld on pro.id_pros_oper = pld.id_pros_oper ");
		stringSqlQuery.append(" left join vw_avales_prospecto vwaval on o.id_pros_oper = vwaval.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO vwfinan on o.id_pros_oper = vwfinan.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,prof.numero_identificacion ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join PROSPECTOS_FISICOS prof on pp.id_accesorio = prof.ID_PROS_FISICO ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio in(4) ");
		stringSqlQuery.append(" )IFE on o.id_pros_oper = IFE.id_pros_oper ");

		stringSqlQuery.append(" left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion    ");
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion    ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa    ");
		stringSqlQuery.append(" left join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo    ");
		stringSqlQuery.append(" left join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio    ");
		stringSqlQuery.append(" left join cat_marcas cam on ve.cve_marca = cam.cve_marca    ");
		stringSqlQuery.append(" left join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo    ");
		stringSqlQuery.append(" left join Fmatf_t_Rel_Tarifa_Uso_Ramo rtu on rtu.cve_tarifa = ta.cve_tarifa  ");
		stringSqlQuery.append(" left join CAT_TIPOS_RAMO ctr on ctr.cve_ramo = rtu.cve_ramo ");
		stringSqlQuery.append(" left join cat_uso_vehiculo cuv on cuv.cve_uso_vehiculo = rtu.cve_uso_vehiculo ");
		stringSqlQuery.append(" left join VW_PROSPECTO_PROVEEDOR a on o.id_pros_oper =  a.id_pros_oper and a.id_opcion_accesorio = 1  ");
		stringSqlQuery.append(" left join cat_proveedores AGENCIA on a.id_proveedor = AGENCIA.id_proveedor ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" count(pp.id_pros_oper) conteo ");
		stringSqlQuery.append(" ,pp.id_pros_oper ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio in(4,9) ");
		stringSqlQuery.append(" group by pp.id_pros_oper ");
		stringSqlQuery.append(" )NUEVO on o.id_pros_oper = NUEVO.id_pros_oper ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,max(obs.fecha_observacion) fecha_observacion  ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION  ");
		stringSqlQuery.append(" inner join cat_usuarios catu on obs.usuario = catu.usuario   ");
		stringSqlQuery.append(" inner join rel_usuario_nivel rela on catu.id_usuario = rela.id_usuario  ");
		stringSqlQuery.append(" inner join Datos_per_niveles pern on rela.id_datos_per_nivel = pern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join rel_usuario_perfiles perfi on catu.id_usuario = perfi.id_usuario  ");
		stringSqlQuery.append(" inner join cat_perfiles catperfi on perfi.cve_perfil = catperfi.cve_perfil  ");
		stringSqlQuery.append(" where pp.tipo_accesorio = 16 and pp.status_activo = 'S' and pp.id_rol = 1  ");
		stringSqlQuery.append(" and SUBSTR(obs.observacion,0,39) = 'LA SOLICITUD SE CALIFICO COMO: APROBADO'  ");
		stringSqlQuery.append(" group by  pp.id_pros_oper   ");
		stringSqlQuery.append(" )USUARIO on o.id_pros_oper = USUARIO.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,obs.ID_OBSERVACION_OPERACION ");
		stringSqlQuery.append(" ,obs.observacion causa_condicionado ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION  ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,max(obs.ID_OBSERVACION_OPERACION) ID_OBSERVACION_OPERACION_MAX ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION  ");
		stringSqlQuery.append(" inner join cat_usuarios catu on obs.usuario = catu.usuario   ");
		stringSqlQuery.append(" inner join rel_usuario_nivel rela on catu.id_usuario = rela.id_usuario  ");
		stringSqlQuery.append(" inner join Datos_per_niveles pern on rela.id_datos_per_nivel = pern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join rel_usuario_perfiles perfi on catu.id_usuario = perfi.id_usuario  ");
		stringSqlQuery.append(" inner join cat_perfiles catperfi on perfi.cve_perfil = catperfi.cve_perfil  ");
		stringSqlQuery.append(" where pp.tipo_accesorio = 16 and pp.status_activo = 'S' and pp.id_rol = 1  ");
		stringSqlQuery.append(" and SUBSTR(obs.observacion,0,39) = 'LA SOLICITUD SE CALIFICO COMO: CONDICIO'   ");

		stringSqlQuery.append(" group by  pp.id_pros_oper   ");
		stringSqlQuery.append(" )CRUZAR on  obs.ID_OBSERVACION_OPERACION  = CRUZAR.ID_OBSERVACION_OPERACION_MAX and pp.id_pros_oper = CRUZAR.id_pros_oper ");
		stringSqlQuery.append(" where pp.tipo_accesorio = 16 and pp.status_activo = 'S' and pp.id_rol = 1 ");

		stringSqlQuery.append(" )CONDICIONADO on o.id_pros_oper = CONDICIONADO.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,obs.ID_OBSERVACION_OPERACION ");
		stringSqlQuery.append(" ,obs.observacion causa_rechazo ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION  ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,max(obs.ID_OBSERVACION_OPERACION) ID_OBSERVACION_OPERACION_MAX ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join OBSERVACION_OPERACIONES obs on pp.id_accesorio = obs.ID_OBSERVACION_OPERACION  ");
		stringSqlQuery.append(" inner join cat_usuarios catu on obs.usuario = catu.usuario   ");
		stringSqlQuery.append(" inner join rel_usuario_nivel rela on catu.id_usuario = rela.id_usuario  ");
		stringSqlQuery.append(" inner join Datos_per_niveles pern on rela.id_datos_per_nivel = pern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join rel_usuario_perfiles perfi on catu.id_usuario = perfi.id_usuario  ");
		stringSqlQuery.append(" inner join cat_perfiles catperfi on perfi.cve_perfil = catperfi.cve_perfil  ");
		stringSqlQuery.append(" where pp.tipo_accesorio = 16 and pp.status_activo = 'S' and pp.id_rol = 1  ");
		stringSqlQuery.append(" and SUBSTR(obs.observacion,0,39) = 'LA SOLICITUD SE CALIFICO COMO: RECHAZAD'   ");
		stringSqlQuery.append(" group by  pp.id_pros_oper   ");
		stringSqlQuery.append(" )CRUZAR on  obs.ID_OBSERVACION_OPERACION  = CRUZAR.ID_OBSERVACION_OPERACION_MAX and pp.id_pros_oper = CRUZAR.id_pros_oper ");
		stringSqlQuery.append(" where pp.tipo_accesorio = 16 and pp.status_activo = 'S' and pp.id_rol = 1 ");

		stringSqlQuery.append(" )RECHAZA on o.id_pros_oper = RECHAZA.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" OPE.NUMERO_CONTRATO CONTRATO ");
		stringSqlQuery.append(" ,ope.id_pros_oper ");
		stringSqlQuery.append(" ,     EXCEPCIONES.UNO,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.DOS,                                                                    ");
		stringSqlQuery.append(" EXCEPCIONES.TRES,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.CUATRO,                                                                 ");
		stringSqlQuery.append(" EXCEPCIONES.CINCO,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.SEIS,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.SIETE,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.OCHO,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.NUEVE,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.DIEZ,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.ONCE,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.DOCE,                                                                   ");
		stringSqlQuery.append(" EXCEPCIONES.TRECE,                                                                  ");
		stringSqlQuery.append(" EXCEPCIONES.CATORCE,                                                                ");
		stringSqlQuery.append(" EXCEPCIONES.QUINCE,                                                                 ");
		stringSqlQuery.append(" EXCEPCIONES.DIEZYSEIS                                                 ");
		stringSqlQuery.append(" FROM PROSPECTO_OPERACIONES PO                                                           ");
		stringSqlQuery.append(" INNER JOIN OPERACIONES OPE                                                               ");
		stringSqlQuery.append(" ON PO.ID_PROS_OPER = OPE.ID_PROS_OPER                                                 ");
		stringSqlQuery.append(" INNER JOIN VW_CLIENTES_PROSPECTO VWCP                                                    ");
		stringSqlQuery.append(" ON VWCP.ID_PROS_OPER = PO.ID_PROS_OPER                                                ");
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
		stringSqlQuery.append(" inner join FMATF_T_CAT_PERFIL_EXCEPCION pe                                  ");
		stringSqlQuery.append(" on pe.id_perf_excepcion = t.id_perf_excepcion                            ");
		stringSqlQuery.append(" INNER JOIN CAT_USUARIOS CU                                                  ");
		stringSqlQuery.append(" ON CU.ID_USUARIO = t.id_usuario                                          ");
		stringSqlQuery.append(" GROUP BY t.id_pros_oper, pe.perfil_excepcion, CU.USUARIO) EXCEPCIONES       ");
		stringSqlQuery.append(" ON PO.ID_PROS_OPER = EXCEPCIONES.ID_PROS_OPER                                         ");
		stringSqlQuery.append(" where ope.fecha_activacion is not null       ");

		stringSqlQuery.append(" )EXCEPCION on o.id_pros_oper = EXCEPCION.id_pros_oper ");

		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1        ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 = dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null        ");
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
		stringSqlQuery.append(" and o.id_pros_oper = 132109  ");


		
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
		query.addEntity(SqlRepProductividadAnalisis.class);
	}
	


}



