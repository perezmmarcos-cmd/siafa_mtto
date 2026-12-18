package finanmadrid.persistencia.filters.reportes.comerciales;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.OperacionesComerciales;

public class OperacionesComercialesSqlFilter  extends SqlFilter{
	private String fechaInicial;
	private String fechaFinal;
	private Long   idDatosPernivel;
	private Long   cvePerfiles;
	private Long   idDatosNivel1;
	

	public OperacionesComercialesSqlFilter(String fechaInicial,
			String fechaFinal) {
		super();
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}

	
	public OperacionesComercialesSqlFilter(String fechaInicial,
			String fechaFinal, Long idDatosPernivel, Long cvePerfiles,
			Long idDatosNivel1) {
		super();
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.idDatosPernivel = idDatosPernivel;
		this.cvePerfiles = cvePerfiles;
		this.idDatosNivel1 = idDatosNivel1;
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(OperacionesComerciales.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("   select     ");
		stringSqlQuery.append("   dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina       ");
		stringSqlQuery.append(" , cat.usuario   ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno nombre_asesor    ");
		stringSqlQuery.append(" , dpn2.id_datos_per_nivel ");
		stringSqlQuery.append(" , rel.id_datos_per_nivel    ");
		stringSqlQuery.append(" , OPERA.id_usuario ");
		stringSqlQuery.append(" , OPERA.operaciones_numero     conteo_Operaciones");
		stringSqlQuery.append(" , case when LOCA.contador_localizadores is null then 0 else LOCA.contador_localizadores end conteo_Localizador  ");
		stringSqlQuery.append(" , case when ESTE.contador_estetica is null then 0 else ESTE.contador_estetica end conteo_Garantia_Estetica ");
		stringSqlQuery.append(" , case when BENE.contador_beneficia is null then 0 else BENE.contador_beneficia end conteo_Beneficia ");
		stringSqlQuery.append(" , MONTO.monto_financiado       monto_financiado ");
		stringSqlQuery.append(" , cat.id_usuario ");
		stringSqlQuery.append(" , '"+fechaInicial+" - "+fechaFinal +"' periodo ");


	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper and po.cve_status <> 24  ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" left join datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel  ");
		stringSqlQuery.append(" LEFT join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" count(cat.usuario) operaciones_numero  ");
		stringSqlQuery.append(" ,rel.id_usuario ");
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper  and po.cve_status <> 24 ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" left join datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140) ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))  ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy'))) ");
		stringSqlQuery.append(" group by cat.usuario,rel.id_usuario ");

		stringSqlQuery.append(" )OPERA on rel.id_usuario = OPERA.id_usuario ");

		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" sum(vwmon.monto) monto_financiado  ");
		stringSqlQuery.append(" ,rel.id_usuario ");
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper  and po.cve_status <> 24 ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO vwmon on  po.id_pros_oper = vwmon.id_pros_oper ");
		stringSqlQuery.append(" left join datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140) ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))  ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy'))) ");
		stringSqlQuery.append(" group by cat.usuario,rel.id_usuario ");
		stringSqlQuery.append(" )MONTO on rel.id_usuario = MONTO.id_usuario ");

		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" count(bb.id_opcion_accesorio) contador_localizadores  ");
		stringSqlQuery.append(" ,rel.id_usuario ");
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper  and po.cve_status <> 24 ");
		stringSqlQuery.append(" inner join residencia_movtos_cotizacion bb on vw.id_cotizacion = bb.id_cotizacion ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" left join  datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140) ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))  ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy'))) ");
		stringSqlQuery.append(" and bb.id_forma_liquidacion = 1  ");
		stringSqlQuery.append(" and bb.id_opcion_accesorio = 5 ");
		stringSqlQuery.append(" group by bb.id_opcion_accesorio,rel.id_usuario ");
		stringSqlQuery.append(" )LOCA on rel.id_usuario = LOCA.id_usuario ");

		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" count(bb.id_opcion_accesorio) contador_estetica  ");
		stringSqlQuery.append(" ,rel.id_usuario ");
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper  and po.cve_status <> 24 ");
		stringSqlQuery.append(" inner join residencia_movtos_cotizacion bb on vw.id_cotizacion = bb.id_cotizacion ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" left join  datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140) ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))  ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy'))) ");
		stringSqlQuery.append(" and bb.id_forma_liquidacion = 1  ");
		stringSqlQuery.append(" and bb.id_opcion_accesorio = 10 ");
		stringSqlQuery.append(" group by bb.id_opcion_accesorio,rel.id_usuario ");
		stringSqlQuery.append(" )ESTE on rel.id_usuario = ESTE.id_usuario ");

		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" count(bb.id_opcion_accesorio) contador_beneficia  ");
		stringSqlQuery.append(" ,rel.id_usuario ");
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper  and po.cve_status <> 24 ");
		stringSqlQuery.append(" inner join residencia_movtos_cotizacion bb on vw.id_cotizacion = bb.id_cotizacion ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" left join  datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140) ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null  ");
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))  ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy'))) ");
		stringSqlQuery.append(" and bb.id_forma_liquidacion = 1  ");
		stringSqlQuery.append(" and bb.id_opcion_accesorio = 9 ");
		stringSqlQuery.append(" group by bb.id_opcion_accesorio,rel.id_usuario ");
		stringSqlQuery.append(" )BENE on rel.id_usuario = BENE.id_usuario  ");

		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140) ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null  ");
		
		if(SiafaConstantes.ASESOR_FMM.equals(cvePerfiles) || SiafaConstantes.PERFIL_ASESOR_EXTERNO.equals(cvePerfiles)){
				stringSqlQuery.append(" and dpn2.id_datos_per_nivel = "+idDatosPernivel+" ");
		}
		
		if(idDatosNivel1 != null && !"".equals(idDatosNivel1)){
			stringSqlQuery.append(" and dpn.id_nivel_1 = "+idDatosNivel1+" ");
		}
		
		
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))  ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy'))) ");
		stringSqlQuery.append(" group by  ");
		stringSqlQuery.append(" dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno       ");
		stringSqlQuery.append(" , cat.usuario   ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno    ");
		stringSqlQuery.append(" , dpn2.id_datos_per_nivel ");
		stringSqlQuery.append(" , rel.id_datos_per_nivel    ");
		stringSqlQuery.append(" , OPERA.id_usuario ");
		stringSqlQuery.append(" , OPERA.operaciones_numero ");
		stringSqlQuery.append(" , LOCA.contador_localizadores ");
		stringSqlQuery.append(" , ESTE.contador_estetica ");
		stringSqlQuery.append(" , BENE.contador_beneficia ");
		stringSqlQuery.append(" , MONTO.monto_financiado ");
		stringSqlQuery.append(" , cat.id_usuario ");
		
		
	}

	
		
	
}
