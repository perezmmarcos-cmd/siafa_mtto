package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCustomers;

public class CustomersPldSqlFilter extends SqlFilter{
	private String fechaInicial;
	private String fechaFinal;

	
	public CustomersPldSqlFilter() {
	}
	
	
	public CustomersPldSqlFilter(String fechaInicial, String fechaFinal) {
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCustomers.class);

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
		
		
		stringSqlQuery.append(" SELECT  DISTINCT       ");
		stringSqlQuery.append(" 5                                                          DEPTNO              ");
		stringSqlQuery.append(" ,'|'                                                           S01          ");
		stringSqlQuery.append(" ,''                                                         UPDATEDATE          ");
		stringSqlQuery.append(" ,'|'                                                           S02          ");
		stringSqlQuery.append(" ,SOLI.id_Titular                                            CUSTNO                         ");
		stringSqlQuery.append(" ,'|'                                                           S03          ");
		stringSqlQuery.append(" ,SOLI.nomb_comp_titular                                     CUSTNAME                       ");
		stringSqlQuery.append(" ,'|'                                                           S04          ");
		stringSqlQuery.append(" ,SOLI.tip_persona                                           CUSTTYPE                        ");
		stringSqlQuery.append(" ,'|'                                                           S05          ");
		stringSqlQuery.append(" ,SOLI.cve_status                                            CUST_STATUS                    ");
		stringSqlQuery.append(" ,'|'                                                           S06          ");
		stringSqlQuery.append(" ,CASE WHEN DPER.cve_oficina IS NULL          ");
		stringSqlQuery.append(" THEN 99           ");
		stringSqlQuery.append(" ELSE DPER.cve_oficina           ");
		stringSqlQuery.append(" END                                                        BRCD                           ");
		stringSqlQuery.append(" ,'|'                                                           S07          ");
		stringSqlQuery.append(" ,CASE WHEN DPER.nomb_oficina IS NULL        ");
		stringSqlQuery.append(" THEN 'OFICINA CENTRAL'          ");
		stringSqlQuery.append(" ELSE DPER.nomb_oficina         ");
		stringSqlQuery.append(" END                                                        INTRODUCTORYMGR                ");
		stringSqlQuery.append(" ,'|'                                                           S08          ");
		stringSqlQuery.append(" ,CASE WHEN DPER.nomb_asesor IS NULL        ");
		stringSqlQuery.append(" THEN ''          ");
		stringSqlQuery.append(" ELSE DPER.nomb_asesor         ");
		stringSqlQuery.append(" END                                                        CURRENTMGR                     ");
		stringSqlQuery.append(" ,'|'                                                           S09          ");
		stringSqlQuery.append(" ,CASE WHEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'ENE'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'ABR'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'AGO'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'DIC'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE TO_CHAR(ope.fecha_activacion, 'DD-MON-YYYY')          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END                                                        CUST_OPENDT                     ");
		stringSqlQuery.append(" ,'|'                                                           S10          ");
		stringSqlQuery.append(" ,case when PLD.clave_actividad is not null then PLD.clave_actividad else ACT_ECON.Clave_CNVB end   TYPEOFBUSINESS ");
		stringSqlQuery.append(" ,'|'                                                           S11          ");
		stringSqlQuery.append(" ,''							                                TYPEOFBUSINESS_2               ");
		stringSqlQuery.append(" ,'|'                                                           S12            ");
		stringSqlQuery.append(" ,NAC.sexo                                                  GENDER                         ");
		stringSqlQuery.append(" ,'|'                                                           S13          ");
		stringSqlQuery.append(" ,SOLI.fch_nac                                               DOB                            ");
		stringSqlQuery.append(" ,'|'                                                           S14          ");
		stringSqlQuery.append(" ,NAC.lugar_nacimiento                                       POB_FEDERAL_ENTITY             ");
		stringSqlQuery.append(" ,'|'                                                           S15          ");
		stringSqlQuery.append(" , SUBSTR(DOMI.lugar_residencia,0,18)                        RESIDENCIA         ");
		stringSqlQuery.append(" ,'|'                                                           S16          ");
		stringSqlQuery.append(" ,''                                                         POB                            ");
		stringSqlQuery.append(" ,'|'                                                           S17          ");
		stringSqlQuery.append(" ,NAC.lugar_nacimiento                                      NATIONALITYTYPE                ");
		stringSqlQuery.append(" ,'|'                                                           S18          ");
		stringSqlQuery.append(" ,EMP.descripcion_cnbv                                      EMPLOYEEYN                     ");
		stringSqlQuery.append(" ,'|'                                                           S19          ");
		stringSqlQuery.append(" ,SOLI.rfc                                                   RFC_NIF                      ");
		stringSqlQuery.append(" ,'|'                                                           S20          ");
		stringSqlQuery.append(" ,PF.curp                                                    CURP                           ");
		stringSqlQuery.append(" ,'|'                                                           S21          ");
		stringSqlQuery.append(" ,case when EMP.descripcion_sector is not null then EMP.descripcion_sector else 0 end COMPANYCAT  ");
		stringSqlQuery.append(" ,'|'                                                           S22          ");
		stringSqlQuery.append(" ,SUBSTR(EMP.puesto,0,20)                                                DESIGNATION                    ");
		stringSqlQuery.append(" ,'|'                                                           S23          ");
		stringSqlQuery.append(" ,case when PF.code_cnbv != 999 then PF.code_cnbv else '' end OCCUPATION                     ");
		stringSqlQuery.append(" ,'|'                                                           S24          ");
		stringSqlQuery.append(" ,IEFIS.ingreso_fijo                                         MONTHLY_INCOME                 ");
		stringSqlQuery.append(" ,'|'                                                           S25          ");
		stringSqlQuery.append(" ,EMP.nombre_empleo                                          EMPLOYERSNAME1                 ");
		stringSqlQuery.append(" ,'|'                                                           S26          ");
		stringSqlQuery.append(" ,PF.correo                                                  EMAILID                         ");
		stringSqlQuery.append(" ,'|'                                                           S27          ");
		stringSqlQuery.append(" ,''                                                         INCOMESOURCE                   ");
		stringSqlQuery.append(" ,'|'                                                           S28          ");
		stringSqlQuery.append(" ,PLD.niv_riesgo                                             MANNUALRISK                    ");
		stringSqlQuery.append(" ,'|'                                                           S29          ");
		stringSqlQuery.append(" ,CASE WHEN PLD.id_peps = 1           ");
		stringSqlQuery.append(" THEN 0           ");
		stringSqlQuery.append(" ELSE CASE WHEN PLD.id_peps = 2        ");
		stringSqlQuery.append(" THEN 1        ");
		stringSqlQuery.append(" END           ");
		stringSqlQuery.append(" END                                                        PEP                             ");
		stringSqlQuery.append(" ,'|'                                                           S30          ");
		stringSqlQuery.append(" ,''                                                         PEPAFFINITY                    ");
		stringSqlQuery.append(" ,'|'                                                           S31          ");
		stringSqlQuery.append(" ,''                                                         LINKTO                         ");
		stringSqlQuery.append(" ,'|'                                                           S32          ");
		stringSqlQuery.append(" ,''                                                         REFEREDBY                      ");
		stringSqlQuery.append(" ,'|'                                                           S33          ");
		stringSqlQuery.append(" ,''                                                         REFEREDBY2                    ");
		stringSqlQuery.append(" ,'|'                                                           S34          ");
		stringSqlQuery.append(" ,PLD.dictamen                                               COMMENTS1                     ");
		stringSqlQuery.append(" ,'|'                                                           S35          ");
		stringSqlQuery.append(" ,PLD.aclaracion_peps                                        COMMENTS2                      ");
		stringSqlQuery.append(" ,'|'                                                           S36          ");
		stringSqlQuery.append(" ,DACEC.clave_cnbv                                           ORGANISATION_TYPE              ");
		stringSqlQuery.append(" ,'|'                                                           S37          ");
		stringSqlQuery.append(" ,''/*DACEC.identificador_rango*/                            NOOFEMPLOYEES                  ");
		stringSqlQuery.append(" ,'|'                                                           S38          ");
		stringSqlQuery.append(" ,DACEC.activo                                               TOTALASSET                   ");
		stringSqlQuery.append(" ,'|'                                                           S39          ");
		stringSqlQuery.append(" ,DACEC.Capital                                              COMP_CAPITAL                   ");
		stringSqlQuery.append(" ,'|'                                                           S40          ");
		stringSqlQuery.append(" ,DACEC.ing_bru_acreditado                                   TOTAL_SALES                    ");
		stringSqlQuery.append(" ,'|'                                                           S41          ");
		stringSqlQuery.append(" ,INFO.escritura_publica                                     CORPREGNO                      ");
		stringSqlQuery.append(" ,'|'                                                           S42          ");
		stringSqlQuery.append(" ,CASE WHEN TO_NUMBER(SUBSTR(INFO.fch_escritura_pub,8,4)) >=  1 AND           ");
		stringSqlQuery.append(" TO_NUMBER(SUBSTR(INFO.fch_escritura_pub,8,4)) <= 13           ");
		stringSqlQuery.append(" THEN SUBSTR(INFO.fch_escritura_pub,1,7) || '20' ||           ");
		stringSqlQuery.append(" SUBSTR(INFO.fch_escritura_pub,10,2)          ");
		stringSqlQuery.append(" ELSE CASE WHEN TO_NUMBER(SUBSTR(INFO.fch_escritura_pub,8,4)) >= 14 AND          ");
		stringSqlQuery.append(" TO_NUMBER(SUBSTR(INFO.fch_escritura_pub,8,4)) <= 99           ");
		stringSqlQuery.append(" THEN SUBSTR(INFO.fch_escritura_pub,1,7) || '19' ||           ");
		stringSqlQuery.append(" SUBSTR(INFO.fch_escritura_pub,10,2)          ");
		stringSqlQuery.append(" ELSE INFO.fch_escritura_pub       ");
		stringSqlQuery.append(" END           ");
		stringSqlQuery.append(" END                                                        DATEOFREG                      ");
		stringSqlQuery.append(" ,'|'                                                           S43          ");
		stringSqlQuery.append(" ,SOLI.rfc                                                   FOLIO_RFC                      ");
		stringSqlQuery.append(" ,'|'                                                           S44          ");
		stringSqlQuery.append(" ,''                                                         PLACE_REGISTRATION             ");
		stringSqlQuery.append(" ,'|'                                                           S45          ");
		stringSqlQuery.append(" ,'|||'                       SHAREHOLDER_NAME_1_2_3           ");
		stringSqlQuery.append(" ,SOLI.fnombre                                               NAME                          ");
		stringSqlQuery.append(" ,'|'                                                           S49          ");
		stringSqlQuery.append(" ,SOLI.fpaterno                                              LAST_NAME                     ");
		stringSqlQuery.append(" ,'|'                                                           S50          ");
		stringSqlQuery.append(" ,SOLI.fmaterno                                              SECOND_LAST_NAME             ");
		stringSqlQuery.append(" ,'|'                                                           S51          ");
		stringSqlQuery.append(" ,''                                                         SECOND_NAME                  ");
		stringSqlQuery.append(" ,'|'                                                           S52                 ");
		

	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" FROM       operaciones ope          ");
		stringSqlQuery.append(" INNER JOIN (SELECT  CASE WHEN TRIM(fis.rfc) IS NOT NULL                                    ");
		stringSqlQuery.append(" THEN 'FI' || TO_CHAR(fis.id_persona)                               ");
		stringSqlQuery.append(" ELSE 'MO' || TO_CHAR(mor.id_persona)                               ");
		stringSqlQuery.append(" END                                               id_titular          ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL                                    ");
		stringSqlQuery.append(" THEN fis.nombre ||' '|| fis.paterno ||' '||fis.materno           ");
		stringSqlQuery.append(" ELSE mor.razon_social                            ");
		stringSqlQuery.append(" END)                                          nomb_comp_titular             ");
		stringSqlQuery.append(" ,MAX(poo.id_pros_oper)                             id_pros_oper          ");
		stringSqlQuery.append(" ,MAX(cso.cve_status)                               cve_status           ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL                                    ");
		stringSqlQuery.append(" THEN fis.rfc                               ");
		stringSqlQuery.append(" ELSE mor.rfc                               ");
		stringSqlQuery.append(" END)                                               rfc          ");
		stringSqlQuery.append(" ,MAX(fis.nombre)                                   fnombre                 ");
		stringSqlQuery.append(" ,MAX(fis.paterno)                                  fpaterno                ");
		stringSqlQuery.append(" ,MAX(fis.materno)                                  fmaterno                ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL          ");
		stringSqlQuery.append(" THEN CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'ENE'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'ABR'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'AGO'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 4, 3) = 'DIC'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE TO_CHAR(fis.fecha_nacimiento, 'DD-MON-YYYY')          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" ELSE  NULL               ");
		stringSqlQuery.append(" END)                                          fch_nac                                             ");
		stringSqlQuery.append(" ,MAX(CASE WHEN TRIM(fis.rfc) IS NOT NULL                                    ");
		stringSqlQuery.append(" THEN '1'            ");
		stringSqlQuery.append(" ELSE '2'                                   ");
		stringSqlQuery.append(" END)                                          tip_persona                                       ");
		stringSqlQuery.append(" FROM      operaciones                  ope          ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones        poo  ON  ope.id_pros_oper       =  poo.id_pros_oper          ");
		stringSqlQuery.append(" AND  TO_CHAR(ope.fecha_activacion, 'YYYYMMDD') BETWEEN '"+getFechaInicial()+"' AND '"+getFechaFinal()+"'     ");
		stringSqlQuery.append(" INNER JOIN prospecto                    pro  ON  poo.id_pros_oper       =  pro.id_pros_oper          ");
		stringSqlQuery.append(" INNER JOIN cat_status_operacion         cso  ON  poo.cve_status         =  cso.cve_status          ");
		stringSqlQuery.append(" AND  poo.cve_status        IN  (7, 8, 9, 18, 19, 20, 21, 23, 25, 58)          ");
		stringSqlQuery.append(" AND  pro.id_rol             = 1             ");
		stringSqlQuery.append(" AND  pro.tipo_accesorio     = 1          ");
		stringSqlQuery.append(" AND  pro.status_activo      = 'S'          ");
		stringSqlQuery.append(" LEFT JOIN fisicas                      fis  ON  TRIM(poo.rfc)          =  TRIM(fis.rfc)          ");
		stringSqlQuery.append(" LEFT JOIN morales                      mor  ON  TRIM(poo.rfc)          =  TRIM(mor.rfc)             ");
		stringSqlQuery.append(" GROUP BY   CASE WHEN TRIM(fis.rfc) IS NOT NULL                                    ");
		stringSqlQuery.append(" THEN 'FI' || TO_CHAR(fis.id_persona)                               ");
		stringSqlQuery.append(" ELSE 'MO' || TO_CHAR(mor.id_persona)                               ");
		stringSqlQuery.append(" END        ");
		stringSqlQuery.append(" ORDER BY   CASE WHEN TRIM(fis.rfc) IS NOT NULL                                    ");
		stringSqlQuery.append(" THEN 'FI' || TO_CHAR(fis.id_persona)                               ");
		stringSqlQuery.append(" ELSE 'MO' || TO_CHAR(mor.id_persona)                               ");
		stringSqlQuery.append(" END           ");
		stringSqlQuery.append(" ,MAX(poo.id_pros_oper)          ");
		stringSqlQuery.append(" )     SOLI   ON  ope.id_pros_oper   =  SOLI.id_pros_oper           ");
		stringSqlQuery.append(" LEFT JOIN (SELECT   SOL_OFI_ASE.numero_contrato          ");
		stringSqlQuery.append(" ,SOL_OFI_ASE.id_pros_oper          ");
		stringSqlQuery.append(" ,SOL_OFI_ASE.rfc            ");
		stringSqlQuery.append(" ,SOL_OFI_ASE.descripcion    status_oper          ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)         ");
		stringSqlQuery.append(" THEN 99          ");
		stringSqlQuery.append(" ELSE OFI.cve_oficina         ");
		stringSqlQuery.append(" END                        cve_oficina           ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)         ");
		stringSqlQuery.append(" THEN 'OFICINA CENTRAL'          ");
		stringSqlQuery.append(" ELSE OFI.nomb_oficina          ");
		stringSqlQuery.append(" END                        nomb_oficina          ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)         ");
		stringSqlQuery.append(" THEN 99          ");
		stringSqlQuery.append(" ELSE ASE.cve_asesor           ");
		stringSqlQuery.append(" END                         cve_asesor          ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)         ");
		stringSqlQuery.append(" THEN ''           ");
		stringSqlQuery.append(" ELSE ASE.nomb_asesor          ");
		stringSqlQuery.append(" END                         nomb_asesor           ");
		stringSqlQuery.append(" FROM (SELECT  ope.numero_contrato          ");
		stringSqlQuery.append(" ,poo.id_pros_oper           ");
		stringSqlQuery.append(" ,poo.rfc         ");
		stringSqlQuery.append(" ,cso.descripcion          ");
		stringSqlQuery.append(" ,dpn.id_nivel_1          ");
		stringSqlQuery.append(" ,dpn.id_nivel_2          ");
		stringSqlQuery.append(" FROM      operaciones            ope          ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones  poo  ON  ope.id_pros_oper       =  poo.id_pros_oper           ");
		stringSqlQuery.append(" INNER JOIN cat_status_operacion   cso  ON  poo.cve_status         =  cso.cve_status           ");
		 
		stringSqlQuery.append(" INNER JOIN datos_per_niveles      dpn  ON  poo.id_datos_per_nivel =  dpn.id_datos_per_nivel          ");
		stringSqlQuery.append(" )   SOL_OFI_ASE       ");
		stringSqlQuery.append(" INNER JOIN            ");
		stringSqlQuery.append(" (SELECT  dpn.id_nivel_1                                             cve_oficina          ");
		stringSqlQuery.append(" ,dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno     nomb_oficina          ");
		stringSqlQuery.append(" ,cu.usuario          ");
		stringSqlQuery.append(" FROM      datos_per_niveles  dpn          ");
		stringSqlQuery.append(" INNER JOIN rel_usuario_nivel  run  ON  run.id_datos_per_nivel  =  dpn.id_datos_per_nivel          ");
		stringSqlQuery.append(" INNER JOIN cat_usuarios        cu  ON  cu.id_usuario           =  run.id_usuario          ");
		stringSqlQuery.append(" INNER JOIN cat_nivel_1        cn1  ON  cn1.id_nivel_1          =  dpn.id_nivel_1           ");
		stringSqlQuery.append(" AND  cn1.visible             =  'S'          ");
		stringSqlQuery.append(" AND  cu.cve_status_usuario   =  1           ");
		stringSqlQuery.append(" AND  dpn.id_nivel_2         IS NULL          ");
		stringSqlQuery.append(" )   OFI  ON  SOL_OFI_ASE.ID_NIVEL_1 = OFI.cve_oficina           ");
		stringSqlQuery.append(" INNER JOIN           ");
		stringSqlQuery.append(" (SELECT   dpn.id_nivel_2                                           cve_asesor          ");
		stringSqlQuery.append(" ,dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno   nomb_asesor           ");
		stringSqlQuery.append(" FROM datos_per_niveles dpn       ");
		stringSqlQuery.append(" WHERE dpn.id_nivel_2 IS NOT NULL           ");
		stringSqlQuery.append(" AND dpn.id_nivel_3 IS NULL          ");
		stringSqlQuery.append(" )   ASE  ON  SOL_OFI_ASE.id_nivel_2 = ASE.cve_asesor          ");
		stringSqlQuery.append(" ORDER BY SOL_OFI_ASE.id_pros_oper          ");
		stringSqlQuery.append(" )   DPER   ON  SOLI.id_pros_oper =  DPER.id_pros_oper          ");
		stringSqlQuery.append(" LEFT JOIN          ");
		stringSqlQuery.append(" (SELECT p.id_pros_oper,          ");
		stringSqlQuery.append(" MAX(b.sexo)       sexo           ");
		stringSqlQuery.append(" FROM      prospecto     p        ");
		stringSqlQuery.append(" INNER JOIN beneficiarios b  ON  p.id_accesorio  = b.id_beneficiario           ");
		stringSqlQuery.append(" AND p.tipo_accesorio = 16       ");
		stringSqlQuery.append(" AND p.id_rol         = 1           ");
		stringSqlQuery.append(" AND p.status_activo  = 'S'          ");
		stringSqlQuery.append(" GROUP BY  p.id_pros_oper           ");
		stringSqlQuery.append(" ORDER BY  p.id_pros_oper                                    ");
		stringSqlQuery.append(" ) PROS  ON  SOLI.id_pros_oper = PROS.id_pros_oper          ");
		stringSqlQuery.append(" LEFT JOIN        ");
		stringSqlQuery.append(" (     ");
		stringSqlQuery.append(" SELECT  pro.id_pros_oper          ");
		stringSqlQuery.append(" ,CASE WHEN cnac.descripcion  = 'MEXICO'          ");
		stringSqlQuery.append(" THEN 'MX'          ");
		stringSqlQuery.append(" ELSE 'US'          ");
		stringSqlQuery.append(" END                       nacionalidad          ");
		stringSqlQuery.append(" ,cnac.clave_pais          lugar_nacimiento     ");
		stringSqlQuery.append(" ,pfis.sexo    ");
		
		stringSqlQuery.append(" FROM       prospecto           pro       ");
		stringSqlQuery.append(" INNER JOIN prospectos_fisicos  pfis  ON  pro.id_accesorio       =  pfis.id_pros_fisico           ");
		stringSqlQuery.append(" AND  pro.tipo_accesorio     =  4           ");
		stringSqlQuery.append(" AND  pro.id_rol             =  1          ");
		stringSqlQuery.append(" AND  pro.status_activo      = 'S'          ");
		stringSqlQuery.append(" INNER JOIN cat_nacionalidades   cnac  ON  pfis.cve_nacionalidad  =  cnac.cve_nacionalidad       ");
		stringSqlQuery.append(" )                                  NAC  ON  SOLI.id_pros_oper      =  NAC.id_pros_oper     ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  p.id_pros_oper           ");
		stringSqlQuery.append(" ,pf.curp          ");
		stringSqlQuery.append(" ,es.descripcion         grado_est         ");
		stringSqlQuery.append(" ,pf.correo ");
		stringSqlQuery.append(" ,cpro.code_cnbv           ");
		stringSqlQuery.append(" FROM      prospecto          p       ");
		stringSqlQuery.append(" INNER JOIN prospectos_fisicos pf  ON  p.id_accesorio         =  pf.id_pros_fisico           ");
		stringSqlQuery.append(" AND  p.tipo_accesorio       =  4         ");
		stringSqlQuery.append(" INNER JOIN cat_estudios       es  ON  pf.cve_grado_estudios  =  es.cve_grado_estudios          ");
		stringSqlQuery.append(" INNER JOIN cat_profesiones    cpro  ON  pf.cve_profesion  =  cpro.cve_profesion          ");
		
		stringSqlQuery.append(" AND p.id_rol = 1 AND p.status_activo = 'S'       ");
		stringSqlQuery.append(" )  PF  ON  SOLI.id_pros_oper = PF.id_pros_oper       ");
		stringSqlQuery.append(" LEFT JOIN (     ");
		
		stringSqlQuery.append(" SELECT  p.id_pros_oper          ");
		stringSqlQuery.append(" ,e.id_empleo             ");
		stringSqlQuery.append(" ,e.nombre         nombre_empleo          ");
		stringSqlQuery.append(" ,cac.descripcion          ");
		stringSqlQuery.append(" ,e.giro           giro_empresa       ");
		stringSqlQuery.append(" ,e.puesto     ");
		stringSqlQuery.append(" ,ccli.descripcion_cnbv       ");
		stringSqlQuery.append(" ,csec.identificador_cnbv   descripcion_sector           ");
		stringSqlQuery.append(" FROM      prospecto          p           ");
		stringSqlQuery.append(" INNER JOIN empleos            e  ON  p.id_accesorio   = e.id_empleo       ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_cliente_empleado ccli on e.id_cliente_empleado = ccli.id_cliente_empleado     ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_sector_empresa   csec on e.id_cat_sector_empresa = csec.id_cat_sector_empresa      ");
		stringSqlQuery.append(" AND  p.tipo_accesorio = 3           ");
		stringSqlQuery.append(" AND  p.id_rol         = 1           ");
		stringSqlQuery.append(" AND  p.status_activo  = 'S'          ");
		stringSqlQuery.append(" INNER JOIN cat_actividades  cac  ON  e.cve_actividad  = cac.cve_actividad          ");
		 
		stringSqlQuery.append(" ) EMP  ON  SOLI.id_pros_oper  =  EMP.id_pros_oper          ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  poo.id_pros_oper          ");
		stringSqlQuery.append(" ,ief.ingreso_fijo       ");
		stringSqlQuery.append(" FROM      prospecto_operaciones  poo          ");
		stringSqlQuery.append(" INNER JOIN prospecto              pro  ON  poo.id_pros_oper    =  pro.id_pros_oper          ");
		stringSqlQuery.append(" AND  pro.tipo_accesorio  = 6           ");
		stringSqlQuery.append(" AND  pro.id_rol          = 1           ");
		stringSqlQuery.append(" AND  pro.status_activo   = 'S'          ");
		stringSqlQuery.append(" INNER JOIN inf_economica_fisica   ief  ON  pro.id_accesorio    = ief.id_ief           ");
		stringSqlQuery.append(" )   IEFIS        ON SOLI.id_pros_oper = IEFIS.id_pros_oper          ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  a.descripcion      niv_riesgo         ");
		stringSqlQuery.append(" ,pld.dictamen          ");
		stringSqlQuery.append(" ,pld.aclaracion_peps          ");
		stringSqlQuery.append(" ,pld.clave_actividad          ");
		stringSqlQuery.append(" ,ca.descripcion_actividad          ");
		stringSqlQuery.append(" ,pld.id_peps           ");
		stringSqlQuery.append(" ,pld. id_pros_oper          ");
		stringSqlQuery.append(" FROM      fmatf_t_pld                    pld          ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_actividad_eco_cnbv   ca  ON  pld.clave_actividad   =  ca.clave_actividad          ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_clasificacion_ries    a  ON  pld.id_clasificacion  =   a.id_clasificacion           ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_coincidencias_regi    b  ON  pld.id_coincidencias  =   b.id_coincidencias           ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_validacion_identif    c  ON  pld.id_validacion     =   c.id_validacion           ");
		stringSqlQuery.append(" )     PLD  ON  SOLI.id_pros_oper  =  PLD.id_pros_oper           ");
		stringSqlQuery.append(" LEFT JOIN      ");
		stringSqlQuery.append(" (     ");
		stringSqlQuery.append(" SELECT  TRIM(mor.rfc)                           RFC          ");
		stringSqlQuery.append(" ,MAX(cba.cve_clave_banxico)              act_economica          ");
		stringSqlQuery.append(" ,MAX(iem.num_empleados)                  num_emp_acreditado           ");
		stringSqlQuery.append(" ,MAX(iem.facturacion_ultimo_ejercicio)   ing_bru_acreditado          ");
		stringSqlQuery.append(" ,MAX(iem.activo)                         activo          ");
		stringSqlQuery.append(" ,MAX(iem.capital_contable)               capital          ");
		stringSqlQuery.append(" ,cran.identificador_rango ");
		stringSqlQuery.append(" ,crto.clave_cnbv     ");
		stringSqlQuery.append(" FROM      operaciones               ope          ");
		stringSqlQuery.append(" INNER JOIN PROSpecto_operaciones     poo  ON  ope.id_pros_oper       =  poo.id_pros_oper         ");
		stringSqlQuery.append(" INNER JOIN morales                   mor  ON  TRIM(poo.rfc)          =  TRIM(mor.rfc)                         ");
		stringSqlQuery.append(" INNER JOIN PROSpecto                 pro  ON  poo.id_pros_oper       =  pro.id_pros_oper          ");
		stringSqlQuery.append(" AND  pro.tipo_persona       =  2          ");
		stringSqlQuery.append(" AND  pro.tipo_accesorio     =  15          ");
		stringSqlQuery.append(" AND  pro.id_rol             =  1          ");
		stringSqlQuery.append(" AND  pro.status_activo      = 'S'     ");
		stringSqlQuery.append(" LEFT JOIN inf_economica_moral       iem  ON  pro.id_accesorio       =  iem.id_iem          ");
		stringSqlQuery.append(" inner join fmatf_t_cat_rango_empleados cran on iem.id_cat_rango_empleados = cran.id_cat_rango_empleados     ");
		stringSqlQuery.append(" inner join fmtf_t_cat_tipo_organizacion crto on iem.id_tipo_organizacion = crto.id_tipo_organizacion ");
		stringSqlQuery.append(" INNER JOIN cat_claves_banxico        cba  ON  iem.cve_clave_banxico  =  cba.cve_clave_banxico         ");
		stringSqlQuery.append(" GROUP BY TRIM(mor.rfc)     ");
		stringSqlQuery.append(" ,cran.identificador_rango ");
		stringSqlQuery.append(" ,crto.clave_cnbv          ");
		stringSqlQuery.append(" ORDER BY TRIM(mor.rfc)          ");
		stringSqlQuery.append(" )     DACEC         ON  TRIM(SOLI.rfc)   =  TRIM(DACEC.rfc)          ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  p.id_pros_oper          ");
		stringSqlQuery.append(" ,inj.fecha_escritura_publica         ");
		stringSqlQuery.append(" ,NVL(CASE WHEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 4, 3) = 'ENE'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 4, 3) = 'ABR'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 4, 3) = 'AGO'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 4, 3) = 'DIC'          ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY'), 7, 5)          ");
		stringSqlQuery.append(" ELSE TO_CHAR(inj.fecha_escritura_publica, 'DD-MON-YYYY')          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END          ");
		stringSqlQuery.append(" END, '01-JAN-2013')                 fch_escritura_pub         ");
		stringSqlQuery.append(" ,inj.escritura_publica          ");
		stringSqlQuery.append(" FROM      prospecto       p          ");
		stringSqlQuery.append(" INNER JOIN inf_juridica  inj  ON  p.id_accesorio    =  inj.id_inf_juridica          ");
		stringSqlQuery.append(" AND  p.tipo_accesorio  =  12          ");
		stringSqlQuery.append(" AND  p.id_rol          =  1           ");
		stringSqlQuery.append(" AND  p.status_activo   = 'S'          ");
		stringSqlQuery.append(" )      INFO  ON  SOLI.id_pros_oper  =  INFO.id_pros_oper      ");
		stringSqlQuery.append(" inner join     ");
		stringSqlQuery.append(" (     ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" pro.id_pros_oper     ");
		stringSqlQuery.append(" ,cc.descripcion   lugar_residencia     ");
		stringSqlQuery.append(" from prospecto pro     ");
		stringSqlQuery.append(" inner join domicilios do on pro.id_accesorio = do.id_domicilio and pro.tipo_accesorio = 1      ");
		stringSqlQuery.append(" and pro.status_activo = 'S' and pro.id_rol = 1       ");
		stringSqlQuery.append(" inner join cat_ciudades cc on do.cve_ciudad = cc.cve_ciudad      ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipos_domicilios tip on do.id_tipos_domicilios = tip.id_tipos_domicilios         ");
		stringSqlQuery.append(" )DOMI on SOLI.id_pros_oper =  DOMI.id_pros_oper         ");
		
		  stringSqlQuery.append(" left join (");
		  stringSqlQuery.append("      select OPER.ID_OPER, ");
		  stringSqlQuery.append("           case when pr.tipo_accesorio = 4 then   /*fisica*/              ");
		  stringSqlQuery.append("               case when em.id_actividad_eco_cnbv is null  /*'No tiene actividad economica CNVB'*/");
		  stringSqlQuery.append("                    then");
		  stringSqlQuery.append("                        case when fi.cve_clave_banxico is null or fi.cve_clave_banxico = 0 /*NO tiene actividad economica Banxico*/");
		  stringSqlQuery.append("                           then '9999999'");
		  stringSqlQuery.append("                        else (select cb.clave_banxico from cat_claves_banxico cb where cb.cve_clave_banxico = fi.cve_clave_banxico)");
		  stringSqlQuery.append("                        end                ");
		  stringSqlQuery.append("                    else (select  aec.clave_actividad from fmatf_t_cat_actividad_eco_cnbv aec where aec.id_actividad_eco_cnbv = em.id_actividad_eco_cnbv)");
		  stringSqlQuery.append("                    end");
		  stringSqlQuery.append("               else /*moral*/");
		  stringSqlQuery.append("                (select cb.clave_banxico from cat_claves_banxico cb where cb.cve_clave_banxico = iem.cve_clave_banxico) ");
		  stringSqlQuery.append("           end Clave_CNVB  ");
		  stringSqlQuery.append("      from operaciones oper,");
		  stringSqlQuery.append("           prospecto pr,");
		  stringSqlQuery.append("           fisicas fi,");
		  stringSqlQuery.append("           prospecto pr_em,");
		  stringSqlQuery.append("           empleos em,");
		  stringSqlQuery.append("           prospecto pr_acm,");
		  stringSqlQuery.append("           inf_economica_moral iem");
		  stringSqlQuery.append("    where oper.id_pros_oper = pr.id_pros_oper");
		  stringSqlQuery.append("      and pr.tipo_accesorio in (4,9)  /*persona fisica*/");
		  stringSqlQuery.append("      and pr.id_rol = 1 /*titular*/");
		  stringSqlQuery.append("      and pr.status_activo = 'S' /*activo*/");
		  stringSqlQuery.append("      and fi.id_persona (+) = pr.id_persona");
		  stringSqlQuery.append("      and oper.id_pros_oper = pr_em.id_pros_oper (+)");
		  stringSqlQuery.append("      and pr_em.tipo_accesorio (+) in (3)  /*em*/");
		  stringSqlQuery.append("      and pr_em.id_rol (+) = 1 /*titular*/");
		  stringSqlQuery.append("      and pr_em.status_activo (+) = 'S' /*activo*/");
		  stringSqlQuery.append("      and pr_em.id_accesorio = em.id_empleo (+)");
		  stringSqlQuery.append("      and oper.id_pros_oper = pr_acm.id_pros_oper (+)");
		  stringSqlQuery.append("      and pr_acm.tipo_accesorio (+) in (15)  /*em*/");
		  stringSqlQuery.append("      and pr_acm.id_rol (+) = 1 /*titular*/");
		  stringSqlQuery.append("      and pr_acm.status_activo (+) = 'S' /*activo*/");
		  stringSqlQuery.append("      and pr_acm.id_accesorio = iem.id_iem (+)");
		  stringSqlQuery.append(" ) ACT_ECON ON OPE.ID_OPER =  ACT_ECON.ID_OPER");

		
		stringSqlQuery.append(" ORDER BY  SOLI.id_Titular ");   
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