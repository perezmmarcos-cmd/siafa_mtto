package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlTransactions;

public class TransactionsPldSqlFilter extends SqlFilter{
	private String fechaInicial;
	private String fechaFinal;
	private String consultaFechaSwitch;
	
	public TransactionsPldSqlFilter() {
	}
	
	public TransactionsPldSqlFilter(String fechaInicial, String fechaFinal, String consultaFechaSwitch) {
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.consultaFechaSwitch = consultaFechaSwitch;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlTransactions.class);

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
		stringSqlQuery.append("select   ");
		stringSqlQuery.append("'5|'                                                                               P0  ");
		stringSqlQuery.append(",vw.numero_contrato||'-'||det.identificador_cobro_cnbv||'-'||vw.numero_recibo      TXNNO  ");
		stringSqlQuery.append(",'|'                                                                               P1  ");
		stringSqlQuery.append(",nvl(det.imp_cobro,0)                                                              TXNAMNT  ");
		stringSqlQuery.append(",'|'                                                                               P2  ");
		
		stringSqlQuery.append(",CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'ENE'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'ABR'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'AGO'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'DIC'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY')           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END                                                                                                              TXDATE   ");
		
		
		
		stringSqlQuery.append(",'|'                                                                                                             P3  ");
		stringSqlQuery.append(",ctco.descripcion                                                                                                TXTYPE   ");
		stringSqlQuery.append(",'|'                                                                                                             P4          ");
		stringSqlQuery.append(",'CR'                                                                                                            CASHFLOWTYPE  ");
		stringSqlQuery.append(",'|'                                                                                                             P5     ");
		stringSqlQuery.append(",'1'                                                                                                             CURRCD           ");
		stringSqlQuery.append(",'|'                                                                                                             P6  ");
		stringSqlQuery.append(",propie.descripcion                                                                                              BENEFICIARY_ID  ");
		stringSqlQuery.append(",'|'                                                                                                             P7  ");
		stringSqlQuery.append(",'08'                                                                                                            TYPEOPSTR           ");
		stringSqlQuery.append(",'|'                                                                                                             P8           ");
		stringSqlQuery.append(",'0'||det.id_tipo_pago                                                                                           OPINSTRSTR           ");
		stringSqlQuery.append(",'|'                                                                                                             P9           ");
		stringSqlQuery.append(",' '                                                                                                             REGION           ");
		stringSqlQuery.append(",'|'                                                                                                             P10           ");
		stringSqlQuery.append(",CASE WHEN proo.tipo_accesorio = 4         ");
		stringSqlQuery.append("THEN 'FI' || TO_CHAR(proo.id_persona)           ");
		stringSqlQuery.append("ELSE 'MO' || TO_CHAR(proo.id_persona)           ");
		stringSqlQuery.append("END                                                                                                              CUSTOMERNO           ");
		stringSqlQuery.append(",'|'                                                                                                             P11   ");
		stringSqlQuery.append(",cot.mensualidad                                                                                                 MONTLY_AMOUNT            ");
		stringSqlQuery.append(",'|'                                                                                                             P12           ");
		stringSqlQuery.append(",CASE WHEN cot.domiciliado = 'S' THEN 'Y'                                                              ");
		stringSqlQuery.append("ELSE 'N'                                                             ");
		stringSqlQuery.append("END                                                                                                              DEBIT_TO_CUSTOMER           ");
		stringSqlQuery.append(",'|'                                                                                                             P13           ");
		stringSqlQuery.append(",vw.numero_recibo                                                                                                UNIQUE_IDENTIFICATION_NO           ");
		stringSqlQuery.append(",'|'                                                                                                             P14           ");
		stringSqlQuery.append(",catb.descripcion                                                                                                BANKNAME           ");
		stringSqlQuery.append(",'|'                                                                                                             P15        ");
		stringSqlQuery.append(",o.NUMERO_CONTRATO                                                                                               ACCTNO           ");
		stringSqlQuery.append(",'|'                                                                                                             P16           ");
		stringSqlQuery.append(",FINANCIADO.financiado                                                                                           FINANCING           ");
		stringSqlQuery.append(",'|'                                                                                                             P17           ");
		stringSqlQuery.append(",am.insoluto                                                                                                     BALANCE           ");
		stringSqlQuery.append(",'|'                                                                                                             P18           ");
		stringSqlQuery.append(",nvl(vw.amortizacion,0)                                                                                          AMORTIZACION_CAP           ");
		stringSqlQuery.append(",'|'                                                                                                             P19           ");
		stringSqlQuery.append(",nvl(vw.interes,0)                                                                                               AMORTIZACION_INT           ");
		stringSqlQuery.append(",'|'                                                                                                             P20           ");
		stringSqlQuery.append(",nvl(vw.iva,0)                                                                                                   AMORTIZACION_TAX           ");
		stringSqlQuery.append(",'|'                                                                                                             P21           ");
		stringSqlQuery.append(",''                                                                                                              CONTRACT_DATE            ");
		stringSqlQuery.append(",'|'                                                                                                             P22           ");
		stringSqlQuery.append(",''                                                                                                              LASTPAYMNET_DATE           ");
		stringSqlQuery.append(",'|'                                                                                                             P23  ");
		stringSqlQuery.append(",nvl(rmc.monto,0)                                                                                                COMISION_OPENING           ");
		stringSqlQuery.append(",'|'                                                                                                             P24            ");
		stringSqlQuery.append(",nvl(o.comision_cedida,0)                                                                                        COMISION_AGENT           ");
		stringSqlQuery.append(",'|'                                                                                                             P25           ");
		stringSqlQuery.append(",case  ");
		stringSqlQuery.append("when am.interes+am.iva = 0 then  2 ");
		stringSqlQuery.append("when months_between(to_date(vw.fecha_exigibilidad+90,'DD/MM/YYYY'),to_date(vw.fecha_cobro,'DD/MM/YYYY')) < 0 then 3 ");
		stringSqlQuery.append("when months_between(to_date(vw.fecha_exigibilidad+90,'DD/MM/YYYY'),to_date(vw.fecha_cobro,'DD/MM/YYYY')) >= 0 then 1 ");
		stringSqlQuery.append("else 1 end                                                                                            PAYMENT_ID           ");
		stringSqlQuery.append(",'|'                                                                                                             P26           ");
		stringSqlQuery.append(",nvl(vw.moratorios,0)                                                                                            PENALTY_AMOUNT           ");
		stringSqlQuery.append(",'|'                                                                                                             P27           ");
		stringSqlQuery.append(",nvl(vw.iva_moratorios,0)                                                                                        PENALTY_AMOUNT_TAX           ");
		stringSqlQuery.append(",'|'                                                                                                             P28            ");
		stringSqlQuery.append(",CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'ENE'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'ABR'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'AGO'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 4, 3) = 'DIC'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE TO_CHAR(vw.fecha_cobro, 'DD-MON-YYYY')           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END                                                                                                    PENALTY_DATE           ");
		stringSqlQuery.append(",'|'                                                                                                   P29            ");
		stringSqlQuery.append(",''                                                                                                    PENALTY_TYPE           ");
		stringSqlQuery.append(",'|'                                                                                                   P30            ");
		stringSqlQuery.append(",vw.id_det_cobro                                                                                       IDENTIFICATION_CHARGE           ");
		stringSqlQuery.append(",'|'                                                                                                   P31            ");
		stringSqlQuery.append(",nvl(vw.moratorios,0)+nvl(vw.iva_moratorios,0)                                                         CHARGE_PENALTY           ");
		stringSqlQuery.append(",'|'                                                                                                   P32            ");
		stringSqlQuery.append(",nvl(vw.moratorios,0)                                                                                  CHARGE_PENALTY_INT           ");
		stringSqlQuery.append(",'|'                                                                                                   P33            ");
		stringSqlQuery.append(",nvl(vw.iva_moratorios,0)                                                                              CHARGE_PENALTY_TAX           ");
		stringSqlQuery.append(",'|'                                                                                                   P34           ");
		stringSqlQuery.append(",c.id_cobro                                                                                            CHARGE_PENALTY_NO           ");
		stringSqlQuery.append(",'|'                                                                                                   P35            ");
		stringSqlQuery.append(",c.id_cobro                                                                                            ID_CHARGE   ");

		stringSqlQuery.append(",'|'                                                                                                     P36   ");
		stringSqlQuery.append(",c.archivo                                                                                               ID_BANK_CHARGE                    ");
		stringSqlQuery.append(",'|'                                                                                                     P37  ");
		stringSqlQuery.append(",CASE WHEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 4, 3) = 'ENE'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 4, 3) = 'ABR'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 4, 3) = 'AGO'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 4, 3) = 'DIC'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE TO_CHAR(vw.fecha_exigibilidad, 'DD-MON-YYYY')           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END                                                                                                           CHARGE_DATE  ");
		stringSqlQuery.append(",'|'                                                                                                          P38   ");
		stringSqlQuery.append(",CASE WHEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 4, 3) = 'ENE'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 1, 3) || 'JAN' || SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 4, 3) = 'ABR'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 1, 3) || 'APR' || SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 4, 3) = 'AGO'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 1, 3) || 'AUG' || SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE CASE WHEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 4, 3) = 'DIC'           ");
		stringSqlQuery.append("THEN SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 1, 3) || 'DEC' || SUBSTR(TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY'), 7, 5)           ");
		stringSqlQuery.append("ELSE TO_CHAR(vw.fecha_aplicacion, 'DD-MON-YYYY')           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END           ");
		stringSqlQuery.append("END                                                                                                         CHARGE_CNTRL_DATE  ");
		stringSqlQuery.append(",'|'                                                                                                        P39  ");
		stringSqlQuery.append(",vw.desc_tipo_aplicacion                                                                                    CHARGE_COLLCTN_TYPE  ");
		stringSqlQuery.append(",'|'                                                                                                        P40           ");
		stringSqlQuery.append(",CASE WHEN det.id_tipo_pago = 4 THEN 3 ELSE det.id_tipo_pago END                                            BANK_REF_NO           ");
		stringSqlQuery.append(",'|'                                                                                                        P41  ");
		stringSqlQuery.append(",CASE WHEN DOFF.cve_oficina IS NULL           ");
		stringSqlQuery.append("THEN 99            ");
		stringSqlQuery.append("ELSE DOFF.cve_oficina            ");
		stringSqlQuery.append("END                                                                                                      SORTCD           ");
		stringSqlQuery.append(",'|'                                                                                                     P42           ");
		stringSqlQuery.append(",'1'                                                                                                     CUSTOMERYN           ");
		stringSqlQuery.append(",'|'                                                                                                     P43           ");
		stringSqlQuery.append(",''                                                                                                      EXCHANGE_RATE             ");
		stringSqlQuery.append(",'|'                                                                                                     P44           ");
		stringSqlQuery.append(",''                                                                                                      FCYAMT                    ");
		stringSqlQuery.append(",'|'                                                                                                     P45           ");
		stringSqlQuery.append(",'MX'                                                                                                    COUNTRY           ");
		stringSqlQuery.append(",'|'                                                                                                     P46           ");
		stringSqlQuery.append(",F_Get_Avales(o.id_pros_oper)                                                                            Avales            ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from operaciones o   ");
		stringSqlQuery.append("inner join FMATF_T_CAT_PROPIETARIO propie on o.ID_PROPIETARIO = propie.ID_PROPIETARIO ");
		
		stringSqlQuery.append("inner join prospecto proo on o.id_pros_oper = proo.id_pros_oper and proo.tipo_accesorio in (4,9) and proo.status_activo = 'S' and proo.id_rol = 1  ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vwc on o.id_pros_oper = vwc.id_pros_oper  ");
		stringSqlQuery.append("inner join cotizaciones cot on vwc.id_cotizacion = cot.id_cotizacion  ");
		stringSqlQuery.append("left  join residencia_movtos_cotizacion   rmc  on  cot.id_cotizacion  =  rmc.id_cotizacion  and  rmc.id_opcion_accesorio  =  4            ");
		stringSqlQuery.append("inner join VW_COBROS_APLICADOS_EXT vw on o.id_oper = vw.id_oper  ");
		stringSqlQuery.append("inner join det_cobros det on vw.id_det_cobro = det.id_det_cobro ");
		stringSqlQuery.append("inner join amortizaciones am on vw.id_oper = am.id_oper and vw.numero_recibo = am.numero_recibo ");
		stringSqlQuery.append("inner join cobros c on det.id_cobro = c.id_cobro ");
		stringSqlQuery.append("inner join cat_bancos catb on c.id_banco = catb.id_banco ");
		stringSqlQuery.append("inner join cat_tipos_cobro ctco ON c.id_tipo_cobro = ctco.id_tipo_cobro  ");
		stringSqlQuery.append("LEFT JOIN       ");
		stringSqlQuery.append("(      ");
		stringSqlQuery.append("SELECT  SOL_OFI_ASE.numero_contrato           ");
		stringSqlQuery.append(",SOL_OFI_ASE.id_pros_oper           ");
		stringSqlQuery.append(",SOL_OFI_ASE.rfc             ");
		stringSqlQuery.append(",SOL_OFI_ASE.descripcion    status_oper           ");
		stringSqlQuery.append(",CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)          ");
		stringSqlQuery.append("THEN 99           ");
		stringSqlQuery.append("ELSE OFI.cve_oficina          ");
		stringSqlQuery.append("END                        cve_oficina            ");
		stringSqlQuery.append(",CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)          ");
		stringSqlQuery.append("THEN 'OFICINA CENTRAL'           ");
		stringSqlQuery.append("ELSE OFI.nomb_oficina           ");
		stringSqlQuery.append("END                        nomb_oficina           ");
		stringSqlQuery.append(",CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)          ");
		stringSqlQuery.append("THEN 99           ");
		stringSqlQuery.append("ELSE ASE.cve_asesor            ");
		stringSqlQuery.append("END                         cve_asesor           ");
		stringSqlQuery.append(",CASE WHEN OFI.cve_oficina IN (112, 117, 128, 129, 136, 137)          ");
		stringSqlQuery.append("THEN ''            ");
		stringSqlQuery.append("ELSE ASE.nomb_asesor           ");
		stringSqlQuery.append("END                         nomb_asesor            ");
		stringSqlQuery.append("FROM       ");
		stringSqlQuery.append("(      ");
		stringSqlQuery.append("SELECT ope.numero_contrato           ");
		stringSqlQuery.append(",poo.id_pros_oper            ");
		stringSqlQuery.append(",poo.rfc          ");
		stringSqlQuery.append(",cso.descripcion           ");
		stringSqlQuery.append(",dpn.id_nivel_1           ");
		stringSqlQuery.append(",dpn.id_nivel_2           ");
		stringSqlQuery.append("FROM      operaciones            ope           ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones  poo  ON  ope.id_pros_oper       =  poo.id_pros_oper            ");
		stringSqlQuery.append("INNER JOIN cat_status_operacion   cso  ON  poo.cve_status         =  cso.cve_status            ");
		stringSqlQuery.append("INNER JOIN datos_per_niveles      dpn  ON  poo.id_datos_per_nivel =  dpn.id_datos_per_nivel           ");
		stringSqlQuery.append(")   SOL_OFI_ASE        ");
		stringSqlQuery.append("INNER JOIN             ");
		stringSqlQuery.append("(      ");
		stringSqlQuery.append("SELECT  dpn.id_nivel_1                                             cve_oficina           ");
		stringSqlQuery.append(",dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno     nomb_oficina           ");
		stringSqlQuery.append(",cu.usuario           ");
		stringSqlQuery.append("FROM      datos_per_niveles  dpn           ");
		stringSqlQuery.append("INNER JOIN rel_usuario_nivel  run  ON  run.id_datos_per_nivel  =  dpn.id_datos_per_nivel           ");
		stringSqlQuery.append("INNER JOIN cat_usuarios        cu  ON  cu.id_usuario           =  run.id_usuario           ");
		stringSqlQuery.append("INNER JOIN cat_nivel_1        cn1  ON  cn1.id_nivel_1          =  dpn.id_nivel_1            ");
		stringSqlQuery.append("AND  cn1.visible             =  'S'           ");
		stringSqlQuery.append("AND  cu.cve_status_usuario   =  1            ");
		stringSqlQuery.append("AND  dpn.id_nivel_2         IS NULL           ");
		stringSqlQuery.append(")   OFI  ON  SOL_OFI_ASE.ID_NIVEL_1 = OFI.cve_oficina            ");
		stringSqlQuery.append("INNER JOIN            ");
		stringSqlQuery.append("(      ");
		stringSqlQuery.append("SELECT   dpn.id_nivel_2                                           cve_asesor           ");
		stringSqlQuery.append(",dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno           nomb_asesor            ");
		stringSqlQuery.append("FROM datos_per_niveles dpn        ");
		stringSqlQuery.append("WHERE dpn.id_nivel_2 IS NOT NULL            ");
		stringSqlQuery.append("AND dpn.id_nivel_3 IS NULL           ");
		stringSqlQuery.append(")   ASE  ON  SOL_OFI_ASE.id_nivel_2 = ASE.cve_asesor           ");
		stringSqlQuery.append("ORDER BY SOL_OFI_ASE.id_pros_oper           ");
		stringSqlQuery.append(")   DOFF  ON  o.id_pros_oper  =  DOFF.id_pros_oper  ");

		stringSqlQuery.append("inner join(  ");
		stringSqlQuery.append("select     ");
		stringSqlQuery.append("max(a.insoluto) financiado  ");
		stringSqlQuery.append(",a.id_oper  ");
		stringSqlQuery.append("FROM amortizaciones a     ");
		stringSqlQuery.append("group by a.id_oper  ");
		stringSqlQuery.append(")FINANCIADO on o.id_oper = FINANCIADO.id_oper  ");
		
		stringSqlQuery.append(" where "+getConsultaFechaSwitch()+" between to_date('"+getFechaInicial()+"','yyyyMMdd') and to_date('"+getFechaFinal()+"','yyyyMMdd') ");
		
	}
	
	
	public String getConsultaFechaSwitch() {
		return consultaFechaSwitch;
	}

	public void setConsultaFechaSwitch(String consultaFechaSwitch) {
		this.consultaFechaSwitch = consultaFechaSwitch;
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