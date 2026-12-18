package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

/**
 *  Regresa una lista de todas las solicitudes asignadas a uno analista o N analistas, filtradas por  SolicitudAsignadaBean.
 *  
 * @author amarroqu
 */
public class SolicitudesPorCriterioSqlFilter extends SqlFilter {

	private SolicitudAsignadaBean solicitudesBean;
	private Boolean vigentes;
	private String repetitivo;

	public SolicitudesPorCriterioSqlFilter() {
	}
	
	/**
	 * 
	 * @param solicitudesBean
	 */
	public SolicitudesPorCriterioSqlFilter(final SolicitudAsignadaBean solicitudesBean, String repetitivo) {
		this.solicitudesBean = solicitudesBean;
		this.repetitivo = repetitivo;
	}
	
	/**
	 * 
	 * @param solicitudesBean
	 * @param vigentes
	 */
	public SolicitudesPorCriterioSqlFilter(final SolicitudAsignadaBean solicitudesBean, final boolean vigentes, String repetitivo) {
		this.solicitudesBean = solicitudesBean;
		this.vigentes = vigentes;
		this.repetitivo = repetitivo;
	}
	
	/**
	 * 
	 * @param idDatosPerNivel - identificador del analista
	 */
	public SolicitudesPorCriterioSqlFilter(final Long idDatosPerNivel) {
		this.solicitudesBean = new SolicitudAsignadaBean();
		this.solicitudesBean.setOperadorBean(new OperadorBean());
		this.solicitudesBean.getOperadorBean().setIdDatosPerNivel(idDatosPerNivel);
	}
	
	/**
	 * 
	 * @param idDatosPerNivel - identificador del analista
	 * @param vigentes - TRUE indica si las solicitudes asignadas tiene estatus ingresada/reconsiderar, FALSE indica si las solicitudes asignadas tiene cualquier estatus que no sea ingresada/reconsiderar 
	 * 
	 */
	public SolicitudesPorCriterioSqlFilter(final Long idDatosPerNivel, final boolean vigentes) {
		this.solicitudesBean = new SolicitudAsignadaBean();
		this.solicitudesBean.setOperadorBean(new OperadorBean());
		this.solicitudesBean.getOperadorBean().setIdDatosPerNivel(idDatosPerNivel);
		this.vigentes = vigentes;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select distinct (po.id_pros_oper) as ID_PROS_OPER ");
		stringSqlQuery.append(", asp.fecha_asignacion fecha_entrada ");
		stringSqlQuery.append(", ofi.id_datos_per_nivel as OFICINA ");
		stringSqlQuery.append(", ase.id_datos_per_nivel as ASESOR ");
		stringSqlQuery.append(", vmf.monto as monto ");
		stringSqlQuery.append(", asp.ID_ASIGNA_SOL_PRES as ID_ASIGNA_SOL_PRES ");
		stringSqlQuery.append(", po.fecha_entrada fecha_captura ");
		stringSqlQuery.append(", cd.descripcion dictamen_final ");
		stringSqlQuery.append(", VENDEDOR.vendedor vendedor ");
		stringSqlQuery.append(" ,VENDEDOR.sucursal_ci ");
		stringSqlQuery.append(" ,VENDEDOR.regional_ci ");
		stringSqlQuery.append(" , case when ree.id_pros_oper is null then '' ELSE 'REESTRUCTURADO' end marca_reestructura  ");

		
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
		
		if("ACTIVO".equals(repetitivo)) {
			stringSqlQuery.append(" ,case when repe.id_pros_oper is not null then 'REPETITIVO' else null end repetitivo ");
			stringSqlQuery.append(" ,case when buen.id_pros_oper is not null then 'BUEN_PERFIL' else null end buen_perfil ");
			
		}else {
			stringSqlQuery.append(" ,null repetitivo ");
			stringSqlQuery.append(" ,null buen_perfil ");
		}
		
		stringSqlQuery.append(" ,case when tripa.id_pros_oper is null then 'NUEVA' else 'VIEJA' end tipo_revision ");
		stringSqlQuery.append(" ,est_a.incompleto  incompleto ");
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from Prospecto_Operaciones po ");
		if("ACTIVO".equals(repetitivo)) {
			
			stringSqlQuery.append(" inner join vw_clientes_prospecto vwpro on po.id_pros_oper = vwpro.id_pros_oper  ");
			stringSqlQuery.append(" left join fmatf_t_repetitivos repe on po.id_pros_oper = repe.id_pros_oper and vwpro.id_persona = repe.id_persona  ");
			
			stringSqlQuery.append("   left join(  ");
			stringSqlQuery.append("   select aa.id_pros_oper,vw.id_persona  ");
			stringSqlQuery.append("   from fmatf_t_scoring_tripartito aa  ");
			stringSqlQuery.append("   inner join vw_clientes_prospecto vw on aa.id_pros_oper = vw.id_pros_oper  ");
			stringSqlQuery.append("   where aa.id_dictamen_tripartito = 1 and vw.tp = 1  ");
			stringSqlQuery.append("   )buen on po.id_pros_oper = buen.id_pros_oper  ");
			
		}
		stringSqlQuery.append(" left join fmatf_t_estatus_analisis est_a on po.id_pros_oper = est_a.id_pros_oper  ");
		
		stringSqlQuery.append(" left join fmatf_t_rechazos recha on po.id_pros_oper = recha.id_pros_oper  ");
		
		stringSqlQuery.append("left join FMATF_T_NVO_SCORING_OPERACION fso on fso.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("left join fmatf_t_cat_nvo_dictamen cd on fso.dictamen = cd.id_dictamen  ");
		
		stringSqlQuery.append("	left join fmatf_t_scoring_tripartito tripa on po.id_pros_oper= tripa.ID_PROS_OPER ");
		stringSqlQuery.append("	left join fmatf_cat_dictamen_tripartito catalo on tripa.id_dictamen_tripartito= catalo.id_dictamen_tripartito ");
		
		stringSqlQuery.append("left join fmatf_t_rel_reestructurados ree on po.id_pros_oper = ree.id_pros_oper  ");
		
		stringSqlQuery.append("left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel =  dpnPre.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join cat_status_operacion csp on po.cve_status = csp.cve_status ");
		stringSqlQuery.append("left outer join Vw_Clientes_Prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left outer join Vw_Monto_Financiado vmf on po.id_pros_oper = vmf.ID_PROS_OPER ");		
		stringSqlQuery.append("left outer join (select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre from Datos_Per_Niveles dp where dp.id_nivel_2 is null and dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null ) ofi on ofi.id_nivel_1 = dpnPre.id_nivel_1 ");
		//stringSqlQuery.append("left outer join (select dp.id_datos_per_nivel, dp.id_nivel_2, dp.nombre from Datos_Per_Niveles dp where dp.id_nivel_1 is null and dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null ) pre on pre.id_nivel_2 = dpnPre.id_nivel_2 ");
		stringSqlQuery.append("left outer join (select dp.id_datos_per_nivel, dp.id_nivel_2, dp.nombre from Datos_Per_Niveles dp where dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null ) ase on ase.id_nivel_2 = dpnPre.id_nivel_2 ");
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" po.id_pros_oper  ");
		
		stringSqlQuery.append(" ,c.ejecutivo_ci vendedor ");
		stringSqlQuery.append(" ,c.sucursal_ci ");
		stringSqlQuery.append(" ,c.regional_ci ");
		
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on po.ID_PROS_OPER = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel  ");
		stringSqlQuery.append(" left join datos_per_niveles ofi ON ofi.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ofi.ID_NIVEL_2 is null  ");
		stringSqlQuery.append(" where ofi.id_nivel_1 in(140)   ");
		stringSqlQuery.append(" )VENDEDOR on po.id_pros_oper = VENDEDOR.id_pros_oper  ");
		
		stringSqlQuery.append("left outer join asigna_sol_prescriptor asp on po.id_pros_oper = asp.id_pros_oper ");
		stringSqlQuery.append("left outer join rel_usuario_nivel run on asp.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join cat_usuarios cu on run.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("left outer join rel_usuario_perfiles rup on rup.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("left outer join cat_perfiles cp on rup.cve_perfil = cp.cve_perfil ");
		stringSqlQuery.append("where po.cve_status <> " + EstatusOperacion.PARCIAL.getClave()+ " ");
		
		if (vigentes != null){
			if (vigentes){
				stringSqlQuery.append("and po.cve_status in ("+ EstatusOperacion.INGRESADA.getClave()+","+ EstatusOperacion.RECONCIDERAR.getClave()+") ");	
			} else {
				stringSqlQuery.append("and po.cve_status not in ("+ EstatusOperacion.INGRESADA.getClave()+","+ EstatusOperacion.RECONCIDERAR.getClave()+") ");
			}
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String sqlInstruction = "and ";
		if (solicitudesBean != null){
			
			if (solicitudesBean.getIdAsignaSolPres() != null){
				stringSqlQuery.append(sqlInstruction + "asp.id_asigna_sol_pres = :idAsignaSolPres ");
			}
			
			if (solicitudesBean.getOperadorBean() != null){
				if (solicitudesBean.getOperadorBean().getIdDatosPerNivel() != null){
					stringSqlQuery.append(sqlInstruction + "asp.id_datos_per_nivel = :idOperador ");
				}
				if (solicitudesBean.getOperadorBean().getCvePerfil() != null){
					stringSqlQuery.append(sqlInstruction + "cp.cve_perfil = :perfilOperador ");
				}
			}
			if (solicitudesBean.getSolicitudBean() != null ){
				if (solicitudesBean.getSolicitudBean().getIdProsOper() != null){
					stringSqlQuery.append(sqlInstruction + "po.id_pros_oper = :idProsOper ");
				}
				if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getFechaEntrada())){
					stringSqlQuery.append(sqlInstruction + "trunc(po.fecha_entrada) >= trunc(to_date(:fechaInicial,'DD/MM/YYYY')) ");
				}
				if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getFechaFinal())){
					stringSqlQuery.append(sqlInstruction + "trunc(po.fecha_entrada) <= trunc(to_date(:fechaFinal,'DD/MM/YYYY')) ");
				}

				if (solicitudesBean.getSolicitudBean().getEstatusId() != null && !solicitudesBean.getSolicitudBean().getEstatusId().equals(0L)){
					stringSqlQuery.append(sqlInstruction + "po.cve_status = :estatusSolicitud ");
				}
				
				if (solicitudesBean.getSolicitudBean().getClienteBean() != null){
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getClienteBean().getPaterno())){
						stringSqlQuery.append(sqlInstruction + "lower(vcp.paterno) like lower(:paternoCliente) ");
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getClienteBean().getMaterno())){
						stringSqlQuery.append(sqlInstruction + "lower(vcp.materno) like lower(:maternoCliente) ");
						
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getClienteBean().getNombre())){
						stringSqlQuery.append(sqlInstruction + "lower(vcp.nombre) like lower(:nombreCliente) ");
						
					}
				}

				if (solicitudesBean.getSolicitudBean().getPrescriptorBean() != null){
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getPrescriptorBean().getPaterno())){
						stringSqlQuery.append(sqlInstruction + "lower(dpnPre.paterno) like lower(:paternoPrescritor) ");
						
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getPrescriptorBean().getMaterno())){
						stringSqlQuery.append(sqlInstruction + "lower(dpnPre.materno) like lower(:maternoPrescritor) ");
						
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getPrescriptorBean().getNombre())){
						stringSqlQuery.append(sqlInstruction + "lower(dpnPre.nombre) like lower(:nombrePrescritor) ");
						
					}
					
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getPrescriptorBean().getOficinaId())){
						if (AutorizacionesConstantes.OFICINA_CENTRAL.toString().equals(solicitudesBean.getSolicitudBean().getPrescriptorBean().getOficinaId())){
							stringSqlQuery.append(sqlInstruction + "(dpnPre.id_nivel_1  is null  or dpnPre.id_nivel_1  = :oficinaPrescriptor) ");
						} else {
							stringSqlQuery.append(sqlInstruction + "dpnPre.id_nivel_1 = :oficinaPrescriptor ");	
						}
						
					}
				}
			}			
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (solicitudesBean != null){
			if (solicitudesBean.getIdAsignaSolPres() != null ){
				query.setParameter("idAsignaSolPres",solicitudesBean.getIdAsignaSolPres());
			}
			
			if (solicitudesBean.getOperadorBean() != null){
				if (solicitudesBean.getOperadorBean().getIdDatosPerNivel() != null){
					query.setParameter("idOperador",solicitudesBean.getOperadorBean().getIdDatosPerNivel());
				}
				if (solicitudesBean.getOperadorBean().getCvePerfil() != null){
					query.setParameter("perfilOperador",solicitudesBean.getOperadorBean().getCvePerfil());					
				}
			}
			if (solicitudesBean.getSolicitudBean() != null ){
				if (solicitudesBean.getSolicitudBean().getIdProsOper() != null){
					query.setParameter("idProsOper",solicitudesBean.getSolicitudBean().getIdProsOper());
				}
				//TODO: Probar que las condiciones de fecha se hagan correctamente
				if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getFechaEntrada())){
					query.setParameter("fechaInicial",solicitudesBean.getSolicitudBean().getFechaEntrada());
				}
				if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getFechaFinal())){
					query.setParameter("fechaFinal",solicitudesBean.getSolicitudBean().getFechaFinal());
				}

				if (solicitudesBean.getSolicitudBean().getEstatusId() != null && !solicitudesBean.getSolicitudBean().getEstatusId().equals(0L)){						
					query.setParameter("estatusSolicitud",solicitudesBean.getSolicitudBean().getEstatusId());
				}

				if (solicitudesBean.getSolicitudBean().getClienteBean() != null){
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getClienteBean().getPaterno())){
						query.setParameter("paternoCliente","%" + solicitudesBean.getSolicitudBean().getClienteBean().getPaterno() + "%");
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getClienteBean().getMaterno())){
						query.setParameter("maternoCliente","%" + solicitudesBean.getSolicitudBean().getClienteBean().getMaterno() + "%");
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getClienteBean().getNombre())){
						query.setParameter("nombreCliente","%" + solicitudesBean.getSolicitudBean().getClienteBean().getNombre() + "%");
					}
				}

				if (solicitudesBean.getSolicitudBean().getPrescriptorBean() != null){
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getPrescriptorBean().getPaterno())){
						query.setParameter("paternoPrescritor","%" + solicitudesBean.getSolicitudBean().getPrescriptorBean().getPaterno() + "%");
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getPrescriptorBean().getMaterno())){
						query.setParameter("maternoPrescritor","%" + solicitudesBean.getSolicitudBean().getPrescriptorBean().getMaterno() + "%");
					}
					if (StringUtils.isNotEmpty(solicitudesBean.getSolicitudBean().getPrescriptorBean().getNombre())){
						query.setParameter("nombrePrescritor","%" + solicitudesBean.getSolicitudBean().getPrescriptorBean().getNombre() + "%");
					}
					if (!Str.esVacio(solicitudesBean.getSolicitudBean().getPrescriptorBean().getOficinaId())){
						query.setParameter("oficinaPrescriptor",solicitudesBean.getSolicitudBean().getPrescriptorBean().getOficinaId());
					}	
				}
			}	
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSolicitudAsignada.class);
	}

	
	
}
