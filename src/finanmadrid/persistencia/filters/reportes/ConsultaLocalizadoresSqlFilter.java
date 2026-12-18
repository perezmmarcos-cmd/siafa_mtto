package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaLocalizadores;

public class ConsultaLocalizadoresSqlFilter  extends SqlFilter {

	private String fechaInicial;
	private String fechaFinal;
	private String idOperaciones;
	
	public ConsultaLocalizadoresSqlFilter(String fechaIni, String fechaFin,String idOperaciones){
		this.fechaInicial = fechaIni;
		this .fechaFinal=  fechaFin;
		this.idOperaciones = idOperaciones;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaLocalizadores.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" o.id_oper  ");
		stringSqlQuery.append(" ,o.numero_contrato  ");
		stringSqlQuery.append(" ,o.fecha_activacion  ");
		stringSqlQuery.append(" ,esta.descripcion estatus ");
		stringSqlQuery.append(" ,o.fecha_firma  ");
		stringSqlQuery.append(" ,co.plazo   ");
		stringSqlQuery.append(" ,saldo.insoluto  ");
		stringSqlQuery.append(" ,fi.localizador  ");
		stringSqlQuery.append(" ,case when fi.localizador > 0.0 then 'FINANCIADO' else 'NO_FINANCIADO' end localizador_financiado  ");
		stringSqlQuery.append(" ,case when clie.tp = 1 then 'FISICO' else 'MORAL' end fisico_moral  ");
		stringSqlQuery.append(" ,clie.nombre||' '||nvl(clie.paterno,'')||' '||nvl(clie.materno,'') cliente  ");
		stringSqlQuery.append(" ,clie.rfc  ");
		
		stringSqlQuery.append(" ,do.calle||' '||do.numero_ext||' '||nvl(do.numero_int,'')||' '||do.cp domicilio_instalado  ");
		
		stringSqlQuery.append(" ,CASE WHEN cc.asenta IS NOT NULL           ");
		stringSqlQuery.append(" THEN cc.asenta            ");
		stringSqlQuery.append(" ELSE do.colonia          ");
		stringSqlQuery.append(" END colonia  ");
		
		stringSqlQuery.append(" ,ciu.descripcion ciudad  ");
		stringSqlQuery.append(" ,estad.descripcion estado ");
		
		stringSqlQuery.append(" ,ASESOR.oficina  ");
		stringSqlQuery.append(" ,ASESOR.asesor  ");
		
		stringSqlQuery.append(" ,CASE   ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'GUADALAJARA' THEN (select valor from cat_parametros where descripcion = 'GUADALAJARA')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'CANCUN' THEN (select valor from cat_parametros where descripcion = 'CANCUN')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'DF NORTE' THEN (select valor from cat_parametros where descripcion = 'DF NORTE')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'PUEBLA' THEN (select valor from cat_parametros where descripcion = 'PUEBLA')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'DF SUR' THEN (select valor from cat_parametros where descripcion = 'DF SUR')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'DF CENTRO' THEN (select valor from cat_parametros where descripcion = 'DF CENTRO')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'OFICINA MULTIOF' THEN (select valor from cat_parametros where descripcion = 'OFICINA MULTIOF')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'NORESTE' THEN (select valor from cat_parametros where descripcion = 'NORESTE')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'METRO 2' THEN (select valor from cat_parametros where descripcion = 'METRO 2')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'METRO 1' THEN (select valor from cat_parametros where descripcion = 'METRO 1')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'OCCIDENTE' THEN (select valor from cat_parametros where descripcion = 'OCCIDENTE')  ");
		stringSqlQuery.append(" WHEN trim(ASESOR.oficina) = 'BAJIO' THEN (select valor from cat_parametros where descripcion = 'BAJIO')  ");
		stringSqlQuery.append(" ELSE 'Desconocido'  ");
		stringSqlQuery.append(" END coordinador ");
		
		stringSqlQuery.append(" ,cam.descripcion marca  ");
		stringSqlQuery.append(" ,cati.descripcion tipo  ");
		stringSqlQuery.append(" ,camo.descripcion vehiculo  ");
		stringSqlQuery.append(" ,ve.anio modelo  ");
		stringSqlQuery.append(" ,ve.serie  ");
		stringSqlQuery.append(" ,case when correo_fisico.correo is null then correo_moral.correo else correo_fisico.correo end correo  ");
		//stringSqlQuery.append(" ,nvl(tele.lada,'')||' '||tele.telefono||' '||nvl(tele.extension,'') telefono  ");
		stringSqlQuery.append(" ,telef_fisico.telefono telefono  ");
		stringSqlQuery.append(" ,LOCALI.FECHA_CAPTURA  ");
		stringSqlQuery.append(" ,LOCALI.FECHA_INSTALACION  ");
		stringSqlQuery.append(" ,TO_CHAR(LOCALI.FECHA_INSTALACION, 'HH24:MI:SS') HORA_INSTALACION ");
		stringSqlQuery.append(" ,LOCALI.NOMBRE_CONTACTO  ");
		stringSqlQuery.append(" ,LOCALI.estatus_instalacion  ");
		stringSqlQuery.append(" ,substr(cat.nombre,0,2) plazo_localizador ");
		stringSqlQuery.append(" ,esp.numero_contrato contrato_espejo ");
		stringSqlQuery.append(" ,esp.numero_contrato contrato_espejo ");
		stringSqlQuery.append(" ,esp.numero_contrato contrato_espejo ");
		stringSqlQuery.append(" ,LOCALI.usuario  ");
		stringSqlQuery.append(" ,LOCALI.acceso  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from operaciones o  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append(" inner join cat_status_operacion esta on pro.cve_status = esta.cve_status  ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on o.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion  ");
		stringSqlQuery.append(" inner join VW_SALDO_INSOLUTO saldo on o.id_pros_oper = saldo.id_pros_oper  ");
		stringSqlQuery.append(" inner join VW_PROS_ACCESORIOS_FINANCIADOS fi on o.id_pros_oper = fi.id_pros_oper  ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO clie on o.id_pros_oper = clie.id_pros_oper  ");
		
		stringSqlQuery.append(" left join REL_PAGO_PROVEEDOR relaa on vw.id_cotizacion = relaa.id_cotizacion and relaa.id_opcion_accesorio = 5  ");
		stringSqlQuery.append(" left join cat_proveedores cat on relaa.id_proveedor = cat.id_proveedor  ");
		
		stringSqlQuery.append(" left join fmatf_t_rel_espejo esp on o.id_pros_oper = esp.id_pros_oper_nuevo ");
		
		
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pro.id_pros_oper  ");
		stringSqlQuery.append(" ,loca.FECHA_CAPTURA    ");
		stringSqlQuery.append(" ,loca.FECHA_INSTALACION    ");
		stringSqlQuery.append(" ,loca.NOMBRE_CONTACTO   ");
		stringSqlQuery.append(" ,loca.id_domicilio  ");
		stringSqlQuery.append(" ,instala.descripcion estatus_instalacion  ");
		stringSqlQuery.append(" ,loca.usuario   ");
		stringSqlQuery.append(" ,loca.acceso   ");
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" left join FMATF_T_DET_LOCALIZADOR loca on pro.id_pros_oper = loca.id_pros_oper    ");
		stringSqlQuery.append(" left join fmatf_t_cat_localizador_instala instala on loca.STATUS_INSTALACION = instala.STATUS_INSTALACION    ");
		stringSqlQuery.append(" )LOCALI on pro.id_pros_oper = LOCALI.id_pros_oper ");
		
		stringSqlQuery.append(" left join domicilios do on LOCALI.id_domicilio = do.id_domicilio  ");
		
		stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(do.colonia)  ");
		stringSqlQuery.append(" left join cat_ciudades ciu on do.cve_ciudad = ciu.cve_ciudad  ");
		stringSqlQuery.append(" left join cat_estados estad on do.cve_estado = estad.cve_estado  ");
		
		stringSqlQuery.append(" inner join vehiculos ve on vw.id_vehiculo = ve.id_vehiculo  ");
		stringSqlQuery.append(" inner join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio      ");
		stringSqlQuery.append(" inner join cat_marcas cam on ve.cve_marca = cam.cve_marca      ");
		stringSqlQuery.append(" inner join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo   ");
//		stringSqlQuery.append(" inner join VW_PROSPECTOS_TELEFONO tel on o.id_pros_oper = tel.id_pros_oper  ");
//		stringSqlQuery.append(" inner join telefonos tele on tel.id_telefono = tele.id_telefono  and CVE_TIPO_TELEFONO = 3 ");
		
		
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pro.id_pros_oper  ");
		stringSqlQuery.append(" ,nvl(tele.lada,'')||' '||tele.telefono||' '||nvl(tele.extension,'') telefono  ");
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO clie on pro.id_pros_oper = clie.id_pros_oper  ");
		stringSqlQuery.append(" inner join VW_PROSPECTOS_TELEFONO tel on pro.id_pros_oper = tel.id_pros_oper  ");
		stringSqlQuery.append(" inner join telefonos tele on tel.id_telefono = tele.id_telefono    ");
		stringSqlQuery.append(" where cve_tipo_telefono = 3 and clie.tp = 1  ");
		stringSqlQuery.append(" )telef_fisico on pro.id_pros_oper = telef_fisico.id_pros_oper  ");
		
		stringSqlQuery.append(" inner join(    ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pro.id_pros_oper   ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina      ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor     ");
		stringSqlQuery.append(" from prospecto_operaciones pro    ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1        ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null        ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2        ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2        ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null        ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2        ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5        ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1        ");
		stringSqlQuery.append(" where cn_1.visible = 'S'       ");
		stringSqlQuery.append(" )ASESOR on   o.id_pros_oper = ASESOR.id_pros_oper   ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,prf.correo  ");
		stringSqlQuery.append(" FROM prospecto pp   ");
		stringSqlQuery.append(" inner join prospectos_fisicos prf on pp.id_accesorio = prf.id_pros_fisico  ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 4 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" )correo_fisico on o.id_pros_oper = correo_fisico.id_pros_oper   ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,prm.correo  ");
		stringSqlQuery.append(" FROM prospecto pp   ");
		stringSqlQuery.append(" inner join PROSPECTOS_MORALES prm on pp.id_accesorio = prm.id_pros_moral  ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 9 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" )correo_moral on o.id_pros_oper = correo_moral.id_pros_oper   ");
		stringSqlQuery.append(" where o.fecha_activacion between to_date('"+fechaInicial+"','dd/mm/yyyy') and to_date('"+fechaFinal+"','dd/mm/yyyy') ");
		
		if(idOperaciones != null) {
			if(!"".equals(idOperaciones)) {
				stringSqlQuery.append(" and o.id_oper in ("+idOperaciones+") ");		
			}
		}
		
		stringSqlQuery.append(" and pro.cve_status in (7,8,19,20,23,25)   ");
		stringSqlQuery.append(" and substr (o.numero_contrato,0,3) <> '004'  ");
		stringSqlQuery.append(" and fi.localizador > 0.0 ");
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

}
