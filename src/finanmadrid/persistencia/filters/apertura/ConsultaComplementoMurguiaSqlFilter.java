package finanmadrid.persistencia.filters.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComplementoMurguia;

public class ConsultaComplementoMurguiaSqlFilter extends SqlFilter {

	private Long   idProsOper;
	
	public ConsultaComplementoMurguiaSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" vw.id_pros_oper ");

		stringSqlQuery.append(" ,case when vw.TP = 1 then 'FISICA' else 'MORAL' end tipo_persona ");
		stringSqlQuery.append(" ,case when vw.TP = 1 then trunc(FISI.FECHA_NACIMIENTO) else trunc(MORA.fecha_constitutiva) end fecha_nacimiento ");
		stringSqlQuery.append(" ,case when FISI.curp is not null then  FISI.curp else MORA.curp end curp ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then (case when FISI.identidicador_pais = 155 then 'MEXICANO' else 'EXTRANJERO' end) else '' end nacionalidad ");
		stringSqlQuery.append(" ,case when FISI.identidicador_pais is not null then  FISI.identidicador_pais else NULL end Pais_Nacimiento ");

		stringSqlQuery.append(" ,case when vw.tp = 1 then FISI.CVE_PROFESION else MORA.CVE_PROFESION end profesion_id   ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then empleo.ID_ACTIVIDAD_ECO_CNBV else MORA_INFO.CVE_CLAVE_BANXICO end  giro_id ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then empleo.id_empleo_inegi else null end ocupacion_id  ");

		stringSqlQuery.append(" ,null segundoeMail ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then inf_fi.id_regimen_fiscal else inf_mo.id_regimen_fiscal end Regimen_Fiscal ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then null else MORA_INFO.id_tipo_organizacion end  Regimen_Capital ");

		stringSqlQuery.append(" ,DOCU.id_documento tipo_identificacion_id ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then FISI.numero_Identificacion else MORA.numero_Identificacion end numero_Identificacion  ");

		stringSqlQuery.append(" ,case when FISI.CVE_LUGAR_NACIMIENTO = 33 then DOMI_FISICA.ID_TIPOS_DOMICILIOS else null end Tipo_Domicilio_Extranjero ");
		stringSqlQuery.append(" ,case when FISI.CVE_LUGAR_NACIMIENTO = 33 then DOMI_FISICA.descripcion  else null end Domicilio_Extranjero ");

		stringSqlQuery.append(" ,case when FISI.CARGO_PUBLICO is not null then 'SI' else 'NO' end Trabajo_Gobierno_Asegurado ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then FISI.CARGO_PUBLICO else MORA.CARGO_PUBLICO end Descripcion_Cargo_Gobierno_Asegurado ");

		stringSqlQuery.append(" ,MORA_INFO.CVE_TIPO_BANXICO Acto_Objeto_Social  ");

		stringSqlQuery.append(" ,MORA.representante_legal apoderado_Legal ");
		stringSqlQuery.append(" ,MORA.rfc_representante_legal apoderado_Legal_RFC ");
		stringSqlQuery.append(" ,'MEXICANO' nacionalidad_Administrador  ");
		stringSqlQuery.append(" ,155 Pais_Nacimiento_Administrador  ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then null else  to_date( SUBSTR(MORA.rfc_representante_legal,9,2)||'/'||SUBSTR(MORA.rfc_representante_legal,7,2)||'/'|| SUBSTR(MORA.rfc_representante_legal,5,2)  ,'dd/mm/RRRR') end fecha_Nacimiento_Apoderado ");
		stringSqlQuery.append(" ,MORA.folio_mercantil  ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then '' else inf_mo.razon_social_corta end Razon_Social_Corta ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then inf_fi.id_uso_cfdi else inf_mo.id_uso_cfdi end Uso_CFDI ");

		stringSqlQuery.append(" ,case when vw.tp = 1 then FISI.correo else MORA.correo end correo  ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then CELULAR.telefono_celular else CELULAR_MORAL.telefono_celular_moral end telefono_celular ");
	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from vw_clientes_prospecto vw ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" vw.id_persona ");
		stringSqlQuery.append(" ,vw.ID_PROS_OPER ");
		stringSqlQuery.append(" ,prof.CURP ");
		stringSqlQuery.append(" ,catna.DESCRIPCION nacionalidad ");
		stringSqlQuery.append(" ,case when fi.actividad_Empresarial = 2 then 'FISICA' else 'FISICA_ACTIVIDAD_EMPRESARIAL' end regimen_fiscal ");
		stringSqlQuery.append(" ,fi.actividad_Empresarial regimen_fiscal_id ");
		stringSqlQuery.append(" ,prof.numero_Identificacion ");
		stringSqlQuery.append(" ,prof.CARGO_PUBLICO ");
		stringSqlQuery.append(" ,catpro.DESCRIPCION profesion ");
		stringSqlQuery.append(" ,catna.identidicador_pais ");
		stringSqlQuery.append(" ,catpro.CVE_PROFESION ");
		stringSqlQuery.append(" ,fi.FECHA_NACIMIENTO ");
		stringSqlQuery.append(" ,prof.CVE_LUGAR_NACIMIENTO ");
		stringSqlQuery.append(" ,prof.correo ");
		stringSqlQuery.append(" from vw_clientes_prospecto vw ");
		stringSqlQuery.append(" inner join fisicas fi on vw.id_persona = fi.id_persona  ");
		stringSqlQuery.append(" inner join prospecto pp on vw.id_pros_oper = pp.id_pros_oper  ");
		stringSqlQuery.append(" inner join PROSPECTOS_FISICOS prof on pp.ID_ACCESORIO = prof.ID_PROS_FISICO ");
		stringSqlQuery.append(" inner join CAT_NACIONALIDADES catna on prof.CVE_NACIONALIDAD = catna.CVE_NACIONALIDAD ");
		stringSqlQuery.append(" inner join CAT_PROFESIONES catpro on prof.cve_profesion  = catpro.CVE_PROFESION ");
		stringSqlQuery.append(" where vw.tp = 1 and pp.TIPO_ACCESORIO = 4 and pp.ID_ROL = 1 and pp.STATUS_ACTIVO = 'S' ");

		stringSqlQuery.append(" )FISI on vw.ID_PERSONA = FISI.ID_PERSONA and vw.ID_PROS_OPER = FISI.ID_PROS_OPER ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" p.id_pros_oper ");
		stringSqlQuery.append(" ,e.id_regimen_fiscal ");
		stringSqlQuery.append(" ,e.id_uso_cfdi ");
		stringSqlQuery.append(" FROM      prospecto          p            ");
		stringSqlQuery.append(" INNER JOIN empleos            e  ON  p.id_accesorio   = e.id_empleo        ");
		stringSqlQuery.append(" where  p.tipo_accesorio = 3       AND  p.id_rol   = 1    AND  p.status_activo  = 'S'   ");
		stringSqlQuery.append(" )inf_fi on vw.ID_PROS_OPER = inf_fi.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" p.id_pros_oper ");
		stringSqlQuery.append(" ,inj.id_regimen_fiscal ");
		//stringSqlQuery.append(" ,inj.id_regimen_capital ");
		stringSqlQuery.append(" ,inj.razon_social_corta ");
		stringSqlQuery.append(" ,inj.id_uso_cfdi ");
		stringSqlQuery.append(" from  prospecto p       ");
		stringSqlQuery.append(" INNER JOIN inf_juridica  inj  ON  p.id_accesorio    =  inj.id_inf_juridica            ");
		stringSqlQuery.append(" AND  p.tipo_persona =  2         AND  p.tipo_accesorio =  12    AND  p.id_rol =  1   AND  p.status_activo      = 'S'      ");
		stringSqlQuery.append(" )inf_mo on vw.ID_PROS_OPER = inf_mo.id_pros_oper ");
		stringSqlQuery.append(" left join ( ");

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" vw.id_persona ");
		stringSqlQuery.append(" ,vw.ID_PROS_OPER ");
		stringSqlQuery.append(" ,null CURP ");
		stringSqlQuery.append(" ,null nacionalidad ");
		stringSqlQuery.append(" ,'MORAL' regimen_fiscal ");
		stringSqlQuery.append(" ,3 regimen_fiscal_id ");
		stringSqlQuery.append(" ,'NA' numero_Identificacion ");
		stringSqlQuery.append(" ,'' CARGO_PUBLICO ");
		stringSqlQuery.append(" ,'' profesion ");
		stringSqlQuery.append(" ,null CVE_NACIONALIDAD ");
		stringSqlQuery.append(" ,null CVE_PROFESION ");
		stringSqlQuery.append(" ,PUBLICA.fecha_escritura_publica fecha_constitutiva ");
		stringSqlQuery.append(" ,PUBLICA.folio_mercantil ");
		stringSqlQuery.append(" ,PUBLICA.representante_legal ");
		stringSqlQuery.append(" ,PUBLICA.rfc_representante_legal ");
		stringSqlQuery.append(" ,prom.correo ");
		stringSqlQuery.append(" from vw_clientes_prospecto vw ");
		stringSqlQuery.append(" inner join morales mo on vw.id_persona = mo.id_persona  ");
		stringSqlQuery.append(" inner join prospecto pp on vw.id_pros_oper = pp.id_pros_oper ");
		stringSqlQuery.append(" inner join PROSPECTOS_MORALES prom on pp.ID_ACCESORIO = prom.ID_PROS_MORAL ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,jj.fecha_escritura_publica ");
		stringSqlQuery.append(" ,jj.representante_legal ");
		stringSqlQuery.append(" ,jj.rfc_representante_legal ");
		stringSqlQuery.append(" ,jj.folio_mercantil ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join INF_JURIDICA jj on pp.id_accesorio = jj.ID_INF_JURIDICA ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 12 and pp.status_activo = 'S' ");
		stringSqlQuery.append(" )PUBLICA on vw.id_pros_oper = PUBLICA.id_pros_oper ");
		stringSqlQuery.append(" where vw.tp = 2 and pp.TIPO_ACCESORIO = 9 and pp.ID_ROL = 1 and pp.STATUS_ACTIVO = 'S' ");

		stringSqlQuery.append(" )MORA on vw.ID_PERSONA = MORA.ID_PERSONA and vw.ID_PROS_OPER = MORA.ID_PROS_OPER ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" poo.id_pros_oper ");
		stringSqlQuery.append(" ,cba.CVE_CLAVE_BANXICO ");
		stringSqlQuery.append(" ,cba.nombre_banxico ");
		stringSqlQuery.append(" ,ggg.CVE_TIPO_BANXICO ");
		stringSqlQuery.append(" ,ggg.TIPO_BANXICO ");
		stringSqlQuery.append(" ,hhh.id_tipo_organizacion ");
		stringSqlQuery.append(" ,hhh.descripcion ");
		stringSqlQuery.append(" from PROSpecto_operaciones     poo      ");
		stringSqlQuery.append(" INNER JOIN PROSpecto                 pro  ON  poo.id_pros_oper       =  pro.id_pros_oper          ");
		stringSqlQuery.append(" LEFT JOIN inf_economica_moral       iem  ON  pro.id_accesorio       =  iem.id_iem       ");
		stringSqlQuery.append(" INNER JOIN cat_claves_banxico        cba  ON  iem.cve_clave_banxico  =  cba.cve_clave_banxico  ");
		stringSqlQuery.append(" inner join CAT_TIPOS_BANXICO ggg on cba.CVE_TIPO_BANXICO = ggg.CVE_TIPO_BANXICO ");
		stringSqlQuery.append(" inner join fmtf_t_cat_tipo_organizacion hhh on iem.id_tipo_organizacion = hhh.id_tipo_organizacion ");
		stringSqlQuery.append(" where  pro.tipo_persona =  2 AND pro.tipo_accesorio = 15 AND  pro.id_rol =  1 AND  pro.status_activo      = 'S'      ");
		stringSqlQuery.append(" )MORA_INFO on vw.ID_PROS_OPER = MORA_INFO.ID_PROS_OPER ");

		stringSqlQuery.append(" left join fmatf_t_solici_extranjero extran on vw.id_pros_oper = extran.id_pros_oper and extran.id_persona = vw.id_persona and extran.tipo_pep = 'TITULAR' ");
		stringSqlQuery.append(" left join CAT_NACIONALIDADES catna on extran.PAIS_QUE_ASIGNA = catna.CVE_NACIONALIDAD ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,docu.descripcion documento  ");
		stringSqlQuery.append(" ,docu.id_documento  ");
		stringSqlQuery.append(" ,docu.tipo_documento  ");
		stringSqlQuery.append(" from prospecto pp   ");
		stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento  ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 10 and pp.status_activo = 'S' and docu.tipo_documento = 3  ");

		stringSqlQuery.append(" )DOCU on vw.id_pros_oper = DOCU.id_pros_oper  ");
		
		
//		stringSqlQuery.append(" INNER JOIN vw_prospectos_domicilio      pdom  ON  vw.id_pros_oper            =  pdom.id_pros_oper ");
//		stringSqlQuery.append(" INNER JOIN domicilios                   dom   ON  pdom.id_domicilio          =  dom.id_domicilio ");
//		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios reside on dom.ID_TIPOS_DOMICILIOS = reside.ID_TIPOS_DOMICILIOS ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,reside.ID_TIPOS_DOMICILIOS ");
		stringSqlQuery.append(" ,reside.descripcion ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" INNER JOIN domicilios                   dom   ON  pp.id_accesorio          =  dom.id_domicilio ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios reside on dom.ID_TIPOS_DOMICILIOS = reside.ID_TIPOS_DOMICILIOS  ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_persona = 1 and pp.tipo_accesorio = 1 ");
		stringSqlQuery.append(" )DOMI_FISICA on  vw.id_pros_oper = DOMI_FISICA.id_pros_oper  ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,trim(trim(nvl(tel.lada,'')) ||trim(nvl(tel.telefono,'')) || trim(nvl(tel.extension,''))) telefono_celular ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" INNER JOIN telefonos                   tel   ON  pp.id_accesorio          =  tel.id_telefono ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 2 and tel.CVE_TIPO_TELEFONO = 3 ");
		stringSqlQuery.append(" )CELULAR on  vw.id_pros_oper = CELULAR.id_pros_oper  ");
		
	  stringSqlQuery.append("	    left join ( 	  ");
	  stringSqlQuery.append("	       select  	  ");
	  stringSqlQuery.append("	       pp.id_pros_oper 	  ");
	  stringSqlQuery.append("	       ,replace(nvl(tel.lada,'') ||''||nvl(tel.telefono,''),' ','') telefono_celular_moral 	  ");
	  stringSqlQuery.append("	       from prospecto pp 	  ");
	  stringSqlQuery.append("	       INNER JOIN telefonos                   tel   ON  pp.id_accesorio          =  tel.id_telefono 	  ");
	  stringSqlQuery.append("	       inner join(	  ");
	  stringSqlQuery.append("	         select 	  ");
	  stringSqlQuery.append("	          pp.id_pros_oper	  ");
	  stringSqlQuery.append("	         ,min(pp.id_accesorio) id_accesorio	  ");
	  stringSqlQuery.append("	         from prospecto pp 	  ");
	  stringSqlQuery.append("	         INNER JOIN telefonos                   tel   ON  pp.id_accesorio          =  tel.id_telefono 	  ");
	  stringSqlQuery.append("	         where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 2 and tel.CVE_TIPO_TELEFONO = 2 	  ");
	  stringSqlQuery.append("	         group by pp.id_pros_oper	  ");
	  stringSqlQuery.append("	       )PUENTE on pp.id_pros_oper = PUENTE.id_pros_oper and pp.id_accesorio = PUENTE.id_accesorio	  ");
	  stringSqlQuery.append("	       where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 2 and tel.CVE_TIPO_TELEFONO = 2 	  ");
	  stringSqlQuery.append("	                 )CELULAR_MORAL on  vw.id_pros_oper = CELULAR_MORAL.id_pros_oper  	  ");

		
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper    ");
		stringSqlQuery.append(" ,inegi.descripcion ocupacion   ");
		stringSqlQuery.append(" ,inegi.id_empleo_inegi ");
		stringSqlQuery.append(" ,accc.descripcion_actividad actividad ");
		stringSqlQuery.append(" ,accc.ID_ACTIVIDAD_ECO_CNBV ");
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join empleos emp on  pp.id_accesorio = emp.id_empleo   ");
		stringSqlQuery.append(" left join fmatf_t_empleo_inegi inegi on emp.id_empleo_inegi =  inegi.id_empleo_inegi    ");
		stringSqlQuery.append(" left join fmatf_t_cat_actividad_eco_cnbv accc on emp.ID_ACTIVIDAD_ECO_CNBV =  accc.ID_ACTIVIDAD_ECO_CNBV    ");

		stringSqlQuery.append(" inner join FMATF_T_CAT_CLIENTE_EMPLEADO emple on emp.id_cliente_empleado =  emple.id_cliente_empleado    ");
		stringSqlQuery.append(" left join FMATF_T_CAT_SECTOR_EMPRESA secto on emp.id_cat_sector_empresa = secto.id_cat_sector_empresa    ");
		stringSqlQuery.append(" inner join CAT_TIPOS_CONTRATO tipos on  emp.cve_contrato = tipos.cve_contrato    ");
		stringSqlQuery.append(" inner join CAT_ACTIVIDADES acti on emp.cve_actividad = acti.cve_actividad    ");
		stringSqlQuery.append(" where  pp.id_rol = 1  and pp.tipo_accesorio = 3 and pp.status_activo = 'S'   ");

		stringSqlQuery.append(" )empleo on vw.id_pros_oper = empleo.id_pros_oper  ");
		stringSqlQuery.append(" where vw.id_pros_oper in ("+idProsOper+")    ");
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
System.out.println("Query complemento:" + stringSqlQuery.toString());
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComplementoMurguia.class);
	}

}



