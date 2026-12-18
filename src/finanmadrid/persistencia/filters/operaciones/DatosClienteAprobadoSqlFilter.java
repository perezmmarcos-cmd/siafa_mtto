/**
 * 
 */
package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosClienteAprobado;

/**
 * @author AMARROQUIN
 *
 */
public class DatosClienteAprobadoSqlFilter extends SqlFilter {

	private Long idProsOper;
	
	
	public DatosClienteAprobadoSqlFilter(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}


	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select po.id_pros_oper ");
		stringSqlQuery.append("       ,po.fecha_entrada ");
		stringSqlQuery.append("       ,po.id_datos_per_nivel ");
		stringSqlQuery.append("       ,dpn_as.e_mail correo_asesor ");
		stringSqlQuery.append("       ,dpn_as.nombre nombre_as ");
		stringSqlQuery.append("       ,dpn_as.paterno paterno_as ");
		stringSqlQuery.append("       ,dpn_as.materno materno_as ");
		stringSqlQuery.append("       ,dpn_as.id_nivel_1 id_nivel_1_as ");
		stringSqlQuery.append("       ,dpn_as.id_nivel_2 id_nivel_2_as ");
		stringSqlQuery.append("       ,VW_USU.USUARIO USUARIO_as ");
		stringSqlQuery.append("       ,oficina.correo_ofi  ");
		stringSqlQuery.append("       ,oficina.id_datos_per_nivel id_datos_per_nivel_ofi ");
		stringSqlQuery.append("       ,oficina.nombre_ofi ");
		stringSqlQuery.append("       ,oficina.usu_ofi ");
		stringSqlQuery.append("       , vmf.monto monto_financiado ");
		stringSqlQuery.append("      , vcp.nombre ||' '|| vcp.paterno ||' '||vcp.materno nombre_cte");
		stringSqlQuery.append("      , pr.correo correo_cte");
		stringSqlQuery.append("      ,cotiza.plazo");
		

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  from PROSPECTO_OPERACIONES po");
		stringSqlQuery.append(" inner join DATOS_PER_NIVELES dpn_presc on po.ID_DATOS_PER_NIVEL = dpn_presc.ID_DATOS_PER_NIVEL");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" inner join DATOS_PER_NIVELES dpn_as on dpn_presc.id_nivel_1 = dpn_as.id_nivel_1 ");
		stringSqlQuery.append("        and dpn_presc.id_nivel_2 = dpn_as.id_nivel_2 ");
		stringSqlQuery.append("        and dpn_as.id_nivel_3 is null  ");
		stringSqlQuery.append(" inner join vw_usuarios VW_USU ON   dpn_as.Id_Datos_Per_Nivel=   VW_USU.ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append(" left join vw_monto_financiado vmf on po.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.id_pros_oper ");
		stringSqlQuery.append(" left join (    ");
		stringSqlQuery.append("       select pros.id_pros_oper, pros.id_prospecto, pros.tp, pros.correo   ");
		stringSqlQuery.append("       from (  ");
		stringSqlQuery.append("           select p1.id_pros_oper, pf.id_pros_fisico id_prospecto, 1 tp, pf.correo   ");
		stringSqlQuery.append("           from prospectos_fisicos pf  ");
		stringSqlQuery.append("           inner join prospecto p1 on p1.id_accesorio = pf.id_pros_fisico and p1.id_rol = 1 and p1.tipo_accesorio = 4  ");
		stringSqlQuery.append("           union all  ");
		stringSqlQuery.append("           select p2.id_pros_oper, pm.id_pros_moral id_prospecto,  2 tp, pm.correo    ");
		stringSqlQuery.append("           from prospectos_morales pm  ");
		stringSqlQuery.append("           inner join prospecto p2 on p2.id_accesorio = pm.id_pros_moral and p2.id_rol = 1 and p2.tipo_accesorio = 9 ");
		stringSqlQuery.append("       ) pros  ");
		stringSqlQuery.append("     ) pr on po.id_pros_oper = pr.id_pros_oper  ");
		stringSqlQuery.append("  left join (  ");
		stringSqlQuery.append("         select vw.id_pros_oper, co.plazo  ");
		stringSqlQuery.append("         from vw_pros_vehiculo_cotizacion vw  ");
		stringSqlQuery.append("         inner join cotizaciones co on co.id_cotizacion =vw.id_cotizacion  ");
		stringSqlQuery.append("     ) cotiza on po.id_pros_oper = cotiza.id_pros_oper ");
		
		  stringSqlQuery.append("  left join ( ");
		  stringSqlQuery.append("        select dpn_ofi.id_datos_per_nivel, dpn_ofi.e_mail correo_ofi,dpn_ofi.nombre nombre_ofi,VW_USU_OF.USUARIO usu_ofi, "
		  					  + " 		dpn_ofi.Id_Nivel_1 ");
		  stringSqlQuery.append("     from datos_per_niveles dpn_ofi " );
		  stringSqlQuery.append("     inner join vw_usuarios VW_USU_OF ON   dpn_ofi.Id_Datos_Per_Nivel=   VW_USU_OF.ID_DATOS_PER_NIVEL ");
		  stringSqlQuery.append("     where dpn_ofi.id_nivel_1 is not null ");
		  stringSqlQuery.append("     and dpn_ofi.id_nivel_2  is null  and dpn_ofi.id_nivel_3 is null  ");
		  stringSqlQuery.append("            and dpn_ofi.id_nivel_4 is null and dpn_ofi.id_nivel_5  is null ");
		  stringSqlQuery.append("     and VW_USU_OF.CVE_STATUS_USUARIO in (1) ");
		  stringSqlQuery.append("  ) oficina on dpn_presc.id_nivel_1 = oficina.Id_Nivel_1 ");

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		
		if (idProsOper != null) {
			stringSqlQuery.append(aux + "po.id_pros_oper = :idProsOper ");
		}
		

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idProsOper != null) {
			query.setParameter("idProsOper", idProsOper);
		}
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosClienteAprobado.class);

	}

}

