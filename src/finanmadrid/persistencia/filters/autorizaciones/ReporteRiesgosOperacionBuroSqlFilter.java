package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptBuro;

public class ReporteRiesgosOperacionBuroSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public ReporteRiesgosOperacionBuroSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public ReporteRiesgosOperacionBuroSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" o.numero_contrato  ");
		stringSqlQuery.append(" ,case when count(vw.id_pros_oper) > 0 then 'S' else 'N' end numero_cuentas   ");
		stringSqlQuery.append(" ,FECHA_ALTA.fecha_alta_buro  ");
		stringSqlQuery.append(" ,SCORE.bc_score  ");
		stringSqlQuery.append(" ,FECHA_APERTU.fecha_apertura_ant  ");
		stringSqlQuery.append(" ,CUENTAS.numero_cuentas conteo_cuentas  ");
		stringSqlQuery.append(" ,CUENTAS_ABIER.numero_cuentas_abiertas  ");
		stringSqlQuery.append(" ,CUENTAS_ABIER_MONTO.saldo_cuentas_abiertas  ");
		stringSqlQuery.append(" ,CUENTAS_CERRA.numero_cuentas_cerradas  ");
		stringSqlQuery.append(" ,AUTOMO_C_A.numero_cuentas_automo  ");
		stringSqlQuery.append(" ,AUTOMO_A.numero_cuentas_automo_abier  ");
		stringSqlQuery.append(" ,AUTOMO_C.numero_cuentas_automo_cerra  ");
		stringSqlQuery.append(" ,ARRE_C_A.numero_cuentas_arre  ");
		stringSqlQuery.append(" ,ARRE_A.numero_cuentas_arre_abier  ");
		stringSqlQuery.append(" ,ARRE_C.numero_cuentas_arre_cerra  ");
		stringSqlQuery.append(" ,HIPO_C_A.numero_cuentas_hipo  ");
		stringSqlQuery.append(" ,HIPO_A.numero_cuentas_hipo_abier  ");
		stringSqlQuery.append(" ,HIPO_C.numero_cuentas_hipo_cerra  ");
		stringSqlQuery.append(" ,PAGOS_FIJOS.total_pagos_fijos  ");
		stringSqlQuery.append(" ,REVOLVENTES.total_pagos_revolventes  ");
		stringSqlQuery.append(" ,COMUNICA.total_cuentas_comunica  ");
		stringSqlQuery.append(" ,OTORGANTE.monto_otorgante  ");
		stringSqlQuery.append(" ,OTORGANTE.tipo_otorgante  ");
		stringSqlQuery.append(" ,ULTIMO_MES.consulta_ultimo_mes  ");
		stringSqlQuery.append(" ,ULTIMO_MES_A.conteo_ultimo_mes  ");
		stringSqlQuery.append(" ,ULTIMOS_TRES_MESES.consulta_ultimos_tres  ");
		stringSqlQuery.append(" ,ULTIMO_TRES_MESES_A.consulta_ultimos_tres_abi  ");
		stringSqlQuery.append(" ,ULTIMOS_DOCE_MESES.consulta_ultimos_doce  ");
		stringSqlQuery.append(" ,ULTIMO_DOCE_MESES_A.consulta_ultimos_doce_abi  ");
		stringSqlQuery.append(" ,CONSU_FINAL.conteo_consumidor_final  ");
		stringSqlQuery.append(" ,MICROFINAN.conteo_microfinancieras  ");
		stringSqlQuery.append(" ,SERVI_GENERALES.conteo_servicios_generales  ");
		stringSqlQuery.append(" ,SALDO_VENCIDO.conteo_saldo_vencido  ");
		stringSqlQuery.append(" ,QUITAS.conteo_quitas  ");
		stringSqlQuery.append(" ,proo.id_pros_oper  ");
		stringSqlQuery.append(" ,REVOLVENTE_2.revolventes uso_revolventes  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join operaciones o on vw.id_pros_oper = o.id_pros_oper  ");
		stringSqlQuery.append(" inner join prospecto_operaciones proo on o.id_pros_oper = proo.id_pros_oper  ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,to_date(vw.valor) fecha_alta_buro  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'S' and vw.VALOR is not null  ");
		stringSqlQuery.append(" )FECHA_ALTA on o.id_pros_oper = FECHA_ALTA.id_pros_oper  ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" aa.id_pros_oper  ");
		stringSqlQuery.append(" ,case when bb.BC_SCORE = 0 then 'X' else 'NO_BC' end bc_score  ");
		stringSqlQuery.append(" from FMATF_T_NVO_SCORING_OPERACION aa  ");
		stringSqlQuery.append(" inner join FMATF_T_SCORING_INDIVIDUAL bb on aa.id_scoring = bb.id_scoring_individual  ");
		stringSqlQuery.append(" )SCORE on o.id_pros_oper = SCORE.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,min(TO_DATE(vw.valor, 'dd-mm-yyyy')) fecha_apertura_ant  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'E' and vw.VALOR is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )FECHA_APERTU on o.id_pros_oper = FECHA_APERTU.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.VALOR is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )CUENTAS on o.id_pros_oper = CUENTAS.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_abiertas  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )CUENTAS_ABIER on o.id_pros_oper = CUENTAS_ABIER.id_pros_oper  ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" sum(to_number(regexp_replace(vw.valor,'[+--]',''))) saldo_cuentas_abiertas  ");
		stringSqlQuery.append(" ,vw.id_pros_oper  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_cerra  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )CRUCE on vw.id_credito = CRUCE.id_credito and vw.id_pros_oper = CRUCE.id_pros_oper  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'D' and vw.VALOR is not null   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )CUENTAS_ABIER_MONTO on CUENTAS_ABIER.id_pros_oper = CUENTAS_ABIER_MONTO.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_cerradas  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )CUENTAS_CERRA on o.id_pros_oper = CUENTAS_CERRA.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_automo  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'AU'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )AUTOMO_C_A on o.id_pros_oper = AUTOMO_C_A.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_automo_abier  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_abiertas  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )CRUCE on vw.id_credito = CRUCE.id_credito and vw.id_pros_oper = CRUCE.id_pros_oper  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'AU'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )AUTOMO_A on o.id_pros_oper = AUTOMO_A.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_automo_cerra  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_cerra  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )CRUCE on vw.id_credito = CRUCE.id_credito and vw.id_pros_oper = CRUCE.id_pros_oper  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'AU'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )AUTOMO_C on o.id_pros_oper = AUTOMO_C.id_pros_oper  ");


		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_arre  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'AL'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )ARRE_C_A on o.id_pros_oper = ARRE_C_A.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_arre_abier  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_abiertas  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )CRUCE on vw.id_credito = CRUCE.id_credito and vw.id_pros_oper = CRUCE.id_pros_oper  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'AL'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )ARRE_A on o.id_pros_oper = ARRE_A.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_arre_cerra  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_cerra  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )CRUCE on vw.id_credito = CRUCE.id_credito and vw.id_pros_oper = CRUCE.id_pros_oper  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'AL'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )ARRE_C on o.id_pros_oper = ARRE_C.id_pros_oper  ");


		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_hipo  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'RE'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )HIPO_C_A on o.id_pros_oper = HIPO_C_A.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_hipo_abier  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_abiertas  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )CRUCE on vw.id_credito = CRUCE.id_credito and vw.id_pros_oper = CRUCE.id_pros_oper  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'RE'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )HIPO_A on o.id_pros_oper = HIPO_A.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_hipo_cerra  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_cerra  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )CRUCE on vw.id_credito = CRUCE.id_credito and vw.id_pros_oper = CRUCE.id_pros_oper  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'A' and vw.valor = 'RE'   ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )HIPO_C on o.id_pros_oper = HIPO_C.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) total_pagos_fijos  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'O' and vw.valor = 'I'  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )PAGOS_FIJOS on o.id_pros_oper = PAGOS_FIJOS.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) total_pagos_revolventes  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'O' and vw.valor = 'R'  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )REVOLVENTES on o.id_pros_oper = REVOLVENTES.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) total_cuentas_comunica  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'I' and (vw.valor = 'GUBERNAMENTALES' or vw.valor = 'SERVICIOS' or vw.valor = 'COMUNICACIONES' )  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )COMUNICA on o.id_pros_oper = COMUNICA.id_pros_oper  ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.valor monto_otorgante  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" ,PUENTE_DOS.tipo_otorgante  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,to_char(max(to_number(vw.valor)))   maximo_importe_dos  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'Q' and vw.valor is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )PUENTE on vw.id_pros_oper = PUENTE.id_pros_oper  and vw.valor = PUENTE.maximo_importe_dos  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" ,vw.valor  tipo_otorgante  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'I'  and vw.VALOR is not null  ");
		stringSqlQuery.append(" )PUENTE_DOS on vw.id_pros_oper = PUENTE_DOS.id_pros_oper  and vw.id_credito = PUENTE_DOS.id_credito  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'Q' and vw.valor is not null  ");
		stringSqlQuery.append(" )OTORGANTE on o.id_pros_oper = OTORGANTE.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) consulta_ultimo_mes  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'E' and vw.valor is not null  ");
		stringSqlQuery.append(" and to_date(vw.valor,'dd/mm/yyyy') between trunc(sysdate,'MM') and last_day(sysdate)  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )ULTIMO_MES on o.id_pros_oper = ULTIMO_MES.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) conteo_ultimo_mes  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,vw.valor  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_abiertas  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito ,vw.valor  ");
		stringSqlQuery.append(" )ULTIMO_MES_A on vw.id_pros_oper = ULTIMO_MES_A.id_pros_oper and vw.id_credito = ULTIMO_MES_A.id_credito  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'E' and vw.valor is not null  ");
		stringSqlQuery.append(" and to_date(vw.valor,'dd/mm/yyyy') between trunc(sysdate,'MM') and last_day(sysdate)  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )ULTIMO_MES_A on o.id_pros_oper = ULTIMO_MES_A.id_pros_oper   ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) consulta_ultimos_tres  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'E' and vw.valor is not null  ");
		stringSqlQuery.append(" and to_date(vw.valor,'dd/mm/yyyy') between ADD_MONTHS(trunc(sysdate,'MM'),-3) and ADD_MONTHS(last_day(sysdate),-3)  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )ULTIMOS_TRES_MESES on o.id_pros_oper = ULTIMOS_TRES_MESES.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) consulta_ultimos_tres_abi  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,vw.valor  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_abiertas  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito ,vw.valor  ");
		stringSqlQuery.append(" )ULTIMO_MES_A on vw.id_pros_oper = ULTIMO_MES_A.id_pros_oper and vw.id_credito = ULTIMO_MES_A.id_credito  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'E' and vw.valor is not null  ");
		stringSqlQuery.append(" and to_date(vw.valor,'dd/mm/yyyy') between ADD_MONTHS(trunc(sysdate,'MM'),-3) and ADD_MONTHS(last_day(sysdate),-3)  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )ULTIMO_TRES_MESES_A on o.id_pros_oper = ULTIMO_TRES_MESES_A.id_pros_oper   ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) consulta_ultimos_doce  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'E' and vw.valor is not null  ");
		stringSqlQuery.append(" and to_date(vw.valor,'dd/mm/yyyy') between ADD_MONTHS(trunc(sysdate,'MM'),-12) and ADD_MONTHS(last_day(sysdate),-12)  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )ULTIMOS_DOCE_MESES on o.id_pros_oper = ULTIMOS_DOCE_MESES.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) consulta_ultimos_doce_abi  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,vw.valor  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper) numero_cuentas_abiertas  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'H' and vw.valor is null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito ,vw.valor  ");
		stringSqlQuery.append(" )ULTIMO_MES_A on vw.id_pros_oper = ULTIMO_MES_A.id_pros_oper and vw.id_credito = ULTIMO_MES_A.id_credito  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'E' and vw.valor is not null  ");
		stringSqlQuery.append(" and to_date(vw.valor,'dd/mm/yyyy') between ADD_MONTHS(trunc(sysdate,'MM'),-12) and ADD_MONTHS(last_day(sysdate),-12)  ");
		stringSqlQuery.append(" group by vw.id_pros_oper,vw.id_credito  ");
		stringSqlQuery.append(" )ULTIMO_DOCE_MESES_A on o.id_pros_oper = ULTIMO_DOCE_MESES_A.id_pros_oper   ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" jj.id_pros_oper  ");
		stringSqlQuery.append(" ,count(jj.id_detalle_buro) conteo_consumidor_final  ");
		stringSqlQuery.append(" from fmatft_t_detalle_consultas jj  ");
		stringSqlQuery.append(" where jj.otorgante = 'BURO DE CREDITO '  ");
		stringSqlQuery.append(" group by jj.id_pros_oper  ");
		stringSqlQuery.append(" )CONSU_FINAL on o.id_pros_oper = CONSU_FINAL.id_pros_oper  ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" jj.id_pros_oper  ");
		stringSqlQuery.append(" ,count(jj.id_detalle_buro) conteo_microfinancieras  ");
		stringSqlQuery.append(" from fmatft_t_detalle_consultas jj  ");
		stringSqlQuery.append(" where jj.otorgante = 'FINANMADRID'  ");
		stringSqlQuery.append(" group by jj.id_pros_oper  ");
		stringSqlQuery.append(" )MICROFINAN on o.id_pros_oper = MICROFINAN.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" jj.id_pros_oper  ");
		stringSqlQuery.append(" ,count(jj.id_detalle_buro) conteo_servicios_generales  ");
		stringSqlQuery.append(" from fmatft_t_detalle_consultas jj  ");
		stringSqlQuery.append(" where jj.otorgante = 'BANCO'  ");
		stringSqlQuery.append(" group by jj.id_pros_oper  ");
		stringSqlQuery.append(" )SERVI_GENERALES on o.id_pros_oper = SERVI_GENERALES.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,count(vw.id_pros_oper)conteo_saldo_vencido  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'P'  ");
		stringSqlQuery.append(" and vw.valor is not null and vw.valor <> '0'  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )SALDO_VENCIDO on o.id_pros_oper = SALDO_VENCIDO.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,case when count(vw.id_pros_oper) >= 1 then 'S' else 'N' end conteo_quitas  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'R'  ");
		stringSqlQuery.append(" and vw.valor = 'Convenio de finiquito o pago menor'  ");
		stringSqlQuery.append(" group by vw.id_pros_oper  ");
		stringSqlQuery.append(" )QUITAS on o.id_pros_oper = QUITAS.id_pros_oper  ");

		stringSqlQuery.append(" left join(  ");
		
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" vw.id_pros_oper    ");
		stringSqlQuery.append(" ,sum(case when saldo <= 0 then 0 else (LIMITE.limite/SALDO.saldo) end ) revolventes ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw    ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" vw.id_pros_oper   ");
		stringSqlQuery.append(" ,vw.id_credito ");
		stringSqlQuery.append(" ,sum(to_number(vw.valor)) limite    ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw    ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'Q' and vw.valor is not null  ");
		stringSqlQuery.append(" group by vw.id_pros_oper      ,vw.id_credito ");
		stringSqlQuery.append(" )LIMITE on vw.id_pros_oper = LIMITE.id_pros_oper  and vw.id_credito =  LIMITE.id_credito ");
		stringSqlQuery.append(" inner join(   ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" vw.id_pros_oper   ");
		stringSqlQuery.append(" ,vw.id_credito ");
		stringSqlQuery.append(" ,sum(to_number(regexp_replace(vw.valor,'[+--]',''))) saldo    ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw    ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'D' and vw.valor is not null   ");
		stringSqlQuery.append(" group by vw.id_pros_oper        ,vw.id_credito ");
		stringSqlQuery.append(" )SALDO on LIMITE.id_pros_oper = SALDO.id_pros_oper and vw.id_credito =  SALDO.id_credito ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'O' and vw.valor = 'R'    ");
		stringSqlQuery.append(" group by vw.id_pros_oper   ");
		
		
		
		stringSqlQuery.append(" )REVOLVENTE_2 on o.id_pros_oper = REVOLVENTE_2.id_pros_oper  ");

		stringSqlQuery.append(" where o.fecha_activacion is not null  ");
		stringSqlQuery.append(" and proo.cve_status in (7,8,9,18,19,21,25,58)  ");
		stringSqlQuery.append(" and trunc(proo.fecha_entrada) >= to_date('"+fechaInicioreporteRiesgo+"','dd/mm/yyyy') and trunc(proo.fecha_entrada) <= to_date('"+fechaFinreporteRiesgo+"','dd/mm/yyyy')              ");

		stringSqlQuery.append(" group by o.numero_contrato, SCORE.bc_score   ");
		stringSqlQuery.append(" ,FECHA_APERTU.fecha_apertura_ant, CUENTAS.numero_cuentas  ");
		stringSqlQuery.append(" ,CUENTAS_ABIER.numero_cuentas_abiertas  ");
		stringSqlQuery.append(" ,CUENTAS_ABIER_MONTO.saldo_cuentas_abiertas  ");
		stringSqlQuery.append(" ,CUENTAS_CERRA.numero_cuentas_cerradas ,AUTOMO_C_A.numero_cuentas_automo  ");
		stringSqlQuery.append(" ,AUTOMO_A.numero_cuentas_automo_abier,AUTOMO_C.numero_cuentas_automo_cerra  ");
		stringSqlQuery.append(" ,ARRE_C_A.numero_cuentas_arre  ");
		stringSqlQuery.append(" ,ARRE_A.numero_cuentas_arre_abier  ");
		stringSqlQuery.append(" ,ARRE_C.numero_cuentas_arre_cerra  ");
		stringSqlQuery.append(" ,HIPO_C_A.numero_cuentas_hipo  ");
		stringSqlQuery.append(" ,HIPO_A.numero_cuentas_hipo_abier  ");
		stringSqlQuery.append(" ,HIPO_C.numero_cuentas_hipo_cerra  ");
		stringSqlQuery.append(" ,PAGOS_FIJOS.total_pagos_fijos  ");
		stringSqlQuery.append(" ,REVOLVENTES.total_pagos_revolventes  ");
		stringSqlQuery.append(" ,COMUNICA.total_cuentas_comunica  ");
		stringSqlQuery.append(" ,OTORGANTE.monto_otorgante  ");
		stringSqlQuery.append(" ,OTORGANTE.tipo_otorgante  ");
		stringSqlQuery.append(" ,ULTIMO_MES.consulta_ultimo_mes  ");
		stringSqlQuery.append(" ,ULTIMO_MES_A.conteo_ultimo_mes  ");
		stringSqlQuery.append(" ,ULTIMOS_TRES_MESES.consulta_ultimos_tres  ");
		stringSqlQuery.append(" ,ULTIMO_TRES_MESES_A.consulta_ultimos_tres_abi  ");
		stringSqlQuery.append(" ,ULTIMOS_DOCE_MESES.consulta_ultimos_doce  ");
		stringSqlQuery.append(" ,ULTIMO_DOCE_MESES_A.consulta_ultimos_doce_abi  ");
		stringSqlQuery.append(" ,CONSU_FINAL.conteo_consumidor_final  ");
		stringSqlQuery.append(" ,MICROFINAN.conteo_microfinancieras  ");
		stringSqlQuery.append(" ,SERVI_GENERALES.conteo_servicios_generales  ");
		stringSqlQuery.append(" ,SALDO_VENCIDO.conteo_saldo_vencido  ");
		stringSqlQuery.append(" ,QUITAS.conteo_quitas  ");
		stringSqlQuery.append(" ,FECHA_ALTA.fecha_alta_buro, proo.id_pros_oper,REVOLVENTE_2.revolventes ");
		
		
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
		query.addEntity(SqlRptBuro.class);
	}
	


}



