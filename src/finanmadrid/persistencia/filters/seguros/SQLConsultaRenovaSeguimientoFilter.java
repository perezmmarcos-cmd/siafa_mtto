package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SQLConsultaRenovaSeguimiento;

/**
 * 
 * @author 
 *
 */
public class SQLConsultaRenovaSeguimientoFilter extends SqlFilter {
	
	private String paterno; 
	private String materno;
	private String nombre;
	private String rfc;
	private String contrato;
	String razonSocial;
	
	public SQLConsultaRenovaSeguimientoFilter(String paterno, String materno, String nombre, String rfc, String contrato, String razonSocial) {
		this.paterno =paterno;
		this.materno = materno;
		this.nombre = nombre;
		this.rfc = rfc;
		this.contrato = contrato;
		this.razonSocial = razonSocial;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  select /*ps.id_poliza_seguros,*/ ");
//		stringSqlQuery.append("  nvl(polor.url_emision,'http://grupo.lmsmexico.com.mx/SERVICIOS_LORANTMS/Caratulas_WebServices/2660487204.pdf') as URL_EMISION, ");
		stringSqlQuery.append("  nvl(polor.url_emision,' ') as URL_EMISION, ");
		stringSqlQuery.append("         op.numero_contrato                           AS NUM_CREDITO, ");
		stringSqlQuery.append("         ps.poliza                                    AS NUM_POLIZA_NUEVA, ");
		stringSqlQuery.append("         cts.descripcion                              AS TIPO_POLIZA, ");
		stringSqlQuery.append("         cotseg.prima_neta                            AS PRIMA_NETA, ");
		stringSqlQuery.append("         cotseg.derecho_poliza                        AS DERECHO_POLIZA, ");
		stringSqlQuery.append("         cotseg.iva                                   AS IVA, ");
		stringSqlQuery.append("         cotseg.prima_total                           AS PRIMA_TOTAL, ");
		stringSqlQuery.append("         caseg.descripcion                            AS ASEGURADORA, ");
		stringSqlQuery.append("         to_char(cotseg.fecha_inicio_vigencia,'dd/mm/yyyy')                 AS VIG_INICIAL, ");
		stringSqlQuery.append("         to_char(cotseg.fecha_fin_vigencia,'dd/mm/yyyy')                    AS VIG_FINAL, ");
		stringSqlQuery.append("         polseg2.poliza                               AS NUM_POLIZA_ANT, ");
		stringSqlQuery.append("         srs.plazo_total                              AS PLAZO_TOTAL, ");
		stringSqlQuery.append("         srs.plazo_remanente                          AS PLAZO_REMANENTE, ");
		stringSqlQuery.append("         to_char(srs.fecha_inicial_credito,'dd/mm/yyyy')                    AS FECHA_INICAL, ");
		stringSqlQuery.append("         to_char(srs.fecha_final_credito,'dd/mm/yyyy')                      AS FECHA_FINAL, ");
		stringSqlQuery.append("         srs.mensualidad_anterior                     AS MENSUALIDAD_ANT, ");
		stringSqlQuery.append("         srs.mensualidad_nueva                        AS MENSUALIDAD_NVA, ");
		stringSqlQuery.append("         vwcp.paterno                                 AS PATERNO, ");
		stringSqlQuery.append("         vwcp.materno                                 AS MATERNO, ");
		stringSqlQuery.append("         vwcp.nombre                                  AS NOMBRE, ");
		stringSqlQuery.append("         vwcp.nombre||' '||vwcp.paterno||' '||vwcp.materno as NOMBRE_COMPLETO, ");
		stringSqlQuery.append("         dom.calle || ' ' || dom.numero_ext || ' INT ' || dom.numero_int AS CALLE, ");
		stringSqlQuery.append("         CASE ");
		stringSqlQuery.append("           WHEN cp.asenta IS NOT NULL THEN ");
		stringSqlQuery.append("            cp.asenta ");
		stringSqlQuery.append("           ELSE ");
		stringSqlQuery.append("            dom.colonia ");
		stringSqlQuery.append("         END                                           AS COLONIA, ");
		stringSqlQuery.append("         dom.cp                                        AS CP, ");
		stringSqlQuery.append("         ciu.descripcion                               AS POBLACION, ");
		stringSqlQuery.append("         edo.descripcion                               AS ESTADO,        ");
		stringSqlQuery.append("         cm.descripcion                                AS MARCA, ");
		stringSqlQuery.append("         ctv.descripcion                               AS tipo, ");
		stringSqlQuery.append("         cmo.descripcion                               AS subTipo, ");
		stringSqlQuery.append("         ve.anio                                       AS MODELO, ");
		stringSqlQuery.append("         ve.serie                                      AS serie,            ");
		stringSqlQuery.append("         TEL_CASA.telefono                             AS TEL_CASA, ");
		stringSqlQuery.append("         TEL_OFICINA.telefono                          AS TEL_OFICINA, ");
		stringSqlQuery.append("         TEL_CELULAR.TELEFONO                          AS TEL_CELULAR, ");
		
		 
		stringSqlQuery.append("         case ");
		stringSqlQuery.append("           when vwcp.tp = 1 then ");
		stringSqlQuery.append("            nvl(CORREO_FISICO.correo, '') ");
		stringSqlQuery.append("           else ");
		stringSqlQuery.append("            nvl(CORREO_MORAL.correo, '') ");
		stringSqlQuery.append("         end                                           AS correo, ");
		
		stringSqlQuery.append("         srs.id_contactado                             AS id_contactado, ");
		stringSqlQuery.append("         srs.id_tipo_contacto                          AS id_tipo_contacto, ");
		stringSqlQuery.append("         srs.id_estatus_seguimiento                    AS id_estatus_seguimiento, ");
		stringSqlQuery.append("         srs.id_motivo_rechazo                         AS id_motivo_rechazo, ");
		stringSqlQuery.append("         srs.observaciones                             AS observaciones, ");
		stringSqlQuery.append("         srs.correo_seguimiento                        AS correo_seguimiento, ");
		stringSqlQuery.append("         srs.id_poliza_seguros                         AS ID_POLIZA, ");
		stringSqlQuery.append("         op.id_oper          						  AS ID_OPER ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    from operaciones op ");
		stringSqlQuery.append("   inner join FMATF_T_POLIZA_SEGUROS ps ");
		stringSqlQuery.append("      on op.id_oper = ps.id_oper ");
		stringSqlQuery.append("   left join fmatf_t_poliza_lorant polor   ");
		stringSqlQuery.append("      on ps.id_poliza_seguros = polor.id_poliza_seguros "); 
		stringSqlQuery.append("   inner join FMATF_T_COTIZACION_SEGURO cotseg ");
		stringSqlQuery.append("      on ps.id_cotizacion_seguro = cotseg.id_cotizacion_seguro ");
		stringSqlQuery.append("   inner join FMATF_T_CAT_TIPO_SEGURO cts ");
		stringSqlQuery.append("      on cotseg.Id_Tipo_Seguro = cts.id_tipo_seguro ");
		stringSqlQuery.append("   left join FMATF_T_CAT_ASEGURADORAS caseg ");
		stringSqlQuery.append("      on cotseg.id_aseguradora = caseg.id_aseguradora ");
		stringSqlQuery.append("   inner join FMATF_T_SEGUIMIENTO_REN_SEG srs ");
		stringSqlQuery.append("      on ps.id_poliza_seguros = srs.id_poliza_seguros ");
		stringSqlQuery.append("    left join FMATF_T_POLIZA_SEGUROS polseg2 ");
		stringSqlQuery.append("      on polseg2.id_poliza_seguros = srs.id_poliza_anterior ");
		stringSqlQuery.append("   inner join prospecto_operaciones prosop ");
		stringSqlQuery.append("      on op.id_pros_oper = prosop.id_pros_oper ");
		stringSqlQuery.append("   inner join vw_clientes_prospecto vwcp ");
		stringSqlQuery.append("      on prosop.id_pros_oper = vwcp.id_pros_oper ");
		stringSqlQuery.append("    left join (select vwpt.id_pros_oper, min(tel.telefono) telefono ");
		stringSqlQuery.append("                 from VW_PROSPECTOS_TELEFONO vwpt ");
		stringSqlQuery.append("                inner join telefonos tel ");
		stringSqlQuery.append("                   on vwpt.id_telefono = tel.id_telefono ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono = 1 ");
		stringSqlQuery.append("                group by vwpt.id_pros_oper) TEL_CASA ");
		stringSqlQuery.append("      on prosop.id_pros_oper = TEL_CASA.id_pros_oper ");
		stringSqlQuery.append("    left join (select vwpt.id_pros_oper, min(tel.telefono) telefono ");
		stringSqlQuery.append("                 from VW_PROSPECTOS_TELEFONO vwpt ");
		stringSqlQuery.append("                inner join telefonos tel ");
		stringSqlQuery.append("                   on vwpt.id_telefono = tel.id_telefono ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono = 2 ");
		stringSqlQuery.append("                group by vwpt.id_pros_oper) TEL_OFICINA ");
		stringSqlQuery.append("      on prosop.id_pros_oper = TEL_OFICINA.id_pros_oper ");
		stringSqlQuery.append("    left join (select vwpt.id_pros_oper, min(tel.telefono) telefono ");
		stringSqlQuery.append("                 from VW_PROSPECTOS_TELEFONO vwpt ");
		stringSqlQuery.append("                inner join telefonos tel ");
		stringSqlQuery.append("                   on vwpt.id_telefono = tel.id_telefono ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono = 3 ");
		stringSqlQuery.append("                group by vwpt.id_pros_oper) TEL_CELULAR ");
		stringSqlQuery.append("      on prosop.id_pros_oper = TEL_CELULAR.id_pros_oper ");
		stringSqlQuery.append("    left join (select pro.id_pros_oper, prof.correo ");
		stringSqlQuery.append("                 from prospecto pro ");
		stringSqlQuery.append("                inner join prospectos_fisicos prof ");
		stringSqlQuery.append("                   on pro.id_accesorio = prof.id_pros_fisico ");
		stringSqlQuery.append("                  and pro.id_rol = 1 ");
		stringSqlQuery.append("                  and pro.status_activo = 'S' ");
		stringSqlQuery.append("                  and pro.tipo_accesorio = 4) CORREO_FISICO ");
		stringSqlQuery.append("      ON op.id_pros_oper = CORREO_FISICO.id_pros_oper ");
		stringSqlQuery.append("    left join (select pro.id_pros_oper, prom.correo ");
		stringSqlQuery.append("                 from prospecto pro ");
		stringSqlQuery.append("                inner join prospectos_morales prom ");
		stringSqlQuery.append("                   on pro.id_accesorio = prom.id_pros_moral ");
		stringSqlQuery.append("                  and pro.id_rol = 1 ");
		stringSqlQuery.append("                  and pro.status_activo = 'S' ");
		stringSqlQuery.append("                  and pro.tipo_accesorio = 9) CORREO_MORAL ");
		stringSqlQuery.append("      ON op.id_pros_oper = CORREO_MORAL.id_pros_oper ");
		stringSqlQuery.append("   INNER JOIN vw_prospectos_domicilio pdom ");
		stringSqlQuery.append("      ON op.id_pros_oper = pdom.id_pros_oper ");
		stringSqlQuery.append("   INNER JOIN domicilios dom ");
		stringSqlQuery.append("      ON pdom.id_domicilio = dom.id_domicilio ");
		stringSqlQuery.append("    LEFT JOIN cp cp ");
		stringSqlQuery.append("      ON cp.id_cp = fmatf_f_es_numerico(dom.colonia) ");
		stringSqlQuery.append("   INNER JOIN cat_ciudades ciu ");
		stringSqlQuery.append("      ON dom.cve_ciudad = ciu.cve_ciudad ");
		stringSqlQuery.append("   INNER JOIN cat_estados edo ");
		stringSqlQuery.append("      ON dom.cve_estado = edo.cve_estado ");
		stringSqlQuery.append("   inner join  vw_pros_vehiculo_cotizacion ve_co ");
		stringSqlQuery.append("      ON ve_co.id_pros_oper = prosop.id_pros_oper ");
		stringSqlQuery.append("   inner join vehiculos ve     ");
		stringSqlQuery.append("      ON ve.id_vehiculo = ve_co.id_vehiculo ");
		stringSqlQuery.append("   inner join cat_marcas cm ");
		stringSqlQuery.append("      on cm.cve_marca = ve.cve_marca ");
		stringSqlQuery.append("   inner join cat_tipo_vehiculo ctv ");
		stringSqlQuery.append("      on ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo ");
		stringSqlQuery.append("   inner join cat_modelos cmo ");
		stringSqlQuery.append("      on cmo.cve_modelo = ve.cve_modelo ");
		stringSqlQuery.append("             and cmo.anio = ve.anio ");
		stringSqlQuery.append("             and cmo.cve_ramo = ve.cve_ramo ");
		stringSqlQuery.append("             and cmo.cve_marca = ve.cve_marca ");
		
		if(this.contrato !=null){
			stringSqlQuery.append("  where op.numero_contrato ='"+this.contrato+"'");	
		}else{
			stringSqlQuery.append("  where op.numero_contrato is not null");	
		}
		
		stringSqlQuery.append("  and polor.folio_cancelacion_poliza is null "); //se excluyen todos los cancelados(reversos)
		stringSqlQuery.append("  and srs.id_status_efectivo is null ");
/*
		stringSqlQuery.append("  and(( srs.id_estatus_seguimiento is null ");	//no ha definido estatus y no ha sido notificado
		stringSqlQuery.append("  		and srs.status_envio_correo ='N') ");
		stringSqlQuery.append("  or  ( srs.id_estatus_seguimiento = 2 ");		// no acepto y no se notifico 
		stringSqlQuery.append("  		and srs.status_envio_correo ='N') ");
		stringSqlQuery.append("  or  ( srs.id_estatus_seguimiento = 2 "); 		//no acepto y se notifico 
		stringSqlQuery.append("  		and srs.status_envio_correo ='S') ");
		stringSqlQuery.append("  or  ( srs.id_estatus_seguimiento = 1 "); 		//acepto y no se notifico 
		stringSqlQuery.append("  		and srs.status_envio_correo ='N') ");
		stringSqlQuery.append("     ) ");
		*/
//		stringSqlQuery.append("    and ps.id_poliza_seguros=251356 ");
		if(this.razonSocial!= null){
			stringSqlQuery.append("  and nombre LIKE '%"+ this.razonSocial +"%' ");
		}else{
			if(this.paterno!= null){
				stringSqlQuery.append("  and paterno LIKE '%"+ this.paterno +"%' ");
			}	
			if(this.materno!= null){
				stringSqlQuery.append("  and materno LIKE '%"+ this.materno+"%' ");
			}
			if(this.nombre!= null){
				stringSqlQuery.append("  and nombre  LIKE '%"+ this.nombre +"%' ");
			}	
		}
		
		if(this.rfc!= null){
			stringSqlQuery.append("  and vwcp.rfc LIKE '%"+ this.rfc +"%' ");
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
//		query.setParameter("idOper", idOper);
	}



	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SQLConsultaRenovaSeguimiento.class);
		
	}
	
}
