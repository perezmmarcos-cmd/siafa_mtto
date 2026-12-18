package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte438;

/**
 * @author	MCHAVEZ
 * @since	29/05/2024
 */

public class SqlReporte438SqlFilter extends SqlFilter {
	
	private Long periodo;

	public SqlReporte438SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 438 REPORTE, ");
		stringSqlQuery.append("	   vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("       TRIM(CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		stringSqlQuery.append("       else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) ");
		stringSqlQuery.append("       END) NOMBRE_ACREDITADO,        ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append("       CASE WHEN eec.cve_clasificacion = 111 THEN 111 ELSE 114 END CLASIFICACION, ");

		stringSqlQuery.append("       TO_CHAR(eecpi.pi * 100,'fm99990.00000000') PROBABILIDAD_INCUMPLIMIENTO, ");
		stringSqlQuery.append("       eecpi.puntaje_total PUNTAJE_CREDITICIO_TOTAL, ");
		stringSqlQuery.append("       eecpi.puntaje_cuantitativo PUNTAJE_CREDITICIO_CUANTITATIVO, ");
		stringSqlQuery.append("       eecpi.puntaje_cualitativo PUNTAJE_CREDITICIO_CUALITATIVO, ");
		stringSqlQuery.append("       700 REPORTADO_SIC, ");
		stringSqlQuery.append("       CASE WHEN eec.cve_clasificacion = 111 THEN 100 ELSE 85 END ALFA, ");
		stringSqlQuery.append("       1 HIT_SIC, ");
		stringSqlQuery.append("       TO_CHAR(bc.fecha_consulta, 'YYYYMM') FECHA_SIC, ");
		stringSqlQuery.append("       TO_CHAR(edf.FECHA_EDO_FINAN,'YYYYMM') FECHA_EDOS_FINANCIEROS, ");
		stringSqlQuery.append("       0 MESES_TRANSCURRIDOS, ");
		stringSqlQuery.append("       0 ID_CARTERA_RIESGO, ");
		stringSqlQuery.append("       1 LUGAR_RADICA, ");
		stringSqlQuery.append("       4 ACREDITADO_DOM_EXTRANJERO, ");
		stringSqlQuery.append("       CASE WHEN edf.scian = 11 THEN 1 ELSE  ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (21,22,23,null) THEN 2 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (31,32,33) THEN 3 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian iN (43,46) THEN 4 ELSE 5 END END END END SCIAN, ");

		stringSqlQuery.append("       eecpi.mayor_col_1  P_PCT_PAGO_BANC_12_MESES, ");
		stringSqlQuery.append("       eecpi.mayor_col_2  P_PCT_PAGO_NO_BANC_12_MESES, ");
		stringSqlQuery.append("       eecpi.mayor_col_3  P_MAX_NUM_ATRASOS_7M, ");
		stringSqlQuery.append("       eecpi.mayor_col_4  P_PCT_SALDOS_4M, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_5 is null THEN 0 ELSE eecpi.mayor_col_5 END P_RENDIMIENTO_SOBRE_CAPITAL, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_6 is null THEN 0 ELSE eecpi.mayor_col_6 END P_PERIODO_COBROS_A_DEUDORES, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_7 is null THEN 0 ELSE eecpi.mayor_col_7 END P_RAZON_EFECTIVO_ACTIVO_TOTAL, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_8 is null THEN 0 ELSE eecpi.mayor_col_8 END P_RAZON_DE_COBERTURA_INTERES, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_9 is null THEN 0 ELSE eecpi.mayor_col_9 END P_RAZON_DEL_EFECTIVO, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_10 is null THEN 0 ELSE eecpi.mayor_col_10 END P_RAZON_DE_USO_ACTIVOS_FIJOS, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_11 is null THEN 0 ELSE eecpi.mayor_col_11 END P_RAZON_DE_VENTAS_CAPITAL_OPERATIVO_EMPLEADO, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_12 is null THEN 0 ELSE eecpi.mayor_col_12 END P_RAZON_DE_COSTO_FINANCIAMIENTO_VENTAS, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_13 is null THEN 0 ELSE eecpi.mayor_col_13 END P_ROTACION_DE_ACTIVOS_TOTALES, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_14 is null THEN 0 ELSE eecpi.mayor_col_14 END P_PERIODO_DE_PAGO_ACREEDORES, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_15 is null THEN 0 ELSE eecpi.mayor_col_15 END P_RAZON_DE_CAPITAL_TRABAJO_VENTAS, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_16 is null THEN 0 ELSE eecpi.mayor_col_16 END P_MARGEN_BRUTO_UTILIDAD, ");

		stringSqlQuery.append("       CASE WHEN bc.BK12_PCT_PROMT is null THEN '-99' ELSE TO_CHAR(bc.BK12_PCT_PROMT,'fm9999999990.000000') END PCT_BK12_PCT_PROMT, ");
		stringSqlQuery.append("       CASE WHEN bc.NBK12_PCT_PROMT is null THEN '-99' ELSE TO_CHAR(bc.NBK12_PCT_PROMT,'fm9999999990.000000') END PCT_NBK12_PCT_PROMT, ");
		stringSqlQuery.append("       0 MAX_NUM_ATRASOS_ULT_7M, ");
		stringSqlQuery.append("       100.000000 PCT_SALDO_SIN_DIAS_ATRASO_4M, ");
		stringSqlQuery.append("	      CASE WHEN edf.utilidad_neta is null THEN '-999' ELSE TO_CHAR(edf.utilidad_neta,'fm999999999999990.00') END UTILIDAD_NETA_ANUAL, ");
		stringSqlQuery.append("       CASE WHEN edf.capital_contable is null THEN '-999' ELSE TO_CHAR(edf.capital_contable,'fm999999999999990.00') END CAPITAL_CONTABLE, ");
		stringSqlQuery.append("       CASE WHEN edf.utilidad_neta/edf.capital_contable is null THEN '-99' ELSE TO_CHAR(edf.utilidad_neta/edf.capital_contable,'fm9999999990.000000') END RENDIMIENTO_SOBRE_CAPITAL, ");
		stringSqlQuery.append("       CASE WHEN edf.CUENTAS_DOCS_COBRAR is null THEN '-999' ELSE TO_CHAR(edf.CUENTAS_DOCS_COBRAR,'fm999999999999990.00') END CUENTAS_DOCUMENTOS_COBRAR, ");
		stringSqlQuery.append("       CASE WHEN edf.ventas_anuales is null THEN '-999' ELSE TO_CHAR(edf.ventas_anuales,'fm999999999999990.00') END INGRESOS_ANUALES, ");
		stringSqlQuery.append("       CASE WHEN edf.CUENTAS_DOCS_COBRAR/edf.ventas_anuales is null THEN '-999' ELSE TO_CHAR(edf.CUENTAS_DOCS_COBRAR/edf.ventas_anuales,'fm999999999999990.00') END PERIODO_COBRO_DEUDORES_EFECTIVO, ");
		stringSqlQuery.append("       CASE WHEN edf.EFECTIVO is null THEN '-999' ELSE TO_CHAR(edf.EFECTIVO,'fm999999999999990.00') END EFECTIVO,  ");
		stringSqlQuery.append("       CASE WHEN edf.ACTIVO_TOTAL is null THEN '-999' ELSE TO_CHAR(edf.ACTIVO_TOTAL,'fm999999999999990.00') END ACTIVO_TOTAL,  ");
		stringSqlQuery.append("       CASE WHEN edf.efectivo/edf.ACTIVO_TOTAL is null THEN '-99' ELSE TO_CHAR(edf.efectivo/edf.ACTIVO_TOTAL,'fm9999999990.000000') END RAZON_EFECTIVO_ACTIVO_TOTAL, ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_OPERATIVA is null THEN '-999' ELSE TO_CHAR(edf.UTILIDAD_OPERATIVA,'fm999999999999990.00') END UTILIDAD_OPERACION_ANUAL,  ");
		stringSqlQuery.append("       CASE WHEN edf.GASTOS_INTERESES is null THEN '-999' ELSE TO_CHAR(edf.GASTOS_INTERESES,'fm999999999999990.00') END GASTOS_INTERESES_ANUALES,  ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_OPERATIVA/edf.GASTOS_INTERESES is null THEN '-99' ELSE TO_CHAR(edf.UTILIDAD_OPERATIVA/edf.GASTOS_INTERESES,'fm9999999990.00') END RAZON_COBERTURA_INTERES,  ");
		stringSqlQuery.append("       CASE WHEN edf.INVERSIONES_CORTO is null THEN '0' ELSE TO_CHAR(edf.INVERSIONES_CORTO,'fm999999999999990.00') END INVERSIONES_CORTO_PLAZO, "); 
		stringSqlQuery.append("       CASE WHEN edf.PASIVO_CIRCULANTE is null THEN '-999' ELSE TO_CHAR(edf.PASIVO_CIRCULANTE,'fm999999999999990.00') END PASIVO_CIRCULANTE,  ");
		stringSqlQuery.append("       CASE WHEN (edf.efectivo + edf.INVERSIONES_CORTO)/edf.PASIVO_CIRCULANTE is null THEN '-99' ELSE TO_CHAR((edf.efectivo + edf.INVERSIONES_CORTO)/edf.PASIVO_CIRCULANTE,'fm9999999990.000000') END RAZON_DEL_EFECTIVO,  ");
		stringSqlQuery.append("       CASE WHEN edf.PROPIEDAD_PLANTA_EQUIPO is null THEN '-999' ELSE TO_CHAR(edf.PROPIEDAD_PLANTA_EQUIPO,'fm999999999999990.00') END PROPIEDAD_PLANTA_EQUIPO,  ");
		stringSqlQuery.append("       CASE WHEN edf.VENTAS_ANUALES/edf.PROPIEDAD_PLANTA_EQUIPO is null THEN '-99' ELSE TO_CHAR(edf.VENTAS_ANUALES/edf.PROPIEDAD_PLANTA_EQUIPO,'fm9999999990.00') END RAZON_USO_ACTIVOS_FIJOS,  ");
		stringSqlQuery.append("       CASE WHEN edf.VENTAS_ANUALES/(edf.ACTIVO_TOTAL - edf.PASIVO_CIRCULANTE) is null THEN '-99' ELSE TO_CHAR(edf.VENTAS_ANUALES/(edf.ACTIVO_TOTAL - edf.PASIVO_CIRCULANTE),'fm9999999990.00') END RAZON_VENTAS_CAPITAL_OPERATIVO_EMPLEADO,  ");
		stringSqlQuery.append("       CASE WHEN edf.GASTOS_INTERESES/edf.VENTAS_ANUALES is null THEN '-99' ELSE TO_CHAR(edf.GASTOS_INTERESES/edf.VENTAS_ANUALES,'fm9999999990.000000') END RAZON_COSTO_FINANCIAMIENTO_VENTAS, ");
		stringSqlQuery.append("       CASE WHEN edf.VENTAS_ANUALES/edf.ACTIVO_TOTAL is null THEN '-999' ELSE TO_CHAR(edf.VENTAS_ANUALES/edf.ACTIVO_TOTAL,'fm999999999999990.00') END ROTACION_ACTIVOS_TOTALES, ");
		stringSqlQuery.append("       CASE WHEN edf.proveedores is null THEN '-999' ELSE TO_CHAR(edf.proveedores,'fm999999999999990.00') END PROVEEDORES, ");
		stringSqlQuery.append("       CASE WHEN edf.PRESTAMOS_CORTO is null THEN '-999' ELSE TO_CHAR(edf.PRESTAMOS_CORTO,'fm999999999999990.00') END PRESTAMOS_CORTO_PLAZO, ");
		stringSqlQuery.append("       CASE WHEN edf.COSTO_VENTAS is null THEN '-999' ELSE TO_CHAR(edf.COSTO_VENTAS,'fm999999999999990.00') END COSTO_VENTAS_ANUAL, ");
		stringSqlQuery.append("       CASE WHEN ((edf.PROVEEDORES + edf.PRESTAMOS_CORTO)/edf.COSTO_VENTAS) * 365 is null THEN '-999' ELSE TO_CHAR(((edf.PROVEEDORES + edf.PRESTAMOS_CORTO)/edf.COSTO_VENTAS) * 365,'fm999999999999990.00') END PERIODO_PAGO_ACREEDORES, ");
		stringSqlQuery.append("       CASE WHEN edf.ACTIVO_CIRCULANTE is null THEN '-999' ELSE TO_CHAR(edf.ACTIVO_CIRCULANTE,'fm999999999999990.00') END ACTIVO_CIRCULANTE, ");
		stringSqlQuery.append("       CASE WHEN (edf.ACTIVO_CIRCULANTE - edf.PASIVO_CIRCULANTE)/edf.VENTAS_ANUALES is null THEN '-99' ELSE TO_CHAR((edf.ACTIVO_CIRCULANTE - edf.PASIVO_CIRCULANTE)/edf.VENTAS_ANUALES,'fm9999999990.000000') END RAZON_CAPITAL_TRABAJO_VENTAS, ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_BRUTA is null THEN '-999' ELSE TO_CHAR(edf.UTILIDAD_BRUTA,'fm999999999999990.00') END UTILIDAD_BRUTA_ANUAL, ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_BRUTA/edf.VENTAS_ANUALES is null THEN '-99' ELSE TO_CHAR(edf.UTILIDAD_BRUTA/edf.VENTAS_ANUALES,'fm9999999990.000000') END MARGEN_BRUTO_UTILIDAD,  ");
		stringSqlQuery.append("       TO_CHAR(edf.VENTAS_ANUALES,'fm999999999999990.00') VENTAS_NETAS_TOTALES_ANUALES, ");
		stringSqlQuery.append("       CASE WHEN edf.PASIVO_TOTAL is null THEN '0.00' ELSE TO_CHAR(edf.PASIVO_TOTAL,'fm999999999999990.00') END PASIVO_TOTAL_ANUAL, ");

		stringSqlQuery.append("       121 P_ESTABILIDAD_ECONOMICA, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_17 is null THEN 123 ELSE eecpi.mayor_col_17 END P_CARACT_COMPETENCIA, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_18 is null THEN 100 ELSE eecpi.mayor_col_18 END P_CLIENTES, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_19 is null THEN 70 ELSE eecpi.mayor_col_19 END P_ESTRUCTURA_ORGANIZACIONAL, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_20 is null THEN 124 ELSE eecpi.mayor_col_20 END P_FINAN_AUDITADOS, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_21 is null THEN 127 ELSE eecpi.mayor_col_21 END P_COMPOSICION_ACCIONARIA ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   from (select op.id_oper ");
		stringSqlQuery.append("         from operaciones op ");
		stringSqlQuery.append("         INNER JOIN prospecto_operaciones poo ON op.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append("         and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("         inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("         LEFT JOIN fisicas fis ON vcp.id_persona = fis.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("         left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo ");
		stringSqlQuery.append("         where op.id_propietario = 1 and op.id_tipo_cartera = 2 ");
		stringSqlQuery.append("         and trunc(op.fecha_activacion) <= cpc.fecha_fin ");
		stringSqlQuery.append("         and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1)) ");
		stringSqlQuery.append("         union ");
		stringSqlQuery.append("         select r443.id_oper ");
		stringSqlQuery.append("         from fmatf_t_443 r443 ");
		stringSqlQuery.append("         where r443.id_periodo = :periodo - 1 and r443.respons_total_final_per > 0 ");
		stringSqlQuery.append("         and r443.id_propietario = 1) u   ");
		stringSqlQuery.append(" inner join operaciones ope on u.id_oper = ope.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append(" and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append(" inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo  ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on ope.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" left join condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion  ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial eec on eec.id_oper = ope.id_oper and eec.id_periodo = :periodo ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial_Pi eecpi on eecpi.id_pi = eec.id_pi ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial_sp eecsp on eecsp.id_oper = eec.id_oper and eecsp.id_periodo = :periodo ");
		stringSqlQuery.append(" inner join fmatf_t_calificacion_cartera ccar on ccar.id_oper =ope.id_oper and ccar.id_periodo = :periodo ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append("    select ef.id_persona, ef.tipo_persona   ");
		stringSqlQuery.append("           , min(ef.FECHA_EDO_FINAN) keep (dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN   ");
		stringSqlQuery.append("           , min(ef.SCIAN) keep (dense_rank last order by ef.id_periodo) SCIAN ");
		stringSqlQuery.append("           , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");
		stringSqlQuery.append("           , min(ef.utilidad_operativa) keep (dense_rank last order by ef.id_periodo) UTILIDAD_OPERATIVA ");
		stringSqlQuery.append("           , min(ef.gastos_financieros) keep (dense_rank last order by ef.id_periodo) GASTOS_FINANCIEROS ");
		stringSqlQuery.append("           , min(ef.utiilidad_neta) keep (dense_rank last order by ef.id_periodo) UTILIDAD_NETA ");
		stringSqlQuery.append("           , min(ef.activo_total) keep (dense_rank last order by ef.id_periodo) ACTIVO_TOTAL ");
		stringSqlQuery.append("           , min(ef.activo_circulante) keep (dense_rank last order by ef.id_periodo) ACTIVO_CIRCULANTE ");
		stringSqlQuery.append("           , min(ef.pasivo_total) keep (dense_rank last order by ef.id_periodo) PASIVO_TOTAL ");
		stringSqlQuery.append("           , min(ef.pasivo_circulante) keep (dense_rank last order by ef.id_periodo) PASIVO_CIRCULANTE ");
		stringSqlQuery.append("           , min(ef.capital_contable) keep (dense_rank last order by ef.id_periodo) CAPITAL_CONTABLE ");
		stringSqlQuery.append("           , min(ef.ctas_y_docs_por_cobrar) keep (dense_rank last order by ef.id_periodo) CUENTAS_DOCS_COBRAR ");
		stringSqlQuery.append("           , min(ef.efectivo) keep (dense_rank last order by ef.id_periodo) EFECTIVO ");
		stringSqlQuery.append("           , min(ef.gastos_por_intereses) keep (dense_rank last order by ef.id_periodo) GASTOS_INTERESES ");
		stringSqlQuery.append("           , min(ef.inversiones_a_corto) keep (dense_rank last order by ef.id_periodo) INVERSIONES_CORTO ");
		stringSqlQuery.append("           , min(ef.propiedad_planta_equipo) keep (dense_rank last order by ef.id_periodo) PROPIEDAD_PLANTA_EQUIPO ");
		stringSqlQuery.append("           , min(ef.proveedores) keep (dense_rank last order by ef.id_periodo) PROVEEDORES ");
		stringSqlQuery.append("           , min(ef.prestamos_a_corto) keep (dense_rank last order by ef.id_periodo) PRESTAMOS_CORTO ");
		stringSqlQuery.append("           , min(ef.costo_de_ventas) keep (dense_rank last order by ef.id_periodo) COSTO_VENTAS ");
		stringSqlQuery.append("           , min(ef.utilidad_bruta) keep (dense_rank last order by ef.id_periodo) UTILIDAD_BRUTA ");
		stringSqlQuery.append("    from fmatf_t_edos_financieros ef    ");
		stringSqlQuery.append("    left join EEFF_Auditados ea on ef.auditados = ea.clave   ");
		stringSqlQuery.append("    where ef.id_periodo <= :periodo ");
		stringSqlQuery.append("    group by  ef.id_persona, ef.tipo_persona   ");
		stringSqlQuery.append(" ) edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona   ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append("         select buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append("         , min(buro.fecha_consulta) keep (dense_rank last order by buro.id_periodo) FECHA_CONSULTA   ");
		stringSqlQuery.append("         , min(buro.BK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_PROMT   ");
		stringSqlQuery.append("         , min(buro.NBK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_PROMT   ");
		stringSqlQuery.append("         , min(buro.BK12_IND_QCRA) keep (dense_rank last order by buro.id_periodo) BK12_IND_QCRA   ");
		stringSqlQuery.append("         from fmatf_t_califica_buro buro  ");  
		stringSqlQuery.append("         where buro.id_periodo <= :periodo ");
		stringSqlQuery.append("         group by  buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append("    ) bc on vcp.id_persona = bc.id_persona and vcp.tp = bc.tipo_persona    ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append("         select cua.id_persona, cua.tipo_persona ");
		stringSqlQuery.append("         , min(cua.agencias_calif) keep (dense_rank last order by cua.id_periodo) AGENCIAS_CALIF ");
		stringSqlQuery.append("         , min(cua.estab_economica) keep (dense_rank last order by cua.id_periodo) ESTAB_ECONOMICA   ");
		stringSqlQuery.append("         , min(cua.caract_competen) keep (dense_rank last order by cua.id_periodo) CARACT_COMPETEN   ");
		stringSqlQuery.append("         , min(cua.concentr_clientes) keep (dense_rank last order by cua.id_periodo) CONCENTR_CLIENTES ");
		stringSqlQuery.append("         , min(cua.concentr_proveedor) keep (dense_rank last order by cua.id_periodo) CONCENTR_PROVEEDOR ");
		stringSqlQuery.append("         , min(cua.independ_consejo_admn) keep (dense_rank last order by cua.id_periodo) INDEPEND_CONSEJO_ADMN ");
		stringSqlQuery.append("         , min(cua.estructura_orga) keep (dense_rank last order by cua.id_periodo) ESTRUCTURA_ORGA ");
		stringSqlQuery.append("         , min(cua.comp_accionaria) keep (dense_rank last order by cua.id_periodo) COMP_ACCIONARIA   ");
		stringSqlQuery.append("         , min(cua.financieros_auditados) keep (dense_rank last order by cua.id_periodo) FINANCIEROS_AUDITADOS  ");
		stringSqlQuery.append("         from Fmatf_t_Inf_Cualitativa cua    ");
		stringSqlQuery.append("         where cua.id_periodo <= :periodo ");
		stringSqlQuery.append("         group by  cua.id_persona, cua.tipo_persona ");
		stringSqlQuery.append("    ) cual on vcp.id_persona = cual.id_persona and vcp.tp = cual.tipo_persona   ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where ope.id_propietario = 1 and ope.id_tipo_cartera = 2 and eec.cve_clasificacion in (111,112,113) ");
		stringSqlQuery.append(" group by ");
		stringSqlQuery.append("       vcp.id_persona || decode(vcp.tp, 1, 'F', 'M'), ");
		stringSqlQuery.append("       TRIM(CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		stringSqlQuery.append("       else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE)END),        ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc, ");
		stringSqlQuery.append("       CASE WHEN eec.cve_clasificacion = 111 THEN 111 ELSE 114 END, ");
		stringSqlQuery.append("       TO_CHAR(eecpi.pi * 100,'fm99990.00000000'), ");
		stringSqlQuery.append("       eecpi.puntaje_total, ");
		stringSqlQuery.append("       eecpi.puntaje_cuantitativo, ");
		stringSqlQuery.append("       eecpi.puntaje_cualitativo, ");
		stringSqlQuery.append("       CASE WHEN eec.cve_clasificacion = 111 THEN 100 ELSE 85 END, ");
		stringSqlQuery.append("       TO_CHAR(bc.fecha_consulta, 'YYYYMM'), ");
		stringSqlQuery.append("       TO_CHAR(edf.FECHA_EDO_FINAN,'YYYYMM'), ");
		stringSqlQuery.append("       CASE WHEN edf.scian = 11 THEN 1 ELSE  ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (21,22,23,null) THEN 2 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian in (31,32,33) THEN 3 ELSE ");
		stringSqlQuery.append("       CASE WHEN edf.scian iN (43,46) THEN 4 ELSE 5 END END END END, ");
		stringSqlQuery.append("       eecpi.mayor_col_1, ");
		stringSqlQuery.append("       eecpi.mayor_col_2, ");
		stringSqlQuery.append("       eecpi.mayor_col_3, ");
		stringSqlQuery.append("       eecpi.mayor_col_4, ");
		stringSqlQuery.append("       eecpi.mayor_col_5, ");
		stringSqlQuery.append("       eecpi.mayor_col_6, ");
		stringSqlQuery.append("       eecpi.mayor_col_7, ");
		stringSqlQuery.append("       eecpi.mayor_col_8, ");
		stringSqlQuery.append("       eecpi.mayor_col_9, ");
		stringSqlQuery.append("       eecpi.mayor_col_10, ");
		stringSqlQuery.append("       eecpi.mayor_col_11, ");
		stringSqlQuery.append("       eecpi.mayor_col_12, ");
		stringSqlQuery.append("       eecpi.mayor_col_13, ");
		stringSqlQuery.append("       eecpi.mayor_col_14, ");
		stringSqlQuery.append("       eecpi.mayor_col_15, ");
		stringSqlQuery.append("       eecpi.mayor_col_16, ");
		stringSqlQuery.append("       CASE WHEN bc.BK12_PCT_PROMT is null THEN '-99' ELSE TO_CHAR(bc.BK12_PCT_PROMT,'fm9999999990.000000') END, ");
		stringSqlQuery.append("       CASE WHEN bc.NBK12_PCT_PROMT is null THEN '-99' ELSE TO_CHAR(bc.NBK12_PCT_PROMT,'fm9999999990.000000') END, ");
		stringSqlQuery.append("	      CASE WHEN edf.utilidad_neta is null THEN '-999' ELSE TO_CHAR(edf.utilidad_neta,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.capital_contable is null THEN '-999' ELSE TO_CHAR(edf.capital_contable,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.utilidad_neta/edf.capital_contable is null THEN '-99' ELSE TO_CHAR(edf.utilidad_neta/edf.capital_contable,'fm9999999990.000000') END, ");
		stringSqlQuery.append("       CASE WHEN edf.CUENTAS_DOCS_COBRAR is null THEN '-999' ELSE TO_CHAR(edf.CUENTAS_DOCS_COBRAR,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.ventas_anuales is null THEN '-999' ELSE TO_CHAR(edf.ventas_anuales,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.CUENTAS_DOCS_COBRAR/edf.ventas_anuales is null THEN '-999' ELSE TO_CHAR(edf.CUENTAS_DOCS_COBRAR/edf.ventas_anuales,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.EFECTIVO is null THEN '-999' ELSE TO_CHAR(edf.EFECTIVO,'fm999999999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.ACTIVO_TOTAL is null THEN '-999' ELSE TO_CHAR(edf.ACTIVO_TOTAL,'fm999999999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.efectivo/edf.ACTIVO_TOTAL is null THEN '-99' ELSE TO_CHAR(edf.efectivo/edf.ACTIVO_TOTAL,'fm9999999990.000000') END, ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_OPERATIVA is null THEN '-999' ELSE TO_CHAR(edf.UTILIDAD_OPERATIVA,'fm999999999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.GASTOS_INTERESES is null THEN '-999' ELSE TO_CHAR(edf.GASTOS_INTERESES,'fm999999999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_OPERATIVA/edf.GASTOS_INTERESES is null THEN '-99' ELSE TO_CHAR(edf.UTILIDAD_OPERATIVA/edf.GASTOS_INTERESES,'fm9999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.INVERSIONES_CORTO is null THEN '0' ELSE TO_CHAR(edf.INVERSIONES_CORTO,'fm999999999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.PASIVO_CIRCULANTE is null THEN '-999' ELSE TO_CHAR(edf.PASIVO_CIRCULANTE,'fm999999999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN (edf.efectivo + edf.INVERSIONES_CORTO)/edf.PASIVO_CIRCULANTE is null THEN '-99' ELSE TO_CHAR((edf.efectivo + edf.INVERSIONES_CORTO)/edf.PASIVO_CIRCULANTE,'fm9999999990.000000') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.PROPIEDAD_PLANTA_EQUIPO is null THEN '-999' ELSE TO_CHAR(edf.PROPIEDAD_PLANTA_EQUIPO,'fm999999999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.VENTAS_ANUALES/edf.PROPIEDAD_PLANTA_EQUIPO is null THEN '-99' ELSE TO_CHAR(edf.VENTAS_ANUALES/edf.PROPIEDAD_PLANTA_EQUIPO,'fm9999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.VENTAS_ANUALES/(edf.ACTIVO_TOTAL - edf.PASIVO_CIRCULANTE) is null THEN '-99' ELSE TO_CHAR(edf.VENTAS_ANUALES/(edf.ACTIVO_TOTAL - edf.PASIVO_CIRCULANTE),'fm9999999990.00') END,  ");
		stringSqlQuery.append("       CASE WHEN edf.GASTOS_INTERESES/edf.VENTAS_ANUALES is null THEN '-99' ELSE TO_CHAR(edf.GASTOS_INTERESES/edf.VENTAS_ANUALES,'fm9999999990.000000') END, ");
		stringSqlQuery.append("       CASE WHEN edf.VENTAS_ANUALES/edf.ACTIVO_TOTAL is null THEN '-999' ELSE TO_CHAR(edf.VENTAS_ANUALES/edf.ACTIVO_TOTAL,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.proveedores is null THEN '-999' ELSE TO_CHAR(edf.proveedores,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.PRESTAMOS_CORTO is null THEN '-999' ELSE TO_CHAR(edf.PRESTAMOS_CORTO,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.COSTO_VENTAS is null THEN '-999' ELSE TO_CHAR(edf.COSTO_VENTAS,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN ((edf.PROVEEDORES + edf.PRESTAMOS_CORTO)/edf.COSTO_VENTAS) * 365 is null THEN '-999' ELSE TO_CHAR(((edf.PROVEEDORES + edf.PRESTAMOS_CORTO)/edf.COSTO_VENTAS) * 365,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.ACTIVO_CIRCULANTE is null THEN '-999' ELSE TO_CHAR(edf.ACTIVO_CIRCULANTE,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN (edf.ACTIVO_CIRCULANTE - edf.PASIVO_CIRCULANTE)/edf.VENTAS_ANUALES is null THEN '-99' ELSE TO_CHAR((edf.ACTIVO_CIRCULANTE - edf.PASIVO_CIRCULANTE)/edf.VENTAS_ANUALES,'fm9999999990.000000') END, ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_BRUTA is null THEN '-999' ELSE TO_CHAR(edf.UTILIDAD_BRUTA,'fm999999999999990.00') END, ");
		stringSqlQuery.append("       CASE WHEN edf.UTILIDAD_BRUTA/edf.VENTAS_ANUALES is null THEN '-99' ELSE TO_CHAR(edf.UTILIDAD_BRUTA/edf.VENTAS_ANUALES,'fm9999999990.000000') END,  ");
		stringSqlQuery.append("       TO_CHAR(edf.VENTAS_ANUALES,'fm999999999999990.00'), ");
		stringSqlQuery.append("       CASE WHEN edf.PASIVO_TOTAL is null THEN '0.00' ELSE TO_CHAR(edf.PASIVO_TOTAL,'fm999999999999990.00') END,        ");

		//stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_16 is null THEN 121 ELSE eecpi.mayor_col_16 END, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_17 is null THEN 123 ELSE eecpi.mayor_col_17 END, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_18 is null THEN 100 ELSE eecpi.mayor_col_18 END, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_19 is null THEN 70 ELSE eecpi.mayor_col_19 END, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_20 is null THEN 124 ELSE eecpi.mayor_col_20 END, ");
		stringSqlQuery.append("       CASE WHEN eecpi.mayor_col_21 is null THEN 127 ELSE eecpi.mayor_col_21 END  ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte438.class);
	}

}
