package finanmadrid.persistencia.filters.procesos.comisiones.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionAperturaProvision;
/**
 * 
 * @author amarroqu
 * 
 * @deprecated use {ComisionAperturaProvisionadoSqlFilter} instead
 */
@Deprecated
public class ComisionAperturaProvisionSqlFilter extends SqlFilter {

	@Override	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT op.id_oper ");
		stringSqlQuery.append(" , am.numero_recibo ");
		stringSqlQuery.append(" , (NVL(am.ultimo_insoluto,0) * NVL(con.pendiente,0) * -1) / NVL(am.total_insoluto,0) provision_periodo ");
		stringSqlQuery.append(" , CASE WHEN iva_bitacora.valor IS NULL THEN iva.valor ELSE iva_bitacora.valor END iva ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM operaciones op ");
		stringSqlQuery.append(" LEFT OUTER JOIN prospecto_operaciones po ON op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" INNER JOIN ( ");
		stringSqlQuery.append("        SELECT iniac.id_oper ");
		stringSqlQuery.append("        , SUM(pendiente) pendiente ");
		stringSqlQuery.append("        FROM ( ");
		stringSqlQuery.append("             SELECT ac.id_oper ");
		stringSqlQuery.append("             , SUM(NVL( CASE WHEN ac.naturaleza = 'D' THEN ac.importe ELSE -1 * ac.importe END,0)) pendiente ");
		stringSqlQuery.append("             FROM asientos_contables ac ");
		stringSqlQuery.append("             WHERE ac.id_cuenta = 14080200 ");
		stringSqlQuery.append("             GROUP BY ac.id_oper ");
		stringSqlQuery.append("             UNION ALL ");
		stringSqlQuery.append("             SELECT sid.id_oper , ");
		stringSqlQuery.append("             NVL(sid.c_14080200,0) pendiente ");
		stringSqlQuery.append("             FROM saldos_iniciales_diciembre sid ");
		stringSqlQuery.append("        ) iniac ");
		stringSqlQuery.append("        GROUP BY iniac.id_oper ");
		stringSqlQuery.append(") con ON op.id_oper = con.id_oper ");
		stringSqlQuery.append(" INNER JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("            a.id_oper , p.numero_recibo ");
		stringSqlQuery.append("            , MAX( CASE WHEN a.numero_recibo = p.numero_recibo THEN a.insoluto ELSE NULL END) ultimo_insoluto ");
		stringSqlQuery.append("            , SUM(NVL(a.insoluto,0)) total_insoluto ");
		stringSqlQuery.append("        FROM amortizaciones a ");
		stringSqlQuery.append("        LEFT OUTER JOIN ( ");
		stringSqlQuery.append("                SELECT a.id_oper ");
		stringSqlQuery.append("                    , MAX(a.numero_recibo) numero_recibo ");
		stringSqlQuery.append("                FROM amortizaciones a ");
		stringSqlQuery.append("                LEFT OUTER JOIN vw_fecha_periodo_conta fpc ON fpc.abierto = 'S' ");
		stringSqlQuery.append("                WHERE TRUNC(a.Fecha_fin) <= TRUNC(fpc.Fecha_fin) ");
		stringSqlQuery.append("                GROUP BY a.id_oper ");
		stringSqlQuery.append(" 		) p ON a.id_oper = p.id_oper ");
		stringSqlQuery.append(" 		WHERE a.numero_recibo >= p.numero_recibo ");
		stringSqlQuery.append(" 		GROUP BY a.id_oper, p.numero_recibo ");
		stringSqlQuery.append(" 		HAVING SUM(NVL(a.insoluto,0)) > 0 ");
		stringSqlQuery.append(") am ON op.id_oper = am.id_oper ");
		stringSqlQuery.append(" LEFT OUTER JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("            a.id_oper, ");
		stringSqlQuery.append("            a.numero_recibo, ");
		stringSqlQuery.append("            iva.mensualidad_ant, ");
		stringSqlQuery.append("            iva.plazo_ant, ");
		stringSqlQuery.append("            ci.valor ");
		stringSqlQuery.append("        FROM amortizaciones a ");
		stringSqlQuery.append("        INNER JOIN operaciones o ON a.id_oper = o.id_oper ");
		stringSqlQuery.append("        INNER JOIN fmatf_t_bitacora_iva iva ON o.id_oper = iva.id_oper ");
		stringSqlQuery.append("        INNER JOIN cat_iva ci ON ci.cve_iva = iva.cve_iva ");
		stringSqlQuery.append("        WHERE a.FECHA_FIN BETWEEN iva.fecha_inicio AND iva.fecha_fin ");
		stringSqlQuery.append("        GROUP BY ");
		stringSqlQuery.append("            a.id_oper, ");
		stringSqlQuery.append("            a.numero_recibo, ");
		stringSqlQuery.append("            a.fecha_fin + 1, ");
		stringSqlQuery.append("            iva.cve_iva, ");
		stringSqlQuery.append("            ci.valor, ");
		stringSqlQuery.append("            iva.fecha_fin, ");
		stringSqlQuery.append("            iva.mensualidad_ant, ");
		stringSqlQuery.append("            iva.plazo_ant ");
		stringSqlQuery.append("    ) iva_bitacora ON iva_bitacora.numero_recibo = am.numero_recibo AND iva_bitacora.id_oper = op.id_oper ");
		stringSqlQuery.append(" LEFT OUTER JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("            po.id_pros_oper , ");
		stringSqlQuery.append("            CASE ");
		stringSqlQuery.append("                WHEN ci.tipo LIKE 'IVA' ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("                THEN 0.16 ");
		stringSqlQuery.append("                ELSE ");
		stringSqlQuery.append("                    CASE ");
		stringSqlQuery.append("                        WHEN ci.tipo LIKE 'IVA FRONTERA' ");
		stringSqlQuery.append("                        THEN 0.11 ");
		stringSqlQuery.append("                        ELSE 0.00 ");
		stringSqlQuery.append("                    END ");
		stringSqlQuery.append("            END valor ");
		stringSqlQuery.append("        FROM prospecto_operaciones po ");
		stringSqlQuery.append("        LEFT OUTER JOIN vw_pros_vehiculo_cotizacion vpvc ON po.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("        LEFT OUTER JOIN cotizaciones cot ON vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("        LEFT OUTER JOIN cat_iva ci ON cot.cve_iva = ci.cve_iva ");
		stringSqlQuery.append("    ) iva ON po.id_pros_oper = iva.id_pros_oper ");
		stringSqlQuery.append(" WHERE po.cve_status IN (18,21,9,8,19,7,20,23,25,58) ");
		stringSqlQuery.append(" AND ABS((NVL(am.ultimo_insoluto,0) * NVL(con.pendiente,0)) / NVL(am.total_insoluto,0)) >= 0.01 ");
	//	stringSqlQuery.append(" and op.id_estatus_cartera = :estatusCartera ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		//query.setParameter("estatusCartera", EstatusCartera.VIGENTE.getId());
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComisionAperturaProvision.class);
	}

}
