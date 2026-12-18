package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSaldoRecibo;

/**
 *  
 * 
 * @author amarroqu
 *
 */
public class SaldoReciboSqlFilter extends SqlFilter {

	private Long idOper;
	private Integer desplazamiento = 0;
	
	/**
	 * Regresa los saldos del recibo no exigible posterior al ultimo exigible, en un objeto SqlSaldosRecibo.
	 * 
	 * @param idOper - indentificador del contrato
	 *  
	 */
	public SaldoReciboSqlFilter(final Long idOper){
		this.idOper = idOper;
	}
	
	/**
	 * Regresa los saldos del recibo, en un objeto SqlSaldosRecibo.
	 * 
	 * @param idOper - indentificador del contrato
	 * @param desplazamiento - Indica la cantidad de recibos que se desplazara el indice, partiendo del recibo no exigible posterior al ultimo exigible. 
	 */
	public SaldoReciboSqlFilter(final Long idOper, final Integer desplazamiento){
		this.idOper = idOper;
		this.desplazamiento = desplazamiento;
	}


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
		stringSqlQuery.append(" ,a.insoluto AS insoluto ");
		stringSqlQuery.append(" ,(a.amortizacion + a.extra) - nvl(riaven.capital_cobrado,0) AS restante_capital ");
		stringSqlQuery.append(" ,a.interes - nvl(riaven.interes_cobrado,0) AS restante_interes ");
		stringSqlQuery.append(" ,a.iva - nvl(riaven.iva_cobrado,0) AS restante_iva ");
		//Parte Comisión e IVA Comisión (COVID) INICIO
		stringSqlQuery.append(" ,nvl(COMI.comision_deuda,0)  AS comision_interes ");
		stringSqlQuery.append(" ,nvl(COMI.comision_iva_deuda,0)  AS comision_iva ");
		//Parte Comisión e IVA Comisión (COVID) FIN
		//stringSqlQuery.append(" ,null  AS comision_interes ");
		//stringSqlQuery.append(" ,null  AS comision_iva ");		
		  stringSqlQuery.append("   ,(select sum(SALDO.comision_deuda) insoluto_comision  ");
		  stringSqlQuery.append("       FROM  ( select aa.comision - nvl(RIO.comision, 0) comision_deuda, oo.id_oper, aa.recibo  ");
		  stringSqlQuery.append("               from operaciones oo  ");
		  stringSqlQuery.append("               inner join  fmatf_t_bit_comision_interes aa  on oo.id_oper = aa.id_oper   ");
		  stringSqlQuery.append("               left join (select bb.recibo,   bb.id_oper,  nvl(sum(bb.comision), 0) comision  ");
		  stringSqlQuery.append("                          from fmatf_t_saldo_comision_interes bb   ");
		  stringSqlQuery.append("                          group by   bb.recibo,   bb.id_oper  ) RIO  on aa.id_oper = RIO.id_oper   and aa.recibo = RIO.recibo  ");
		  stringSqlQuery.append("        ) SALDO   WHERE SALDO.id_oper = a.id_oper AND  SALDO.RECIBO >= a.numero_recibo  group by id_oper ) as insoluto_comision  ");
		  stringSqlQuery.append("    ,(select sum(SALDO.comision_iva_deuda) insoluto_iva_com  ");
		  stringSqlQuery.append("       FROM  ( select aa.iva_comision - nvl(RIO.iva_comision, 0) comision_iva_deuda, oo.id_oper, aa.recibo  ");
		  stringSqlQuery.append("               from operaciones oo  ");
		  stringSqlQuery.append("               inner join  fmatf_t_bit_comision_interes aa  on oo.id_oper = aa.id_oper   ");
		  stringSqlQuery.append("               left join (select bb.recibo,   bb.id_oper, nvl(sum(bb.iva_comision), 0) iva_comision   ");
		  stringSqlQuery.append("                          from fmatf_t_saldo_comision_interes bb   ");
		  stringSqlQuery.append("                          group by bb.recibo,   bb.id_oper) RIO  on aa.id_oper = RIO.id_oper   and aa.recibo = RIO.recibo  ");
		  stringSqlQuery.append("        ) SALDO   WHERE SALDO.id_oper = a.id_oper AND  SALDO.RECIBO >= a.numero_recibo  group by id_oper ) as insoluto_IVA_COM  ");


	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("FROM amortizaciones a ");
		stringSqlQuery.append("INNER JOIN operaciones op ON op.id_oper = a.id_oper ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON po.id_pros_oper = op.id_pros_oper ");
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
		stringSqlQuery.append("        WHERE a.interes > 0 ");
		//stringSqlQuery.append(" 	   and  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) ");
		stringSqlQuery.append("        GROUP BY a.id_oper, a.numero_recibo ");
		stringSqlQuery.append(") riaven ON riaven.id_oper = a.id_oper and riaven.numero_recibo = a.numero_recibo ");

		//Parte Comisión e IVA Comisión (COVID) INICIO
		stringSqlQuery.append("left join (select aa.comision - nvl(RIO.comision, 0) comision_deuda, ");
		stringSqlQuery.append("        aa.iva_comision - nvl(RIO.iva_comision, 0) comision_iva_deuda, ");
		stringSqlQuery.append("        oo.id_oper, ");
		stringSqlQuery.append("        aa.id_pros_oper, ");
		stringSqlQuery.append("       oo.id_estatus_cartera, ");
		stringSqlQuery.append("       aa.recibo, ");
//		stringSqlQuery.append("        RIO.id_det_cobro, ");
		stringSqlQuery.append("        oo.id_tipo_cartera ");
		stringSqlQuery.append("    from fmatf_t_bit_comision_interes aa ");
		stringSqlQuery.append("  inner join operaciones oo ");
		stringSqlQuery.append("    on aa.id_oper = oo.id_oper ");
		stringSqlQuery.append("  left join (select bb.id_pros_oper, ");
		stringSqlQuery.append("                    bb.recibo, ");
		stringSqlQuery.append("                   bb.id_oper, ");
//		stringSqlQuery.append("                     bb.id_det_cobro, ");
		stringSqlQuery.append("                     nvl(sum(bb.comision), 0) comision, ");
		stringSqlQuery.append("                    nvl(sum(bb.iva_comision), 0) iva_comision ");
		stringSqlQuery.append("               from fmatf_t_saldo_comision_interes bb ");
		stringSqlQuery.append("              group by bb.id_pros_oper, ");
		stringSqlQuery.append("                       bb.recibo, ");
//		stringSqlQuery.append("                       bb.id_oper, ");
//		stringSqlQuery.append("                       bb.id_det_cobro) RIO ");
		stringSqlQuery.append("                       bb.id_oper) RIO ");
		
		stringSqlQuery.append("     on aa.id_pros_oper = RIO.id_pros_oper ");
		stringSqlQuery.append("    and aa.recibo = RIO.recibo ");
		stringSqlQuery.append(" ) COMI ");
		stringSqlQuery.append("on a.id_oper = COMI.id_oper and  a.numero_recibo = COMI.recibo ");
		//Parte Comisión e IVA Comisión (COVID) FIN
		
		
		stringSqlQuery.append("LEFT OUTER JOIN vw_fecha_periodo_conta vf2 ON vf2.abierto = :estatusPeriodo ");
		stringSqlQuery.append("WHERE a.fecha_fin = ADD_MONTHS(vf2.Fecha_fin,:desplazamiento) ");
				
				
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idOper != null){
			stringSqlQuery.append("and a.id_oper = :idOper ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {

		query.setParameter("estatusPeriodo", SiafaConstantes.ACTIVO);
		
		if(idOper != null){
			query.setParameter("idOper", idOper);
		}
		if(desplazamiento != null){
			query.setParameter("desplazamiento", desplazamiento);
		} else {
			query.setParameter("desplazamiento", 0);	
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSaldoRecibo.class);

	}
	
}
