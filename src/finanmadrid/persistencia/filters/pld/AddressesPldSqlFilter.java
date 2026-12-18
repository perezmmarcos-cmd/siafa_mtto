package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAddresses;

public class AddressesPldSqlFilter  extends SqlFilter{
	private String fechaInicial;
	private String fechaFinal;

	
	public AddressesPldSqlFilter() {
	}
	
	public AddressesPldSqlFilter(String fechaInicial, String fechaFinal) {
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAddresses.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" SELECT  DISTINCT      ");
		stringSqlQuery.append(" 5                                           DEPTNO                         ");
		stringSqlQuery.append(" ,'|'                                                           S01        ");
		stringSqlQuery.append(" ,'1'                                        SERIALNO                       ");
		stringSqlQuery.append(" ,'|'                                                           S02        ");
		stringSqlQuery.append(" ,SOLI.tipo_persona                          ADDRESSRECTYPE                 ");
		stringSqlQuery.append(" ,'|'                                                           S03        ");
		stringSqlQuery.append(" ,SOLI.res_fis                               CUSTRECTYPE                    ");
		stringSqlQuery.append(" ,'|'                                                           S04        ");
		stringSqlQuery.append(" ,SOLI.id_titular                            CUSTNO                         ");
		stringSqlQuery.append(" ,'|'                                                           S05        ");
		stringSqlQuery.append(" ,SOLI.Nomb_titular                          CUSTNAME                       ");
		stringSqlQuery.append(" ,'|'                                                           S06        ");
		stringSqlQuery.append(" ,DOMI.ultima_modificacion_domicilio         UPDATEDATE                     ");
		stringSqlQuery.append(" ,'|'                                                           S07        ");
		stringSqlQuery.append(" ,SOLI.fch_nacimiento                        DOB                            ");
		stringSqlQuery.append(" ,'|'                                                           S08        ");
		stringSqlQuery.append(" ,NAC.nacionalidad                           NATIONALITY                    ");
		stringSqlQuery.append(" ,'|'                                                           S09        ");
		stringSqlQuery.append(" ,DOMI.calle                                 ADDR2                          ");
		stringSqlQuery.append(" ,'|'                                                           S10        ");
		stringSqlQuery.append(" ,DOMI.No_Exterior                           ADDR3                          ");
		stringSqlQuery.append(" ,'|'                                                           S11        ");
		stringSqlQuery.append(" ,DOMI.No_Interior                           NO_INT                         ");
		stringSqlQuery.append(" ,'|'                                                           S12        ");
		stringSqlQuery.append(" ,DOMI.colonia                               ADDR1                          ");
		stringSqlQuery.append(" ,'|'                                                           S13        ");
		stringSqlQuery.append(" ,DOMI.del_mun                               DELEGACION                     ");
		stringSqlQuery.append(" ,'|'                                                           S14        ");
		stringSqlQuery.append(" ,SOLI.localidad                             CITY                           ");
		stringSqlQuery.append(" ,'|'                                                           S15        ");
		stringSqlQuery.append(" ,NAC.poblacion                              POB_FEDERAL_ENTITY             ");
		stringSqlQuery.append(" ,'|'                                                           S16        ");
		stringSqlQuery.append(" ,DOMI.CP                                    PIN_CODE                       ");
		stringSqlQuery.append(" ,'|'                                                           S17        ");
		//stringSqlQuery.append(" ,DOMI.estado                                STATE                          ");
		
		stringSqlQuery.append(" ,CASE  DOMI.estado	");			
		stringSqlQuery.append("  WHEN 'AGUASCALIENTES' THEN '01'  ");
		stringSqlQuery.append("  WHEN 'BAJA CALIFORNIA NORTE' THEN '02'  ");
		stringSqlQuery.append("  WHEN 'BAJA CALIFORNIA SUR' THEN '03'  ");
		stringSqlQuery.append("  WHEN 'CAMPECHE' THEN '04'  ");
		stringSqlQuery.append("  WHEN 'COAHUILA' THEN '05'  ");
		stringSqlQuery.append("  WHEN 'COLIMA' THEN '06'  ");
		stringSqlQuery.append("  WHEN 'CHIAPAS' THEN '07'  ");
		stringSqlQuery.append("  WHEN 'CHIHUAHUA' THEN '08'  ");
		stringSqlQuery.append("  WHEN 'DISTRITO FEDERAL' THEN '09'  ");
		stringSqlQuery.append("  WHEN 'DURANGO' THEN '10'  ");
		stringSqlQuery.append("  WHEN 'GUANAJUATO' THEN '11'  ");
		stringSqlQuery.append("  WHEN 'GUERRERO' THEN '12'  ");
		stringSqlQuery.append("  WHEN 'HIDALGO' THEN '13'  ");
		stringSqlQuery.append("  WHEN 'JALISCO' THEN '14'  ");
		stringSqlQuery.append("  WHEN 'MEXICO' THEN '15'  ");
		stringSqlQuery.append("  WHEN 'MICHOACAN' THEN '16'  ");
		stringSqlQuery.append("  WHEN 'MORELOS' THEN '17'  ");
		stringSqlQuery.append("  WHEN 'NAYARIT' THEN '18'  ");
		stringSqlQuery.append("  WHEN 'NUEVO LEON' THEN '19'  ");
		stringSqlQuery.append("  WHEN 'OAXACA' THEN '20'  ");
		stringSqlQuery.append("  WHEN 'PUEBLA' THEN '21'  ");
		stringSqlQuery.append("  WHEN 'QUERETARO' THEN '22'  ");
		stringSqlQuery.append("  WHEN 'QUINTANA ROO' THEN '23'  ");
		stringSqlQuery.append("  WHEN 'SAN LUIS POTOSI' THEN '24'  ");
		stringSqlQuery.append("  WHEN 'SINALOA' THEN '25'  ");
		stringSqlQuery.append("  WHEN 'SONORA' THEN '26'  ");
		stringSqlQuery.append("  WHEN 'TABASCO' THEN '27'  ");
		stringSqlQuery.append("  WHEN 'TAMAULIPAS' THEN '28'  ");
		stringSqlQuery.append("  WHEN 'TLAXCALA' THEN '29'  ");
		stringSqlQuery.append("  WHEN 'VERACRUZ' THEN '30'  ");
		stringSqlQuery.append("  WHEN 'YUCATAN' THEN '31'  ");
		stringSqlQuery.append("  WHEN 'ZACATECAS' THEN '32'  ");
		stringSqlQuery.append("  WHEN 'EXTRANJERO' THEN '33'  ");
		stringSqlQuery.append(" ELSE '' ");				
		stringSqlQuery.append("  END                   STATE ");
		
		
		stringSqlQuery.append(" ,'|'                                                           S18        ");
		stringSqlQuery.append(" ,NAC.nacionalidad                           COUNTRY                        ");
		stringSqlQuery.append(" ,'|'                                                           S19        ");
		
		stringSqlQuery.append("	,CASE f_get_documentos(SOLI.id_pros_oper)	 ");
		stringSqlQuery.append("	 WHEN 'IFE' THEN 'IFE'	   ");
		stringSqlQuery.append("	 WHEN 'PASAPORTE' THEN 'PSPRTE'  ");
		stringSqlQuery.append("	 WHEN 'CARTILLA MILITAR' THEN 'CSMN' ");
		stringSqlQuery.append("	 WHEN 'CEDULA PROFESIONAL'  THEN 'CDPROF'	   ");
		stringSqlQuery.append("	 WHEN 'LICENCIA DE CONDUCIR' THEN 'PASAPORTE'     ");
		stringSqlQuery.append("	 WHEN 'MATRICULA CONSULAR' THEN 'CSMN' ");
		stringSqlQuery.append("	 WHEN 'AFILIACION INAPAM'  THEN 'INAPAM' ");
		stringSqlQuery.append("	 WHEN 'CREDENCIAL IMSS'  THEN 'IMSS'  ");
		stringSqlQuery.append("	 WHEN 'IDENTIFICACION FEDERAL' THEN 'PASAPORTE'     ");
		stringSqlQuery.append("	 WHEN 'IDENTIFICACION ESTATAL' THEN 'CSMN' ");
		stringSqlQuery.append("	 WHEN 'IDENTIFICACION MUNICIPAL'  THEN 'INAPAM' ");
		stringSqlQuery.append("	   WHEN 'OTRO'  THEN 'IMSS'  ");
		stringSqlQuery.append("	 ELSE 'OTRO' ");
		stringSqlQuery.append("  END	  									IDENTIFICATIONTYPE1 ");
		
		
		stringSqlQuery.append(" ,'|'                                                           S20        ");
		stringSqlQuery.append(" ,IDENTIF.numero_identificacion              IDENTIFICATIONVAL1             ");
		stringSqlQuery.append(" ,'|'                                                           S21        ");
		stringSqlQuery.append(" ,IDENTIF.fecha_identificacion_expirada      IDENTIFICATIONEXPIRY           ");
		stringSqlQuery.append(" ,'|'                                                           S22        ");
		stringSqlQuery.append(" ,f_get_telefonos(SOLI.id_pros_oper)         PHONENO                        ");
		stringSqlQuery.append(" ,'|'                                                           S23        ");
		stringSqlQuery.append(" ,f_get_telefonos(SOLI.id_pros_oper)         OFFICEPHONENO                 ");
		stringSqlQuery.append(" ,'|'                                                           S24        ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM (   ");
		stringSqlQuery.append(" SELECT   CASE WHEN TRIM(fis.rfc) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN 'FI' || TO_CHAR(fis.id_persona)                             ");
		stringSqlQuery.append(" ELSE 'MO' || TO_CHAR(mor.id_persona)                             ");
		stringSqlQuery.append(" END                                                   id_titular        ");
		stringSqlQuery.append(" ,MAX(poo.id_pros_oper)                                 id_pros_oper         ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN 1                             ");
		stringSqlQuery.append(" ELSE 2                             ");
		stringSqlQuery.append(" END)                                                  tipo_persona        ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN 'RESIDENCIAL'                             ");
		stringSqlQuery.append(" ELSE 'FISCAL'                                         ");
		stringSqlQuery.append(" END)                                                  Res_Fis        ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN fis.nombre ||' '|| fis.paterno ||' '||fis.materno         ");
		stringSqlQuery.append(" ELSE mor.razon_social                          ");
		stringSqlQuery.append(" END)                                                  nomb_titular                 ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'ENE'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'ABR'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'AGO'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'DIC'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY')        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" ELSE NULL        ");
		stringSqlQuery.append(" END)                                                  fch_nacimiento                   ");
		stringSqlQuery.append(" ,MAX(pld.localidad)                                    localidad                                                  ");
		stringSqlQuery.append(" FROM      operaciones                  ope         ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones        poo  ON  ope.id_pros_oper       =  poo.id_pros_oper        ");
		stringSqlQuery.append(" AND  TO_CHAR(ope.fecha_activacion, 'YYYYMMDD') BETWEEN '"+getFechaInicial()+"' AND '"+getFechaFinal()+"'  ");
		stringSqlQuery.append(" INNER JOIN prospecto                    pro  ON  poo.id_pros_oper       =  pro.id_pros_oper        ");
		stringSqlQuery.append(" INNER JOIN cat_status_operacion         cso  ON  poo.cve_status         =  cso.cve_status        ");
		stringSqlQuery.append(" AND  poo.cve_status        IN  (7, 8, 9, 18, 19, 20, 21, 23, 25, 58)        ");
		stringSqlQuery.append(" AND  pro.id_rol             = 1            ");
		stringSqlQuery.append(" AND  pro.tipo_accesorio     = 1        ");
		stringSqlQuery.append(" AND  pro.status_activo      = 'S'        ");
		stringSqlQuery.append(" LEFT JOIN fisicas                      fis  ON  TRIM(poo.rfc)          =  TRIM(fis.rfc)        ");
		stringSqlQuery.append(" LEFT JOIN morales                      mor  ON  TRIM(poo.rfc)          =  TRIM(mor.rfc)           ");
		stringSqlQuery.append(" LEFT JOIN fmatf_t_pld                  pld  ON  ope.id_pros_oper       =  pld.id_pros_oper        ");
		stringSqlQuery.append(" GROUP BY   CASE WHEN TRIM(fis.rfc) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN 'FI' || TO_CHAR(fis.id_persona)                             ");
		stringSqlQuery.append(" ELSE 'MO' || TO_CHAR(mor.id_persona)                             ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" ORDER BY   CASE WHEN TRIM(fis.rfc) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN 'FI' || TO_CHAR(fis.id_persona)                             ");
		stringSqlQuery.append(" ELSE 'MO' || TO_CHAR(mor.id_persona)                             ");
		stringSqlQuery.append(" END         ");
		stringSqlQuery.append(" ,MAX(poo.id_pros_oper)     ");
		stringSqlQuery.append(" )                                        SOLI         ");

		stringSqlQuery.append(" LEFT JOIN (SELECT pro.id_pros_oper ");
		stringSqlQuery.append(" ,cnac.clave_pais             nacionalidad ");
		stringSqlQuery.append(" ,cest.descripcion          poblacion    ");
		stringSqlQuery.append(" FROM       prospecto             pro     ");
		stringSqlQuery.append(" INNER JOIN prospectos_fisicos   pfis  ON  pro.id_accesorio       =  pfis.id_pros_fisico         ");
		stringSqlQuery.append(" AND  pro.tipo_accesorio     =  4         ");
		stringSqlQuery.append(" AND  pro.id_rol             =  1        ");
		stringSqlQuery.append(" AND  pro.status_activo      = 'S'        ");

		stringSqlQuery.append(" INNER JOIN cat_nacionalidades   cnac  ON  pfis.cve_nacionalidad  =  cnac.cve_nacionalidad  ");
		stringSqlQuery.append(" inner join CAT_ESTADOS          cest  on  pfis.CVE_LUGAR_NACIMIENTO = cest.cve_estado  ");
		stringSqlQuery.append(" )                                  NAC  ON  SOLI.id_pros_oper      =  NAC.id_pros_oper         ");

		stringSqlQuery.append(" LEFT JOIN (SELECT      ");
		stringSqlQuery.append(" ope.id_pros_oper        ");
		stringSqlQuery.append(" ,dom.calle                                        Calle        ");
		stringSqlQuery.append(" ,dom.numero_ext                                   No_Exterior        ");
		stringSqlQuery.append(" ,dom.numero_int                                   No_Interior        ");
		stringSqlQuery.append(" ,CASE WHEN cp.asenta IS NOT NULL        ");
		stringSqlQuery.append(" THEN cp.asenta        ");
		stringSqlQuery.append(" ELSE dom.colonia        ");
		stringSqlQuery.append(" END                                              colonia        ");
		stringSqlQuery.append(" ,ciu.descripcion                                  del_mun         ");
		stringSqlQuery.append(" ,CASE WHEN cp.cp IS NOT NULL        ");
		stringSqlQuery.append(" THEN cp.cp        ");
		stringSqlQuery.append(" ELSE dom.cp        ");
		stringSqlQuery.append(" END                                              cp        ");
		stringSqlQuery.append(" ,ces.descripcion                                  estado     ");
		stringSqlQuery.append(" ,ciu.localidad   ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(dom.ultima_modificacion_domicilio) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN CASE WHEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 4, 3) = 'ENE'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 4, 3) = 'ABR'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 4, 3) = 'AGO'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 4, 3) = 'DIC'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE TO_CHAR(dom.ultima_modificacion_domicilio, 'DD-MON-YYYY')        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" ELSE NULL        ");
		stringSqlQuery.append(" END) as ultima_modificacion_domicilio   ");

		stringSqlQuery.append(" FROM      operaciones                 ope       ");
		stringSqlQuery.append(" LEFT JOIN vw_clientes_prospecto       vcp  ON   ope.id_pros_oper  =  vcp.ID_PROS_OPER     ");
		stringSqlQuery.append(" LEFT JOIN vw_pros_domicilio_persona  vpdp  ON   ope.id_pros_oper  =  vpdp.id_pros_oper        ");
		stringSqlQuery.append(" AND   vcp.id_persona    =  vpdp.id_persona     ");
		stringSqlQuery.append(" LEFT JOIN domicilios                  dom  ON  vpdp.id_domicilio  =  dom.id_domicilio     ");
		stringSqlQuery.append(" LEFT JOIN cat_estados                 ces  ON   dom.cve_estado    =  ces.cve_estado     ");
		stringSqlQuery.append(" LEFT JOIN cat_ciudades                ciu  ON   dom.cve_ciudad    =  ciu.cve_ciudad        ");
		stringSqlQuery.append(" AND   dom.cve_estado    =  ciu.cve_estado     ");
		stringSqlQuery.append(" LEFT JOIN cp                           cp  ON    cp.id_cp         =  fmatf_f_es_numerico(dom.colonia)        ");
		stringSqlQuery.append(" group by   ");
		stringSqlQuery.append(" ope.id_pros_oper   ");
		stringSqlQuery.append(" ,dom.calle                              ");
		stringSqlQuery.append(" ,dom.numero_ext                          ");
		stringSqlQuery.append(" ,dom.numero_int       ");
		stringSqlQuery.append(" ,CASE WHEN cp.asenta IS NOT NULL        ");
		stringSqlQuery.append(" THEN cp.asenta        ");
		stringSqlQuery.append(" ELSE dom.colonia        ");
		stringSqlQuery.append(" END                                                ");
		stringSqlQuery.append(" ,ciu.descripcion                         ");
		stringSqlQuery.append(" ,CASE WHEN cp.cp IS NOT NULL        ");
		stringSqlQuery.append(" THEN cp.cp        ");
		stringSqlQuery.append(" ELSE dom.cp        ");
		stringSqlQuery.append(" END                         ");
		stringSqlQuery.append(" ,ces.descripcion                                     ");
		stringSqlQuery.append(" ,ciu.localidad   ");
		stringSqlQuery.append(" )                                       DOMI  ON  SOLI.id_pros_oper  =  DOMI.id_pros_oper     ");
		stringSqlQuery.append(" inner join   ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pro.id_pros_oper   ");
		stringSqlQuery.append(" ,fi.numero_identificacion   ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fi.fecha_identificacion_expirada) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN CASE WHEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'ENE'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'ABR'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'AGO'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'DIC'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE TO_CHAR(fi.fecha_identificacion_expirada, 'DD-MON-YYYY')        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" ELSE NULL        ");
		stringSqlQuery.append(" END)  as fecha_identificacion_expirada     ");
		stringSqlQuery.append(" from prospecto pro   ");
		stringSqlQuery.append(" inner join prospectos_fisicos fi on pro.id_accesorio = fi.id_pros_fisico and  pro.id_rol = 1 and    ");
		stringSqlQuery.append(" pro.tipo_accesorio = 4 and pro.status_activo = 'S'    ");
		stringSqlQuery.append(" group by   ");
		stringSqlQuery.append(" pro.id_pros_oper   ");
		stringSqlQuery.append(" ,fi.numero_identificacion   ");
		stringSqlQuery.append(" UNION   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pro.id_pros_oper   ");
		stringSqlQuery.append(" ,mo.numero_identificacion   ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(mo.fecha_identificacion_expirada) IS NOT NULL                                  ");
		stringSqlQuery.append(" THEN CASE WHEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'ENE'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'ABR'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'AGO'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 4, 3) = 'DIC'        ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY'), 7, 5)        ");
		stringSqlQuery.append(" ELSE TO_CHAR(mo.fecha_identificacion_expirada, 'DD-MON-YYYY')        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" ELSE NULL        ");
		stringSqlQuery.append(" END) as fecha_identificacion_expirada   ");
		stringSqlQuery.append(" from prospecto pro   ");
		stringSqlQuery.append(" inner join prospectos_morales mo  on pro.id_accesorio = mo.id_pros_moral and  pro.id_rol = 1 and    ");
		stringSqlQuery.append(" pro.tipo_accesorio = 9 and pro.status_activo = 'S'    ");
		stringSqlQuery.append(" group by   ");
		stringSqlQuery.append(" pro.id_pros_oper   ");
		stringSqlQuery.append(" ,mo.numero_identificacion   ");
		stringSqlQuery.append(" )IDENTIF on SOLI.id_pros_oper = IDENTIF.id_pros_oper   ");
		stringSqlQuery.append(" ORDER BY CUSTNO       ");

	}

	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	
}