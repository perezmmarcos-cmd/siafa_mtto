package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.forms.consulta.ResultadosCampaniaTelefonicaForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlResultadoCampaniaTelefonica;

public class ResultadoCampaniaTelefonicaSqlFilter extends SqlFilter {

	private ResultadosCampaniaTelefonicaForm form;
	
	public ResultadoCampaniaTelefonicaSqlFilter(){
		super();
	}
	
	public ResultadoCampaniaTelefonicaSqlFilter(ResultadosCampaniaTelefonicaForm form){
		super();
		this.form = form;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlResultadoCampaniaTelefonica.class);
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select ");
		stringSqlQuery.append("op.numero_contrato Numero_de_credito ");
		stringSqlQuery.append(", cco.descripcion Contactado ");
		stringSqlQuery.append(", tc.descripcion Tipo_contacto ");
		stringSqlQuery.append(", eps.descripcion Estatus_poliza ");
		stringSqlQuery.append(", ms.descripcion Motivo_rechazo ");
		stringSqlQuery.append(", ps.poliza Poliza_vigente ");
		stringSqlQuery.append(", ts.descripcion Tipo_de_poliza ");
		stringSqlQuery.append(", cse.prima_neta Prima_neta ");
		stringSqlQuery.append(", cse.derecho_poliza Derecho_de_poliza ");
		stringSqlQuery.append(", cse.iva IVA ");
		stringSqlQuery.append(", cse.prima_total Prima_total ");
		stringSqlQuery.append(", cab.descripcion_broker Aseguradora_actual ");
		stringSqlQuery.append(", TO_CHAR(cse.fecha_inicio_vigencia,'dd/mm/yyyy') Vigencia_inicial ");
		stringSqlQuery.append(", TO_CHAR(cse.fecha_fin_vigencia,'dd/mm/yyyy') Vigencia_final ");
		stringSqlQuery.append(", ps1.poliza Poliza_anterior ");
		stringSqlQuery.append(", cab1.descripcion_broker Aseguradora_anterior ");
		stringSqlQuery.append(", srs.plazo_total Plazo_credito_total ");
		stringSqlQuery.append(", srs.plazo_remanente Plazo_credito_remanente ");
		stringSqlQuery.append(", TO_CHAR(srs.fecha_inicial_credito,'dd/mm/yyyy') Fecha_inicial_credito ");
		stringSqlQuery.append(", TO_CHAR(srs.fecha_final_credito,'dd/mm/yyyy') Fecha_final_credito ");
		stringSqlQuery.append(", srs.mensualidad_anterior Mensualidad_anterior ");
		stringSqlQuery.append(", srs.mensualidad_nueva Mensualidad_nueva ");
		stringSqlQuery.append(", vwcp.paterno Apellido_paterno ");
		stringSqlQuery.append(", vwcp.materno Apellido_materno ");
		stringSqlQuery.append(", vwcp.nombre Nombre ");
		stringSqlQuery.append(", dom.calle || ' ' || dom.numero_ext || ' INT ' || dom.numero_int AS Domicilio ");
		stringSqlQuery.append(", CASE WHEN cp.asenta IS NOT NULL THEN cp.asenta ELSE dom.colonia END AS COLONIA ");
		stringSqlQuery.append(", dom.cp AS CP ");
		stringSqlQuery.append(", ciu.descripcion AS POBLACION ");
		stringSqlQuery.append(", edo.descripcion AS ESTADO ");
		stringSqlQuery.append(", cm.descripcion AS MARCA ");
		stringSqlQuery.append(", ctv.descripcion AS tipo ");
		stringSqlQuery.append(", cmo.descripcion AS subTipo ");
		stringSqlQuery.append(", ve.anio AS MODELO ");
		stringSqlQuery.append(", ve.serie AS serie ");
		stringSqlQuery.append(", TEL_CASA.telefono AS TEL_CASA ");
		stringSqlQuery.append(", TEL_OFICINA.telefono AS TEL_OFICINA ");
		stringSqlQuery.append(", TEL_CELULAR.TELEFONO AS TEL_CELULAR ");
		stringSqlQuery.append(", srs.correo_seguimiento Email ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_seguimiento_ren_seg srs ");
		stringSqlQuery.append("inner join fmatf_t_carga_archivo car on car.id_carga_archivo = srs.id_carga_archivo ");
		stringSqlQuery.append("left join fmatf_t_cat_contactado cco on cco.id_contactado = srs.id_contactado ");
		stringSqlQuery.append("left join fmatf_t_cat_tipo_contacto tc on tc.id_tipo_contacto = srs.id_tipo_contacto and tc.id_contactado = srs.id_contactado ");
		stringSqlQuery.append("inner join fmatf_t_poliza_seguros ps on ps.id_poliza_seguros = srs.id_poliza_seguros ");
		stringSqlQuery.append("left join fmatf_t_estatus_poliza_seguro eps on eps.id_estatus_poliza = ps.id_estatus_poliza ");
		stringSqlQuery.append("left join fmatf_t_motivos_seguimiento ms on ms.id_motivo = srs.id_motivo_rechazo and ms.id_estatus_poliza = ps.id_estatus_poliza ");
		stringSqlQuery.append("inner join operaciones op on op.id_oper = ps.id_oper ");
		stringSqlQuery.append("inner join fmatf_t_cotizacion_seguro cse on cse.id_cotizacion_seguro = ps.id_cotizacion_seguro ");
		stringSqlQuery.append("inner join fmatf_t_cat_tipo_seguro ts on ts.id_tipo_seguro = cse.id_tipo_seguro ");
		stringSqlQuery.append("inner join fmatf_t_cat_aseguradora_broker cab on cab.id_tipo_broker = cse.id_tipo_broker and cab.id_aseguradora = cse.id_aseguradora ");
		stringSqlQuery.append("left join fmatf_t_poliza_seguros ps1 on ps1.id_poliza_seguros = srs.id_poliza_anterior ");
		stringSqlQuery.append("left join fmatf_t_cotizacion_seguro cse1 on cse1.id_cotizacion_seguro = ps1.id_cotizacion_seguro ");
		stringSqlQuery.append("left join fmatf_t_cat_aseguradora_broker cab1 on cab1.id_tipo_broker = cse1.id_tipo_broker and cab1.id_aseguradora = cse1.id_aseguradora ");
		stringSqlQuery.append("inner join prospecto_operaciones prosop on op.id_pros_oper = prosop.id_pros_oper ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vwcp on prosop.id_pros_oper = vwcp.id_pros_oper ");
		stringSqlQuery.append("left join (select vwpt.id_pros_oper, min(tel.telefono) telefono ");
		stringSqlQuery.append("     from VW_PROSPECTOS_TELEFONO vwpt ");
		stringSqlQuery.append("     inner join telefonos tel on vwpt.id_telefono = tel.id_telefono and tel.cve_tipo_telefono = 1 ");
		stringSqlQuery.append("     group by vwpt.id_pros_oper) TEL_CASA on prosop.id_pros_oper = TEL_CASA.id_pros_oper ");
		stringSqlQuery.append("left join (select vwpt.id_pros_oper, min(tel.telefono) telefono ");
		stringSqlQuery.append("     from VW_PROSPECTOS_TELEFONO vwpt ");
		stringSqlQuery.append("     inner join telefonos tel on vwpt.id_telefono = tel.id_telefono and tel.cve_tipo_telefono = 2 ");
		stringSqlQuery.append("     group by vwpt.id_pros_oper) TEL_OFICINA on prosop.id_pros_oper = TEL_OFICINA.id_pros_oper ");
		stringSqlQuery.append("left join (select vwpt.id_pros_oper, min(tel.telefono) telefono ");
		stringSqlQuery.append("     from VW_PROSPECTOS_TELEFONO vwpt ");
		stringSqlQuery.append("     inner join telefonos tel on vwpt.id_telefono = tel.id_telefono and tel.cve_tipo_telefono = 3 ");
		stringSqlQuery.append("     group by vwpt.id_pros_oper) TEL_CELULAR on prosop.id_pros_oper = TEL_CELULAR.id_pros_oper ");
		stringSqlQuery.append("INNER JOIN vw_prospectos_domicilio pdom ON op.id_pros_oper = pdom.id_pros_oper ");
		stringSqlQuery.append("INNER JOIN domicilios dom ON pdom.id_domicilio = dom.id_domicilio ");
		stringSqlQuery.append("LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(dom.colonia) ");
		stringSqlQuery.append("INNER JOIN cat_ciudades ciu ON dom.cve_ciudad = ciu.cve_ciudad ");
		stringSqlQuery.append("INNER JOIN cat_estados edo ON dom.cve_estado = edo.cve_estado ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion ve_co ON ve_co.id_pros_oper = prosop.id_pros_oper ");
		stringSqlQuery.append("inner join vehiculos ve ON ve.id_vehiculo = ve_co.id_vehiculo ");
		stringSqlQuery.append("inner join cat_marcas cm on cm.cve_marca = ve.cve_marca ");
		stringSqlQuery.append("inner join cat_tipo_vehiculo ctv on ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo ");
		stringSqlQuery.append("inner join cat_modelos cmo on cmo.cve_modelo = ve.cve_modelo and cmo.anio = ve.anio and cmo.cve_ramo = ve.cve_ramo and cmo.cve_marca = ve.cve_marca ");
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(form.getFechaInicio() != null && form.getFechaInicio() != ""){
			query.setParameter("fechaInicio", form.getFechaInicio());
		}
		if(form.getFechaFin() != null && form.getFechaFin() != ""){
			query.setParameter("fechaFin", form.getFechaFin());
		}
//		if(form.getNombre() != null && form.getNombre() != ""){
//			query.setParameter("nombre", form.getNombre());
//		}
//		if(form.getPaterno() != null && form.getPaterno() != ""){
//			query.setParameter("paterno", form.getPaterno());
//		}
//		if(form.getMaterno() != null && form.getMaterno() != ""){
//			query.setParameter("materno", form.getMaterno());
//		}
//		if(form.getContrato() != null && form.getContrato() != ""){
//			query.setParameter("numeroCredito", form.getContrato());
//		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if(form.getFechaInicio() != null && form.getFechaInicio() != "" && form.getFechaFin() != null && form.getFechaFin() != ""
			|| form.getNombre() != null && form.getNombre() != "" || form.getContrato() != null && form.getContrato() != ""
			|| form.getPaterno() != null && form.getPaterno() != "" || form.getMaterno() != null && form.getMaterno() != ""){
			
			stringSqlQuery.append("where ");
			
		}
		
		if(form.getFechaInicio() != null && form.getFechaInicio() != "" && form.getFechaFin() != null && form.getFechaFin() != ""){
//			stringSqlQuery.append("cse.fecha_inicio_vigencia between TO_DATE(:fechaInicio,'dd/MM/yyyy') and TO_DATE(:fechaFin,'dd/MM/yyyy') ");
			stringSqlQuery.append("trunc(car.fecha_creacion) between TO_DATE(:fechaInicio,'dd/mm/yyyy') and TO_DATE(:fechaFin,'dd/mm/yyyy') ");
			if(form.getNombre() != null && form.getNombre() != ""){
				stringSqlQuery.append("and vwcp.nombre like UPPER('%"+form.getNombre()+"%') ");
			}
			if(form.getPaterno() != null && form.getPaterno() != ""){
				stringSqlQuery.append("and vwcp.paterno like UPPER('%"+form.getPaterno()+"%') ");
			}
			if(form.getMaterno() != null && form.getMaterno() != ""){
				stringSqlQuery.append("and vwcp.materno like UPPER('%"+form.getMaterno()+"%') ");
			}
			if(form.getContrato() != null && form.getContrato() != ""){
				stringSqlQuery.append("and op.numero_contrato like '%"+form.getContrato()+"%' ");
			}
		}else if(form.getNombre() != null && form.getNombre() != ""){
			stringSqlQuery.append(" vwcp.nombre like UPPER('%"+form.getNombre()+"%') ");
			if(form.getPaterno() != null && form.getPaterno() != ""){
				stringSqlQuery.append("and vwcp.paterno like UPPER('%"+form.getPaterno()+"%') ");
			}
			if(form.getMaterno() != null && form.getMaterno() != ""){
				stringSqlQuery.append("and vwcp.materno like UPPER('%"+form.getMaterno()+"%') ");
			}
			if(form.getContrato() != null && form.getContrato() != ""){
				stringSqlQuery.append("and op.numero_contrato like '%"+form.getContrato()+"%' ");
			}
		}else if(form.getPaterno() != null && form.getPaterno() != ""){
			stringSqlQuery.append("vwcp.paterno like UPPER('%"+form.getPaterno()+"%') ");
			if(form.getMaterno() != null && form.getMaterno() != ""){
				stringSqlQuery.append("and vwcp.materno like UPPER('%"+form.getMaterno()+"%') ");
			}
			if(form.getContrato() != null && form.getContrato() != ""){
				stringSqlQuery.append("and op.numero_contrato like '%"+form.getContrato()+"%' ");
			}
		}else if(form.getMaterno() != null && form.getMaterno() != ""){
			stringSqlQuery.append("vwcp.materno like UPPER('%"+form.getMaterno()+"%') ");
			if(form.getContrato() != null && form.getContrato() != ""){
				stringSqlQuery.append("and op.numero_contrato like '%"+form.getContrato()+"%' ");
			}
		}else{
			if(form.getContrato() != null && form.getContrato() != ""){
				stringSqlQuery.append("op.numero_contrato like '%"+form.getContrato()+"%' ");
			}
		}

	}

}
