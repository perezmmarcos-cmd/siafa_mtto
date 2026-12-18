package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.pld.ConsultaPldBean;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AperturaConstantes.TipoPersonaSolicitud;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaPld;

public class ConsultaPldSqlFilter  extends SqlFilter{

	private ConsultaPldBean consultaPldBean;

	public ConsultaPldSqlFilter() {
	}

	public ConsultaPldSqlFilter(ConsultaPldBean consultaPldBean) {
		super();
		this.consultaPldBean = consultaPldBean;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaPld.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (consultaPldBean != null){
			
			if (consultaPldBean.getIdAsignacionSolPres() != null ){
				query.setParameter("idAsignaSolPres",consultaPldBean.getIdAsignacionSolPres());
			}
			
			if (consultaPldBean != null){
				if (consultaPldBean.getIdDatosPerNivel() != null){
					query.setParameter("idOperador",consultaPldBean.getIdDatosPerNivel());
				}
				if (consultaPldBean.getCvePerfil() != null){
					query.setParameter("perfilOperador",consultaPldBean.getCvePerfil());					
				}
			}
			if (consultaPldBean != null ){
				if (consultaPldBean.getIdProsOper() != null){
					query.setParameter("idProsOper",consultaPldBean.getIdProsOper());
				}
				//TODO: Probar que las condiciones de fecha se hagan correctamente
				if (StringUtils.isNotEmpty(consultaPldBean.getFechaInicial())){
					query.setParameter("fechaInicial",consultaPldBean.getFechaInicial());
				}
				if (StringUtils.isNotEmpty(consultaPldBean.getFechaFinal())){
					query.setParameter("fechaFinal",consultaPldBean.getFechaFinal());
				}

				if (consultaPldBean.getEstatusId() != null && !consultaPldBean.getEstatusId().equals(0L)){						
					query.setParameter("estatusSolicitud",consultaPldBean.getEstatusId());
				}

				if (consultaPldBean != null){
					if (StringUtils.isNotEmpty(consultaPldBean.getPaternoCliente())){
						query.setParameter("paternoCliente","%" + consultaPldBean.getPaternoCliente() + "%");
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getMaternoCliente())){
						query.setParameter("maternoCliente","%" + consultaPldBean.getMaternoCliente() + "%");
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getNombreCliente())){
						query.setParameter("nombreCliente","%" + consultaPldBean.getNombreCliente() + "%");
					}
				}

				
				if (consultaPldBean != null){
					if (StringUtils.isNotEmpty(consultaPldBean.getPaternoClienteB())){
						query.setParameter("paternoClienteB","%" + consultaPldBean.getPaternoClienteB() + "%");
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getMaternoClienteB())){
						query.setParameter("maternoClienteB","%" + consultaPldBean.getMaternoClienteB() + "%");
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getNombreClienteB())){
						query.setParameter("nombreClienteB","%" + consultaPldBean.getNombreClienteB() + "%");
					}
				}
				
				if (consultaPldBean != null){
					if (StringUtils.isNotEmpty(consultaPldBean.getPaternoPrescriptor())){
						query.setParameter("paternoPrescritor","%" + consultaPldBean.getPaternoPrescriptor() + "%");
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getMaternoPrescriptor())){
						query.setParameter("maternoPrescritor","%" + consultaPldBean.getMaternoPrescriptor() + "%");
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getNombrePrescriptor())){
						query.setParameter("nombrePrescritor","%" + consultaPldBean.getNombrePrescriptor() + "%");
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getRfcPrescriptor())){
						query.setParameter("rfcPrescritor","%" + consultaPldBean.getRfcPrescriptor() + "%");
					}
					if (consultaPldBean.getOficinaId() != null){
						query.setParameter("oficinaPrescriptor",consultaPldBean.getOficinaId());
					}	
					
					if (consultaPldBean.getIdClasificacionB()!= null){
						query.setParameter("idClasificacionB",consultaPldBean.getIdClasificacionB());
					}	
					
				}
			}	
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String sqlInstruction = "and ";
		if (consultaPldBean != null){
			
			if (consultaPldBean.getIdAsignacionSolPres() != null){
				stringSqlQuery.append(sqlInstruction + "asp.id_asigna_sol_pres = :idAsignaSolPres ");
			}
			
			if (consultaPldBean != null){
				if (consultaPldBean.getIdDatosPerNivel() != null){
					stringSqlQuery.append(sqlInstruction + "asp.id_datos_per_nivel = :idOperador ");
				}
				if (consultaPldBean.getCvePerfil() != null){
					stringSqlQuery.append(sqlInstruction + "cp.cve_perfil = :perfilOperador ");
				}
			}
			if (consultaPldBean != null ){
				if (consultaPldBean.getIdProsOper() != null){
					stringSqlQuery.append(sqlInstruction + "po.id_pros_oper = :idProsOper ");
				}
				if (StringUtils.isNotEmpty(consultaPldBean.getFechaInicial())){
					stringSqlQuery.append(sqlInstruction + "trunc(po.fecha_entrada) >= trunc(to_date(:fechaInicial,'DD/MM/YYYY')) ");
				}
				if (StringUtils.isNotEmpty(consultaPldBean.getFechaFinal())){
					stringSqlQuery.append(sqlInstruction + "trunc(po.fecha_entrada) <= trunc(to_date(:fechaFinal,'DD/MM/YYYY')) ");
				}

				if (consultaPldBean.getEstatusId() != null && !consultaPldBean.getEstatusId().equals(0L)){
					stringSqlQuery.append(sqlInstruction + "po.cve_status = :estatusSolicitud ");
				}
				
				
				// beneficiario
				if (consultaPldBean != null ){
					if(consultaPldBean.getTipoPersona() == null){
						if (StringUtils.isNotEmpty(consultaPldBean.getPaternoClienteB())){
							stringSqlQuery.append(sqlInstruction + "lower(BENE.paterno) like lower(:paternoClienteB) ");
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getMaternoClienteB())){
							stringSqlQuery.append(sqlInstruction + "lower(BENE.materno) like lower(:maternoClienteB) ");
							
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getNombreClienteB())){
							stringSqlQuery.append(sqlInstruction + "lower(BENE.nombre) like lower(:nombreClienteB) ");
							
						}
					
					}
				}	
				
				// titular y aval
				if (consultaPldBean != null ){
					if(consultaPldBean.getTipoPersona() == null){
						if (StringUtils.isNotEmpty(consultaPldBean.getPaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.paterno) like lower(:paternoCliente) ");
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getMaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.materno) like lower(:maternoCliente) ");
							
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getNombreCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.nombre) like lower(:nombreCliente) ");
							
						}
					
					}
				}	
				
				// titular
				if (consultaPldBean != null ){
					if(consultaPldBean.getTipoPersona() != null){
					 if(TipoPersonaSolicitud.TITULAR.getId().equals(consultaPldBean.getTipoPersona())){
						if (StringUtils.isNotEmpty(consultaPldBean.getPaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(vcp.paterno) like lower(:paternoCliente) ");
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getMaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(vcp.materno) like lower(:maternoCliente) ");
							
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getNombreCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(vcp.nombre) like lower(:nombreCliente) ");
							
						}
					}
					}
				}
				
				// aval
				if (consultaPldBean != null ){
					if(consultaPldBean.getTipoPersona() != null){
					  if(TipoPersonaSolicitud.AVAL.getId().equals(consultaPldBean.getTipoPersona())){
						if (StringUtils.isNotEmpty(consultaPldBean.getPaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.paterno) like lower(:paternoCliente) ");
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getMaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.materno) like lower(:maternoCliente) ");
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getNombreCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.nombre) like lower(:nombreCliente) ");
						}
					  }
					}
				}
				

				if (consultaPldBean != null){
					if (StringUtils.isNotEmpty(consultaPldBean.getPaternoPrescriptor())){
						stringSqlQuery.append(sqlInstruction + "lower(dpnPre.paterno) like lower(:paternoPrescritor) ");
						
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getMaternoPrescriptor())){
						stringSqlQuery.append(sqlInstruction + "lower(dpnPre.materno) like lower(:maternoPrescritor) ");
						
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getNombrePrescriptor())){
						stringSqlQuery.append(sqlInstruction + "lower(dpnPre.nombre) like lower(:nombrePrescritor) ");
						
					}
					if (StringUtils.isNotEmpty(consultaPldBean.getRfcPrescriptor())){
						stringSqlQuery.append(sqlInstruction + "lower(dpnPre.rfc) like lower(:rfcPrescritor) ");
						
					}
					
					if (consultaPldBean.getOficinaId() != null){
						if (AutorizacionesConstantes.OFICINA_CENTRAL.toString().equals(consultaPldBean.getOficinaId())){
							stringSqlQuery.append(sqlInstruction + "(dpnPre.id_nivel_1  is null  or dpnPre.id_nivel_1  = :oficinaPrescriptor) ");
						} else {
							stringSqlQuery.append(sqlInstruction + "dpnPre.id_nivel_1 = :oficinaPrescriptor ");	
						}
						
					}
					
					if (consultaPldBean.getIdClasificacionB() != null){
						stringSqlQuery.append(sqlInstruction + "pld.id_clasificacion = :idClasificacionB ");
					}
					
					
				}
			}			
		}
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select distinct (po.id_pros_oper) as ID_PROS_OPER  ");
		stringSqlQuery.append(" , po.fecha_entrada  ");
		stringSqlQuery.append(" , ofi.id_datos_per_nivel as OFICINA  ");
		stringSqlQuery.append(" , vmf.monto as monto  ");
		stringSqlQuery.append(" , g.tipo_persona ");
		stringSqlQuery.append(" , gt.nombre ||' '|| gt.paterno ||' '|| gt.materno nombre_completo ");
		stringSqlQuery.append(" , gt.rfc ");
		stringSqlQuery.append(" , ccc.descripcion estatus ");
		stringSqlQuery.append(" , g.id_rol ");
		stringSqlQuery.append(" , vcp.id_persona ");
		stringSqlQuery.append(" , g.ID_PERSONA id_personal ");
		stringSqlQuery.append(" , g.ID_PERSONA id_personal ");
		stringSqlQuery.append(" , BENE.Nombre ||' '||  BENE.PATERNO ||' '|| BENE.Materno beneficiario ");
		stringSqlQuery.append(" , pld.id_clasificacion ");
		stringSqlQuery.append(" , po.cve_status ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from Prospecto_Operaciones po ");
		stringSqlQuery.append("left outer join fmatf_t_pld pld on po.id_pros_oper = pld.id_pros_oper ");
		stringSqlQuery.append("left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel =  dpnPre.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join cat_status_operacion csp on po.cve_status = csp.cve_status ");
		stringSqlQuery.append("left outer join Vw_Clientes_Prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left outer join Vw_Monto_Financiado vmf on po.id_pros_oper = vmf.ID_PROS_OPER ");		
		stringSqlQuery.append("left outer join (select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre from Datos_Per_Niveles dp where dp.id_nivel_2 is null and dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null ) ofi on ofi.id_nivel_1 = dpnPre.id_nivel_1 ");
		
		stringSqlQuery.append("left outer join asigna_sol_prescriptor asp on po.id_pros_oper = asp.id_pros_oper ");
		stringSqlQuery.append("left outer join rel_usuario_nivel run on asp.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join cat_usuarios cu on run.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("left outer join rel_usuario_perfiles rup on rup.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("left outer join cat_perfiles cp on rup.cve_perfil = cp.cve_perfil ");
		
		stringSqlQuery.append("left outer join cat_status_operacion ccc on po.cve_status = ccc.cve_status ");
		
		stringSqlQuery.append(" inner join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select p.id_rol ");
		stringSqlQuery.append(" , p.id_pros_oper ");
		stringSqlQuery.append(" , case when p.tipo_persona = 1 then p.id_persona else 0 end fid_persona, case when p.tipo_persona = 2 then p.id_persona else 0 end mid_persona  ");
		stringSqlQuery.append(" ,ro.descripcion tipo_persona ");
		stringSqlQuery.append(" ,p.ID_PERSONA ");
		stringSqlQuery.append(" from prospecto p ");
		stringSqlQuery.append(" inner join cat_roles ro on p.id_rol = ro.id_rol  ");
		if(consultaPldBean.getTipoPersona() == null){
			stringSqlQuery.append(" where p.tipo_accesorio in (4,9) and p.status_activo ='S' and p.id_rol in (1,2) ");

		}else if(consultaPldBean.getTipoPersona() == 1){
			stringSqlQuery.append(" where p.tipo_accesorio in (4,9) and p.status_activo ='S' and p.id_rol in (1) ");
		}else if(consultaPldBean.getTipoPersona() == 2){
			stringSqlQuery.append(" where p.tipo_accesorio in (4,9) and p.status_activo ='S' and p.id_rol in (2) ");
			
		}
		
		stringSqlQuery.append(" ) g on g.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append(" inner join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select id_persona fid_persona ");
		stringSqlQuery.append(" , 0 mid_persona ");
		stringSqlQuery.append(" , rfc ");
		stringSqlQuery.append(" , nombre ");
		stringSqlQuery.append(" , paterno ");
		stringSqlQuery.append(" , materno  ");
		stringSqlQuery.append(" from fisicas f union select 0, id_persona mid_persona, rfc, razon_social, null, null  ");
		stringSqlQuery.append(" from morales m  ");
		stringSqlQuery.append(" ) gt on g.fid_persona = gt.fid_persona and g.mid_persona = gt.mid_persona  ");

		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" p.id_pros_oper ");
		stringSqlQuery.append(" ,b.nombre ");
		stringSqlQuery.append(" ,b.paterno ");
		stringSqlQuery.append(" ,b.materno ");
		stringSqlQuery.append(" ,b.rfc ");
		stringSqlQuery.append(" from ");
		stringSqlQuery.append(" prospecto p ");
		stringSqlQuery.append(" inner join beneficiarios b on p.id_accesorio = b.id_beneficiario and p.tipo_accesorio = 19 ");
		stringSqlQuery.append(" ) BENE on po.id_pros_oper = BENE.Id_Pros_Oper ");
		
		stringSqlQuery.append("where po.cve_status <> " + EstatusOperacion.PARCIAL.getClave()+ " ");

		
	}

}
