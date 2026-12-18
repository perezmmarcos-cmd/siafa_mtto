package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAccounts;

public class AccountsPldSqlFilter extends SqlFilter {
	private String fechaInicial;
	private String fechaFinal;
	
	public AccountsPldSqlFilter() {
	}
	
	
	public AccountsPldSqlFilter(String fechaInicial, String fechaFinal) {
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAccounts.class);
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
		
		stringSqlQuery.append(" SELECT 5                                                       DEPTNO                    ");
		stringSqlQuery.append(" ,'|'                                                             S01      ");
		stringSqlQuery.append(" ,DPER.cve_oficina                                              BRANCHCODE                     ");
		stringSqlQuery.append(" ,'|'                                                             S02      ");
		stringSqlQuery.append(" ,oper.numero_contrato                                          ACCTNO                       ");
		stringSqlQuery.append(" ,'|'                                                             S03        ");
		stringSqlQuery.append(" ,CASE WHEN TRIM(fis.rfc) IS NOT NULL                                ");
		stringSqlQuery.append(" THEN 'FI' || TO_CHAR(fis.id_persona)                           ");
		stringSqlQuery.append(" ELSE 'MO' || TO_CHAR(mor.id_persona)                           ");
		stringSqlQuery.append(" END                                                           CUSTCD                         ");
		stringSqlQuery.append(" ,'|'                                                             S04      ");
		stringSqlQuery.append(" ,CASE WHEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 4, 3) = 'ENE'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 4, 3) = 'ABR'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 4, 3) = 'AGO'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 4, 3) = 'DIC'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE TO_CHAR(cot.fecha_inicio, 'DD-MON-YYYY')      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END                                                          OPENDATE                     ");
		stringSqlQuery.append(" ,'|'                                                             S05      ");
		stringSqlQuery.append(" ,DPER.status_oper                                              STATUS                       ");
		stringSqlQuery.append(" ,'|'                                                             S06      ");
		stringSqlQuery.append(" ,CASE WHEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 4, 3) = 'ENE'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 4, 3) = 'ABR'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 4, 3) = 'AGO'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 4, 3) = 'DIC'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE TO_CHAR(ADD_MONTHS(AMOR.Fch_Exig, cot.plazo - 1), 'DD-MON-YYYY')      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END                                                          CLOSEDATE                    ");
		stringSqlQuery.append(" ,'|'                                                             S07      ");
		stringSqlQuery.append(" ,usu.usuario                                                   CREATEDBY                   ");
		stringSqlQuery.append(" ,'|'                                                             S08      ");
		stringSqlQuery.append(" ,cper.nombre                                                   SELLMGR                      ");
		stringSqlQuery.append(" ,'|'                                                             S09      ");
		stringSqlQuery.append(" ,'CREDITO'                                                     PRDCD                      ");
		stringSqlQuery.append(" ,'|'                                                             S10      ");
		stringSqlQuery.append(" ,DPER.id_pros_oper                                             UNIQUE_REF_NO_CR             ");
		stringSqlQuery.append(" ,'|'                                                             S11      ");
		stringSqlQuery.append(" ,CASE WHEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 4, 3) = 'ENE'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 4, 3) = 'ABR'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 4, 3) = 'AGO'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 4, 3) = 'DIC'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE TO_CHAR(oper.fecha_firma, 'DD-MON-YYYY')      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END                                                          DATE_OF_CONTRACT              ");
		stringSqlQuery.append(" ,'|'                                                             S12      ");
		stringSqlQuery.append(" ,CASE WHEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'ENE'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'ABR'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'AGO'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE CASE WHEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 4, 3) = 'DIC'      ");
		stringSqlQuery.append(" THEN SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY'), 7, 5)      ");
		stringSqlQuery.append(" ELSE TO_CHAR(oper.fecha_activacion, 'DD-MON-YYYY')      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END      ");
		stringSqlQuery.append(" END                                                          ACTIVATIONDATE              ");
		stringSqlQuery.append(" ,'|'                                                             S13   ");
		stringSqlQuery.append(" ,cot.plazo                                                     NOOFMONTHS_CR               ");
		stringSqlQuery.append(" ,'|'                                                             S14   ");
		stringSqlQuery.append(" , TO_CHAR(cot.valor_vehiculo, 99999999.99)                     VEHICLE_PRICE              ");
		stringSqlQuery.append(" ,'|'                                                             S15   ");
		stringSqlQuery.append(" ,cma.descripcion                                               VEHICLE_DESC                 ");
		stringSqlQuery.append(" ,'|'                                                             S16   ");
		stringSqlQuery.append(" ,cmo.descripcion                                               VEHICLE_MOD                  ");
		stringSqlQuery.append(" ,'|'                                                             S17   ");
		stringSqlQuery.append(" ,vei.serie                                                     VEHICLE_IDENT_NUM            ");
		stringSqlQuery.append(" ,'|'                                                             S18   ");
		stringSqlQuery.append(" ,vei.num_motor                                                 VEHICLE_ENGIN_NUMBER        ");
		stringSqlQuery.append(" ,'|'                                                             S19   ");
		stringSqlQuery.append(" ,vei.anio                                                      VEHICLE_REG_NO               ");
		stringSqlQuery.append(" ,'|'                                                             S20   ");
		stringSqlQuery.append(" ,ctv.descripcion                                               VEHICLE_CLASSIFICATION        ");
		stringSqlQuery.append(" ,'|'                                                             S21   ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" FROM (SELECT  SOL_OFI_ASE.numero_contrato      ");
		stringSqlQuery.append(" ,SOL_OFI_ASE.id_pros_oper      ");
		stringSqlQuery.append(" ,SOL_OFI_ASE.rfc        ");
		stringSqlQuery.append(" ,SOL_OFI_ASE.descripcion    status_oper      ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)     ");
		stringSqlQuery.append(" THEN 99      ");
		stringSqlQuery.append(" ELSE OFI.cve_oficina     ");
		stringSqlQuery.append(" END                        cve_oficina       ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)     ");
		stringSqlQuery.append(" THEN 'OFICINA CENTRAL'      ");
		stringSqlQuery.append(" ELSE OFI.nomb_oficina      ");
		stringSqlQuery.append(" END                        nomb_oficina      ");
		stringSqlQuery.append(" ,ASE.id_datos_per_nivel    id_asesor     ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)     ");
		stringSqlQuery.append(" THEN 99      ");
		stringSqlQuery.append(" ELSE ASE.cve_asesor       ");
		stringSqlQuery.append(" END                         cve_asesor      ");
		stringSqlQuery.append(" ,CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)     ");
		stringSqlQuery.append(" THEN ''       ");
		stringSqlQuery.append(" ELSE ASE.nomb_asesor      ");
		stringSqlQuery.append(" END                         nomb_asesor       ");
		stringSqlQuery.append(" FROM (SELECT  ope.numero_contrato      ");
		stringSqlQuery.append(" ,poo.id_pros_oper       ");
		stringSqlQuery.append(" ,poo.rfc     ");
		stringSqlQuery.append(" ,cso.descripcion      ");
		stringSqlQuery.append(" ,dpn.id_nivel_1      ");
		stringSqlQuery.append(" ,dpn.id_nivel_2      ");
		stringSqlQuery.append(" FROM      operaciones            ope      ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones  poo  ON  ope.id_pros_oper       =  poo.id_pros_oper       ");
		
		stringSqlQuery.append(" INNER JOIN cat_status_operacion   cso  ON  poo.cve_status         =  cso.cve_status       ");
		
		stringSqlQuery.append(" INNER JOIN datos_per_niveles      dpn  ON  poo.id_datos_per_nivel =  dpn.id_datos_per_nivel      ");
		stringSqlQuery.append(" )   SOL_OFI_ASE   ");
		stringSqlQuery.append(" INNER JOIN        ");
		stringSqlQuery.append(" (SELECT  dpn.id_nivel_1                                             cve_oficina      ");
		stringSqlQuery.append(" ,dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno     nomb_oficina      ");
		stringSqlQuery.append(" ,cu.usuario      ");
		stringSqlQuery.append(" FROM      datos_per_niveles  dpn      ");
		stringSqlQuery.append(" INNER JOIN rel_usuario_nivel  run  ON  run.id_datos_per_nivel  =  dpn.id_datos_per_nivel      ");
		stringSqlQuery.append(" INNER JOIN cat_usuarios        cu  ON  cu.id_usuario           =  run.id_usuario      ");
		stringSqlQuery.append(" INNER JOIN cat_nivel_1        cn1  ON  cn1.id_nivel_1          =  dpn.id_nivel_1       ");
		stringSqlQuery.append(" AND  cn1.visible             =  'S'      ");
		stringSqlQuery.append(" AND  cu.cve_status_usuario   =  1       ");
		stringSqlQuery.append(" AND  dpn.id_nivel_2         IS NULL      ");
		stringSqlQuery.append(" )   OFI  ON  SOL_OFI_ASE.ID_NIVEL_1 = OFI.cve_oficina       ");
		stringSqlQuery.append(" INNER JOIN      ");
		stringSqlQuery.append(" (SELECT  dpn.id_datos_per_nivel      ");
		stringSqlQuery.append(" ,dpn.id_nivel_2                                           cve_asesor      ");
		stringSqlQuery.append(" ,dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno   nomb_asesor       ");
		stringSqlQuery.append(" FROM datos_per_niveles dpn   ");
		stringSqlQuery.append(" WHERE dpn.id_nivel_2 IS NOT NULL       ");
		stringSqlQuery.append(" AND dpn.id_nivel_3 IS NULL           ");
		stringSqlQuery.append(" )   ASE  ON  SOL_OFI_ASE.id_nivel_2 = ASE.cve_asesor      ");
		stringSqlQuery.append(" ORDER BY SOL_OFI_ASE.id_pros_oper      ");
		stringSqlQuery.append(" )                           DPER     ");
		stringSqlQuery.append(" LEFT JOIN rel_usuario_nivel           univ  ON  DPER.id_asesor          =  univ.id_datos_per_nivel      ");
		stringSqlQuery.append(" LEFT JOIN cat_usuarios                 usu  ON  univ.id_usuario         =  usu.id_usuario      ");
		stringSqlQuery.append(" LEFT JOIN rel_usuario_perfiles         rup  ON  univ.id_usuario         =  rup.id_usuario      ");
		stringSqlQuery.append(" LEFT JOIN cat_perfiles                cper  ON  rup.cve_perfil          =  cper.cve_perfil      ");
		stringSqlQuery.append(" INNER JOIN operaciones                 oper  ON  DPER.id_pros_oper       =  oper.id_pros_oper      ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones       poop  ON  oper.id_pros_oper       =  poop.id_pros_oper      ");
		stringSqlQuery.append(" AND  TO_CHAR(oper.fecha_activacion, 'YYYYMMDD')  BETWEEN '"+getFechaInicial()+"' AND '"+getFechaFinal()+"' ");
		stringSqlQuery.append(" AND  poop.cve_status        IN  (7, 8, 9, 18, 19, 20, 21, 23, 25, 58)      ");
		stringSqlQuery.append(" LEFT JOIN fisicas                      fis  ON  TRIM(DPER.rfc)          =  TRIM(fis.rfc)      ");
		stringSqlQuery.append(" LEFT JOIN morales                      mor  ON  TRIM(DPER.rfc)          =  TRIM(mor.rfc)      ");
		stringSqlQuery.append(" INNER JOIN vw_pros_vehiculo_cotizacion  pvc  ON  DPER.id_pros_oper       =  pvc.id_pros_oper      ");
		stringSqlQuery.append(" INNER JOIN cotizaciones                 cot  ON  pvc.id_cotizacion       =  cot.id_cotizacion      ");
		stringSqlQuery.append(" LEFT JOIN vehiculos                    vei  ON  pvc.id_vehiculo         =  vei.id_vehiculo        ");
		stringSqlQuery.append(" LEFT JOIN cat_marcas                   cma  ON  vei.cve_marca            =  cma.cve_marca     ");
		stringSqlQuery.append(" LEFT JOIN cat_modelos                  cmo  ON  vei.cve_modelo           =  cmo.cve_modelo      ");
		stringSqlQuery.append(" AND  vei.cve_marca           =  cmo.cve_marca      ");
		stringSqlQuery.append(" AND  vei.anio                =  cmo.anio      ");
		stringSqlQuery.append(" AND  vei.cve_ramo            =  cmo.cve_ramo      ");
		stringSqlQuery.append(" LEFT JOIN cat_tipo_vehiculo            ctv  ON  vei.cve_tipo_vehiculo   =  ctv.cve_tipo_vehiculo       ");
		stringSqlQuery.append(" INNER JOIN (SELECT  id_oper     ");
		stringSqlQuery.append(" ,fecha_fin + 1   Fch_Exig      ");
		stringSqlQuery.append(" FROM amortizaciones   amo      ");
		stringSqlQuery.append(" WHERE amo.numero_recibo = 1     ");
		stringSqlQuery.append(" )                           AMOR  ON  oper.id_oper            =  AMOR.id_oper       ");
		stringSqlQuery.append(" ORDER BY DPER.cve_oficina       ");
		stringSqlQuery.append(" ,oper.numero_contrato  ");     
		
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