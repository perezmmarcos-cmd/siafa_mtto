package finanmadrid.persistencia.filters.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlFormatoUnicoMorales;

public class ConsultaFormatoUnicoMoralSqlFilter extends SqlFilter {

	private Long   idProsOper;
	private Long   idPersona;
	
	public ConsultaFormatoUnicoMoralSqlFilter() {
		
	}
	
	public ConsultaFormatoUnicoMoralSqlFilter(Long idProsOper,Long idPersona) {
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" rio.ID_FORMATO_UNICO_MORAL ");
		stringSqlQuery.append(" ,rio.id_pros_oper ");
		stringSqlQuery.append(" ,rio.nombre ");
		stringSqlQuery.append(" ,rio.paterno ");
		stringSqlQuery.append(" ,rio.materno ");
		stringSqlQuery.append(" ,rio.genero ");
		stringSqlQuery.append(" ,rio.fecha_nacimiento ");
		stringSqlQuery.append(" ,catna.descripcion nacionalidad ");
		stringSqlQuery.append(" ,esta.descripcion lugar_nacimiento ");
		stringSqlQuery.append(" ,rio.curp ");
		stringSqlQuery.append(" ,rio.rfc ");
		stringSqlQuery.append(" ,rio.efirma ");
		stringSqlQuery.append(" ,docu.descripcion documento ");
		stringSqlQuery.append(" ,case when rio.tipo_persona = 1 then 'FISICA' else 'MORAL' end tipo_persona ");
		stringSqlQuery.append(" ,rio.identifi_numero identificacion_numero ");
		stringSqlQuery.append(" ,rio.identifi_vencimiento identificacion_vencimiento ");
		stringSqlQuery.append(" ,null parentesco ");
		stringSqlQuery.append(" ,rio.actividad ");
		stringSqlQuery.append(" ,catna2.descripcion nacionalidad_2 ");
		stringSqlQuery.append(" ,rio.calle ");
		stringSqlQuery.append(" ,rio.no_ext ");
		stringSqlQuery.append(" ,rio.no_int ");
		stringSqlQuery.append(" ,rio.cp ");
		stringSqlQuery.append(" ,esta2.descripcion estado ");
		stringSqlQuery.append(" ,CASE WHEN cc.asenta IS NOT NULL         ");
		stringSqlQuery.append(" THEN cc.asenta          ");
		stringSqlQuery.append(" ELSE rio.colonia        ");
		stringSqlQuery.append(" END colonia ");
		stringSqlQuery.append(" ,rio.antiguedad_vivienda ");
		stringSqlQuery.append(" ,rio.telefono_domicilio ");
		stringSqlQuery.append(" ,rio.telefono_celular ");
		stringSqlQuery.append(" ,rio.telefono_trabajo ");
		stringSqlQuery.append(" ,rio.telefono_trabajo_ext ");
		stringSqlQuery.append(" ,rio.email_personal ");
		stringSqlQuery.append(" ,rio.email_trabajo ");
		stringSqlQuery.append(" , ciu.descripcion ciudad ");
		
		stringSqlQuery.append(" , EXTRANJE.num_ident_fiscal  ");
		stringSqlQuery.append(" , EXTRANJE.pais_que_asigna  ");
		stringSqlQuery.append(" , EXTRANJE.num_pasaporte  ");
		stringSqlQuery.append(" , EXTRANJE.fecha_vencimi_pasap  ");
		stringSqlQuery.append(" , EXTRANJE.residencia_en_pais  ");
		stringSqlQuery.append(" , EXTRANJE.anios_residencia_extran  ");
		stringSqlQuery.append(" , EXTRANJE.numero_docum_migratorio  ");
		stringSqlQuery.append(" , EXTRANJE.fecha_vencimi_forma_mig  ");
		stringSqlQuery.append(" , EXTRANJE.id_persona  ");
		stringSqlQuery.append(" , EXTRANJE.tipo_residencia_extranjero  ");
		stringSqlQuery.append(" , EXTRANJE.documento_migratorio  ");

		stringSqlQuery.append(" , ASESOR.oficina  ");
		stringSqlQuery.append(" , ASESOR.asesor  ");
		stringSqlQuery.append(" , prosope.fecha_entrada  ");
		stringSqlQuery.append(" , tipodo.descripcion tipo_residencia  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from fmatf_t_formato_unico_moral  rio ");
		stringSqlQuery.append(" inner join prospecto_operaciones prosope on rio.id_pros_oper = prosope.id_pros_oper and rio.id_persona = "+idPersona+" ");
		stringSqlQuery.append(" inner join cat_nacionalidades catna on rio.CVE_NACIONALIDAD = catna.CVE_NACIONALIDAD ");
		stringSqlQuery.append(" inner join cat_estados esta on rio.cve_lugar_nacimiento = esta.CVE_ESTADO ");
		stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  rio.id_documento = docu.id_documento  ");
		stringSqlQuery.append(" inner join cat_nacionalidades catna2 on rio.CVE_NACIONALIDAD_2 = catna2.CVE_NACIONALIDAD ");
		stringSqlQuery.append(" inner join CAT_TIPOS_CALLE tipo on rio.cve_tipo_calle = tipo.cve_tipo_calle ");
		stringSqlQuery.append(" inner join cat_estados esta2 on rio.CVE_ESTADO = esta2.CVE_ESTADO ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on rio.cve_ciudad = ciu.cve_ciudad ");
		stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(rio.colonia) ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios tipodo on  rio.id_tipos_domicilios =  tipodo.id_tipos_domicilios ");
		
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" extran.id_pros_oper ");
		stringSqlQuery.append(" , extran.num_ident_fiscal  ");
		stringSqlQuery.append(" , nacio_ext.descripcion pais_que_asigna  ");
		stringSqlQuery.append(" , extran.num_pasaporte  ");
		stringSqlQuery.append(" , extran.fecha_vencimi_pasap  ");
		stringSqlQuery.append(" , extran.residencia_en_pais  ");
		stringSqlQuery.append(" , extran.anios_residencia anios_residencia_extran  ");
		stringSqlQuery.append(" , extran.numero_docum_migratorio  ");
		stringSqlQuery.append(" , extran.fecha_vencimi_forma_mig  ");
		stringSqlQuery.append(" , extran.id_persona  ");
		stringSqlQuery.append(" , resi.descripcion    tipo_residencia_extranjero  ");
		stringSqlQuery.append(" , migrat.descripcion  documento_migratorio  ");
		
		
		stringSqlQuery.append(" from VW_CLIENTES_PROSPECTO pro  ");
		stringSqlQuery.append(" inner join fmatf_t_solici_extranjero extran on pro.id_pros_oper = extran.id_pros_oper /*and extran.id_persona = pro.id_persona*/ and tipo_pep = 'ACCIONISTA'  ");
		stringSqlQuery.append(" inner join cat_nacionalidades nacio_ext on extran.pais_que_asigna = nacio_ext.cve_nacionalidad  ");

		stringSqlQuery.append(" inner join  fmatf_t_tipo_residencia_extran resi on extran.id_tipo_residencia = resi.id_tipo_residencia  ");
		stringSqlQuery.append(" inner join  fmatf_t_documento_migratorio migrat on extran.id_documento_migratorio = migrat.id_documento_migratorio  ");
		stringSqlQuery.append(" )EXTRANJE on rio.id_pros_oper =  EXTRANJE.id_pros_oper and rio.id_persona =  EXTRANJE.id_persona ");
		
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pro.id_pros_oper ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina    ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor   ");
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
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
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)     ");
		stringSqlQuery.append(" )ASESOR on   rio.id_pros_oper = ASESOR.id_pros_oper  ");
		
		stringSqlQuery.append(" where rio.id_pros_oper = "+idProsOper+" ");
		
		stringSqlQuery.append(" order by rio.ID_FORMATO_UNICO_MORAL desc ");
		
		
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
		query.addEntity(SqlFormatoUnicoMorales.class);
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}


}



