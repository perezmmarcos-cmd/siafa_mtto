/**
 * 
 */
package finanmadrid.persistencia.filters.regulatorios.eprc;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCComercial;

/**
 * @author AMARROQUIN
 *
 */
public class RptEPRCComercialSqlFilter extends SqlFilter {

	
	private Long idPeriodo;
	private Date fechaMen;
	

	public RptEPRCComercialSqlFilter( Long idPeriodo, Date fechaMen) {
		super();
		this.idPeriodo = idPeriodo;
		this.fechaMen = fechaMen;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.numero_contrato contrato ");
		stringSqlQuery.append(", CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente   ");
		//stringSqlQuery.append(", add_months(add_months(a.FECHA_FIN+1,-1),c.plazo) fecha_vto ");
		stringSqlQuery.append(" , CASE WHEN cod.meses is null THEN add_months(add_months(a.FECHA_FIN+1,-1),c.plazo) ELSE add_months(add_months(add_months(a.FECHA_FIN+1,-1),c.plazo), cod.meses) END FECHA_VTO ");
		stringSqlQuery.append(", op.fecha_activacion FECHA_ACT ");
		stringSqlQuery.append(", trunc(op.fecha_firma) fecha_registro ");
		stringSqlQuery.append(", vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end) numero_cliente ");
		stringSqlQuery.append(", men.mensualidad ");
		
		stringSqlQuery.append(", ta.nombre plan ");
		
		stringSqlQuery.append(", ts.tasa_anual ");
		stringSqlQuery.append(", sdo.capital saldo_capital ");
		stringSqlQuery.append(", sdo.interes saldo_interes ");
		stringSqlQuery.append(", ec.saldo_cartera ");
		stringSqlQuery.append(", cec.descripcion estatus_cartera ");
		stringSqlQuery.append(", ec.monto_reserva reserva_final ");
//		stringSqlQuery.append(", CASE WHEN nvl(ec.recibos_impagados, 0) between 0 and 1 THEN ec.monto_reserva END reserva_etapa_1 ");
//		stringSqlQuery.append(", CASE WHEN nvl(ec.recibos_impagados, 0) between 2 and 3 THEN ec.monto_reserva END reserva_etapa_2 ");
//		stringSqlQuery.append(", CASE WHEN nvl(ec.recibos_impagados, 0) > 3 THEN ec.monto_reserva END reserva_etapa_3 ");
		stringSqlQuery.append(", ec.reserva ");
		stringSqlQuery.append(", cce.nombre clasificacion  ");
		
		stringSqlQuery.append(", ec.recibos_impagados ");
		
		stringSqlQuery.append(", ec.vto_actual ");
		stringSqlQuery.append(", CASE WHEN ec.dias_atraso = 0 THEN null ELSE ec.ria END ria ");
		stringSqlQuery.append(", ec.dias_atraso ");
		
		stringSqlQuery.append(", case when ec.cve_atrasos = 2 then 'SI' when ec.cve_atrasos = 1 then 'NO' else 'Sin Informaci�n' end atrasos ");
		
		stringSqlQuery.append(", ec.plazo ");
		stringSqlQuery.append(", ec.revocable ");
		stringSqlQuery.append(", sp.sp sp ");
		stringSqlQuery.append(", sp.sp_inicial ");
		stringSqlQuery.append(", sp.sp_ajustada ");
		stringSqlQuery.append(", sp.sp_cubierta ");
		stringSqlQuery.append(", sp.sp_expuesta ");
		stringSqlQuery.append(", sp.recuperacion ");
		stringSqlQuery.append(", sp.cobertura ");
		stringSqlQuery.append(", sp.monto_cubierto ");
		stringSqlQuery.append(", sp.monto_expuesto      ");
		//stringSqlQuery.append(", nvl(c.valor_vehiculo,0) + nvl(vpaf.Localizador,0) + nvl(vpaf.Garantia_Extendida,0) + nvl(vpaf.Accesorios,0) valor_garantia      ");
		stringSqlQuery.append(", c.valor_vehiculo valor_garantia      ");
		stringSqlQuery.append(", nvl(vpaf.auto,0) + nvl(vpaf.Localizador,0) + nvl(vpaf.Garantia_Extendida,0) + nvl(vpaf.Accesorios,0) + "
				+ " nvl(vpaf.seguro_vida,0) + nvl(vpaf.seguro_auto,0) + nvl(vpaf.otros_gastos,0) + nvl(vpaf.comision_apertura,0) + nvl(vpaf.asistencia_integral,0) + "
				+ " nvl(vpaf.GARANTIA_ESTETICA,0) +  nvl(vpaf.PLUS_KEY,0) +  nvl(vpaf.CERO_DEDUCIBLE,0) +  nvl(vpaf.LLANTA_RIN,0) +  nvl(vpaf.ASISTENCIA_FUNERARIA,0) + nvl(vpaf.CAR_COVER,0)  importe_financiado      ");
		stringSqlQuery.append(", sp.ei ");
		stringSqlQuery.append(", pi.PI, pi.PUNTAJE_TOTAL, pi.PUNTAJE_CUANTITATIVO, pi.PUNTAJE_CUALITATIVO, pi.MENOR_COL_1, pi.MENOR_COL_2, pi.MENOR_COL_3, pi.MENOR_COL_4, pi.MENOR_COL_5, pi.MENOR_COL_6, pi.MENOR_COL_7, pi.MENOR_COL_8, pi.MENOR_COL_9, pi.MENOR_COL_10, pi.MENOR_COL_11, pi.MENOR_COL_12, pi.MENOR_COL_13, pi.MENOR_COL_14, pi.MENOR_COL_15, pi.MENOR_COL_16, pi.MENOR_COL_17, pi.MENOR_COL_18, pi.MAYOR_COL_1, pi.MAYOR_COL_2, pi.MAYOR_COL_3, pi.MAYOR_COL_4, pi.MAYOR_COL_5, pi.MAYOR_COL_6, pi.MAYOR_COL_7, pi.MAYOR_COL_8, pi.MAYOR_COL_9, pi.MAYOR_COL_10, pi.MAYOR_COL_11, pi.MAYOR_COL_12, pi.MAYOR_COL_13, pi.MAYOR_COL_14, pi.MAYOR_COL_15, pi.MAYOR_COL_16, pi.MAYOR_COL_17, pi.MAYOR_COL_18, pi.MAYOR_COL_19, pi.MAYOR_COL_20, pi.MAYOR_COL_21 ");
		//stringSqlQuery.append(", pi.PI, pi.PUNTAJE_TOTAL, pi.PUNTAJE_CUANTITATIVO, pi.PUNTAJE_CUALITATIVO, pi.MENOR_COL_1, pi.MENOR_COL_2, pi.MENOR_COL_3, pi.MENOR_COL_4, pi.MENOR_COL_5, pi.MAYOR_COL_1, pi.MAYOR_COL_2, pi.MAYOR_COL_3, pi.MAYOR_COL_4, pi.MAYOR_COL_5, pi.MAYOR_COL_6, pi.MAYOR_COL_7, pi.MAYOR_COL_8, pi.MAYOR_COL_9, pi.MAYOR_COL_10, pi.MAYOR_COL_11, pi.MAYOR_COL_12, pi.MAYOR_COL_13, pi.MAYOR_COL_14, pi.MAYOR_COL_15, pi.MAYOR_COL_16 ");
		stringSqlQuery.append(", bc.BK12_CLEAN ");
		stringSqlQuery.append(", bc.BK12_NUM_CRED ");
		stringSqlQuery.append(", bc.BK12_NUM_TC_ACT ");
		stringSqlQuery.append(", bc.NBK12_NUM_CRED ");
		stringSqlQuery.append(", bc.BK12_NUM_EXP_PAIDONTIME ");
		stringSqlQuery.append(", bc.BK12_PCT_PROMT ");
		stringSqlQuery.append(", bc.NBK12_PCT_PROMT ");
		stringSqlQuery.append(", bc.BK12_PCT_SAT ");
		stringSqlQuery.append(", bc.NBK12_PCT_SAT ");
		stringSqlQuery.append(", bc.BK24_PCT_60PLUS ");
		stringSqlQuery.append(", bc.NBK24_PCT_60PLUS ");
		stringSqlQuery.append(", bc.NBK12_COMM_PCT_PLUS ");
		stringSqlQuery.append(", bc.BK12_PCT_90PLUS ");
		stringSqlQuery.append(", bc.BK12_DPD_PROM ");
		stringSqlQuery.append(", bc.BK12_IND_QCRA ");
		stringSqlQuery.append(", CASE WHEN bc.BK12_MAX_CREDIT_AMT is null THEN null ELSE nvl(bc.BK12_MAX_CREDIT_AMT,0)/ec.udi END BK12_MAX_CREDIT_AMT  ");
		stringSqlQuery.append(", bc.MONTHS_ON_FILE_BANKING ");
		stringSqlQuery.append(", bc.MONTHS_SINCE_LAST_OPEN_BANKING ");
		stringSqlQuery.append(", bc.BK_IND_PMOR ");
		stringSqlQuery.append(", bc.BK24_IND_EXP ");
		stringSqlQuery.append(", bc.BK_12_INST  ");
		stringSqlQuery.append(", bc.BK_DEUDA_TOT  ");
		stringSqlQuery.append(", bc.BK_DEUDA_CP  ");
		stringSqlQuery.append(", bc.NBK_DEUDA_TOT  ");
		stringSqlQuery.append(", bc.NBK_DEUDA_CP ");
		stringSqlQuery.append(", bc.DEUDA_TOT ");
		stringSqlQuery.append(", bc.DEUDA_TOT_CP ");
		stringSqlQuery.append(", edf.FECHA_EDO_FINAN  ");
		stringSqlQuery.append(", edf.AUDITADOS   ");
		stringSqlQuery.append(", edf.VENTAS_ANUALES  ");
		stringSqlQuery.append(", edf.SCIAN  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTILIDAD_OPERATIVA end UTILIDAD_OPERATIVA  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.GASTOS_FINANCIEROS end GASTOS_FINANCIEROS  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTIILIDAD_NETA end UTILIDAD_NETA  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.ACTIVO_TOTAL end ACTIVO_TOTAL  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.ACTIVO_CIRCULANTE end ACTIVO_CIRCULANTE  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PASIVO_TOTAL end PASIVO_TOTAL  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PASIVO_CIRCULANTE end PASIVO_CIRCULANTE  ");
		stringSqlQuery.append(", case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.CAPITAL_CONTABLE end CAPITAL_CONTABLE  ");
		
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.CTAS_Y_DOCS_POR_COBRAR end CTAS_Y_DOCS_POR_COBRAR "); 
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.EFECTIVO end EFECTIVO  ");
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.GASTOS_POR_INTERESES end GASTOS_POR_INTERESES  ");
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.INVERSIONES_A_CORTO end INVERSIONES_A_CORTO  ");
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PROPIEDAD_PLANTA_EQUIPO end PROPIEDAD_PLANTA_EQUIPO "); 
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PROVEEDORES end PROVEEDORES  ");
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PRESTAMOS_A_CORTO end PRESTAMOS_A_CORTO "); 
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.COSTO_DE_VENTAS end COSTO_DE_VENTAS ");          
		stringSqlQuery.append(" , case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTILIDAD_BRUTA end UTILIDAD_BRUTA ");		
		
		stringSqlQuery.append(", inc.AGENCIAS_CALIF ");
		stringSqlQuery.append(", inc.ESTAB_ECONOMICA ");
		stringSqlQuery.append(", inc.CARACT_COMPETEN ");
		stringSqlQuery.append(", inc.CONCENTR_CLIENTES ");
		stringSqlQuery.append(", inc.CONCENTR_PROVEEDOR ");
		stringSqlQuery.append(", inc.INDEPEND_CONSEJO_ADMN ");
		stringSqlQuery.append(", inc.ESTRUCTURA_ORGA ");
		stringSqlQuery.append(", inc.COMP_ACCIONARIA ");
		stringSqlQuery.append(", inc.FINANCIEROS_AUDITADOS ");
		stringSqlQuery.append(", ec.udi ");
		
		stringSqlQuery.append(", cl.calificacion_cartera ");
		stringSqlQuery.append(", cl.INSOLUTO_A_1 ");
		stringSqlQuery.append(", cl.INSOLUTO_A_2 ");
		stringSqlQuery.append(", cl.INSOLUTO_B_1 ");
		stringSqlQuery.append(", cl.INSOLUTO_B_2 ");
		stringSqlQuery.append(", cl.INSOLUTO_B_3 ");
		stringSqlQuery.append(", cl.INSOLUTO_C_1 ");
		stringSqlQuery.append(", cl.INSOLUTO_C_2 ");
		stringSqlQuery.append(", cl.INSOLUTO_D ");
		stringSqlQuery.append(", cl.INSOLUTO_E ");
		stringSqlQuery.append(", cl.RESERVA_A_1 ");
		stringSqlQuery.append(", cl.RESERVA_A_2 ");
		stringSqlQuery.append(", cl.RESERVA_B_1 ");
		stringSqlQuery.append(", cl.RESERVA_B_2 ");
		stringSqlQuery.append(", cl.RESERVA_B_3 ");
		stringSqlQuery.append(", cl.RESERVA_C_1 ");
		stringSqlQuery.append(", cl.RESERVA_C_2 ");
		stringSqlQuery.append(", cl.RESERVA_D ");
		stringSqlQuery.append(", cl.RESERVA_E ");
		
		stringSqlQuery.append(" , ie.actividad  ");
		stringSqlQuery.append(" , ie.clave_banxico  ");
		stringSqlQuery.append(" , cd.cve_ciudad  ");
		stringSqlQuery.append(" , cd.localidad  ");
		stringSqlQuery.append(" , d.cp codigo_postal  ");
		stringSqlQuery.append(" , cd.descripcion ciudad  ");
		stringSqlQuery.append(" , ce.descripcion estado  ");
		
		stringSqlQuery.append(" , ec.etapa_actual etapa_actual  ");
		stringSqlQuery.append(" , ec.etapa_anterior etapa_anterior  ");		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		//stringSqlQuery.append("from FMATF_T_EPRC_cibco_comercial ec ");
		stringSqlQuery.append("from FMATF_T_EPRC_comercial ec ");
		stringSqlQuery.append("left join FMATF_T_CAT_CLASIF_ENTIDADES cce on ec.CVE_CLASIFICACION = cce.CVE_CLASIFICACION ");
		//stringSqlQuery.append("left join FMATF_T_EPRC_cibco_comercial_sp sp on ec.id_oper = sp.id_oper and ec.id_periodo = sp.id_periodo ");
		stringSqlQuery.append("left join FMATF_T_EPRC_comercial_sp sp on ec.id_oper = sp.id_oper and ec.id_periodo = sp.id_periodo ");
		stringSqlQuery.append("left join FMATF_T_COBERTURA_GARANTIA cg on sp.id_garantia = cg.id_garantia ");
		stringSqlQuery.append("left join FMATF_T_EPRC_comercial_pi pi on ec.id_pi = pi.id_pi ");
		//stringSqlQuery.append("left join FMATF_T_EPRC_cibco_comercial_pi pi on ec.id_pi = pi.id_pi ");
		stringSqlQuery.append("left join operaciones op on ec.id_oper = op.id_oper ");
		stringSqlQuery.append("left join fmatf_t_cat_estatus_cartera cec on op.id_estatus_cartera = cec.id_estatus_cartera ");
		stringSqlQuery.append("left join vw_tasas_operaciones ts ON op.id_pros_oper = ts.id_pros_oper ");
		stringSqlQuery.append("left join amortizaciones a on ec.id_oper = a.id_oper and a.numero_recibo = 1 ");
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select ac.id_oper ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,13720600,13720500) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision                                ");
				stringSqlQuery.append(" from contabilidad co ");
				stringSqlQuery.append(" inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad           ");
				stringSqlQuery.append(" where ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,13720600,13720500)  ");
				stringSqlQuery.append(" and co.id_periodo <= :periodo ");
				stringSqlQuery.append(" group by ac.id_oper       ");
		stringSqlQuery.append(" ) sdo on op.id_oper = sdo.id_oper ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER  ");
		stringSqlQuery.append(" left join vw_pros_domicilio_persona vpdp on op.id_pros_oper = vpdp.id_pros_oper and vcp.id_persona = vpdp.id_persona ");
		stringSqlQuery.append(" left join domicilios d on vpdp.id_domicilio = d.id_domicilio ");
		stringSqlQuery.append(" left join cat_estados ce on d.cve_estado = ce.cve_estado ");
		stringSqlQuery.append(" left join cat_ciudades cd on d.cve_ciudad = cd.cve_ciudad and d.cve_estado = cd.cve_estado ");
		stringSqlQuery.append(" left join cp cp on cp.id_cp = fmatf_f_es_numerico(d.colonia)   ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on op.id_pros_oper = vpaf.id_pros_oper  ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper  ");
		stringSqlQuery.append(" left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion 		  ");
		
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion    ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa    ");		
		
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo  ");
		
		stringSqlQuery.append("LEFT JOIN Fmatf_t_Contingencia_Detalle cod on cod.id_oper = op.id_oper ");		
		
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append("     select buro.id_persona, buro.tipo_persona  ");
		stringSqlQuery.append("     , min(buro.BK12_CLEAN) keep (dense_rank last order by buro.id_periodo) BK12_CLEAN  ");
		stringSqlQuery.append("     , min(buro.BK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) BK12_NUM_CRED  ");
		stringSqlQuery.append("     , min(buro.BK12_NUM_TC_ACT) keep (dense_rank last order by buro.id_periodo) BK12_NUM_TC_ACT  ");
		stringSqlQuery.append("     , min(buro.NBK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) NBK12_NUM_CRED  ");
		stringSqlQuery.append("     , min(buro.BK12_NUM_EXP_PAIDONTIME) keep (dense_rank last order by buro.id_periodo) BK12_NUM_EXP_PAIDONTIME  ");
		stringSqlQuery.append("     , min(buro.BK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_PROMT  ");
		stringSqlQuery.append("     , min(buro.NBK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_PROMT  ");
		stringSqlQuery.append("     , min(buro.BK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_SAT  ");
		stringSqlQuery.append("     , min(buro.NBK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_SAT  ");
		stringSqlQuery.append("     , min(buro.BK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) BK24_PCT_60PLUS  ");
		stringSqlQuery.append("     , min(buro.NBK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) NBK24_PCT_60PLUS  ");
		stringSqlQuery.append("     , min(buro.NBK12_COMM_PCT_PLUS) keep (dense_rank last order by buro.id_periodo) NBK12_COMM_PCT_PLUS  ");
		stringSqlQuery.append("     , min(buro.BK12_PCT_90PLUS) keep (dense_rank last order by buro.id_periodo) BK12_PCT_90PLUS  ");
		stringSqlQuery.append("     , min(buro.BK12_DPD_PROM) keep (dense_rank last order by buro.id_periodo) BK12_DPD_PROM  ");
		stringSqlQuery.append("     , min(buro.BK12_IND_QCRA) keep (dense_rank last order by buro.id_periodo) BK12_IND_QCRA  ");
		stringSqlQuery.append("     , min(buro.BK12_MAX_CREDIT_AMT) keep (dense_rank last order by buro.id_periodo) BK12_MAX_CREDIT_AMT  ");
		stringSqlQuery.append("     , min(buro.MONTHS_ON_FILE_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_ON_FILE_BANKING  ");
		stringSqlQuery.append("     , min(buro.MONTHS_SINCE_LAST_OPEN_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_SINCE_LAST_OPEN_BANKING  ");
		stringSqlQuery.append("     , min(buro.BK_IND_PMOR) keep (dense_rank last order by buro.id_periodo) BK_IND_PMOR  ");
		stringSqlQuery.append("     , min(buro.BK24_IND_EXP) keep (dense_rank last order by buro.id_periodo) BK24_IND_EXP  ");
		stringSqlQuery.append("     , min(buro.BK_12_INST) keep (dense_rank last order by buro.id_periodo) BK_12_INST  ");
		stringSqlQuery.append("     , min(buro.BK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_TOT  ");
		stringSqlQuery.append("     , min(buro.BK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_CP  ");
		stringSqlQuery.append("     , min(buro.NBK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_TOT  ");
		stringSqlQuery.append("     , min(buro.NBK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_CP  ");
		stringSqlQuery.append("     , min(buro.DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT  ");
		stringSqlQuery.append("     , min(buro.DEUDA_TOT_CP) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT_CP  ");
		stringSqlQuery.append("     from fmatf_t_califica_buro buro   ");
		stringSqlQuery.append("     where buro.id_periodo <= :periodo 				 ");
		stringSqlQuery.append("     group by  buro.id_persona, buro.tipo_persona  ");
		stringSqlQuery.append(") bc on vcp.id_persona = bc.id_persona and vcp.tp = bc.tipo_persona  ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("   select ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append("    , min(ef.FECHA_EDO_FINAN) keep (dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN  ");
		stringSqlQuery.append("    , min(ea.valor) keep (dense_rank last order by ef.id_periodo) AUDITADOS  ");
		stringSqlQuery.append("    , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES  ");
		stringSqlQuery.append("    , min(ef.SCIAN) keep (dense_rank last order by ef.id_periodo) SCIAN  ");		
		stringSqlQuery.append("    , min(ef.UTILIDAD_OPERATIVA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_OPERATIVA  ");
		stringSqlQuery.append("    , min(ef.GASTOS_FINANCIEROS) keep (dense_rank last order by ef.id_periodo) GASTOS_FINANCIEROS  ");
		stringSqlQuery.append("    , min(ef.UTIILIDAD_NETA) keep (dense_rank last order by ef.id_periodo) UTIILIDAD_NETA  ");
		stringSqlQuery.append("    , min(ef.ACTIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) ACTIVO_TOTAL  ");
		stringSqlQuery.append("    , min(ef.ACTIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) ACTIVO_CIRCULANTE  ");
		stringSqlQuery.append("    , min(ef.PASIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) PASIVO_TOTAL  ");
		stringSqlQuery.append("    , min(ef.PASIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) PASIVO_CIRCULANTE  ");
		stringSqlQuery.append("    , min(ef.CAPITAL_CONTABLE) keep (dense_rank last order by ef.id_periodo) CAPITAL_CONTABLE  ");
		
		stringSqlQuery.append("      , min(ef.Ctas_y_Docs_Por_Cobrar) keep (dense_rank last order by ef.id_periodo) Ctas_y_Docs_Por_Cobrar  ");
		stringSqlQuery.append("      , min(ef.EFECTIVO) keep (dense_rank last order by ef.id_periodo) EFECTIVO  ");
		stringSqlQuery.append("      , min(ef.GASTOS_POR_INTERESES) keep (dense_rank last order by ef.id_periodo) GASTOS_POR_INTERESES  ");
		stringSqlQuery.append("      , min(ef.INVERSIONES_A_CORTO) keep (dense_rank last order by ef.id_periodo) INVERSIONES_A_CORTO  ");
		stringSqlQuery.append("      , min(ef.PROPIEDAD_PLANTA_EQUIPO) keep (dense_rank last order by ef.id_periodo) PROPIEDAD_PLANTA_EQUIPO  ");
		stringSqlQuery.append("      , min(ef.PROVEEDORES) keep (dense_rank last order by ef.id_periodo) PROVEEDORES  ");
		stringSqlQuery.append("      , min(ef.PRESTAMOS_A_CORTO) keep (dense_rank last order by ef.id_periodo) PRESTAMOS_A_CORTO  ");
		stringSqlQuery.append("      , min(ef.COSTO_DE_VENTAS) keep (dense_rank last order by ef.id_periodo) COSTO_DE_VENTAS  ");
		stringSqlQuery.append("      , min(ef.UTILIDAD_BRUTA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_BRUTA 		 ");		
		
		stringSqlQuery.append("   from fmatf_t_edos_financieros ef   ");
		stringSqlQuery.append("   left join EEFF_Auditados ea on ef.auditados = ea.clave  ");
		stringSqlQuery.append("   where ef.id_periodo <= :periodo  ");
		stringSqlQuery.append("   group by  ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append(") edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona  ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("     select ic.id_persona, ic.tipo_persona  ");
		stringSqlQuery.append("      , min(cac.valor) keep (dense_rank last order by ic.id_periodo) AGENCIAS_CALIF  ");
		stringSqlQuery.append("      , min(ic.ESTAB_ECONOMICA) keep (dense_rank last order by ic.id_periodo) ESTAB_ECONOMICA  ");
		stringSqlQuery.append("      , min(ccc.valor) keep (dense_rank last order by ic.id_periodo) CARACT_COMPETEN  ");
		stringSqlQuery.append("      , min(ccli.valor) keep (dense_rank last order by ic.id_periodo) CONCENTR_CLIENTES  ");
		stringSqlQuery.append("      , min(cprv.valor) keep (dense_rank last order by ic.id_periodo) CONCENTR_PROVEEDOR  ");
		stringSqlQuery.append("      , min(cica.valor) keep (dense_rank last order by ic.id_periodo) INDEPEND_CONSEJO_ADMN  ");
		stringSqlQuery.append("      , min(ceo.valor) keep (dense_rank last order by ic.id_periodo) ESTRUCTURA_ORGA  ");
		stringSqlQuery.append("      , min(cca.valor) keep (dense_rank last order by ic.id_periodo) COMP_ACCIONARIA  ");
		stringSqlQuery.append("      , min(fia.valor) keep (dense_rank last order by ic.id_periodo) FINANCIEROS_AUDITADOS  ");
		stringSqlQuery.append("     from fmatf_t_inf_cualitativa ic  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Agencias_calific cac on ic.agencias_calif = cac.clave   ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Caract_Competencia ccc on ic.caract_competen = ccc.clave   ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Concentr_Clientes ccli on ic.concentr_clientes = ccli.clave   ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Concentr_Proveedor cprv on ic.concentr_proveedor = cprv.clave   ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Indep_Consejo_Admn cica on ic.independ_consejo_admn = cica.clave   ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Estruc_Org ceo on ic.estructura_orga = ceo.clave   ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Comp_Accionaria cca on ic.comp_accionaria = cca.clave  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_FINANCIEROS_AUDITADOS fia on ic.financieros_auditados = fia.clave  ");
		stringSqlQuery.append("     where ic.id_periodo <= :periodo  ");
		stringSqlQuery.append("     group by  ic.id_persona, ic.tipo_persona  ");
		stringSqlQuery.append(") inc on vcp.id_persona = inc.id_persona and vcp.tp = inc.tipo_persona  ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("select cc.id_oper ");
				stringSqlQuery.append(", cc.calificacion_cartera ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-1' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_A_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-2' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_A_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-1' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_B_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-2' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_B_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-3' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_B_3 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-1' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_C_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-2' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_C_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'D' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_D ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'E' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_E ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-1' then nvl(cc.importe_reserva,0) else 0 end RESERVA_A_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-2' then nvl(cc.importe_reserva,0) else 0 end RESERVA_A_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-1' then nvl(cc.importe_reserva,0) else 0 end RESERVA_B_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-2' then nvl(cc.importe_reserva,0) else 0 end RESERVA_B_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-3' then nvl(cc.importe_reserva,0) else 0 end RESERVA_B_3 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-1' then nvl(cc.importe_reserva,0) else 0 end RESERVA_C_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-2' then nvl(cc.importe_reserva,0) else 0 end RESERVA_C_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'D' then nvl(cc.importe_reserva,0) else 0 end RESERVA_D ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'E' then nvl(cc.importe_reserva,0) else 0 end RESERVA_E ");
				stringSqlQuery.append("from FMATF_T_CALIFICACION_CARTERA cc ");
				stringSqlQuery.append("where cc.id_periodo = :periodo ");
		stringSqlQuery.append(") cl on ec.id_oper = cl.id_oper ");
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select vcp.ID_PROS_OPER ");
				stringSqlQuery.append(" , case when vcp.tp = "+ TipoPersona.MORAL.getId()+" then act.idactcnbv else act2.idactcnbv end actividad ");
				stringSqlQuery.append(" , case when vcp.tp = "+ TipoPersona.MORAL.getId()+" then act.clave_banxico else act2.clave_banxico end clave_banxico ");
				stringSqlQuery.append(" from vw_clientes_prospecto vcp ");
				stringSqlQuery.append(" left join ( ");
						stringSqlQuery.append(" select vcp.ID_PROS_OPER, vcp.id_persona, t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico, cnbv.idactcnbv  ");
						stringSqlQuery.append(" from vw_clientes_prospecto vcp ");
						stringSqlQuery.append(" left join prospecto p on vcp.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 15 and p.status_activo = 'S' and p.id_rol = 1 and p.tipo_persona = "+ TipoPersona.MORAL.getId());
						stringSqlQuery.append(" left join inf_economica_moral iem on p.id_accesorio = iem.id_iem ");
						stringSqlQuery.append(" left join cat_claves_banxico t on iem.cve_clave_banxico = t.cve_clave_banxico ");
						stringSqlQuery.append(" left join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
						stringSqlQuery.append(" left join (  ");
								stringSqlQuery.append(" select abc.cve_clave_banxico, max(abc.idactcnbv) idactcnbv "); 
								stringSqlQuery.append(" from FMATF_T_ACTECO_BANXICO_CNBV abc   ");
								stringSqlQuery.append(" group by abc.cve_clave_banxico  ");
						stringSqlQuery.append(" ) cnbv on t.cve_clave_banxico = cnbv.cve_clave_banxico "); 
		
				stringSqlQuery.append(" ) act on vcp.ID_PROS_OPER = act.id_pros_oper and  vcp.id_persona = act.id_persona  ");
				stringSqlQuery.append(" left join fisicas f on vcp.id_persona = f.id_persona  ");
				stringSqlQuery.append(" left join ( ");
						stringSqlQuery.append(" select t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico, cnbv.idactcnbv  ");
						stringSqlQuery.append(" from cat_claves_banxico t ");
						stringSqlQuery.append(" inner join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
						stringSqlQuery.append(" left join (  ");
								stringSqlQuery.append(" select abc.cve_clave_banxico, max(abc.idactcnbv) idactcnbv "); 
								stringSqlQuery.append(" from FMATF_T_ACTECO_BANXICO_CNBV abc   ");
								stringSqlQuery.append(" group by abc.cve_clave_banxico  ");
						stringSqlQuery.append(" ) cnbv on t.cve_clave_banxico = cnbv.cve_clave_banxico "); 
				stringSqlQuery.append(" ) act2 on f.cve_clave_banxico = act2.cve_clave_banxico  ");
		stringSqlQuery.append(" ) ie on op.ID_PROS_OPER = ie.ID_PROS_OPER ");
		
	      //Mensualidad correcta
	      stringSqlQuery.append(" LEFT JOIN( ");
	      stringSqlQuery.append("     select a.id_oper, a.numero_recibo, a.amortizacion + a.interes + a.iva + a.extra + nvl(bci.comision,0) + nvl(bci.iva_comision,0) mensualidad ");
	      stringSqlQuery.append("     from amortizaciones a "); 
	      stringSqlQuery.append("     left join Fmatf_t_Bit_Comision_Interes bci on bci.id_oper = a.id_oper and bci.recibo = a.numero_recibo ");
	      stringSqlQuery.append("      where a.fecha_inicio = :fechaMen + 1   ");
	      stringSqlQuery.append(" ) men on ec.id_oper = men.id_oper ");		
		
		stringSqlQuery.append("where op.id_tipo_cartera = 2 and op.id_propietario = 42 and trunc(op.fecha_activacion) <= vfpc.fecha_fin  ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if (idPeriodo != null) {
			stringSqlQuery.append("and ec.id_periodo = :periodo ");
		}
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idPeriodo != null) {
			query.setParameter("periodo", idPeriodo);
			query.setParameter("fechaMen", fechaMen);
		}
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
//		stringSqlQuery.append(" order by r.id_periodo desc, ctc.descripcion ");
	}

	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCComercial.class);

	}
	
}
