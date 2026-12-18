package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptInstLocalizadores;

public class RptInstLocalizadoresSqlFilter  extends SqlFilter {
	public enum Origen{PROCESO, CONSULTA_GENERAL, CONTRATO};
	private Origen lOrigen;
	private Long idNivel1; 
	private String fechaCaptura;
	private String  contrato; 
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;
	private String fechaIni;
	private String fechaFin;
	
	
	public RptInstLocalizadoresSqlFilter( Origen lOrigen, Long nivel, String contrato, 
											String fechaCaptura,String rfc, String nombre, 
											String paterno, String materno,String fechaIni, String fechaFin ) {
		 this.lOrigen = lOrigen;
		 this.idNivel1 =  nivel;
		 this.contrato = contrato;
		 this.fechaCaptura = fechaCaptura;
		 this.rfc =rfc;
		 this.nombre = nombre;
		 this.paterno = paterno;
		 this.materno = materno;
		 if(this.fechaIni == null &this.fechaFin == null){
			 this.fechaIni = fechaIni;
			 this.fechaFin = fechaFin;
		 }
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(RptInstLocalizadores.class);		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	      stringSqlQuery.append("    SELECT OPERA.NUMERO_CONTRATO          AS CONTRATO," +
	      								"datos_agencia.id_domicilio		   AS ID_DOMICILIO_AGENCIA, " +
	      								"NVL(DL.ID_DOMICILIO_OTROS,0)      AS ID_DOMICILIO_OTROS,");
	      stringSqlQuery.append("    		cso.descripcion                AS STATUS, ");
	      stringSqlQuery.append("           OPERA.ID_PROS_OPER             AS ID_PROS_OPER, ");
	      stringSqlQuery.append("           vw.nombre ||' '||vw.paterno ||' '||vw.materno " +
	      																 "  AS CLIENTE, ");
	      stringSqlQuery.append("           to_char (DL.FECHA_INSTALACION,'hh24:mi')              " +
	      																 "  AS HORA_INSTALA, ");
	      stringSqlQuery.append("           to_char (DL.Fecha_Instalacion,'yyyy/mm/dd')              " +
	      																 "  AS FEC_INSTALA, ");
	      stringSqlQuery.append("            ");
	      stringSqlQuery.append("           dpnPre.Id_Datos_Per_Nivel      AS Id_Datos_Per_Nivel, ");
	      stringSqlQuery.append("           ofi.nombre                     AS OFICINA, ");
	      stringSqlQuery.append("           ofi.id_nivel_1                 AS id_nivel_1, ");
	       
	    	       
	      stringSqlQuery.append("           decode (DOM_INSTALA.CALLE, null, '',  " +
	      		                "           DOM_INSTALA.CALLE || ' N. Ext. ' || numero_ext || ' N. Int. ' ||"+
	      											   "       numero_int) AS CALLE_INSTALACION, ");
	      stringSqlQuery.append("           DOM_INSTALA.COLONIA 		   AS COLONIA_INSTALACION, ");
	      stringSqlQuery.append("           DOM_INSTALA.CP                 AS CP_INSTALACION, ");
	      stringSqlQuery.append("           DOM_INSTALA.CIUDAD             AS CIUDAD_INSTALACION, ");
	      stringSqlQuery.append("           DOM_INSTALA.ESTADO             AS EDO_INSTALACION, " +
	      						"          NVL(DOM_INSTALA.id_domicilio,0) AS ID_DOMICILIO,");	      
	      stringSqlQuery.append("           datos_agencia.nombre_agencia   as NOMBRE_AGENCIA , ");
	      stringSqlQuery.append("           datos_agencia.contacto_agencia AS CONTACTO_AGENCIA, ");
	      stringSqlQuery.append("           decode(DL.NOMBRE_CONTACTO,null," +
	      		                                   "datos_agencia.contacto_agencia," +
	      		                                   "DL.NOMBRE_CONTACTO)    as CONTACTO_INSTALA, ");
	      stringSqlQuery.append("           case ");
	      stringSqlQuery.append("             when CORREO_FISICO.correo is not null then ");
	      stringSqlQuery.append("              CORREO_FISICO.correo ");
	      stringSqlQuery.append("             else ");
	      stringSqlQuery.append("              CORREO_MORAL.correo ");
	      stringSqlQuery.append("           end                            as MAIL, ");	      
	      stringSqlQuery.append("           DATOS_CTE.CELULAR              AS TEL_CELULAR,        ");
	      stringSqlQuery.append("           NVL(cm.descripcion, ' ')       AS MARCA, ");
	      stringSqlQuery.append("           NVL(cmo.descripcion, ' ')      AS MODELO, ");
	      stringSqlQuery.append("           v.anio                         AS ANIO, ");
	      stringSqlQuery.append("           v.serie                        AS NUM_SERIE, ");
	      stringSqlQuery.append("           v.num_motor                    AS NUM_MOTOR,  ");
	      stringSqlQuery.append("			NVL(to_char (opera.fecha_firma," +
	      		                                         "'yyyy/mm/dd')," +
	      		                                         "' ')             AS FECHA_FIRMA, ");
	      stringSqlQuery.append("			DL.TIPO_DOMICILIO 	           AS TIPO_DOMICILIO,");
	      stringSqlQuery.append("			decode(DL.TIPO_DOMICILIO," +
						       "1,'PARTICULAR'," +
						       "2,'LABORAL'," +
						       "3,'AGENCIA'," +
						       "4,'OTRO')              AS DESC_TIPO_DOMICILIO	");
	      stringSqlQuery.append(" ,esp.numero_contrato contrato_espejo ");
	      
	      stringSqlQuery.append("      FROM OPERACIONES OPERA ");
	      stringSqlQuery.append(" left join fmatf_t_rel_espejo esp on OPERA.id_pros_oper = esp.id_pros_oper_nuevo ");
	      stringSqlQuery.append("      inner join ( ");
	      stringSqlQuery.append("            select op.id_pros_oper from operaciones op ");
	      stringSqlQuery.append("          inner join vw_pros_vehiculo_cotizacion vwpvc ");
	      stringSqlQuery.append("          on op.id_pros_oper = vwpvc.id_pros_oper ");
	      stringSqlQuery.append("          inner join residencia_movtos_cotizacion remc ");
	      stringSqlQuery.append("          on vwpvc.id_cotizacion = remc.id_cotizacion ");
	      stringSqlQuery.append("          and remc.id_opcion_accesorio = 5  ");
	      stringSqlQuery.append("      ) LOCALIZA on opera.id_pros_oper = LOCALIZA.Id_Pros_Oper ");
	      stringSqlQuery.append("      inner join PROSPECTO_OPERACIONES PROSOP ");
	      stringSqlQuery.append("            ON OPERA.ID_PROS_OPER = PROSOP.ID_PROS_OPER ");
	      stringSqlQuery.append("      left outer join Datos_Per_Niveles  dpnPre  ");
	      stringSqlQuery.append("                on PROSOP.id_datos_per_nivel = dpnPre.id_datos_per_nivel ");
	      stringSqlQuery.append("      left outer join (select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre ");
	      stringSqlQuery.append("                         from Datos_Per_Niveles dp ");
	      stringSqlQuery.append("                        where dp.id_nivel_2 is null ");
	      stringSqlQuery.append("                          and dp.id_nivel_3 is null ");
	      stringSqlQuery.append("                          and dp.id_nivel_4 is null ");
	      stringSqlQuery.append("                          and dp.id_nivel_5 is null) ofi ");
	      stringSqlQuery.append("        on ofi.id_nivel_1 = dpnPre.id_nivel_1 ");
	      stringSqlQuery.append("      left join vw_pros_vehiculo_cotizacion  vpvc ");
	      stringSqlQuery.append("        on opera.id_pros_oper = vpvc.id_pros_oper ");
	      stringSqlQuery.append("      left join cotizaciones cot ");
	      stringSqlQuery.append("        on vpvc.id_cotizacion = cot.id_cotizacion ");
	      stringSqlQuery.append("      left join vehiculos v ");
	      stringSqlQuery.append("        on v.id_vehiculo = vpvc.id_vehiculo ");
	      stringSqlQuery.append("      left join cat_marcas cm ");
	      stringSqlQuery.append("        on v.cve_marca = cm.cve_marca ");
	      stringSqlQuery.append("      left join cat_modelos cmo ");
	      stringSqlQuery.append("        on v.cve_modelo = cmo.cve_modelo ");
	      stringSqlQuery.append("       and v.cve_marca = cmo.cve_marca ");
	      stringSqlQuery.append("       and v.cve_ramo = cmo.cve_ramo ");
	      stringSqlQuery.append("       and v.anio = cmo.anio ");
	      stringSqlQuery.append("      inner join vw_pros_vehiculo_cotizacion vwco ");
	      stringSqlQuery.append("      on vwco.id_pros_oper = opera.id_pros_oper ");
	      stringSqlQuery.append("    inner join ( ");
	      stringSqlQuery.append("      select vwvc.id_pros_oper,do.id_domicilio, ");
	      stringSqlQuery.append("              cp.nombre                        as nombre_agencia , ");
	      stringSqlQuery.append("             cp.contacto                       as contacto_agencia ");
	      
	      stringSqlQuery.append("        from vw_pros_vehiculo_cotizacion vwvc ");
	      stringSqlQuery.append("        inner join rel_pago_proveedor rpp  ");
	      stringSqlQuery.append("              on vwvc.id_cotizacion = rpp.id_cotizacion  ");
	      stringSqlQuery.append("              and rpp.id_opcion_accesorio = 1 ");
	      stringSqlQuery.append("        inner join cat_proveedores cp  ");
	      stringSqlQuery.append("              on rpp.id_proveedor = cp.id_proveedor ");
	      stringSqlQuery.append("        left join Rel_Proveedor_Domicilios rd ");
	      stringSqlQuery.append("             on cp.id_proveedor = rd.id_proveedor ");
	      stringSqlQuery.append("        left join domicilios do ");
	      stringSqlQuery.append("             on rd.id_domicilio = do.id_domicilio ");
	      stringSqlQuery.append("        left join Rel_Acc_Finan_Prov raf  ");
	      stringSqlQuery.append("             on cp.id_proveedor = raf.id_proveedor ");
	      
	      stringSqlQuery.append("    ) datos_agencia ");
	      stringSqlQuery.append("      on datos_agencia.id_pros_oper = opera.id_pros_oper ");
	      stringSqlQuery.append("      left join (select pro.id_pros_oper, prof.correo ");
	      stringSqlQuery.append("                   from prospecto pro ");
	      stringSqlQuery.append("                  inner join prospectos_fisicos prof ");
	      stringSqlQuery.append("                     on pro.id_accesorio = prof.id_pros_fisico ");
	      stringSqlQuery.append("                    and pro.id_rol = 1 ");
	      stringSqlQuery.append("                    and pro.status_activo = 'S' ");
	      stringSqlQuery.append("                    and pro.tipo_accesorio = 4) CORREO_FISICO ");
	      stringSqlQuery.append("        ON opera.id_pros_oper = CORREO_FISICO.id_pros_oper ");
	      stringSqlQuery.append("      left join (select pro.id_pros_oper, prom.correo ");
	      stringSqlQuery.append("                   from prospecto pro ");
	      stringSqlQuery.append("                  inner join prospectos_morales prom ");
	      stringSqlQuery.append("                     on pro.id_accesorio = prom.id_pros_moral ");
	      stringSqlQuery.append("                    and pro.id_rol = 1 ");
	      stringSqlQuery.append("                    and pro.status_activo = 'S' ");
	      stringSqlQuery.append("                    and pro.tipo_accesorio = 9) CORREO_MORAL ");
	      stringSqlQuery.append("        ON opera.id_pros_oper = CORREO_MORAL.id_pros_oper ");
	      stringSqlQuery.append("      LEFT JOIN (select DLOC.ID_PROS_OPER, dm.id_domicilio,");
	      stringSqlQuery.append("                 	dm.calle, dm.numero_ext,dm.numero_int,   ");
	      stringSqlQuery.append("                 	decode(cp.cp, null, dm.colonia, cp.asenta) colonia,");
	      stringSqlQuery.append("                 	decode(cp.cp, null, dm.cp, cp.cp)  cp, ");
	      stringSqlQuery.append("                 	cd.descripcion ciudad, ");
	      stringSqlQuery.append("                 	st.descripcion estado ");
	      stringSqlQuery.append("                 from FMATF_T_DET_LOCALIZADOR DLOC ");
	      stringSqlQuery.append("       	      inner join domicilios dm on dm.id_domicilio = DLOC.id_domicilio ");
	      stringSqlQuery.append("                 inner join cat_ciudades cd on cd.cve_ciudad = dm.cve_ciudad and cd.cve_estado = dm.cve_estado ");
	      stringSqlQuery.append("                 inner join cat_estados st on st.cve_estado = dm.cve_estado ");
	      stringSqlQuery.append("                 left outer join cp on cp.id_cp = fmatf_f_es_numerico(dm.colonia) ");
	      stringSqlQuery.append("                 ) DOM_INSTALA ");

	      stringSqlQuery.append("        ON OPERA.ID_PROS_OPER = DOM_INSTALA.ID_PROS_OPER         ");
	      stringSqlQuery.append("      LEFT JOIN (select op.id_oper, ");
	      stringSqlQuery.append("                       max(case ");
	      stringSqlQuery.append("                             when t.cve_tipo_telefono = 3 then ");
	      stringSqlQuery.append("                              t.lada || ' ' || t.telefono || ' ' || t.extension ");
	      stringSqlQuery.append("                             else '' end) celular ");
	      stringSqlQuery.append("                  from prospecto p ");
	      stringSqlQuery.append("                 inner join operaciones op ");
	      stringSqlQuery.append("                    on p.id_pros_oper = op.id_pros_oper ");

	      stringSqlQuery.append("                  left join telefonos t ");
	      stringSqlQuery.append("                    on p.id_accesorio = t.id_telefono ");
	      stringSqlQuery.append("                   and t.cve_tipo_telefono = 3 ");
	      stringSqlQuery.append("                 where p.tipo_accesorio = 2 ");
	      stringSqlQuery.append("                   and p.id_rol = 1 ");
	      stringSqlQuery.append("                 group by op.id_oper ");
	      stringSqlQuery.append("    ) DATOS_CTE ");
	      stringSqlQuery.append("        ON OPERA.ID_OPER = DATOS_CTE.ID_OPER ");
	      stringSqlQuery.append("    left join FMATF_T_DET_LOCALIZADOR DL ");
	      stringSqlQuery.append("    on DL.Id_Pros_Oper = opera.id_pros_oper     ");
	      stringSqlQuery.append("    left join cat_status_operacion cso     ");
	      stringSqlQuery.append("    on cso.cve_status = PROSOP.CVE_STATUS     ");
	      
	      stringSqlQuery.append("    inner join vw_clientes_prospecto vw   ");
	      stringSqlQuery.append("    on vw.ID_PROS_OPER =     opera.id_pros_oper   ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    where PROSOP.CVE_STATUS IN (4,7,8,11)  ");
		switch (lOrigen) {
		case CONSULTA_GENERAL:
			if(!this.idNivel1.equals(-1L) )
				stringSqlQuery.append("    AND ofi.id_nivel_1 =  "+ this.idNivel1.toString());
			if(this.nombre != null)
				if (this.nombre.length()>0)
					stringSqlQuery.append("    and vw.nombre like '%"+this.nombre +"%' ");
			if(this.paterno != null)
				if (this.paterno.length()>0)
					stringSqlQuery.append("    and vw.paterno like '%"+this.paterno +"%' " );
			if(this.materno != null)
				if (this.materno.length()>0)
					stringSqlQuery.append("    and vw.materno like '%"+this.materno +"%' ");
			if(this.rfc != null)
				if (this.rfc.length()>0)
					stringSqlQuery.append("    and vw.rfc like '%"+this.rfc+"%' ");
			if(!"".equals(fechaIni) && !"".equals(fechaFin)){
				stringSqlQuery.append("    and opera.fecha_firma between  to_date ('"+fechaIni+"','dd/mm/yyyy' ) and  to_date ( '"+fechaFin+"' ,'dd/mm/yyyy') ");
			}
			if(this.contrato!=null  ){
				if(this.contrato.length()>0)
					stringSqlQuery.append("    and    OPERA.NUMERO_CONTRATO like '%"+this.contrato+"%' ");
			}
			break;
		case PROCESO:
			stringSqlQuery.append("    AND trunc(DL.Fecha_Captura) = to_date('"+ this.fechaCaptura+"','dd/mm/yyyy')");
			break;
		case CONTRATO:
			stringSqlQuery.append("    and opera.numero_contrato ='"+this.contrato+"' ");
		default:
			break;
		}	      
		stringSqlQuery.append("    order by opera.fecha_firma desc");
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
