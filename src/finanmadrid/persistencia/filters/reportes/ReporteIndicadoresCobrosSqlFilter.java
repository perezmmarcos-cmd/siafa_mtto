package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadoresCobros;

public class ReporteIndicadoresCobrosSqlFilter extends SqlFilter{

	public ReporteIndicadoresCobrosSqlFilter(){
		super();
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteIndicadoresCobros.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" SELECT CARTERA.numero_contrato Contrato, ");
		stringSqlQuery.append(" CARTERA.id_oper, CARTERA.Titular, ");
		stringSqlQuery.append(" sum(CARTERA.mensualidad - NVL(COBRADO.cob_vgte, 0)) Importe, ");
		stringSqlQuery.append(" sum(NVL(COBRADO.cob_vcdo, 0)) Cobrado, ");
		stringSqlQuery.append(" sum(CARTERA.mensualidad - NVL(COBRADO.cob_vgte, 0) - NVL(COBRADO.cob_vcdo, 0)) Diferencia, ");
		stringSqlQuery.append(" max(COBRADO.fch_cobro) Fecha_Ult_Cob ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  FROM (SELECT op.numero_contrato, ");
		stringSqlQuery.append("               dc.id_oper, ");
		stringSqlQuery.append("               amo.numero_recibo, ");
		stringSqlQuery.append("               dc.id_cobranza, ");
		stringSqlQuery.append("               (amo.fecha_fin + 1) fch_Exigible, ");
		stringSqlQuery.append("               NVL(amo.amortizacion + amo.extra + amo.interes + amo.iva, 0) mensualidad, ");
		stringSqlQuery.append("               NVL(amo.extra, 0) extra, ");
		stringSqlQuery.append("               dc.fecha_vencimiento, ");
		stringSqlQuery.append("               ctp.nombre || ' ' || ctp.paterno || ' ' || ctp.materno titular, ");
		stringSqlQuery.append("               dc.id_cartera, ");
		stringSqlQuery.append("               propca.id_propietario, ");
		stringSqlQuery.append("               propca.descripcion nombre_propietario, ");
		stringSqlQuery.append("               op.id_pros_oper ");
		stringSqlQuery.append("         FROM detalle_cartera dc ");
		stringSqlQuery.append("         INNER JOIN fmatf_t_historico_cartera hc ON dc.id_cobranza = hc.id_cobranza AND hc.id_cobranza = 104 ");
		stringSqlQuery.append("         INNER JOIN amortizaciones amo ON dc.id_oper = amo.id_oper AND TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= ");
		stringSqlQuery.append("         TO_CHAR(dc.fecha_vencimiento, 'YYYYMM') AND TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') < ");
		stringSqlQuery.append("         TO_CHAR(hc.fecha_salida, 'YYYYMM') AND TO_CHAR((amo.fecha_fin + 1), 'DD') = '01' ");
		stringSqlQuery.append("         INNER JOIN operaciones op ON dc.id_oper = op.id_oper ");
		stringSqlQuery.append("         inner join fmatf_t_cat_propietario propca ON op.id_propietario = propca.id_propietario ");
		stringSqlQuery.append("         INNER JOIN vw_clientes_prospecto ctp ON op.id_pros_oper = ctp.id_pros_oper ");
		stringSqlQuery.append("         ) CARTERA ");
		stringSqlQuery.append("         LEFT JOIN (SELECT dca.id_oper, ");
		stringSqlQuery.append("                    cam.numero_recibo, ");
		stringSqlQuery.append("                    max(dco.id_det_cobro) as id_det_cobro, ");
		stringSqlQuery.append("                    MAX(CASE ");
		stringSqlQuery.append("                          WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') >= ");
		stringSqlQuery.append("                               TO_CHAR(hca.fecha_entrada, 'YYYYMMDD') AND ");
		stringSqlQuery.append("                               TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < ");
		stringSqlQuery.append("                               TO_CHAR(hca.fecha_salida, 'YYYYMMDD') THEN ");
		stringSqlQuery.append("                           cob.fecha_cobro ");
		stringSqlQuery.append("                          ELSE NULL END) fch_cobro, ");
		stringSqlQuery.append("                    SUM(CASE ");
		stringSqlQuery.append("                          WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < ");
		stringSqlQuery.append("                               TO_CHAR(hca.fecha_entrada, 'YYYYMMDD') THEN ");
		stringSqlQuery.append("                           NVL(cam.amortizacion + cam.interes + cam.iva, 0) ");
		stringSqlQuery.append("                          ELSE 0 END) cob_vgte, ");
		stringSqlQuery.append("                    SUM(CASE ");
		stringSqlQuery.append("                          WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') >= ");
		stringSqlQuery.append("                               TO_CHAR(hca.fecha_entrada, 'YYYYMMDD') THEN ");
		stringSqlQuery.append("                           NVL(cam.amortizacion + cam.interes + cam.iva, 0) ");
		stringSqlQuery.append("                          ELSE 0 END) cob_vcdo ");
		stringSqlQuery.append("                    FROM detalle_cartera dca ");
		stringSqlQuery.append("                    INNER JOIN fmatf_t_historico_cartera hca ON dca.id_cobranza = hca.id_cobranza AND hca.id_cobranza = 104 ");
		stringSqlQuery.append("                    INNER JOIN amortizaciones amo ON dca.id_oper = amo.id_oper AND TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= ");
		stringSqlQuery.append("                    TO_CHAR(dca.fecha_vencimiento, 'YYYYMM') AND TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') < ");
		stringSqlQuery.append("                    TO_CHAR(hca.fecha_salida, 'YYYYMM') ");
		stringSqlQuery.append("                    INNER JOIN cobros_amortizacion cam ON amo.id_oper = cam.id_oper AND amo.numero_recibo = cam.numero_recibo ");
		stringSqlQuery.append("                    INNER JOIN det_cobros dco ON cam.id_det_cobro = dco.id_det_cobro ");
		stringSqlQuery.append("                    INNER JOIN cobros cob ON dco.id_cobro = cob.id_cobro AND TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < ");
		stringSqlQuery.append("                    TO_CHAR(hca.fecha_salida, 'YYYYMMDD') ");
		stringSqlQuery.append("                    GROUP BY dca.id_oper, cam.numero_recibo) COBRADO ");
		stringSqlQuery.append("         ON CARTERA.id_oper = COBRADO.id_oper AND CARTERA.numero_recibo = COBRADO.numero_recibo ");
		stringSqlQuery.append("         inner join prospecto_operaciones po on CARTERA.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("         left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel = dpnPre.id_datos_per_nivel ");
		stringSqlQuery.append("         left outer join cat_status_operacion csp on po.cve_status = csp.cve_status ");
		stringSqlQuery.append("         left outer join asigna_sol_prescriptor asp on po.id_pros_oper = asp.id_pros_oper ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   WHERE CARTERA.mensualidad - NVL(COBRADO.cob_vgte, 0) > 0 ");
		stringSqlQuery.append("   and CARTERA.id_cartera in(1,2,3,4,5,6,7,8,9,10,11,12,22,23,24,25,26,27,28,29,30,31) ");
		stringSqlQuery.append("   and COBRADO.cob_vcdo > 0 ");
		stringSqlQuery.append("   group by CARTERA.numero_contrato, CARTERA.id_oper, CARTERA.Titular ");
	}

	@Override
	protected void addOptionalParameters(Query query) {

	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
