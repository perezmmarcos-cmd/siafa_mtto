package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

/**
 *  Regresa una lista de todas las solicitudes asignadas a uno analista o N analistas, filtradas por  SolicitudAsignadaBean.
 *  
 * @author amarroqu
 */
public class SolicitudesAsignadasSqlFilter extends SqlFilter {

	private DatosPerNiveles operador;
	private ProspectoOperaciones solicitud;
	private Long[] claveEstatusOperacionArray;
	private Boolean incluye = true;
	
	/**
	 * 
	 * @param solicitud - Solicitud
	 */
	public SolicitudesAsignadasSqlFilter(final ProspectoOperaciones solicitud) {
		this.solicitud = solicitud;
	}
	
	/**
	 * 
	 * @param solicitud - Solicitud
	 * @param incluye - indica si los estatus de operación agregados son incluyentes o excluyentes
	 */
	public SolicitudesAsignadasSqlFilter(final ProspectoOperaciones solicitud, final boolean incluye, final Long... claveEstatusOperacion ) {
		this.solicitud = solicitud;
		this.claveEstatusOperacionArray = claveEstatusOperacion;
		this.incluye = incluye; 
	}
	
	/**
	 * 
	 * @param datosPerNivel - Operador
	 */
	public SolicitudesAsignadasSqlFilter(final DatosPerNiveles datosPerNivel) {
		this.operador = datosPerNivel;
	}
	
	
	/**
	 * 
	 * @param datosPerNivel - Operador
	 * @param incluye - indica si los estatus de operación agregados son incluyentes o excluyentes
	 */
	public SolicitudesAsignadasSqlFilter(final DatosPerNiveles datosPerNivel, final boolean incluye, final Long... claveEstatusOperacion ) {
		this.operador = datosPerNivel;
		this.claveEstatusOperacionArray = claveEstatusOperacion;
		this.incluye = incluye; 
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select distinct (po.id_pros_oper) as ID_PROS_OPER ");
		stringSqlQuery.append(", ofi.id_datos_per_nivel as OFICINA ");
		stringSqlQuery.append(", null ASESOR ");
		stringSqlQuery.append(", asp.fecha_asignacion fecha_entrada ");
		stringSqlQuery.append(", po.fecha_entrada fecha_captura ");
		stringSqlQuery.append(", vmf.monto as monto ");
		stringSqlQuery.append(", asp.ID_ASIGNA_SOL_PRES as ID_ASIGNA_SOL_PRES ");
		
		stringSqlQuery.append(", case when ree.id_pros_oper is null then '' ELSE 'REESTRUCTURADO' end marca_reestructura  ");
		
		stringSqlQuery.append(" ,catalo.descripcion 	     Dictamen_Scoring ");
		
		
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

		stringSqlQuery.append(" ,null 	     dictamen_final ");
		stringSqlQuery.append(" ,null 	     vendedor ");
		stringSqlQuery.append(" ,null 	     sucursal_ci ");
		stringSqlQuery.append(" ,null 	     regional_ci ");
		stringSqlQuery.append(" ,null 	     repetitivo ");
		stringSqlQuery.append(" ,null 	     buen_perfil ");
		stringSqlQuery.append(" ,null tipo_revision ");
		stringSqlQuery.append(" ,null  incompleto ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from asigna_sol_prescriptor asp ");		
		stringSqlQuery.append("left outer join Prospecto_Operaciones po on asp.id_pros_oper = po.id_pros_oper ");
		
		stringSqlQuery.append("	left join fmatf_t_scoring_tripartito tripa on po.id_pros_oper= tripa.ID_PROS_OPER ");
		stringSqlQuery.append("	left join fmatf_cat_dictamen_tripartito catalo on tripa.id_dictamen_tripartito= catalo.id_dictamen_tripartito ");

		
		stringSqlQuery.append("left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel =  dpnPre.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join (select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre from Datos_Per_Niveles dp where dp.id_nivel_2 is null and dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null ) ofi on ofi.id_nivel_1 = dpnPre.id_nivel_1 ");
		stringSqlQuery.append("left outer join cat_status_operacion csp on po.cve_status = csp.cve_status ");		
		stringSqlQuery.append("left outer join Vw_Monto_Financiado vmf on po.id_pros_oper = vmf.ID_PROS_OPER ");
		
		stringSqlQuery.append("left join fmatf_t_rel_reestructurados ree on po.id_pros_oper = ree.id_pros_oper  ");
		
		stringSqlQuery.append(" left join fmatf_t_rechazos recha on po.id_pros_oper = recha.id_pros_oper  ");
		
		stringSqlQuery.append("left outer join Datos_Per_Niveles dpnOpe on asp.id_datos_per_nivel =  dpnOpe.id_datos_per_nivel ");				
		stringSqlQuery.append("where po.cve_status <> " + EstatusOperacion.PARCIAL.getClave()+ " ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String sqlInstruction = "and ";
			
		if (operador != null){
			if (operador.getIdDatosPerNivel() != null){
				stringSqlQuery.append(sqlInstruction + "asp.id_datos_per_nivel = :idOperador ");
			}
		}
		if (solicitud != null ){
			if (solicitud.getIdProsOper() != null){
				stringSqlQuery.append(sqlInstruction + "po.id_pros_oper = :idProsOper ");
			}
		}
		if (incluye != null){
			if (claveEstatusOperacionArray != null && claveEstatusOperacionArray.length > 0){
				if (incluye){
					stringSqlQuery.append("and po.cve_status in (:estatusArray) ");	
				} else {
					stringSqlQuery.append("and po.cve_status not in (:estatusArray) ");
				}
			}
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (operador != null){
			if (operador.getIdDatosPerNivel() != null){
				query.setParameter("idOperador",operador.getIdDatosPerNivel());
			}
		}
		if (solicitud != null ){
			if (solicitud.getIdProsOper() != null){
				query.setParameter("idProsOper",solicitud.getIdProsOper());
			}
		}
		if (claveEstatusOperacionArray != null && claveEstatusOperacionArray.length > 0){
			query.setParameterList("estatusArray",claveEstatusOperacionArray);			
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSolicitudAsignada.class);
	}

}
