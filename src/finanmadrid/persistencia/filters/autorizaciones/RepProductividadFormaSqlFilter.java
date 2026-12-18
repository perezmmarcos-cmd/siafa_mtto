package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRepProductividadForma;

public class RepProductividadFormaSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public RepProductividadFormaSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public RepProductividadFormaSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" o.id_pros_oper folio ");
		stringSqlQuery.append(" ,USO.uso_vehiculo ");
		stringSqlQuery.append(" ,nvl(vwpro.nombre,'')  nombre ");
		stringSqlQuery.append(" ,nvl(vwpro.materno,'') paterno ");
		stringSqlQuery.append(" ,nvl(vwpro.paterno,'') materno ");
		stringSqlQuery.append(" ,nvl(vwpro.nombre,'')||''||nvl(vwpro.materno,'')||''||nvl(vwpro.paterno,'') nombre_completo ");
		stringSqlQuery.append(" ,case when vwacc.localizador > 0.0 then 'SI' else 'NO' end localizador ");
		stringSqlQuery.append(" ,dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina  ");
		stringSqlQuery.append(" ,dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor ");
		stringSqlQuery.append(" ,case when NUEVO.conteo <= 1 then 'NUEVO' else 'VIEJO' end FUNCION ");
		stringSqlQuery.append(" ,null status ");
		stringSqlQuery.append(" ,nvl(daper.nombre,'')||' '||nvl(daper.paterno,'')||' '||nvl(daper.materno,'') FORMALIZADOR_STATUS ");
		stringSqlQuery.append(" ,fff.fecha_inicial FECHA_ARRIBO ");
		stringSqlQuery.append(" ,fff.fecha_inicial HORA_ARRIBO ");
		stringSqlQuery.append(" ,fff.fecha_final FECHA_SALIDA ");
		stringSqlQuery.append(" ,fff.fecha_final HORA_SALIDA ");
		stringSqlQuery.append(" ,SYSDATE FECHA_REGISTRO ");
		stringSqlQuery.append(" ,fff.OBSERVACION OBSERVACIONES ");
		stringSqlQuery.append(" ,catusu.USUARIO USUARIO_ACTUAL ");
		stringSqlQuery.append(" ,cam.DESCRIPCION marca ");
		stringSqlQuery.append(" ,AGENCIA.nombre nombre_agencia ");
		stringSqlQuery.append(" ,CASE WHEN vwacc.localizador > 0 THEN 'SI' else 'NO' end LOCALIZADOR ");
		stringSqlQuery.append(" ,vwacc.localizador monto_localizador ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_PROS_VEHICULO_COTIZACION vpvc on o.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_PROS_ACCESORIOS_FINANCIADOS vwacc on o.id_pros_oper = vwacc.id_pros_oper ");
		stringSqlQuery.append(" inner join FMATF_T_BITACORA_FORMATOPAGO fff on o.id_pros_oper = fff.id_pros_oper and fff.area = 'MESA DE CONTROL' ");
		stringSqlQuery.append(" inner join cat_usuarios catusu on fff.id_usuario =  catusu.id_usuario ");
		stringSqlQuery.append(" inner join  REL_USUARIO_NIVEL relni on catusu.id_usuario = relni.ID_USUARIO ");
		stringSqlQuery.append(" inner join  DATOS_PER_NIVELES daper on daper.ID_DATOS_PER_NIVEL = relni.ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vwpro on o.id_pros_oper = vwpro.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion    ");
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion    ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" vpvc.id_pros_oper ");
		stringSqlQuery.append(" ,case when cuv.descripcion is not null then cuv.descripcion else '' end uso_vehiculo ");
		stringSqlQuery.append(" from VW_PROS_VEHICULO_COTIZACION vpvc ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion    ");
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion    ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa ");
		stringSqlQuery.append(" left join Fmatf_t_Rel_Tarifa_Uso_Ramo rtu on rtu.cve_tarifa = ta.cve_tarifa  ");
		stringSqlQuery.append(" left join CAT_TIPOS_RAMO ctr on ctr.cve_ramo = rtu.cve_ramo ");
		stringSqlQuery.append(" left join cat_uso_vehiculo cuv on cuv.cve_uso_vehiculo = rtu.cve_uso_vehiculo ");
		stringSqlQuery.append(" )USO on  o.id_pros_oper = USO.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" case when count(pp.id_pros_oper) is null then count(pp.id_pros_oper) else 0 end conteo ");
		stringSqlQuery.append(" ,pp.id_pros_oper ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio in(4,9) ");
		stringSqlQuery.append(" group by pp.id_pros_oper ");
		stringSqlQuery.append(" )NUEVO on o.id_pros_oper = NUEVO.id_pros_oper ");

		stringSqlQuery.append(" inner join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo    ");
		stringSqlQuery.append(" inner join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio    ");
		stringSqlQuery.append(" inner join cat_marcas cam on ve.cve_marca = cam.cve_marca    ");
		stringSqlQuery.append(" inner join VW_PROSPECTO_PROVEEDOR a on o.id_pros_oper =  a.id_pros_oper and a.id_opcion_accesorio = 1  ");
		stringSqlQuery.append(" inner join cat_proveedores AGENCIA on a.id_proveedor = AGENCIA.id_proveedor ");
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
		stringSqlQuery.append(" and o.id_pros_oper = 132109    ");



		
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
		query.addEntity(SqlRepProductividadForma.class);
	}
	


}



