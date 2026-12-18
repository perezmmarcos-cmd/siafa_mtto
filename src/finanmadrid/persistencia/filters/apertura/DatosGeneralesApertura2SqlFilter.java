package finanmadrid.persistencia.filters.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatos2Apertura;

public class DatosGeneralesApertura2SqlFilter extends SqlFilter {

	private Long idProsOper;
	
	public DatosGeneralesApertura2SqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pro.id_pros_oper ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor ");
		stringSqlQuery.append(" , dat.descripcion tipo_proveedor ");

		stringSqlQuery.append(" , pepe.nombre ");
		stringSqlQuery.append(" , pepe.paterno ");
		stringSqlQuery.append(" , pepe.materno ");
		stringSqlQuery.append(" , pepe.genero ");
		stringSqlQuery.append(" , pepe.fecha_nacimiento ");
		stringSqlQuery.append(" , pepe.curp ");
		stringSqlQuery.append(" , pepe.rfc ");
		stringSqlQuery.append(" , pepe.efirma ");
		stringSqlQuery.append(" , pepe.actividad ");
		
		stringSqlQuery.append(" , pepe.calle ");
		stringSqlQuery.append(" , pepe.no_ext ");
		stringSqlQuery.append(" , pepe.no_int ");
		stringSqlQuery.append(" , pepe.antiguedad_vivienda ");
		stringSqlQuery.append(" , pepe.telefono_domicilio ");
		stringSqlQuery.append(" , pepe.telefono_celular ");
		stringSqlQuery.append(" , pepe.telefono_trabajo ");
		stringSqlQuery.append(" , pepe.telefono_trabajo_ext ");
		stringSqlQuery.append(" , pepe.email_personal ");
		stringSqlQuery.append(" , pepe.email_trabajo ");
		stringSqlQuery.append(" , pepe.cp ");
		stringSqlQuery.append(" ,CASE WHEN cpp.asenta IS NOT NULL  ");
		stringSqlQuery.append("  THEN cpp.asenta ");
		stringSqlQuery.append("  ELSE pepe.colonia ");
		stringSqlQuery.append("  END colonia     ");
		
		
		stringSqlQuery.append(" , na2.descripcion pais_nacimiento ");
		stringSqlQuery.append(" , na.descripcion nacionalidad ");
		stringSqlQuery.append(" , est.descripcion entidad_federativa ");
		stringSqlQuery.append(" , 'Tipo: '||docume.descripcion ||' No: '|| pepe.identifi_numero ||' Fecha Vencimiento:  '|| pepe.identifi_vencimiento identifi ");
		stringSqlQuery.append(" , catpa.descripcion parentesco ");

		stringSqlQuery.append(" , extra.num_ident_fiscal ");
		stringSqlQuery.append(" , extra.num_pasaporte ");
		stringSqlQuery.append(" , extra.fecha_vencimi_pasap ");
		stringSqlQuery.append(" , extra.residencia_en_pais ");
		stringSqlQuery.append(" , extra.id_tipo_residencia ");
		stringSqlQuery.append(" , extra.anios_residencia ");
		stringSqlQuery.append(" , migratorio.descripcion ducum_migratorio ");
		stringSqlQuery.append(" , extra.numero_docum_migratorio ");
		stringSqlQuery.append(" , extra.fecha_vencimi_forma_mig ");
		stringSqlQuery.append(" , no.descripcion pais_que_asigna ");

		
		stringSqlQuery.append(" , dat.descripcion tipo_proveedor_recurso ");
		stringSqlQuery.append(" , recu.otros_tipo_proveedor ");
		stringSqlQuery.append(" , tipoc.descripcion tipo_calle ");
		
		
		stringSqlQuery.append(" , ciu.descripcion ciudad ");
		stringSqlQuery.append(" , est.descripcion estado ");
		stringSqlQuery.append(" , na2.descripcion pais ");
		stringSqlQuery.append(" , ttt.descripcion tipo_vivienda ");

		stringSqlQuery.append(" ,nvl(vwp.nombre,' ')||' '||nvl(vwp.paterno,' ')||' '||nvl(vwp.materno,' ') nombre_completo ");
		//stringSqlQuery.append(" ,nvl(vwp2.nombre,' ')||' '||nvl(vwp2.paterno,' ')||' '||nvl(vwp2.materno,' ') nombre_completo_aval  ");
		stringSqlQuery.append(" ,pro.fecha_entrada ");
		stringSqlQuery.append(" ,ff.p_exp_titular_si_no ");
		stringSqlQuery.append(" ,ff.cliente_politi_expuesto ");
		stringSqlQuery.append(" ,ff.entidad ");
		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		

		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" left join fmatf_t_pld_apertura ff on pro.id_pros_oper = ff.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vwp on pro.id_pros_oper = vwp.id_pros_oper   ");
		//stringSqlQuery.append(" left join vw_avales_prospecto vwp2 on pro.id_pros_oper = vwp2.ID_PROS_OPER   ");

		stringSqlQuery.append(" left join fmatf_t_peps pepe on pro.id_pros_oper = pepe.id_pros_oper ");
		stringSqlQuery.append(" left join cat_documentos docume on pepe.id_documento = docume.id_documento and pepe.tipo_persona = docume.tipo_persona and pepe.tipo_documento = docume.tipo_documento ");
				
		stringSqlQuery.append(" left join fmatf_t_cat_Tipos_Domicilios ttt on pepe.id_tipos_domicilios = ttt.id_tipos_domicilios ");

		stringSqlQuery.append(" left join cat_nacionalidades na on pepe.cve_nacionalidad = na.cve_nacionalidad ");
		stringSqlQuery.append(" left join fmatf_t_cat_Tipos_Domicilios domi on pepe.id_tipos_domicilios = domi.id_tipos_domicilios ");
		stringSqlQuery.append(" left join CAT_TIPOS_CALLE tipoc on pepe.cve_tipo_calle = tipoc.cve_tipo_calle ");
		stringSqlQuery.append(" left join cat_ciudades ciu on pepe.cve_ciudad = ciu.cve_ciudad ");
		stringSqlQuery.append(" left join cat_estados est on pepe.cve_estado = est.cve_estado ");
		stringSqlQuery.append(" left join cat_nacionalidades na2 on pepe.cve_nacionalidad = na2.cve_nacionalidad ");
		stringSqlQuery.append(" left join cp cpp on fmatf_f_es_numerico(pepe.colonia) = cpp.id_cp ");
		stringSqlQuery.append(" left join cat_parentescos catpa on pepe.cve_parentesco =  catpa.cve_parentesco ");

		stringSqlQuery.append(" left join fmatf_t_solici_extranjero extra on pro.id_pros_oper = extra.id_pros_oper and vwp.id_persona = extra.id_persona and tipo_pep = 'TITULAR' ");
		stringSqlQuery.append(" left join CAT_NACIONALIDADES no on extra.pais_que_asigna = no.cve_nacionalidad ");
		
		stringSqlQuery.append(" left join fmatf_t_documento_migratorio migratorio on extra.id_documento_migratorio = migratorio.id_documento_migratorio ");

		stringSqlQuery.append(" left join fmatf_t_proveedor_recursos recu on pro.id_pros_oper = recu.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_t_tipo_provee_recursos dat on recu.id_tipo_provee_recu = dat.id_tipo_provee_recu ");

		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1      ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null      ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2      ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2      ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2      ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5      ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)   ");
		stringSqlQuery.append(" and pro.id_pros_oper = "+idProsOper+"   ");
		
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
		query.addEntity(SqlDatos2Apertura.class);
	}

}



