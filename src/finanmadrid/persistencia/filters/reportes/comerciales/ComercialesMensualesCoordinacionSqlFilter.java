package finanmadrid.persistencia.filters.reportes.comerciales;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlOperaComerMensualesCoordinacion;

public class ComercialesMensualesCoordinacionSqlFilter  extends SqlFilter{
	private String fechaInicial;
	private String fechaFinal;
	private String director;
	
	public ComercialesMensualesCoordinacionSqlFilter(String fechaInicial,
			String fechaFinal, String director) {
		super();
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.director = director;
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlOperaComerMensualesCoordinacion.class);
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
		if("DIRECTOR".equals(director)){
			stringSqlQuery.append(" select       ");
			stringSqlQuery.append("   1 oficina         ");
			stringSqlQuery.append(" , SUM(case when ESTE.contador_estetica is null then 0 else ESTE.contador_estetica end) conteo_Garantia_Estetica   ");
			stringSqlQuery.append(" , sum(vwmon.monto)       monto_financiado_real    ");
			stringSqlQuery.append("  , null presupuesto  ");
			stringSqlQuery.append("  , null penetracion  ");
			stringSqlQuery.append("  , null estetica_porcentaje  ");
			stringSqlQuery.append("  , null gasolina  ");

		}else{
			stringSqlQuery.append(" select        ");
			stringSqlQuery.append(" dpn1.nombre oficina          ");
			stringSqlQuery.append(" , case when ESTE.contador_estetica is null then 0 else ESTE.contador_estetica end conteo_Garantia_Estetica    ");
			stringSqlQuery.append(" , sum(vwmon.monto)       monto_financiado_real    ");
			stringSqlQuery.append(" , null presupuesto   ");
			stringSqlQuery.append(" , null penetracion   ");
			stringSqlQuery.append(" , null estetica_porcentaje   ");
			stringSqlQuery.append(" , null gasolina   ");

		}
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from prospecto_operaciones po    ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper  and po.cve_status <> 24  ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper    ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO vwmon on  po.id_pros_oper = vwmon.id_pros_oper    ");
		stringSqlQuery.append(" left join datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel     ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel    ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null     ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null    ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel    ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario    ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" count(bb.id_opcion_accesorio) contador_estetica     ");
		stringSqlQuery.append(" ,dpn.id_nivel_1    ");
		stringSqlQuery.append(" from prospecto_operaciones po    ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on po.id_pros_oper = vw.id_pros_oper   and po.cve_status <> 24  ");
		stringSqlQuery.append(" inner join residencia_movtos_cotizacion bb on vw.id_cotizacion = bb.id_cotizacion    ");
		stringSqlQuery.append(" inner join operaciones o on po.id_pros_oper = o.id_pros_oper    ");
		stringSqlQuery.append(" left join  datos_per_niveles datpern on po.id_datos_per_nivel = datpern.id_datos_per_nivel     ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel    ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null     ");
		stringSqlQuery.append(" left join  datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null    ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL rel on dpn2.id_datos_per_nivel = rel.id_datos_per_nivel    ");
		stringSqlQuery.append(" inner join cat_usuarios cat on rel.id_usuario = cat.id_usuario    ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140)    ");
		
		
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null         ");
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))     ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy')))    ");
		stringSqlQuery.append(" and bb.id_forma_liquidacion = 1     ");
		stringSqlQuery.append(" and bb.id_opcion_accesorio = 10    ");
		stringSqlQuery.append(" group by bb.id_opcion_accesorio,dpn.id_nivel_1 ");
		stringSqlQuery.append(" )ESTE on dpn.id_nivel_1 = ESTE.id_nivel_1    ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140)    ");
		
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null     ");
		stringSqlQuery.append(" and (trunc(o.fecha_activacion) >= trunc(to_date('"+fechaInicial+"','dd/mm/yyyy'))     ");
		stringSqlQuery.append(" and trunc(o.fecha_activacion) <= trunc(to_date('"+fechaFinal+"','dd/mm/yyyy')))    ");
		
		
		
		
		
		if("DIRECTOR".equals(director)){
			stringSqlQuery.append("  ");
		}else{
			stringSqlQuery.append(" group by dpn1.nombre,ESTE.contador_estetica  ");
		}

		stringSqlQuery.append(" order by dpn1.nombre asc   ");
		
	
	}
		
	
}
