package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte440;

/**
 * @author MCHAVEZ
 * @since 14/08/2024
 *
 */

public class SqlReporte440SqlFilter extends SqlFilter {
	
	private Long periodo;

	public SqlReporte440SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   select 440 reporte, ");
		stringSqlQuery.append("       rownum NUMERO_SECUENCIA, ");
		stringSqlQuery.append("       vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("       TRIM(CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		stringSqlQuery.append("       else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) ");
		stringSqlQuery.append("       END) NOMBRE_ACREDITADO,        ");
		stringSqlQuery.append("       decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		
		stringSqlQuery.append("       trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then ");
		stringSqlQuery.append("       lpad(to_char(ope.consecutivo_cnbv), 3, '0') ");
		stringSqlQuery.append("       else to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIGNADO, ");
		stringSqlQuery.append("       '1' NUM_DISPOSICION,  ");
		stringSqlQuery.append("       1 AJUSTE_SP, ");

		stringSqlQuery.append("       rug.id_garantia IDENTIFICADOR_RUG, ");
		stringSqlQuery.append("       200 TIPO_GARANTIA, ");
		stringSqlQuery.append("       TO_CHAR(rug.fecha_asiento,'yyyy-mm-dd') FECHA_ULTM_ACT_GTIA, ");

		stringSqlQuery.append("       0 MONEDA_GTIA_FIN, ");
		stringSqlQuery.append("       0 GRADO_PRELACION_FIN, ");
		stringSqlQuery.append("       0 MONTO_GTIA_FIN, ");
		stringSqlQuery.append("       0 PCT_GTIZADO_CRED_GTIA_FIN, ");
		stringSqlQuery.append("       '0' FOLIO_FF_GTIA, ");

		stringSqlQuery.append("       0 MONEDA_GTIA_NFIN, ");
		stringSqlQuery.append("       1 GRADO_PRELACION_NFIN, ");
		stringSqlQuery.append("       cot.valor_vehiculo MONTO_GTIA_NFIN, ");
		stringSqlQuery.append("       eecsp.cobertura * 100 PCT_GTIZADO_CRED_GTIA_NFIN, ");
		stringSqlQuery.append("       0 NUM_REG_PUB,  ");
		stringSqlQuery.append("       rug.folio_electronico NUM_REG_UNICO, ");
		stringSqlQuery.append("       0 NUM_REG_UNICO_OBLG, ");
		stringSqlQuery.append("       0 NUM_REG_OBLG, ");
		stringSqlQuery.append("       '9999-12-31' FECHA_ULT_AVALUO, ");
		stringSqlQuery.append("       '9999-12-31' FECHA_INSCRP_RPP, ");
		stringSqlQuery.append("       TO_CHAR(rug.fecha_asiento,'yyyy-mm-dd') FECHA_INSCRP_RUG, ");
		stringSqlQuery.append("       '9999-12-31' FECHA_INSCRP_RUOBL, ");
		stringSqlQuery.append("       '9999-12-31' FECHA_INSCRP_OBL, ");
		stringSqlQuery.append("       veh.num_factura FOLIO_FF_GTIA_NFIN, ");
		stringSqlQuery.append("       '0' LOCALIDAD_DOM_BIEN, ");
		stringSqlQuery.append("       0 MUNICIPIO_DOM_BIEN, ");
		stringSqlQuery.append("       0 ESTADO_DOM_BIEN, ");

		stringSqlQuery.append("       'SIN AVAL' NOMBRE_OTORGANTES_GTIA, ");
		stringSqlQuery.append("       'XXXX010101AAA' RFC_OTORGANTE_GTIA, ");
		stringSqlQuery.append("       '0' ACT_ECON_OTORG, ");
		stringSqlQuery.append("       '0' LOCALIDAD_DOM_OTORG, ");
		stringSqlQuery.append("       0 MUNICIPIO_DOM_OTORG , ");
		stringSqlQuery.append("       0 ESSTADO_DOM_OTORG, ");
		stringSqlQuery.append("       0 MONTO_GP, ");
		stringSqlQuery.append("       0 PCT_GTIZADO_CRED_GP, ");
		stringSqlQuery.append("       2 AS_PI_CALCULO_RESERVAS, ");
		stringSqlQuery.append("       0 PI_OTORG_GP ");
		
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
		stringSqlQuery.append(" inner join fmatf_t_rpt_cobranza cbr on ope.id_oper = cbr.id_oper and cbr.id_periodo = :periodo ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join vehiculos veh on vpvc.id_vehiculo = veh.id_vehiculo ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on ope.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" left join condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion  ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial eec on eec.id_oper = ope.id_oper and eec.id_periodo = :periodo ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial_Pi eecpi on eecpi.id_pi = eec.id_pi ");
		stringSqlQuery.append(" inner join Fmatf_t_Eprc_Comercial_sp eecsp on eecsp.id_oper = eec.id_oper and eecsp.id_periodo = :periodo ");
		stringSqlQuery.append(" inner join fmatf_t_calificacion_cartera ccar on ccar.id_oper = ope.id_oper and ccar.id_periodo = :periodo ");
		stringSqlQuery.append(" left join Fmatf_t_Garantia_Rugm rug on rug.id_oper = ope.id_oper ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  where ope.id_propietario = 1 and ope.id_tipo_cartera = 2 ");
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
		query.addEntity(SqlReporte440.class);
	}

}
