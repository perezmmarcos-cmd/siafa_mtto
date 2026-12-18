package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSaldoRecibo;

/**
 * Regresa los saldos del ultimo recibo exigible según periodo contable activo, en un objeto SqlSaldosRecibo.
 * 
 * @author amarroqu
 *
 */
public class ContratosVencidosUltimoReciboExigibleSqlFilter extends SqlFilter {

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		//-- El recibo impagado del mes corriente cuando el RIA tiene  4 meses de impagado
		stringSqlQuery.append("SELECT ");
		stringSqlQuery.append(" a.id_oper ");
		stringSqlQuery.append(" ,a.numero_recibo ");
		stringSqlQuery.append(" ,po.id_pros_oper ");
		stringSqlQuery.append(" ,a.fecha_fin ");
		stringSqlQuery.append(" ,po.cve_status ");
		stringSqlQuery.append(" ,nvl(riaven.meses_atraso,0) meses_atraso");
		stringSqlQuery.append(" ,a.insoluto - ((a.amortizacion + a.extra) - nvl(riaven.capital_cobrado,0)) AS insoluto ");
		stringSqlQuery.append(" ,(a.amortizacion + a.extra) - nvl(riaven.capital_cobrado,0) AS restante_capital ");
		stringSqlQuery.append(" ,a.interes - nvl(riaven.interes_cobrado,0) AS restante_interes ");
		stringSqlQuery.append(" ,a.iva - nvl(riaven.iva_cobrado,0) AS restante_iva ");
		stringSqlQuery.append(" ,COMI.comision_deuda AS comision_interes ");
		stringSqlQuery.append(" ,COMI.comision_iva_deuda AS  comision_iva ");
		//stringSqlQuery.append(" ,null AS comision_interes ");
		//stringSqlQuery.append(" ,null AS  comision_iva ");		
		stringSqlQuery.append(" ,null AS insoluto_comision ");
		stringSqlQuery.append(" ,null AS  insoluto_IVA_COM ");		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("FROM amortizaciones a ");
		stringSqlQuery.append("INNER JOIN operaciones op ON op.id_oper = a.id_oper ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON po.id_pros_oper = op.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("LEFT JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("             a.id_oper ");
		stringSqlQuery.append("            ,a.numero_recibo ");		
		stringSqlQuery.append("            ,MONTHS_BETWEEN(TRUNC(MIN(vf.Fecha_fin)),MIN(a.fecha_fin)) meses_atraso ");
		stringSqlQuery.append("            ,MAX(NVL(cobros_a.cobro_amort_capital,0)) capital_cobrado ");
		stringSqlQuery.append("            ,MAX(NVL(cobros_a.cobro_amort_iva,0)) iva_cobrado ");
		stringSqlQuery.append("            ,MAX(NVL(cobros_a.cobro_amort_interes,0)) interes_cobrado ");
		stringSqlQuery.append("            ,MIN(vf.Fecha_fin) ");
		stringSqlQuery.append("        FROM amortizaciones a ");
		stringSqlQuery.append("        LEFT OUTER JOIN ( ");
		stringSqlQuery.append("                SELECT ");
		stringSqlQuery.append("                    ca.id_oper, ");
		stringSqlQuery.append("                    ca.numero_recibo , ");
		stringSqlQuery.append("                    SUM(NVL(ca.amortizacion,0)) cobro_amort_capital , ");
		stringSqlQuery.append("                    SUM(NVL(ca.iva,0)) cobro_amort_iva , ");
		stringSqlQuery.append("                    SUM(NVL(ca.interes,0)) cobro_amort_interes , ");
		stringSqlQuery.append("                    SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");
		stringSqlQuery.append("                FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                GROUP BY ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("            ) cobros_a ON cobros_a.id_oper = a.id_oper ");
		stringSqlQuery.append("        AND cobros_a.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("        LEFT OUTER JOIN vw_fecha_periodo_conta vf ON vf.abierto = :estatusPeriodo ");
		stringSqlQuery.append("        WHERE ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) ");
		stringSqlQuery.append(" 	   and a.interes > 0 ");
		stringSqlQuery.append("        GROUP BY a.id_oper, a.numero_recibo ");
		stringSqlQuery.append("        HAVING TRUNC(MIN(vf.Fecha_fin)) - MIN(a.fecha_fin) >= :mesesAtraso ");
		stringSqlQuery.append(") riaven ON riaven.id_oper = a.id_oper and riaven.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("LEFT OUTER JOIN vw_fecha_periodo_conta vf2 ON vf2.abierto = :estatusPeriodo ");
		
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" aa.comision - nvl(RIO.comision,0) comision_deuda   ");
		stringSqlQuery.append(" ,aa.iva_comision -  nvl(RIO.iva_comision,0) comision_iva_deuda   ");
		stringSqlQuery.append(" ,oo.id_oper   ");
		stringSqlQuery.append(" ,aa.id_pros_oper   ");
		stringSqlQuery.append(" ,oo.id_estatus_cartera   ");
		stringSqlQuery.append(" ,aa.recibo   ");
//		stringSqlQuery.append(" ,RIO.id_det_cobro   ");
		stringSqlQuery.append(" ,oo.id_tipo_cartera   ");
		stringSqlQuery.append(" from fmatf_t_bit_comision_interes aa    ");
		stringSqlQuery.append(" inner join operaciones oo on aa.id_oper = oo.id_oper   ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" bb.id_pros_oper   ");
		stringSqlQuery.append(" , bb.recibo   ");
		stringSqlQuery.append(" , bb.id_oper   ");
//		stringSqlQuery.append(" , bb.id_det_cobro   ");
		stringSqlQuery.append(" , nvl(sum(bb.comision),0) comision   ");
		stringSqlQuery.append(" , nvl(sum(bb.iva_comision),0)  iva_comision    ");
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes bb    ");
		stringSqlQuery.append(" group by bb.id_pros_oper, bb.recibo, bb.id_oper ");//, bb.id_det_cobro   ");
		stringSqlQuery.append(" )RIO on aa.id_pros_oper = RIO.id_pros_oper and aa.recibo = RIO.recibo   ");
		stringSqlQuery.append(" )COMI on a.id_oper =COMI.id_oper and  a.numero_recibo = COMI.recibo  ");
		
		stringSqlQuery.append("WHERE a.fecha_fin = ADD_MONTHS(vf2.Fecha_fin,0) ");
		stringSqlQuery.append("and op.id_estatus_cartera = :estatusCartera ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {

		query.setParameter("estatusPeriodo", SiafaConstantes.ACTIVO);
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		query.setParameter("estatusCartera", EstatusCartera.VENCIDO.getId());
		query.setParameter("mesesAtraso", ConstantesContable.DIAS_ATRASO_PARA_CARTERA_VENCIDA);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSaldoRecibo.class);

	}
	
}
