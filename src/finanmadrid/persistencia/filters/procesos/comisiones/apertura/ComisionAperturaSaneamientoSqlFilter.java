package finanmadrid.persistencia.filters.procesos.comisiones.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionAperturaProvision;
/**
 * 
 * @author amarroqu
 *
 */
public class ComisionAperturaSaneamientoSqlFilter extends SqlFilter {

	@Override	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        select op.id_oper ");
		stringSqlQuery.append("        , op.id_estatus_cartera ");
		stringSqlQuery.append("        , op.id_tipo_cartera ");
		stringSqlQuery.append("        , null numero_recibo ");
		stringSqlQuery.append("        , con.pendiente ");
		stringSqlQuery.append("        , con.pendiente_iva  ");
			
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        from operaciones op ");
		stringSqlQuery.append("        inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("        left join ( ");
		stringSqlQuery.append("                SELECT iniac.id_oper ");
		stringSqlQuery.append("                , SUM(nvl(iniac.pendiente,0)) pendiente ");
		stringSqlQuery.append("                , SUM(nvl(iniac.pendiente_iva,0)) pendiente_iva ");
		stringSqlQuery.append("                FROM ( ");
		stringSqlQuery.append("                     SELECT ac.id_oper  ");
		stringSqlQuery.append("                     , nvl(sum(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente ");
		stringSqlQuery.append("                     , nvl(sum(case when ac.id_cuenta = 14080201 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente_iva ");
		stringSqlQuery.append("                     FROM asientos_contables ac ");
		stringSqlQuery.append("                     WHERE ac.id_cuenta in (14080200,14080201) ");
		stringSqlQuery.append("                     GROUP BY ac.id_oper ");
		stringSqlQuery.append("                     UNION ALL ");
		stringSqlQuery.append("                     SELECT sid.id_oper ");
		stringSqlQuery.append("                     , NVL(sid.c_14080200,0) pendiente ");
		stringSqlQuery.append("                     , NVL(sid.c_14080201,0) pendiente_iva ");
		stringSqlQuery.append("                     FROM saldos_iniciales_diciembre sid ");
		stringSqlQuery.append("                ) iniac  ");
		stringSqlQuery.append("                GROUP BY iniac.id_oper ");
		stringSqlQuery.append("        ) con ON op.id_oper = con.id_oper ");
		stringSqlQuery.append("        left join ( ");
		stringSqlQuery.append("              SELECT a.id_oper  ");
		stringSqlQuery.append("                  , max(a.fecha_fin) vencimiento_credito ");
		stringSqlQuery.append("                  , sum(case when TRUNC(a.Fecha_fin) >= TRUNC(fpc.Fecha_fin) then 1 else 0 end) no_exigibles ");
		stringSqlQuery.append("              FROM amortizaciones a ");
		stringSqlQuery.append("              LEFT OUTER JOIN vw_fecha_periodo_conta fpc ON fpc.abierto = 'S' ");
		stringSqlQuery.append("              GROUP BY a.id_oper ");
		stringSqlQuery.append("        ) am ON op.id_oper = am.id_oper ");
		stringSqlQuery.append("        where (abs(nvl(con.pendiente,0)) >= 0.01) and (po.cve_status in (9,18,21,24) or am.no_exigibles <= 0) ");
		stringSqlQuery.append("        order by op.fecha_activacion desc ");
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
		query.addEntity(SqlComisionAperturaProvision.class);
	}


}
