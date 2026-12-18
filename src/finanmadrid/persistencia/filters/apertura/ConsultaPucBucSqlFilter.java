package finanmadrid.persistencia.filters.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosPucBuc;

public class ConsultaPucBucSqlFilter extends SqlFilter {

	private Long   idProsOper;
	private String idRol;
	private Long   idPersona; 
	
	public ConsultaPucBucSqlFilter(Long idProsOper,String idRol, Long idPersona) {
		this.idProsOper = idProsOper;
		this.idRol = idRol;
		this.idPersona = idPersona;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select   ");
		
		
		if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){ 
			stringSqlQuery.append("  pro.id_pros_oper   "
					+ ",vw.id_persona ");
			stringSqlQuery.append(" ,'F'||vw.id_persona idEnAplicativo ");
			stringSqlQuery.append(" ,3 operacionRegistro ");//variable
			stringSqlQuery.append(" ,3 idAplicativo ");
			stringSqlQuery.append(" ,fi.id_puc idPUC ");//response
			stringSqlQuery.append(" ,2 bucPuc ");//variable
			stringSqlQuery.append(" ,usu_rel.id_usuario idUsuario ");
			stringSqlQuery.append(" , vw.paterno  ");
			stringSqlQuery.append(" , vw.materno  ");
			stringSqlQuery.append(" , vw.nombre  ");
			stringSqlQuery.append(" , to_char(fi.fecha_nacimiento,'dd/mm/yyyy') fchNac ");
			stringSqlQuery.append(" , prof.sexo ");
			stringSqlQuery.append(" , prof.curp ");
			stringSqlQuery.append(" , case  ");
			stringSqlQuery.append(" when civi.cve_edo_civil in(2,3) then '1' ");
			stringSqlQuery.append(" when  civi.cve_edo_civil in(1,4,5,6) then '2' ");
			stringSqlQuery.append(" when  civi.cve_edo_civil in(7) then '3'  ");
			stringSqlQuery.append(" else '1' end edoCivil ");
			stringSqlQuery.append(" , fi.rfc ");
			stringSqlQuery.append(" , case when info_econo.efirma is null then '' else info_econo.efirma end fiel ");
			stringSqlQuery.append(" , case  ");
			stringSqlQuery.append(" when civi.cve_edo_civil in(7) then '1' ");
			stringSqlQuery.append(" when  civi.cve_edo_civil in(6) then '2' ");
			stringSqlQuery.append(" else '1' end regimen ");
			stringSqlQuery.append(" ,empleo.id_empleo_inegi cveOcupacion ");
			stringSqlQuery.append(" ,157 cvePais ");
			stringSqlQuery.append(" ,DOMI_TITULAR.cve_estado cveEstado ");
			stringSqlQuery.append(" ,dades.codigo_puc paisnald ");
			stringSqlQuery.append(" ,tados.cve_estado estadonald ");
			stringSqlQuery.append(" ,case when fi.actividad_empresarial = 2 then 1 else 2 end clasificacionCte ");
			stringSqlQuery.append(" ,'' estadoextr ");
			stringSqlQuery.append(" ,DOMI_TITULAR.anios_residencia tiempoResid ");
			stringSqlQuery.append(" ,usu_rel.id_usuario usuariocrea ");
			stringSqlQuery.append(" ,to_char(pro.fecha_entrada,'dd/mm/yyyy') fchcreacion ");
			
			stringSqlQuery.append(" ,case when CONTEO_DOMI.secuencia > 1 then 2 else 1 end numDireccion ");
			
			stringSqlQuery.append(" ,1  nacional ");
			stringSqlQuery.append(" , case  ");
			stringSqlQuery.append("    when DOMI_TITULAR.id_tipos_domicilios = 1 then 1 ");
			stringSqlQuery.append("      when  DOMI_TITULAR.id_tipos_domicilios = 2 then 1 ");
			stringSqlQuery.append("         when  DOMI_TITULAR.id_tipos_domicilios = 3 then 9 ");
			stringSqlQuery.append("          when  DOMI_TITULAR.id_tipos_domicilios = 4 then 8 ");
			stringSqlQuery.append("       else 1 end  tipoDireccion ");
			stringSqlQuery.append(" , 1 swDefault ");
			
			stringSqlQuery.append(" , DOMI_TITULAR.estado estadoNormal ");//llave de 4
			stringSqlQuery.append(" , DOMI_TITULAR.ciudad delegMunicipio ");//llave de 4
			stringSqlQuery.append(" , 'COLONIA' ciudadPoblacion ");
			stringSqlQuery.append(" , DOMI_TITULAR.colonia colonia  ");//llave de 4
			stringSqlQuery.append(" , DOMI_TITULAR.cp codigoPostal ");//llave de 4
			stringSqlQuery.append(" , DOMI_TITULAR.id_asenta_cpcons_particular ");
			stringSqlQuery.append(" , DOMI_TITULAR.calle calle ");
			stringSqlQuery.append(" , case when DOMI_TITULAR.numero_int is null then '' else replace(DOMI_TITULAR.numero_int,',','') end numeroInterior ");
			stringSqlQuery.append(" , case when DOMI_TITULAR.numero_ext is null then '' else replace(DOMI_TITULAR.numero_ext,',','') end numeroExterior ");
			stringSqlQuery.append(" , 157 cvePaisDomicilio ");
			stringSqlQuery.append(" , DOMI_TITULAR.anios_residencia  arraigo ");
			stringSqlQuery.append(" , DOMI_TITULAR.meses_residencia  arraigomeses ");
			stringSqlQuery.append(" , '' visitado ");
			stringSqlQuery.append(" , DOMI_TITULAR.estado estadostr ");
			stringSqlQuery.append(" , case  ");
			stringSqlQuery.append("    when prof.CVE_VIVIENDA = 1 then 1 ");
			stringSqlQuery.append("      when  prof.CVE_VIVIENDA = 2 then 3 ");
			stringSqlQuery.append("         when  prof.CVE_VIVIENDA = 3 then 2 ");
			stringSqlQuery.append("         when  prof.CVE_VIVIENDA = 4 then 1 ");
			stringSqlQuery.append("            when  prof.CVE_VIVIENDA = 5 then 1 ");
			stringSqlQuery.append("       else 1 end  tipoinmueble ");
			stringSqlQuery.append(" , DOMI_TITULAR.id_puc_domi id_domi ");//response
			stringSqlQuery.append(" , DOMI_TITULAR.id_domicilio_titular_normal ");
			
			stringSqlQuery.append(" ,1  nacional_empl ");
			stringSqlQuery.append(" , case  ");
			stringSqlQuery.append("    when domi_empleo.id_tipos_domicilios = 1 then 1 ");
			stringSqlQuery.append("      when  domi_empleo.id_tipos_domicilios = 2 then 1 ");
			stringSqlQuery.append("         when  domi_empleo.id_tipos_domicilios = 3 then 9 ");
			stringSqlQuery.append("          when  domi_empleo.id_tipos_domicilios = 4 then 8 ");
			stringSqlQuery.append("       else 1 end  tipoDireccion_empl ");
			stringSqlQuery.append(" ,1 swDefault_empl ");
			
			stringSqlQuery.append(" ,domi_empleo.estado estado_empl ");//llave de 4
			stringSqlQuery.append(" ,domi_empleo.ciudad ciudad_empl ");//llave de 4
			stringSqlQuery.append(" , 'COLONIA' ciudadPoblacion_empl ");
			stringSqlQuery.append(" ,domi_empleo.colonia colonia_empl ");//llave de 4
			stringSqlQuery.append(" ,domi_empleo.cp cp_empl ");//llave de 4
			stringSqlQuery.append(" ,domi_empleo.id_asenta_cpcons_empleo ");
			
			stringSqlQuery.append(" ,domi_empleo.calle calle_empl ");
			stringSqlQuery.append(" ,case when domi_empleo.numero_int is null then '' else replace(domi_empleo.numero_int,',','') end numero_int_empl ");
			stringSqlQuery.append(" ,case when domi_empleo.numero_ext is null then '' else replace(domi_empleo.numero_ext,',','') end numero_ext_empl ");
			stringSqlQuery.append(" , 157 cvePaisDomicilio_empl ");
			stringSqlQuery.append(" ,domi_empleo.anios_residencia anios_residencia_empl ");
			stringSqlQuery.append(" ,domi_empleo.meses_residencia meses_residencia_empl ");
			stringSqlQuery.append(" ,'' visitado_empl ");
			stringSqlQuery.append(" , DOMI_TITULAR.estado estadostr_empl ");
			stringSqlQuery.append(" , case  ");
			stringSqlQuery.append("    when domi_empleo.id_tipos_domicilios = 1 then 1 ");
			stringSqlQuery.append("      when  domi_empleo.id_tipos_domicilios = 2 then 3 ");
			stringSqlQuery.append("         when  domi_empleo.id_tipos_domicilios = 3 then 2 ");
			stringSqlQuery.append("         when  domi_empleo.id_tipos_domicilios = 4 then 1 ");
			stringSqlQuery.append("            when  domi_empleo.id_tipos_domicilios = 5 then 1 ");
			stringSqlQuery.append("       else 1 end  tipoinmueble_empl ");
			stringSqlQuery.append(" , domi_empleo.idDomi_empl id_domi_empl ");//response
			stringSqlQuery.append(" , domi_empleo.id_domicilio_titular_empleo ");
			
			stringSqlQuery.append(" , empleo.empresa empresa ");
			stringSqlQuery.append(" , case when empleo.empleado_finan = 'SI' then 1 else 0 end encigrupo ");
			stringSqlQuery.append(" , empleo.puesto puesto ");
			stringSqlQuery.append(" , empleo.anios_laborados  antiguedad ");
			stringSqlQuery.append(" , empleo.meses_laborados antmeses ");
			stringSqlQuery.append(" , empleo.ID_ACTIVIDAD_ECO_CNBV idactvcnbv ");
			stringSqlQuery.append(" , 0 idsector ");
			stringSqlQuery.append(" , 0 idindustria ");
	
			stringSqlQuery.append(" , case when prof.correo is null then 0 else 1 end numcontacto_correo_titular ");
			stringSqlQuery.append(" , prof.correo email ");
			stringSqlQuery.append(" , 1 tipo_email ");

//			stringSqlQuery.append(" , case when TELEF_TIT.id_pros_oper is not null then 1 else 0 end num_contacto_telefono_titular ");
//			stringSqlQuery.append(" , case when TELEF_TIT.celular is not null then TELEF_TIT.celular else TELEF_TIT.casa end telefono ");
//			stringSqlQuery.append(" , case when TELEF_TIT.celular is not null then 5 else 1 end tipo_telefono ");
//			stringSqlQuery.append(" , case when TELEF_TIT.celular is not null then TELEF_TIT.celular else TELEF_TIT.casa end  extension  ");
//			stringSqlQuery.append(" , case when TELEF_TIT.celular is not null then TELEF_TIT.celular else TELEF_TIT.casa end lada ");
//	
			stringSqlQuery.append(" ,case when TELEF_TIT.id_pros_oper is not null then 1 else 0 end num_contacto_telefono_titular  ");
			stringSqlQuery.append(" ,case when TELEF_TIT.celular is not null then TELEF_TIT.celular else 'N/A' end telefono  ");
			stringSqlQuery.append(" ,5  tipo_telefono  ");
			stringSqlQuery.append(" ,case when TELEF_TIT.extension is not null then TELEF_TIT.extension else 'N/A' end extension  ");
			stringSqlQuery.append(" ,case when TELEF_TIT.lada is not null then TELEF_TIT.lada else 'N/A' end  lada  ");
			
			
			stringSqlQuery.append(" , case when fi.actividad_empresarial = 1 then 'FISICA_ACTIVIDAD_EMPRESARIAL' else 'FISICA' end tipo_solicitante  ");
	
			stringSqlQuery.append(" , case when empleo.pagina_web is null then 0 else 1 end num_contacto_pagina_titular ");
			stringSqlQuery.append(" , case when empleo.pagina_web is null then '' else  empleo.pagina_web end pagina_web ");
	
			stringSqlQuery.append(" , case when plda.p_exp_titular_si_no = 'SI' then 1 else 0 end  espep ");
			stringSqlQuery.append(" , pepepuesto.id_puesto_pep_buc idcargopep ");
			stringSqlQuery.append(" , case when extran.id_pros_oper is not null then 1 else 0 end espepextr ");
			stringSqlQuery.append(" , plda.id_parientes_pep_rel idcargopepextr ");
			stringSqlQuery.append(" , case when plda.p_exp_socio_si_no = 'SI' then 1 else 0 end tienenrelpep ");
	
			
			stringSqlQuery.append(" ,case when plda.p_exp_aval_si_no = 'SI' then 1 else 0 end secuencialrelsWeb ");
			stringSqlQuery.append(" ,plda.nombre_rels nombrerelrelsWeb ");
			stringSqlQuery.append(" ,plda.paterno_rels apaternorelrelsWeb ");
			stringSqlQuery.append(" ,plda.materno_rels apmaternorelrelsWeb ");
			stringSqlQuery.append(" ,plda.id_Puesto_pep_Rel idcargorelpeprelsWeb ");
			stringSqlQuery.append(" ,plda.id_Parientes_Pep_Rel relacionrelsWeb ");
			stringSqlQuery.append(" ,case when id_Puesto_pep_Extranjero_Rel is not null then 1 else 0 end espepextrrelsWeb ");
			stringSqlQuery.append(" ,plda.id_Puesto_pep_Extranjero_Rel idcargopepextrrelsWeb ");
			stringSqlQuery.append(" ,plda.relacion_extranjero relacionextrrelsWeb ");
			
			stringSqlQuery.append(" ,null listanegrarelsWeb ");
			stringSqlQuery.append(" ,null fchconslnegrarelsWeb ");
			stringSqlQuery.append(" ,null origenlnegrarelsWeb ");
			
			stringSqlQuery.append(" ,1 idproductoperfilTrnsac ");
			stringSqlQuery.append(" ,1 secuenciaperfilTrnsac ");
			stringSqlQuery.append(" ,vwmon.monto montoperfilTrnsac ");
			stringSqlQuery.append(" ,carro.plazo ");

			stringSqlQuery.append(" , case dpn1.id_datos_per_nivel ");
			stringSqlQuery.append(" WHEN 2 then 'FCEN' ");
			stringSqlQuery.append(" WHEN 3 then 'FNOR' ");
			stringSqlQuery.append(" WHEN 4 then 'FSUR' ");
			stringSqlQuery.append(" WHEN 5 then 'FPUE' ");
			stringSqlQuery.append(" WHEN 2775 then 'FGDL' ");
			stringSqlQuery.append(" WHEN 3189 then 'FCUN' ");
			stringSqlQuery.append(" WHEN 3142 then 'FMUL' ");
			stringSqlQuery.append(" else '' END cod_region_s ");

			stringSqlQuery.append(" ,prof.numero_Identificacion ");
			stringSqlQuery.append(" ,to_char(prof.fecha_Identificacion_Expirada,'dd/mm/yyyy') fecha_Identificacion_Expirada ");
			stringSqlQuery.append(" ,DOCU.id_documento tipo_documento ");
			stringSqlQuery.append(" ,DOCU_DOMI.id_tipo_comprobante_domicilio_titular ");
			stringSqlQuery.append(" ,DOCU.TIPO_IDENTIFICACION_DOCUMENTO_TITULAR  ");
			
			
		}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
			stringSqlQuery.append("  pro.id_pros_oper   "
					+ ",AVAL.id_persona ");
			stringSqlQuery.append(" ,'F'||AVAL.id_persona  idEnAplicativo ");
			stringSqlQuery.append(" ,null operacionRegistro ");
			stringSqlQuery.append(" ,null idAplicativo ");
			stringSqlQuery.append(" ,null idPUC ");
			stringSqlQuery.append(" ,null bucPuc ");
			stringSqlQuery.append(" ,null idUsuario ");
			stringSqlQuery.append(" ,null paterno  ");
			stringSqlQuery.append(" ,null materno  ");
			stringSqlQuery.append(" ,null nombre  ");
			stringSqlQuery.append(" ,null fchNac ");
			stringSqlQuery.append(" ,null sexo ");
			stringSqlQuery.append(" ,null curp ");
			stringSqlQuery.append(" ,null  edoCivil ");
			stringSqlQuery.append(" ,null rfc ");
			stringSqlQuery.append(" ,null fiel ");
			stringSqlQuery.append(" ,null  regimen ");
			stringSqlQuery.append(" ,null  cveOcupacion ");
			stringSqlQuery.append(" ,null  cvePais ");
			stringSqlQuery.append(" ,null  cveEstado ");
			stringSqlQuery.append(" ,null  paisnald ");
			stringSqlQuery.append(" ,null  estadonald ");
			stringSqlQuery.append(" ,null  clasificacionCte ");
			stringSqlQuery.append(" ,null  estadoextr ");
			stringSqlQuery.append(" ,null  tiempoResid ");
			stringSqlQuery.append(" ,null  usuariocrea ");
			stringSqlQuery.append(" ,null  fchcreacion ");
			stringSqlQuery.append(" ,null  numDireccion ");
			stringSqlQuery.append(" ,null  nacional ");
			stringSqlQuery.append(" ,null  tipoDireccion ");
			stringSqlQuery.append(" ,null  swDefault ");
			stringSqlQuery.append(" ,null  estadoNormal ");
			stringSqlQuery.append(" ,null  delegMunicipio ");
			stringSqlQuery.append(" ,null  ciudadPoblacion ");
			stringSqlQuery.append(" ,null  colonia  ");
			stringSqlQuery.append(" ,null  codigoPostal ");
			stringSqlQuery.append(" ,null  id_asenta_cpcons_particular ");
			stringSqlQuery.append(" ,null  calle ");
			stringSqlQuery.append(" ,null  numeroInterior ");
			stringSqlQuery.append(" ,null  numeroExterior ");
			stringSqlQuery.append(" ,null  cvePaisDomicilio ");
			stringSqlQuery.append(" ,null  arraigo ");
			stringSqlQuery.append(" ,null  arraigomeses ");
			stringSqlQuery.append(" ,null  visitado ");
			stringSqlQuery.append(" ,null  estadostr ");
			stringSqlQuery.append(" ,null  tipoinmueble ");
			stringSqlQuery.append(" ,null  id_domi ");
			stringSqlQuery.append(" ,null  nacional_empl ");
			stringSqlQuery.append(" ,null  tipoDireccion_empl ");
			stringSqlQuery.append(" ,null  swDefault_empl ");
			stringSqlQuery.append(" ,null  estado_empl ");
			stringSqlQuery.append(" ,null  ciudad_empl ");
			stringSqlQuery.append(" ,null  ciudadPoblacion_empl ");
			stringSqlQuery.append(" ,null  colonia_empl ");
			stringSqlQuery.append(" ,null  cp_empl ");
			stringSqlQuery.append(" ,null  id_asenta_cpcons_empleo ");
			stringSqlQuery.append(" ,null  calle_empl ");
			stringSqlQuery.append(" ,null  numero_int_empl ");
			stringSqlQuery.append(" ,null  numero_ext_empl ");
			stringSqlQuery.append(" ,null  cvePaisDomicilio_empl ");
			stringSqlQuery.append(" ,null  anios_residencia_empl ");
			stringSqlQuery.append(" ,null  meses_residencia_empl ");
			stringSqlQuery.append(" ,null  visitado_empl ");
			stringSqlQuery.append(" ,null  estadostr_empl ");
			stringSqlQuery.append(" ,null  tipoinmueble_empl ");
			stringSqlQuery.append(" ,null  id_domi_empl ");
			stringSqlQuery.append(" ,null  empresa ");
			stringSqlQuery.append(" ,null  encigrupo ");
			stringSqlQuery.append(" ,null  puesto ");
			stringSqlQuery.append(" ,null   antiguedad ");
			stringSqlQuery.append(" ,null  antmeses ");
			stringSqlQuery.append(" ,null  idactvcnbv ");
			stringSqlQuery.append(" ,null  idsector ");
			stringSqlQuery.append(" ,null  idindustria ");
			stringSqlQuery.append(" ,null  numcontacto ");
			stringSqlQuery.append(" ,null  email ");
			stringSqlQuery.append(" ,null  tipo_email ");
			stringSqlQuery.append(" ,null  num_contacto ");
			//stringSqlQuery.append(" ,null  ID_TELEFONO ");
			stringSqlQuery.append(" ,null  telefono ");
			stringSqlQuery.append(" ,null  tipo_telefono ");
			stringSqlQuery.append(" ,null  extension  ");
			stringSqlQuery.append(" ,null  lada ");
			stringSqlQuery.append(" ,null  tipo_solicitante  ");
			stringSqlQuery.append(" ,null  num_contacto ");
			stringSqlQuery.append(" ,null  pagina_web ");
			stringSqlQuery.append(" ,null   espep ");
			stringSqlQuery.append(" ,null  idcargopep ");
			stringSqlQuery.append(" ,null  espepextr ");
			stringSqlQuery.append(" ,null  idcargopepextr ");
			stringSqlQuery.append(" ,null  tienenrelpep ");
			stringSqlQuery.append(" ,null  secuencialrelsWeb ");
			stringSqlQuery.append(" ,null  nombrerelrelsWeb ");
			stringSqlQuery.append(" ,null  apaternorelrelsWeb ");
			stringSqlQuery.append(" ,null  apmaternorelrelsWeb ");
			stringSqlQuery.append(" ,null  idcargorelpeprelsWeb ");
			stringSqlQuery.append(" ,null  relacionrelsWeb ");
			stringSqlQuery.append(" ,null  espepextrrelsWeb ");
			stringSqlQuery.append(" ,null  idcargopepextrrelsWeb ");
			stringSqlQuery.append(" ,null  relacionextrrelsWeb ");
			stringSqlQuery.append(" ,null listanegrarelsWeb ");
			stringSqlQuery.append(" ,null fchconslnegrarelsWeb ");
			stringSqlQuery.append(" ,null origenlnegrarelsWeb ");
			stringSqlQuery.append(" ,null  idproductoperfilTrnsac ");
			stringSqlQuery.append(" ,null  secuenciaperfilTrnsac ");
			stringSqlQuery.append(" ,null  montoperfilTrnsac ");
			stringSqlQuery.append(" ,null  id_domicilio_titular_empleo ");
			stringSqlQuery.append(" ,null  id_domicilio_titular_normal ");
			stringSqlQuery.append(" ,null  numcontacto_correo_titular ");
			stringSqlQuery.append(" ,null  num_contacto_telefono_titular ");
			stringSqlQuery.append(" ,null  num_contacto_pagina_titular ");
			stringSqlQuery.append(" ,null  plazo ");
			stringSqlQuery.append(" ,null  cod_region_s ");
			
			stringSqlQuery.append(" ,null numero_Identificacion ");
			stringSqlQuery.append(" ,null fecha_Identificacion_Expirada ");
			stringSqlQuery.append(" ,null tipo_documento ");
			stringSqlQuery.append(" ,null id_tipo_comprobante_domicilio_titular ");
			stringSqlQuery.append(" ,null TIPO_IDENTIFICACION_DOCUMENTO_TITULAR  ");
			
			
		}
		
		
		if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){ 
			stringSqlQuery.append(" ,AVAL.tipoasociadoTerceros  ");
			stringSqlQuery.append(" ,AVAL.actuaxctapropiaTerceros  ");
			stringSqlQuery.append(" ,AVAL.secuencialTerceros  ");
			stringSqlQuery.append(" ,AVAL.apellPaternoTerceros  ");
			stringSqlQuery.append(" ,AVAL.apellMaternoTerceros  ");
			stringSqlQuery.append(" ,AVAL.nombreTerceros  ");
			stringSqlQuery.append(" ,AVAL.idgeneroTerceros  ");
			stringSqlQuery.append(" ,AVAL.fchnacTerceros  ");
			stringSqlQuery.append(" ,AVAL.idpaisTerceros  ");
			stringSqlQuery.append(" ,AVAL.idpaisnacionalidadTerceros  ");
			stringSqlQuery.append(" ,AVAL.idestadoTerceros  ");
			stringSqlQuery.append(" ,AVAL.rfcTerceros  ");
			stringSqlQuery.append(" ,AVAL.numidentiffiscalTerceros  ");
			stringSqlQuery.append(" ,AVAL.curpTerceros  ");
			stringSqlQuery.append(" ,AVAL.fielTerceros  ");
			stringSqlQuery.append(" ,AVAL.idocupacionTerceros  ");
			stringSqlQuery.append(" ,AVAL.cveActividadCnbvTerceros  ");
			stringSqlQuery.append(" ,AVAL.numpasaporteTerceros  ");
			stringSqlQuery.append(" ,AVAL.numdocmigratorioTerceros  ");
			stringSqlQuery.append(" ,AVAL.residenciaenelpaisTerceros  ");
			stringSqlQuery.append(" ,AVAL.residenciapermtemporalTerceros  ");
			stringSqlQuery.append(" ,AVAL.aniosresidenpaisTerceros  ");
			stringSqlQuery.append(" ,AVAL.estadoextrTerceros  ");
			stringSqlQuery.append(" ,AVAL.listanegraTerceros  ");
			stringSqlQuery.append(" ,AVAL.fchconslnegraTerceros  ");
			stringSqlQuery.append(" ,AVAL.origenlnegraTerceros  ");
			stringSqlQuery.append(" ,AVAL.idNacExtTerceros  ");
			stringSqlQuery.append(" ,AVAL.idparentescoTerceros  ");
			stringSqlQuery.append(" ,AVAL.porcentajeTerceros ");
			stringSqlQuery.append(" ,AVAL.tipopersonaTerceros  ");
			stringSqlQuery.append(" ,AVAL.tiposociedadTerceros  ");
			stringSqlQuery.append(" ,AVAL.consideraproveedorTerceros  ");
			stringSqlQuery.append(" ,AVAL.id_Terceros ");
			stringSqlQuery.append(" ,AVAL.numDireccionTerceros  ");
			stringSqlQuery.append(" ,AVAL.nacionalTerceros  ");
			stringSqlQuery.append(" ,AVAL.tipoDireccionTerceros  ");
			stringSqlQuery.append(" ,AVAL.swDefaultTerceros  ");
			stringSqlQuery.append(" ,AVAL.estadoTerceros  ");
			stringSqlQuery.append(" ,AVAL.delegMunicipioTerceros  ");
			stringSqlQuery.append(" ,AVAL.ciudadPoblacionTerceros  ");
			stringSqlQuery.append(" ,AVAL.coloniaTerceros  ");
			stringSqlQuery.append(" ,AVAL.codigoPostalTerceros  ");
			stringSqlQuery.append(" ,AVAL.calleTerceros  ");
			stringSqlQuery.append(" ,AVAL.numeroInteriorTerceros  ");
			stringSqlQuery.append(" ,AVAL.numeroExteriorTerceros  ");
			stringSqlQuery.append(" ,AVAL.cvePaisTerceros  ");
			stringSqlQuery.append(" ,AVAL.arraigoTerceros  ");
			stringSqlQuery.append(" ,AVAL.arraigomesesTerceros  ");
			stringSqlQuery.append(" ,AVAL.visitadoTerceros  ");
			stringSqlQuery.append(" ,AVAL.estadostrTerceros  ");
			stringSqlQuery.append(" ,AVAL.tipoinmuebleTerceros  ");
			stringSqlQuery.append(" ,AVAL.id_Terceros_domi ");
			stringSqlQuery.append(" ,AVAL.numcontacto_Telefonos_Terceros  ");
			stringSqlQuery.append(" ,AVAL.telefonoTerceros  ");
			stringSqlQuery.append(" ,AVAL.tipotelefonoTerceros  ");
			stringSqlQuery.append(" ,AVAL.extensionTerceros  ");
			stringSqlQuery.append(" ,AVAL.ladaTerceros  ");
			stringSqlQuery.append(" ,AVAL.emailTerceros  ");
			stringSqlQuery.append(" ,AVAL.tipoemailTerceros  ");
			stringSqlQuery.append(" ,AVAL.id_asenta_cpcons_aval ");
			stringSqlQuery.append(" ,AVAL.id_domicilio_aval_normal ");
			stringSqlQuery.append(" ,AVAL.id_tipo_comprobante_domicilio_aval1 ");
			stringSqlQuery.append(" ,AVAL.TIPO_IDENTIFICACION_DOCUMENTO_AVAL ");
		}else if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){ 
			stringSqlQuery.append(" ,null tipoasociadoTerceros  ");
			stringSqlQuery.append(" ,null actuaxctapropiaTerceros  ");
			stringSqlQuery.append(" ,null secuencialTerceros  ");
			stringSqlQuery.append(" ,null apellPaternoTerceros  ");
			stringSqlQuery.append(" ,null apellMaternoTerceros  ");
			stringSqlQuery.append(" ,null nombreTerceros  ");
			stringSqlQuery.append(" ,null idgeneroTerceros  ");
			stringSqlQuery.append(" ,null fchnacTerceros  ");
			stringSqlQuery.append(" ,null idpaisTerceros  ");
			stringSqlQuery.append(" ,null idpaisnacionalidadTerceros  ");
			stringSqlQuery.append(" ,null idestadoTerceros  ");
			stringSqlQuery.append(" ,null rfcTerceros  ");
			stringSqlQuery.append(" ,null numidentiffiscalTerceros  ");
			stringSqlQuery.append(" ,null curpTerceros  ");
			stringSqlQuery.append(" ,'' fielTerceros  ");
			stringSqlQuery.append(" ,null idocupacionTerceros  ");
			stringSqlQuery.append(" ,null cveActividadCnbvTerceros  ");
			stringSqlQuery.append(" ,null numpasaporteTerceros  ");
			stringSqlQuery.append(" ,null numdocmigratorioTerceros  ");
			stringSqlQuery.append(" ,null residenciaenelpaisTerceros  ");
			stringSqlQuery.append(" ,null residenciapermtemporalTerceros  ");
			stringSqlQuery.append(" ,null aniosresidenpaisTerceros  ");
			stringSqlQuery.append(" ,null estadoextrTerceros  ");
			stringSqlQuery.append(" ,null listanegraTerceros  ");
			stringSqlQuery.append(" ,null fchconslnegraTerceros  ");
			stringSqlQuery.append(" ,null origenlnegraTerceros  ");
			stringSqlQuery.append(" ,null idNacExtTerceros  ");
			stringSqlQuery.append(" ,null idparentescoTerceros  ");
			stringSqlQuery.append(" ,null porcentajeTerceros ");
			stringSqlQuery.append(" ,null tipopersonaTerceros  ");
			stringSqlQuery.append(" ,null tiposociedadTerceros  ");
			stringSqlQuery.append(" ,null consideraproveedorTerceros  ");
			stringSqlQuery.append(" ,null id_Terceros ");
			stringSqlQuery.append(" ,null numDireccionTerceros  ");
			stringSqlQuery.append(" ,null nacionalTerceros  ");
			stringSqlQuery.append(" ,null tipoDireccionTerceros  ");
			stringSqlQuery.append(" ,null swDefaultTerceros  ");
			stringSqlQuery.append(" ,null estadoTerceros  ");
			stringSqlQuery.append(" ,null delegMunicipioTerceros  ");
			stringSqlQuery.append(" ,null ciudadPoblacionTerceros  ");
			stringSqlQuery.append(" ,null coloniaTerceros  ");
			stringSqlQuery.append(" ,null codigoPostalTerceros  ");
			stringSqlQuery.append(" ,null calleTerceros  ");
			stringSqlQuery.append(" ,null numeroInteriorTerceros  ");
			stringSqlQuery.append(" ,null numeroExteriorTerceros  ");
			stringSqlQuery.append(" ,null cvePaisTerceros  ");
			stringSqlQuery.append(" ,null arraigoTerceros  ");
			stringSqlQuery.append(" ,null arraigomesesTerceros  ");
			stringSqlQuery.append(" ,null visitadoTerceros  ");
			stringSqlQuery.append(" ,null estadostrTerceros  ");
			stringSqlQuery.append(" ,null tipoinmuebleTerceros  ");
			stringSqlQuery.append(" ,null id_Terceros_domi ");
			stringSqlQuery.append(" ,null numcontacto_Telefonos_Terceros  ");
			stringSqlQuery.append(" ,null telefonoTerceros  ");
			stringSqlQuery.append(" ,null tipotelefonoTerceros  ");
			stringSqlQuery.append(" ,null extensionTerceros  ");
			stringSqlQuery.append(" ,null ladaTerceros  ");
			stringSqlQuery.append(" ,null emailTerceros  ");
			stringSqlQuery.append(" ,null tipoemailTerceros  ");
			stringSqlQuery.append(" ,null id_asenta_cpcons_aval ");
			stringSqlQuery.append(" ,null id_domicilio_aval_normal ");
			stringSqlQuery.append(" ,null id_tipo_comprobante_domicilio_aval1 ");
			stringSqlQuery.append(" ,null TIPO_IDENTIFICACION_DOCUMENTO_AVAL ");
		}
		
		
		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		

		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO vwmon on pro.id_pros_oper = vwmon.id_pros_oper  ");
		stringSqlQuery.append(" inner join REL_USUARIO_NIVEL usu_rel on pro.id_datos_per_nivel = usu_rel.id_datos_per_nivel   ");
		stringSqlQuery.append(" left join operaciones oo on pro.id_pros_oper = oo.id_pros_oper   ");
		
		if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
			stringSqlQuery.append(" inner join vw_clientes_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER  ");
		}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
			stringSqlQuery.append(" inner join vw_avales_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER   ");
		}
		
		
		
		
		if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)) {
			
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,docu.descripcion documento   ");
		stringSqlQuery.append(" ,case when docu.id_documento in(1,4,343,344,345,346,347,348) then 26 else 49 end id_documento   ");
		stringSqlQuery.append(" ,docu.id_documento TIPO_IDENTIFICACION_DOCUMENTO_TITULAR  ");
		
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento   ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 10 and pp.status_activo = 'S' and docu.tipo_documento = 3   ");
		stringSqlQuery.append(" )DOCU on pro.id_pros_oper = DOCU.id_pros_oper  ");	
		
		
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,docu.descripcion documento   ");
		stringSqlQuery.append(" ,case  ");
		stringSqlQuery.append("  when docu.id_documento = 700 then 1 ");
		stringSqlQuery.append("  when docu.id_documento = 701 then 2 ");
		stringSqlQuery.append("  when docu.id_documento = 702 then 3 ");
		stringSqlQuery.append("  when docu.id_documento = 703 then 4 ");
		stringSqlQuery.append("  when docu.id_documento = 704 then 5 ");
		stringSqlQuery.append("  when docu.id_documento = 705 then 6 ");
		stringSqlQuery.append("  end id_tipo_comprobante_domicilio_titular   ");
		stringSqlQuery.append(" from prospecto pp    ");
		stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento   ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 10 and pp.status_activo = 'S' and docu.tipo_documento = 2   ");
		stringSqlQuery.append(" )DOCU_DOMI on pro.id_pros_oper = DOCU_DOMI.id_pros_oper  ");	
		
		
			
		stringSqlQuery.append("  left join(  ");
		stringSqlQuery.append("  select count(*) secuencia, pp.id_pros_oper   ");
		stringSqlQuery.append("  from prospecto pp  ");
		stringSqlQuery.append("  where pp.id_rol in(6,1) and pp.tipo_accesorio in(1) and pp.status_activo = 'S'  ");
		stringSqlQuery.append("  group by pp.id_pros_oper  ");
		stringSqlQuery.append("  )CONTEO_DOMI on pro.id_pros_oper = CONTEO_DOMI.id_pros_oper  ");
			
			
				stringSqlQuery.append(" left join fmatf_t_peps pepe on pro.id_pros_oper = pepe.id_pros_oper ");
				stringSqlQuery.append(" left join fmatf_t_puesto_pep_buc pepepuesto on pepe.id_puesto_pep_buc = pepepuesto.id_puesto_pep_buc ");
				
				stringSqlQuery.append(" inner join prospecto pp on pro.id_pros_oper = pp.id_pros_oper   ");
				
				
				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
				
					stringSqlQuery.append(" and pp.id_rol = 1 and pp.tipo_accesorio = 4 and pp.status_activo = 'S' /*and pp.id_persona =182984*/ and  pp.id_persona = vw.id_persona ");
				}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
					stringSqlQuery.append(" and pp.id_rol = 2 and pp.tipo_accesorio = 4 and pp.status_activo = 'S' /*and pp.id_persona =182984*/ and  pp.id_persona = vw.id_persona ");
				}
				 
				stringSqlQuery.append(" left join fmatf_t_solici_extranjero extran on pro.id_pros_oper = extran.id_pros_oper and extran.id_persona = pp.id_persona and extran.tipo_pep = 'TITULAR'  ");
				stringSqlQuery.append(" left join fmatf_t_solici_extranjero extran2 on pro.id_pros_oper = extran2.id_pros_oper and extran.id_persona = pp.id_persona and extran2.tipo_pep = 'PEP'  ");
				stringSqlQuery.append(" left join fmatf_t_solici_extranjero extran3 on pro.id_pros_oper = extran3.id_pros_oper and extran.id_persona is null and extran2.tipo_pep = 'TERCERO'  ");
				
				
				stringSqlQuery.append(" left join fmatf_t_proveedor_recursos provee on pro.id_pros_oper = provee.id_pros_oper  ");
				stringSqlQuery.append(" left join cat_estados estapro on provee.cve_estado = estapro.cve_estado  ");
		
				stringSqlQuery.append(" left join cat_nacionalidades nacio_ext on extran.pais_que_asigna = nacio_ext.cve_nacionalidad  ");
		
				stringSqlQuery.append(" left join  fmatf_t_tipo_residencia_extran resi on extran.id_tipo_residencia = resi.id_tipo_residencia  ");
				stringSqlQuery.append(" left join  fmatf_t_documento_migratorio migrat on extran.id_documento_migratorio = migrat.id_documento_migratorio  ");
		
				stringSqlQuery.append(" inner join fisicas fi on pp.id_persona = fi.id_persona    ");
				stringSqlQuery.append(" inner join prospectos_fisicos prof on pp.id_accesorio = prof.id_pros_fisico  ");
				stringSqlQuery.append(" inner join cat_nacionalidades dades on prof.cve_nacionalidad = dades.cve_nacionalidad  ");
		
				stringSqlQuery.append(" inner join cat_estados tados on prof.cve_lugar_nacimiento = tados.cve_estado  ");
				stringSqlQuery.append(" inner join CAT_ESTADOS_CIVIL civi on prof.cve_edo_civil = civi.cve_edo_civil  ");
		
				
//				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
//					stringSqlQuery.append(" inner join vw_clientes_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER  and vw.id_persona = "+idPersona+" ");
//				}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
//					stringSqlQuery.append(" inner join vw_avales_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER  and vw.id_persona = "+idPersona+" ");
//				}
				 
				stringSqlQuery.append(" inner join(  ");
				stringSqlQuery.append(" select   ");
				stringSqlQuery.append(" pp.id_pros_oper  ");
				stringSqlQuery.append(" ,calle.descripcion tipo_calle  ");
				stringSqlQuery.append(" ,domi.calle  ");
				stringSqlQuery.append(" ,case when domi.numero_ext is null then '' else replace(domi.numero_ext,',','') end numero_ext ");
				stringSqlQuery.append(" ,case when domi.numero_int is null then '' else replace(domi.numero_int,',','') end numero_int ");
				stringSqlQuery.append(" ,case when cc.ID_ASENTA_CPCONS is null then (CASE WHEN cc.asenta IS NOT NULL THEN cc.asenta ELSE domi.colonia END) else cc.ID_ASENTA_CPCONS end colonia ");//llave de 4
				stringSqlQuery.append(" ,ciu.municipio_cnbv ciudad  ");//llave de 4
				stringSqlQuery.append(" ,case when length(esta.cve_estado)= 1 then  '0'||esta.cve_estado else ''||esta.cve_estado end estado  ");//llave de 4
				stringSqlQuery.append(" ,catdo.descripcion tipo_domicilio  ");
				stringSqlQuery.append(" ,domi.meses_residencia  ");
				stringSqlQuery.append(" ,domi.anios_residencia  ");
				stringSqlQuery.append(" ,cc.cp  ");//llave de 4
				stringSqlQuery.append(" ,pp.id_persona id_persona_domi_titular  ");
		
				stringSqlQuery.append(" ,domi.cve_tipo_calle  ");
				stringSqlQuery.append(" ,domi.cve_ciudad  ");
				stringSqlQuery.append(" ,domi.cve_estado  ");
				stringSqlQuery.append(" ,domi.id_tipos_domicilios  ");
				stringSqlQuery.append(" ,domi.id_puc_domi  ");
				stringSqlQuery.append(" ,cc.id_asenta_cpcons id_asenta_cpcons_particular ");
				stringSqlQuery.append(" ,domi.id_domicilio id_domicilio_titular_normal ");
				
				stringSqlQuery.append(" from prospecto pp   ");
				stringSqlQuery.append(" inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio  ");
				stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios  ");
				stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle  ");
				stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad   ");
				stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado  ");
				stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)  ");
				
				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 1 and pp.status_activo = 'S'  ");
				}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 2 and pp.tipo_accesorio = 1 and pp.status_activo = 'S' ");
				}
		
				stringSqlQuery.append(" )DOMI_TITULAR on pro.id_pros_oper = DOMI_TITULAR.id_pros_oper and vw.id_persona = DOMI_TITULAR.id_persona_domi_titular  ");
		
//				stringSqlQuery.append(" inner join( ");
//				stringSqlQuery.append(" select   ");
//				stringSqlQuery.append(" op.id_pros_oper   ");
//				stringSqlQuery.append(" , p.id_rol  ");
//				stringSqlQuery.append(" , p.id_persona      ");
//				stringSqlQuery.append(" , max(case when p.id_rol = 1 then 'TITULAR' when p.id_rol = 2 then 'AVAL' else '' end) PARENTESCO      ");
//				stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 3 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) celular      ");
//				stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 1 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) casa      ");
//				stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 2 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) oficina      ");
//				stringSqlQuery.append(" from prospecto p      ");
//				stringSqlQuery.append(" inner join prospecto_operaciones op on p.id_pros_oper = op.id_pros_oper      ");
//				stringSqlQuery.append(" left join telefonos t on p.id_accesorio = t.id_telefono                        ");
//				stringSqlQuery.append(" where p.tipo_accesorio = 2 and p.id_rol in (1) and p.status_activo = 'S' ");
//				stringSqlQuery.append(" group by op.id_pros_oper,p.id_rol, p.id_persona ");
//				stringSqlQuery.append(" )TELEF_TIT on pro.id_pros_oper = TELEF_TIT.id_pros_oper  and  vw.id_persona =  TELEF_TIT.id_persona ");
		
				stringSqlQuery.append(" inner join ( ");
				stringSqlQuery.append(" select t.ID_TELEFONO  ");
				stringSqlQuery.append(" , nvl(t.CVE_TIPO_TELEFONO,1) CVE_TIPO_TELEFONO  ");
				stringSqlQuery.append(" , t.LADA   ");
				stringSqlQuery.append(" , t.TELEFONO celular ");
				stringSqlQuery.append(" , t.EXTENSION  ");
				stringSqlQuery.append(" , p.id_pros_oper  ");
				stringSqlQuery.append(" , p.id_persona   ");
				stringSqlQuery.append(" from telefonos t  ");
				stringSqlQuery.append(" inner join prospecto p on t.id_telefono = p.id_accesorio and p.tipo_accesorio = 2 and p.id_rol = 1  and p.status_activo = 'S'   ");
				stringSqlQuery.append(" where t.CVE_TIPO_TELEFONO = 3  ");
				stringSqlQuery.append(" )TELEF_TIT on pro.id_pros_oper = TELEF_TIT.id_pros_oper  and  vw.id_persona =  TELEF_TIT.id_persona ");
				
				
				stringSqlQuery.append(" left join(  ");
				stringSqlQuery.append(" select   ");
				stringSqlQuery.append(" pp.id_pros_oper   ");
				stringSqlQuery.append(" ,emple.descripcion empleado_finan  ");
				stringSqlQuery.append(" ,secto.descripcion sector  ");
				stringSqlQuery.append(" ,tipos.descripcion tipo_contrato  ");
				stringSqlQuery.append(" ,acti.descripcion  actividad  ");
				stringSqlQuery.append(" ,emp.puesto  ");
				stringSqlQuery.append(" ,emp.giro  ");
				stringSqlQuery.append(" ,case when emp.anios_laborados is null then 0 else emp.anios_laborados end anios_laborados ");
				stringSqlQuery.append(" ,case when emp.meses_laborados is null then 0 else emp.meses_laborados end meses_laborados ");
				stringSqlQuery.append(" ,emp.nombre_jefe_inmediato  ");
				stringSqlQuery.append(" ,pp.id_accesorio id_accesorio_empleo  ");
				stringSqlQuery.append(" ,emp.email  ");
				stringSqlQuery.append(" ,case when emp.pagina_web is null then '' else emp.pagina_web end pagina_web ");
				stringSqlQuery.append(" ,pp.id_persona id_persona_empleo  ");
				stringSqlQuery.append(" ,emp.nombre empresa  ");
				stringSqlQuery.append(" ,tipos.descripcion tipo_empleo  ");
				stringSqlQuery.append(" ,inegi.id_empleo_inegi  ");
				stringSqlQuery.append(" ,accc.ID_ACTIVIDAD_ECO_CNBV  ");
				
				stringSqlQuery.append(" from prospecto pp   ");
				stringSqlQuery.append(" inner join empleos emp on  pp.id_accesorio = emp.id_empleo  ");
				
				stringSqlQuery.append(" left join fmatf_t_empleo_inegi inegi on emp.id_empleo_inegi =  inegi.id_empleo_inegi   ");
				stringSqlQuery.append(" left join fmatf_t_cat_actividad_eco_cnbv accc on emp.ID_ACTIVIDAD_ECO_CNBV =  accc.ID_ACTIVIDAD_ECO_CNBV   ");
				
				stringSqlQuery.append(" inner join FMATF_T_CAT_CLIENTE_EMPLEADO emple on emp.id_cliente_empleado =  emple.id_cliente_empleado   ");
				stringSqlQuery.append(" left join FMATF_T_CAT_SECTOR_EMPRESA secto on emp.id_cat_sector_empresa = secto.id_cat_sector_empresa   ");
				stringSqlQuery.append(" inner join CAT_TIPOS_CONTRATO tipos on  emp.cve_contrato = tipos.cve_contrato   ");
				stringSqlQuery.append(" inner join CAT_ACTIVIDADES acti on emp.cve_actividad = acti.cve_actividad   ");
				 
				 
				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
					stringSqlQuery.append(" where  pp.id_rol = 1  and pp.tipo_accesorio = 3 and pp.status_activo = 'S'  ");
				}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
					stringSqlQuery.append(" where  pp.id_rol = 2  and pp.tipo_accesorio = 3 and pp.status_activo = 'S'  ");
				}
		
				
				stringSqlQuery.append(" )empleo  on pro.id_pros_oper = empleo.id_pros_oper and vw.id_persona = id_persona_empleo  ");
		
		
				stringSqlQuery.append(" left join (  ");
				stringSqlQuery.append(" select   ");
				stringSqlQuery.append(" pp.id_pros_oper  ");
				stringSqlQuery.append(" ,pp.id_persona id_persona_empleo  ");
				stringSqlQuery.append(" ,calle.descripcion tipo_calle  ");
				stringSqlQuery.append(" ,domi.calle  ");
				stringSqlQuery.append(" ,case when domi.numero_ext is null then '' else replace(domi.numero_ext,',','') end numero_ext  ");
				stringSqlQuery.append(" ,case when domi.numero_int is null then '' else replace(domi.numero_int,',','') end numero_int ");
				stringSqlQuery.append(" ,case when cc.ID_ASENTA_CPCONS is null then (CASE WHEN cc.asenta IS NOT NULL THEN cc.asenta ELSE domi.colonia END) else cc.ID_ASENTA_CPCONS end colonia ");//llave de 4
				stringSqlQuery.append(" ,ciu.municipio_cnbv ciudad  ");//llave de 4
				stringSqlQuery.append(" ,case when length(esta.cve_estado)= 1 then  '0'||esta.cve_estado else ''||esta.cve_estado end estado  ");//llave de 4
				stringSqlQuery.append(" ,catdo.descripcion tipo_domicilio  ");
				stringSqlQuery.append(" ,case when domi.meses_residencia is null then 0 else domi.meses_residencia end meses_residencia  ");
				stringSqlQuery.append(" ,case when domi.anios_residencia is null then 0 else domi.anios_residencia end anios_residencia  ");
				stringSqlQuery.append(" ,cc.cp  ");//llave de 4
				stringSqlQuery.append(" ,domi.id_tipos_domicilios  ");
				stringSqlQuery.append(" ,esta.cve_estado  ");
				stringSqlQuery.append(" ,ciu.cve_ciudad  ");
				stringSqlQuery.append(" ,domi.id_puc_domi idDomi_empl ");
				stringSqlQuery.append(" ,cc.id_asenta_cpcons id_asenta_cpcons_empleo ");
				stringSqlQuery.append(" ,domi.id_domicilio id_domicilio_titular_empleo ");
				
				stringSqlQuery.append(" from prospecto pp   ");
				stringSqlQuery.append(" inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio  ");
				stringSqlQuery.append(" left join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios  ");
				stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle  ");
				stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad   ");
				stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado  ");
				stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)  ");
				 
				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 6 and pp.tipo_accesorio = 1 and pp.status_activo = 'S'  ");
				}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 6 and pp.tipo_accesorio = 1 and pp.status_activo = 'S'  ");
				}
				stringSqlQuery.append(" )domi_empleo on pro.id_pros_oper = domi_empleo.id_pros_oper and empleo.id_accesorio_empleo = domi_empleo.id_persona_empleo  ");
				 
				 
				stringSqlQuery.append(" left join(  ");
				stringSqlQuery.append(" select   ");
				stringSqlQuery.append(" pp.id_pros_oper  ");
				stringSqlQuery.append(" ,info.egreso_bien_raiz  ");
				stringSqlQuery.append(" ,info.egreso_fijo  ");
				stringSqlQuery.append(" ,info.ingreso_fijo  ");
				stringSqlQuery.append(" ,info.ingreso_bien_raiz  ");
				stringSqlQuery.append(" ,info.otro_ingreso  ");
				stringSqlQuery.append(" ,info.ingreso_otro_concepto  ");
				stringSqlQuery.append(" ,info.ingreso_bien_raiz_concepto  ");
				stringSqlQuery.append(" ,info.patrimonio  ");
				stringSqlQuery.append(" ,info.patrimonio_concepto  ");
				stringSqlQuery.append(" ,info.vehiculo_sn  ");
				stringSqlQuery.append(" ,info.id_origen_recursos  ");
				stringSqlQuery.append(" ,info.detalle_origen_otros  ");
				stringSqlQuery.append(" ,info.ingreso_bruto  ");
				stringSqlQuery.append(" ,info.efirma  ");
				stringSqlQuery.append(" ,pp.id_persona id_persona_inf_eco  ");
				 
				stringSqlQuery.append(" from prospecto pp  ");
				stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief  ");
				 
				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 1 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
				}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 2 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
				}
				
				
				stringSqlQuery.append(" )info_econo on pro.id_pros_oper = info_econo.id_pros_oper and vw.id_persona = info_econo.id_persona_inf_eco  ");
				stringSqlQuery.append(" left join(  ");
				stringSqlQuery.append(" select   ");
				stringSqlQuery.append(" vw.ID_PROS_OPER  ");
				stringSqlQuery.append(" ,cpp.nombre nombre_proveedor  ");
				stringSqlQuery.append(" ,camo.descripcion modelo  ");
				stringSqlQuery.append(" ,cam.descripcion marca  ");
				stringSqlQuery.append(" ,camo.anio  ");
				stringSqlQuery.append(" ,ve.usado  ");
				stringSqlQuery.append(" ,c.vendedor  ");
				stringSqlQuery.append(" ,c.valor_vehiculo  ");
				stringSqlQuery.append(" ,c.enganche  ");
				stringSqlQuery.append(" ,financ.monto ,c.plazo  ");
				stringSqlQuery.append(" ,ta.nombre tarifa  ");
				stringSqlQuery.append(" ,c.id_cotizacion  ");
				stringSqlQuery.append(" ,c.mensualidad  ");
				stringSqlQuery.append(" ,c.num_cuenta  ");
				stringSqlQuery.append(" ,cat.nombre proveedor  ");
				  
				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
					stringSqlQuery.append(" from vw_clientes_prospecto vw  ");
				}else{
					stringSqlQuery.append(" from vw_clientes_prospecto vw  ");
				}
				
				stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO financ on vw.ID_PROS_OPER = financ.id_pros_oper  ");
				stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on vw.ID_PROS_OPER = vpvc.id_pros_oper    ");
				stringSqlQuery.append(" left join REL_PAGO_PROVEEDOR rel on vpvc.id_cotizacion = rel.id_cotizacion and rel.id_opcion_accesorio = 1    ");
				stringSqlQuery.append(" left join cat_proveedores cat on rel.id_proveedor = cat.id_proveedor    ");
				  
				stringSqlQuery.append(" left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion    ");
				 
				stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion    ");
				stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa    ");
				 
				stringSqlQuery.append(" left join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo    ");
				stringSqlQuery.append(" left join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio    ");
				stringSqlQuery.append(" left join cat_marcas cam on ve.cve_marca = cam.cve_marca    ");
				stringSqlQuery.append(" left join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo    ");
				stringSqlQuery.append(" left join prospecto_operaciones po on vw.id_pros_oper = po.id_pros_oper    ");
				stringSqlQuery.append(" left join vw_prospecto_proveedor vpp on vw.id_pros_oper = vpp.id_pros_oper    ");
				stringSqlQuery.append(" left join cat_proveedores cpp on vpp.id_proveedor = cpp.id_proveedor    ");
				stringSqlQuery.append(" where vpp.id_opcion_accesorio = 1  ");
				stringSqlQuery.append(" )carro on pro.id_pros_oper = carro.id_pros_oper  ");
				  
				stringSqlQuery.append(" left join (  ");
				stringSqlQuery.append(" select    ");
				stringSqlQuery.append(" pp.id_pros_oper   ");
				stringSqlQuery.append(" ,info.egreso_bien_raiz   ");
				stringSqlQuery.append(" ,info.egreso_fijo   ");
				stringSqlQuery.append(" ,info.ingreso_fijo   ");
				stringSqlQuery.append(" ,info.ingreso_bien_raiz   ");
				stringSqlQuery.append(" ,info.otro_ingreso   ");
				stringSqlQuery.append(" ,info.ingreso_otro_concepto   ");
				stringSqlQuery.append(" ,info.ingreso_bien_raiz_concepto   ");
				stringSqlQuery.append(" ,info.patrimonio   ");
				stringSqlQuery.append(" ,info.patrimonio_concepto   ");
				stringSqlQuery.append(" ,info.vehiculo_sn   ");
				stringSqlQuery.append(" ,info.id_origen_recursos   ");
				stringSqlQuery.append(" ,info.detalle_origen_otros   ");
				stringSqlQuery.append(" ,info.ingreso_bruto   ");
				stringSqlQuery.append(" ,pp.id_persona id_persona_info_econo    ");
				  
				stringSqlQuery.append(" from prospecto pp   ");
				stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief   ");
				 
				if(AperturaConstantes.Rol.TITULAR.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 1 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
				}else if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)){
					stringSqlQuery.append(" where pp.id_rol = 2 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'  ");
				}
				
				stringSqlQuery.append(" )INFO_ECONO on pro.id_pros_oper = INFO_ECONO.id_pros_oper   and vw.id_persona = INFO_ECONO.id_persona_info_econo  ");
				  
				stringSqlQuery.append(" left join fmatf_t_pld_apertura plda on pro.id_pros_oper = plda.id_pros_oper  ");
				stringSqlQuery.append(" left join FMATF_T_CAT_PLD_ORIGEN_RECURSO dd on plda.id_origen_recursos = dd.id_origen_recursos  ");
		}  
		////////////////////////////////////////////////AVALES
		if(AperturaConstantes.Rol.AVAL.getId().equals(idRol)) {
				stringSqlQuery.append(" inner join(  ");
				stringSqlQuery.append(" select ");
				stringSqlQuery.append("  pro.id_pros_oper "
						+ ",vw.id_persona ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 'AVAL' else null end tipoasociadoTerceros  ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end actuaxctapropiaTerceros  ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end secuencialTerceros  ");
				stringSqlQuery.append(" ,vw.paterno apellPaternoTerceros  ");
				stringSqlQuery.append(" ,vw.materno apellMaternoTerceros  ");
				stringSqlQuery.append(" ,vw.nombre nombreTerceros  ");
				stringSqlQuery.append(" ,case when prof.sexo = 'M' then 1 else 2 end idgeneroTerceros  ");
				stringSqlQuery.append(" ,to_char(fi.fecha_nacimiento,'dd/mm/yyyy') fchnacTerceros  ");
				stringSqlQuery.append(" ,157 idpaisTerceros  ");
				stringSqlQuery.append(" ,dades.codigo_puc idpaisnacionalidadTerceros  ");
				stringSqlQuery.append(" ,tados.cve_estado idestadoTerceros  ");
				stringSqlQuery.append(" ,fi.rfc rfcTerceros  ");
				stringSqlQuery.append(" ,null numidentiffiscalTerceros  ");
				stringSqlQuery.append(" ,prof.curp curpTerceros  ");
				stringSqlQuery.append(" ,case when info_econo.efirma is null then '' else info_econo.efirma end fielTerceros  ");
				stringSqlQuery.append(" ,empleo.id_empleo_inegi idocupacionTerceros  ");
				stringSqlQuery.append(" ,empleo.ID_ACTIVIDAD_ECO_CNBV cveActividadCnbvTerceros  ");
		
				stringSqlQuery.append(" ,extran.num_pasaporte numpasaporteTerceros  ");
				stringSqlQuery.append(" ,extran.numero_docum_migratorio numdocmigratorioTerceros  ");
				stringSqlQuery.append(" ,case when extran.residencia_en_pais = 'SI' then 1 else 0 end residenciaenelpaisTerceros  ");
				stringSqlQuery.append(" ,case when extran.residencia_en_pais != 'SI' then 1 else 0 end residenciapermtemporalTerceros  ");
				stringSqlQuery.append(" ,extran.anios_residencia aniosresidenpaisTerceros  ");
				stringSqlQuery.append(" ,'' estadoextrTerceros  ");
		
				stringSqlQuery.append(" ,null listanegraTerceros  ");
				stringSqlQuery.append(" ,null fchconslnegraTerceros  ");
				stringSqlQuery.append(" ,null origenlnegraTerceros  ");
		
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else null end idNacExtTerceros  ");
				
				stringSqlQuery.append(" , case   ");
				stringSqlQuery.append(" when refe.cve_parentesco in(1) then 26  ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(2) then 20  ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(3) then 21   ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(4) then 14   ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(5) then 34   ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(6) then 34   ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(7) then 34   ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(8) then 26  	 ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(9) then 2  	 ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(10) then 3  	 ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(11) then 11  	 ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(12) then 23  	 ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(13) then 33  	 ");
				stringSqlQuery.append(" when  refe.cve_parentesco in(14) then 34  	 ");
				stringSqlQuery.append(" else 26 end idparentescoTerceros ");
				
				//stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else null end idparentescoTerceros  ");
				
				
				stringSqlQuery.append(" ,null porcentajeTerceros ");// duda
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end tipopersonaTerceros  ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 11 else null end  tiposociedadTerceros  ");
				stringSqlQuery.append(" ,'' consideraproveedorTerceros  ");
				stringSqlQuery.append(" ,fi.id_puc id_Terceros  ");//response
		
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end  numDireccionTerceros  ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end  nacionalTerceros  ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end  tipoDireccionTerceros  ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end  swDefaultTerceros  ");
		
				stringSqlQuery.append(" ,DOMI_TITULAR.estado estadoTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.ciudad delegMunicipioTerceros  ");
				stringSqlQuery.append(" ,'COLONIA' ciudadPoblacionTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.colonia coloniaTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.cp codigoPostalTerceros  ");
				
				stringSqlQuery.append(" ,DOMI_TITULAR.id_asenta_cpcons id_asenta_cpcons_aval  ");
				
				stringSqlQuery.append(" ,DOMI_TITULAR.calle calleTerceros  ");
				stringSqlQuery.append(" ,case when DOMI_TITULAR.numero_int is null then '' else replace(DOMI_TITULAR.numero_int,',','') end numeroInteriorTerceros  ");
				stringSqlQuery.append(" ,case when DOMI_TITULAR.numero_ext is null then '' else replace(DOMI_TITULAR.numero_ext,',','') end numeroExteriorTerceros  ");
				stringSqlQuery.append(" ,157 cvePaisTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.anios_residencia arraigoTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.meses_residencia arraigomesesTerceros  ");
				stringSqlQuery.append(" ,'' 	  visitadoTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.estado estadostrTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.id_puc_domi id_puc_domi_tercero ");
		
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else null end  tipoinmuebleTerceros  ");
				stringSqlQuery.append(" ,DOMI_TITULAR.id_puc_domi id_Terceros_domi ");
				stringSqlQuery.append(" ,DOMI_TITULAR.id_domicilio_aval_normal ");
				
				stringSqlQuery.append(" ,case when TELEF_TIT.id_pros_oper is not null then 1 else 0 end numcontacto_Telefonos_Terceros  ");
				stringSqlQuery.append(" ,case when TELEF_TIT.celular is not null then TELEF_TIT.celular else 'N/A' end telefonoTerceros  ");
				stringSqlQuery.append(" ,5  tipotelefonoTerceros  ");
				stringSqlQuery.append(" ,case when TELEF_TIT.extension is not null then TELEF_TIT.extension else 'N/A' end extensionTerceros  ");
				stringSqlQuery.append(" ,case when TELEF_TIT.lada is not null then TELEF_TIT.lada else 'N/A' end  ladaTerceros  ");
				
				stringSqlQuery.append(" ,prof.correo emailTerceros  ");
				stringSqlQuery.append(" ,case when vw.id_pros_oper is not null then 1 else 0 end tipoemailTerceros  ");
				
				stringSqlQuery.append(" ,DOCU_DOMI.id_tipo_comprobante_domicilio_aval1  ");
				stringSqlQuery.append(" ,DOCU.TIPO_IDENTIFICACION_DOCUMENTO_AVAL  ");
		
				stringSqlQuery.append(" from prospecto_operaciones pro   ");
				
				
				stringSqlQuery.append(" left join (   ");
				stringSqlQuery.append(" select    ");
				stringSqlQuery.append(" pp.id_pros_oper   ");
				stringSqlQuery.append(" ,docu.descripcion documento   ");
				stringSqlQuery.append(" ,case when docu.id_documento in(1,4,343,344,345,346,347,348) then 26 else 49 end id_documento   ");
				stringSqlQuery.append(" ,docu.id_documento TIPO_IDENTIFICACION_DOCUMENTO_AVAL  ");
				
				stringSqlQuery.append(" from prospecto pp    ");
				stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento   ");
				stringSqlQuery.append(" where pp.id_rol = 2 and pp.tipo_accesorio = 10 and pp.status_activo = 'S' and docu.tipo_documento = 3   ");
				stringSqlQuery.append(" )DOCU on pro.id_pros_oper = DOCU.id_pros_oper  ");	
				
				
				stringSqlQuery.append(" left join (   ");
				stringSqlQuery.append(" select    ");
				stringSqlQuery.append(" pp.id_pros_oper   ");
				stringSqlQuery.append(" ,docu.descripcion documento   ");
				stringSqlQuery.append(" ,case  ");
				stringSqlQuery.append("  when docu.id_documento = 700 then 1 ");
				stringSqlQuery.append("  when docu.id_documento = 701 then 2 ");
				stringSqlQuery.append("  when docu.id_documento = 702 then 3 ");
				stringSqlQuery.append("  when docu.id_documento = 703 then 4 ");
				stringSqlQuery.append("  when docu.id_documento = 704 then 5 ");
				stringSqlQuery.append("  when docu.id_documento = 705 then 6 ");
				stringSqlQuery.append("  end id_tipo_comprobante_domicilio_aval1   ");
				stringSqlQuery.append(" from prospecto pp    ");
				stringSqlQuery.append(" inner join CAT_DOCUMENTOS docu on  pp.id_accesorio = docu.id_documento   ");
				stringSqlQuery.append(" where pp.id_rol = 2 and pp.tipo_accesorio = 10 and pp.status_activo = 'S' and docu.tipo_documento = 2   ");
				stringSqlQuery.append(" )DOCU_DOMI on pro.id_pros_oper = DOCU_DOMI.id_pros_oper  ");	
				
				
				
				stringSqlQuery.append(" inner join prospecto pp on pro.id_pros_oper = pp.id_pros_oper  and pp.id_rol = 2 and pp.tipo_accesorio = 4 and pp.status_activo = 'S'  and pp.id_persona = "+idPersona+"   ");
				
				stringSqlQuery.append(" inner join prospecto ppref on pro.id_pros_oper = ppref.id_pros_oper  and ppref.id_rol = 2 and ppref.tipo_accesorio = 17 and ppref.status_activo = 'S' and ppref.id_persona = "+idPersona+"   ");
				stringSqlQuery.append(" inner join REF_PERSONALES refe on ppref.id_accesorio = refe.id_ref_personales   ");
				
				stringSqlQuery.append(" left join fmatf_t_solici_extranjero extran on pro.id_pros_oper = extran.id_pros_oper and extran.id_persona = pp.id_persona and extran.tipo_pep = 'TITULAR'   ");
				stringSqlQuery.append(" left join cat_nacionalidades nacio_ext on extran.pais_que_asigna = nacio_ext.cve_nacionalidad   ");
				stringSqlQuery.append(" left join  fmatf_t_tipo_residencia_extran resi on extran.id_tipo_residencia = resi.id_tipo_residencia   ");
				stringSqlQuery.append(" left join  fmatf_t_documento_migratorio migrat on extran.id_documento_migratorio = migrat.id_documento_migratorio   ");
				stringSqlQuery.append(" inner join fisicas fi on pp.id_persona = fi.id_persona     ");
				stringSqlQuery.append(" inner join prospectos_fisicos prof on pp.id_accesorio = prof.id_pros_fisico   ");
				stringSqlQuery.append(" inner join cat_nacionalidades dades on prof.cve_nacionalidad = dades.cve_nacionalidad   ");
				stringSqlQuery.append(" inner join cat_estados tados on prof.cve_lugar_nacimiento = tados.cve_estado   ");
				stringSqlQuery.append(" inner join CAT_ESTADOS_CIVIL civi on prof.cve_edo_civil = civi.cve_edo_civil   ");
				stringSqlQuery.append(" inner join vw_avales_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER  and vw.id_persona = "+idPersona+" ");
		
				stringSqlQuery.append(" inner join(   ");
				stringSqlQuery.append(" select    ");
				stringSqlQuery.append(" pp.id_pros_oper   ");
				stringSqlQuery.append(" ,calle.descripcion tipo_calle   ");
				stringSqlQuery.append(" ,domi.calle   ");
				stringSqlQuery.append(" ,case when domi.numero_ext is null then '' else replace(domi.numero_ext,',','') end numero_ext   ");
				stringSqlQuery.append(" ,case when domi.numero_int is null then '' else replace(domi.numero_int,',','') end numero_int ");
				stringSqlQuery.append(" ,case when cc.ID_ASENTA_CPCONS is null then (CASE WHEN cc.asenta IS NOT NULL THEN cc.asenta ELSE domi.colonia END) else cc.ID_ASENTA_CPCONS end colonia   ");//llave de 4
				stringSqlQuery.append(" ,ciu.municipio_cnbv ciudad   ");//llave de 4
				stringSqlQuery.append(" ,case when length(esta.cve_estado)= 1 then  '0'||esta.cve_estado else ''||esta.cve_estado end estado   ");//llave de 4
				stringSqlQuery.append(" ,catdo.descripcion tipo_domicilio   ");
				stringSqlQuery.append(" ,domi.meses_residencia   ");
				stringSqlQuery.append(" ,domi.anios_residencia   ");
				stringSqlQuery.append(" ,cc.cp   ");//llave de 4
				stringSqlQuery.append(" ,pp.id_persona id_persona_domi_titular   ");
				stringSqlQuery.append(" ,domi.cve_tipo_calle   ");
				stringSqlQuery.append(" ,domi.cve_ciudad   ");
				stringSqlQuery.append(" ,domi.cve_estado   ");
				stringSqlQuery.append(" ,domi.id_tipos_domicilios   ");
				stringSqlQuery.append(" ,domi.id_puc_domi   ");
				stringSqlQuery.append(" ,cc.id_asenta_cpcons ");
				stringSqlQuery.append(" ,domi.id_domicilio id_domicilio_aval_normal ");
				stringSqlQuery.append(" from prospecto pp    ");
				stringSqlQuery.append(" inner join domicilios domi on  pp.id_accesorio = domi.id_domicilio   ");
				stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios   ");
				stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle   ");
				stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad    ");
				stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado   ");
				stringSqlQuery.append(" left join cp cc on cc.id_cp = fmatf_f_es_numerico(domi.colonia)   ");
				stringSqlQuery.append(" where pp.id_rol = 2 and pp.tipo_accesorio = 1 and pp.status_activo = 'S'  ");
				stringSqlQuery.append(" )DOMI_TITULAR on pro.id_pros_oper = DOMI_TITULAR.id_pros_oper and vw.id_persona = DOMI_TITULAR.id_persona_domi_titular  ");
				
//				stringSqlQuery.append(" inner join( ");
//				stringSqlQuery.append(" select   ");
//				stringSqlQuery.append(" op.id_pros_oper   ");
//				stringSqlQuery.append(" , p.id_rol  ");
//				stringSqlQuery.append(" , p.id_persona      ");
//				stringSqlQuery.append(" , max(case when p.id_rol = 1 then 'TITULAR' when p.id_rol = 2 then 'AVAL' else '' end) PARENTESCO      ");
//				stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 3 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) celular      ");
//				stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 1 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) casa      ");
//				stringSqlQuery.append(" , max(case when t.cve_tipo_telefono = 2 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) oficina      ");
//				stringSqlQuery.append(" from prospecto p      ");
//				stringSqlQuery.append(" inner join prospecto_operaciones op on p.id_pros_oper = op.id_pros_oper      ");
//				stringSqlQuery.append(" left join telefonos t on p.id_accesorio = t.id_telefono                        ");
//				stringSqlQuery.append(" where p.tipo_accesorio = 2 and p.id_rol in (2)  and p.status_activo = 'S'  and  p.id_persona = "+idPersona+" ");
//				stringSqlQuery.append(" group by op.id_pros_oper,p.id_rol, p.id_persona ");
//				stringSqlQuery.append(" )TELEF_TIT on pro.id_pros_oper = TELEF_TIT.id_pros_oper  and  vw.id_persona =  TELEF_TIT.id_persona ");
		
				
				stringSqlQuery.append(" inner join ( ");
				stringSqlQuery.append(" select t.ID_TELEFONO  ");
				stringSqlQuery.append(" , nvl(t.CVE_TIPO_TELEFONO,1) CVE_TIPO_TELEFONO  ");
				stringSqlQuery.append(" , t.LADA   ");
				stringSqlQuery.append(" , t.TELEFONO celular ");
				stringSqlQuery.append(" , t.EXTENSION  ");
				stringSqlQuery.append(" , p.id_pros_oper  ");
				stringSqlQuery.append(" , p.id_persona   ");
				stringSqlQuery.append(" from telefonos t  ");
				stringSqlQuery.append(" inner join prospecto p on t.id_telefono = p.id_accesorio and p.tipo_accesorio = 2 and p.id_rol = 2  and p.status_activo = 'S'   ");
				stringSqlQuery.append(" where t.CVE_TIPO_TELEFONO = 3  ");
				stringSqlQuery.append(" )TELEF_TIT on pro.id_pros_oper = TELEF_TIT.id_pros_oper  and  vw.id_persona =  TELEF_TIT.id_persona ");
				
				
				stringSqlQuery.append(" left join(   ");
				stringSqlQuery.append(" select    ");
				stringSqlQuery.append(" pp.id_pros_oper    ");
				stringSqlQuery.append(" ,emple.descripcion empleado_finan   ");
				stringSqlQuery.append(" ,secto.descripcion sector   ");
				stringSqlQuery.append(" ,tipos.descripcion tipo_contrato   ");
				stringSqlQuery.append(" ,acti.descripcion  actividad   ");
				stringSqlQuery.append(" ,emp.puesto   ");
				stringSqlQuery.append(" ,emp.giro   ");
				stringSqlQuery.append(" ,emp.anios_laborados   ");
				stringSqlQuery.append(" ,emp.meses_laborados   ");
				stringSqlQuery.append(" ,emp.nombre_jefe_inmediato   ");
				stringSqlQuery.append(" ,pp.id_accesorio id_accesorio_empleo   ");
				stringSqlQuery.append(" ,emp.email   ");
				stringSqlQuery.append(" ,case when emp.pagina_web is null then '' else emp.pagina_web end  pagina_web  ");
				stringSqlQuery.append(" ,pp.id_persona id_persona_empleo   ");
				stringSqlQuery.append(" ,emp.nombre empresa   ");
				stringSqlQuery.append(" ,tipos.descripcion tipo_empleo   ");
				stringSqlQuery.append(" ,inegi.id_empleo_inegi   ");
				stringSqlQuery.append(" ,accc.ID_ACTIVIDAD_ECO_CNBV   ");
				stringSqlQuery.append(" from prospecto pp    ");
				stringSqlQuery.append(" inner join empleos emp on  pp.id_accesorio = emp.id_empleo   ");
				stringSqlQuery.append(" left join fmatf_t_empleo_inegi inegi on emp.id_empleo_inegi =  inegi.id_empleo_inegi    ");
				stringSqlQuery.append(" left join fmatf_t_cat_actividad_eco_cnbv accc on emp.ID_ACTIVIDAD_ECO_CNBV =  accc.ID_ACTIVIDAD_ECO_CNBV    ");
				stringSqlQuery.append(" inner join FMATF_T_CAT_CLIENTE_EMPLEADO emple on emp.id_cliente_empleado =  emple.id_cliente_empleado    ");
				stringSqlQuery.append(" left join FMATF_T_CAT_SECTOR_EMPRESA secto on emp.id_cat_sector_empresa = secto.id_cat_sector_empresa    ");
				stringSqlQuery.append(" inner join CAT_TIPOS_CONTRATO tipos on  emp.cve_contrato = tipos.cve_contrato    ");
				stringSqlQuery.append(" inner join CAT_ACTIVIDADES acti on emp.cve_actividad = acti.cve_actividad    ");
				stringSqlQuery.append(" where  pp.id_rol = 2  and pp.tipo_accesorio = 3 and pp.status_activo = 'S'   ");
				stringSqlQuery.append(" )empleo  on pro.id_pros_oper = empleo.id_pros_oper and vw.id_persona = id_persona_empleo   ");
				stringSqlQuery.append(" left join(   ");
				stringSqlQuery.append(" select    ");
				stringSqlQuery.append(" pp.id_pros_oper   ");
				stringSqlQuery.append(" ,info.egreso_bien_raiz   ");
				stringSqlQuery.append(" ,info.egreso_fijo   ");
				stringSqlQuery.append(" ,info.ingreso_fijo   ");
				stringSqlQuery.append(" ,info.ingreso_bien_raiz   ");
				stringSqlQuery.append(" ,info.otro_ingreso   ");
				stringSqlQuery.append(" ,info.ingreso_otro_concepto   ");
				stringSqlQuery.append(" ,info.ingreso_bien_raiz_concepto   ");
				stringSqlQuery.append(" ,info.patrimonio   ");
				stringSqlQuery.append(" ,info.patrimonio_concepto   ");
				stringSqlQuery.append(" ,info.vehiculo_sn   ");
				stringSqlQuery.append(" ,info.id_origen_recursos   ");
				stringSqlQuery.append(" ,info.detalle_origen_otros   ");
				stringSqlQuery.append(" ,info.ingreso_bruto   ");
				stringSqlQuery.append(" ,info.efirma   ");
				stringSqlQuery.append(" ,pp.id_persona id_persona_inf_eco   ");
				stringSqlQuery.append(" from prospecto pp   ");
				stringSqlQuery.append(" inner join INF_ECONOMICA_FISICA info on pp.id_accesorio = info.id_ief   ");
				stringSqlQuery.append(" where pp.id_rol = 2 and  pp.tipo_accesorio = 6 and pp.status_activo = 'S'   ");
				stringSqlQuery.append(" )info_econo on pro.id_pros_oper = info_econo.id_pros_oper and vw.id_persona = info_econo.id_persona_inf_eco   ");
				stringSqlQuery.append(" left join fmatf_t_pld_apertura plda on pro.id_pros_oper = plda.id_pros_oper   ");
				stringSqlQuery.append(" left join FMATF_T_CAT_PLD_ORIGEN_RECURSO dd on plda.id_origen_recursos = dd.id_origen_recursos   ");
		//stringSqlQuery.append(" where pro.id_pros_oper = 186987  ");
		stringSqlQuery.append(" )AVAL on pro.id_pros_oper = AVAL.id_pros_oper ");
		}
		//////////////////////////////////////////////////////
		
		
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
		stringSqlQuery.append(" and pro.id_pros_oper = "+idProsOper+"  ");
		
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
		query.addEntity(SqlDatosPucBuc.class);
	}

}



