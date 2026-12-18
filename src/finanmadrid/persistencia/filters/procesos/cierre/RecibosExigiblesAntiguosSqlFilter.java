package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSaldoRecibo;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosExigiblesAntiguosSqlFilter extends SqlFilter {

	private Long idOper;
	
	public RecibosExigiblesAntiguosSqlFilter(final Long idOper){
		this.idOper = idOper;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		//-- Primeros 3 recibos impagados cuando el RIA tiene  4 meses de impagado
		stringSqlQuery.append("SELECT ");
		stringSqlQuery.append("    a.id_oper , ");
		stringSqlQuery.append("    a.numero_recibo , ");
		stringSqlQuery.append("    po.id_pros_oper , ");
		stringSqlQuery.append("    a.fecha_fin , ");
		stringSqlQuery.append("    po.cve_status , ");
		stringSqlQuery.append("    riaven.meses_atraso , ");
		stringSqlQuery.append("    a.insoluto , ");
		stringSqlQuery.append("    CASE ");
		stringSqlQuery.append("        WHEN a.numero_recibo != riaven.RIA ");
		stringSqlQuery.append("        THEN a.amortizacion  + a.extra");
		stringSqlQuery.append("        ELSE a.amortizacion + a.extra - riaven.capital_cobrado_en_RIA ");
		stringSqlQuery.append("    END AS restante_capital , ");
		stringSqlQuery.append("    CASE ");
		stringSqlQuery.append("        WHEN a.numero_recibo != riaven.RIA ");
		stringSqlQuery.append("        THEN a.interes ");
		stringSqlQuery.append("        ELSE a.interes - riaven.interes_cobrado_en_RIA ");
		stringSqlQuery.append("    END AS restante_interes , ");
		stringSqlQuery.append("    CASE ");
		stringSqlQuery.append("        WHEN a.numero_recibo != riaven.RIA ");
		stringSqlQuery.append("        THEN a.iva ");
		stringSqlQuery.append("        ELSE a.iva - riaven.iva_cobrado_en_RIA ");
		stringSqlQuery.append("    END AS restante_iva, ");
		  
		//Parte sión e IVA Comisión (COVID) INICIO
		  stringSqlQuery.append("	      nvl(CASE 	");
		  stringSqlQuery.append("	        WHEN aa.recibo != riaven.RIA 	");
		  stringSqlQuery.append("	        THEN aa.comision 	");
		  stringSqlQuery.append("	        ELSE aa.comision - riaven.comision_cobrada_en_RIA 	");
		  stringSqlQuery.append("	      END,0) AS comision_interes ,	");
		  stringSqlQuery.append("	      nvl(CASE 	");
		  stringSqlQuery.append("	        WHEN aa.recibo != riaven.RIA 	");
		  stringSqlQuery.append("	        THEN aa.iva_comision 	");
		  stringSqlQuery.append("	        ELSE aa.iva_comision - riaven.iva_comision_cobrada_en_RIA 	");
		  stringSqlQuery.append("	      END,0) AS comision_iva,	");
		//Parte Comisión e IVA Comisión (COVID) FIN
		
		//stringSqlQuery.append("    null AS comision_interes , ");	
		//stringSqlQuery.append("    null AS comision_iva ");	
		stringSqlQuery.append("    null AS insoluto_comision , ");	
		stringSqlQuery.append("    null AS insoluto_IVA_COM ");	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("FROM amortizaciones a ");
		stringSqlQuery.append("INNER JOIN operaciones op ON op.id_oper = a.id_oper and op.id_oper = :idOper ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON po.id_pros_oper = op.id_pros_oper and po.cve_status in (:carteraViva) ");
		//Relación id_oper y numero_recibo covid con amortizaciones
		stringSqlQuery.append("LEFT join fmatf_t_bit_comision_interes aa on a.id_oper = aa.id_oper and a.numero_recibo = aa.recibo ");
		stringSqlQuery.append("INNER JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("            a.id_oper ");
		stringSqlQuery.append("            ,MONTHS_BETWEEN(TRUNC(MIN(vf.Fecha_fin)),MIN(a.fecha_fin)) meses_atraso ");
		stringSqlQuery.append("            ,MIN(a.numero_recibo) RIA ");
		stringSqlQuery.append("            ,MAX(NVL(cobros_a.cobro_amort_capital,0)) capital_cobrado_en_RIA ");
		stringSqlQuery.append("            ,MAX(NVL(cobros_a.cobro_amort_iva,0)) iva_cobrado_en_RIA ");
		stringSqlQuery.append("            ,MAX(NVL(cobros_a.cobro_amort_interes,0)) interes_cobrado_en_RIA ");
		//Parte Comisión e IVA Comisión (COVID) INICIO
		stringSqlQuery.append("            ,max(NVL(COMI.comision_pagada,0)) comision_cobrada_en_RIA ");
		stringSqlQuery.append("            ,max(NVL(COMI.comision_iva_pagada,0)) iva_comision_cobrada_en_RIA ");
		//Parte Comisión e IVA Comisión  (COVID) FIN
		stringSqlQuery.append("            ,MIN(vf.Fecha_fin) ");
		stringSqlQuery.append("        FROM amortizaciones a ");
		stringSqlQuery.append("        LEFT OUTER JOIN ( ");
		stringSqlQuery.append("                SELECT ");
		stringSqlQuery.append("                    ca.id_oper ");
		stringSqlQuery.append("                    ,ca.numero_recibo ");
		stringSqlQuery.append("                    ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");
		stringSqlQuery.append("                    ,SUM(NVL(ca.iva,0)) cobro_amort_iva ");
		stringSqlQuery.append("                    ,SUM(NVL(ca.interes,0)) cobro_amort_interes ");
		stringSqlQuery.append("                    ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");
		stringSqlQuery.append("                FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                GROUP BY ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("        ) cobros_a ON cobros_a.id_oper = a.id_oper AND cobros_a.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("        LEFT OUTER JOIN vw_fecha_periodo_conta vf ON vf.abierto = :estatusPeriodo ");
		
		//Parte Comisión e IVA Comisión (COVID) INICIO
		  stringSqlQuery.append("	left join (select oo.id_oper,	");
		  stringSqlQuery.append("	                              nvl(aa.comision,0) comision,	");
		  stringSqlQuery.append("	                              nvl(RIO.comision, 0) comision_pagada,	");
		  stringSqlQuery.append("	                              nvl(aa.iva_comision,0) iva_comision,	");
		  stringSqlQuery.append("	                              nvl(RIO.iva_comision, 0) comision_iva_pagada,	");
		  stringSqlQuery.append("	                              nvl(aa.recibo,0) recibo	");
		  stringSqlQuery.append("	                         from operaciones oo	");
		  stringSqlQuery.append("	                         LEFT join fmatf_t_bit_comision_interes aa on oo.id_oper =aa.id_oper 	");
		  stringSqlQuery.append("	                         left join (select bb.id_pros_oper,	");
		  stringSqlQuery.append("	                                          bb.recibo,	");
		  stringSqlQuery.append("	                                          bb.id_oper,	");
//		  stringSqlQuery.append("	                                          bb.id_det_cobro,	");
		  stringSqlQuery.append("	                                          nvl(sum(bb.comision), 0) comision,	");
		  stringSqlQuery.append("	                                          nvl(sum(bb.iva_comision), 0) iva_comision	");
		  stringSqlQuery.append("	                                     from fmatf_t_saldo_comision_interes bb	");
		  stringSqlQuery.append("	                                    group by bb.id_pros_oper,	");
		  stringSqlQuery.append("	                                             bb.recibo,	");
		  stringSqlQuery.append("	                                             bb.id_oper) RIO on aa.id_pros_oper = RIO.id_pros_oper	");
//		  stringSqlQuery.append("	                                             bb.id_oper,	");
//		  stringSqlQuery.append("	                                             bb.id_det_cobro) RIO on aa.id_pros_oper = RIO.id_pros_oper	");
		  stringSqlQuery.append("	                                                                  and aa.recibo = RIO.recibo	");
		  stringSqlQuery.append("	                       ) COMI on a.id_oper = COMI.id_oper and  a.numero_recibo = COMI.recibo	");
		  stringSqlQuery.append("	                    WHERE ROUND(NVL(cobros_a.importe,0)+NVL(COMI.comision_pagada,0)+NVL(COMI.comision_iva_pagada,0),2) < 	");
		  stringSqlQuery.append("	                    ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)+NVL(COMI.comision,0) +NVL(COMI.iva_comision,0),2) 	");
		//Parte Comisión e IVA Comisión (COVID) FIN
		
		//stringSqlQuery.append("        WHERE ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) ");
		
		stringSqlQuery.append(" 	   and a.interes > 0 ");
		stringSqlQuery.append("        GROUP BY a.id_oper ");
		//stringSqlQuery.append("        HAVING MONTHS_BETWEEN(TRUNC(MIN(vf.Fecha_fin)),MIN(a.fecha_fin)) >= :mesesAtraso ");
		stringSqlQuery.append("    ) riaven ON riaven.id_oper = a.id_oper ");
		stringSqlQuery.append("LEFT OUTER JOIN vw_fecha_periodo_conta vf2 ON vf2.abierto = :estatusPeriodo ");
		stringSqlQuery.append("WHERE ( a.numero_recibo >= riaven.ria AND a.fecha_fin < ADD_MONTHS(vf2.Fecha_inicio,0) )");
		stringSqlQuery.append("and op.id_estatus_cartera = :estatusCartera ");
		
	
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
//		query.setParameter("mesesAtraso", ConstantesContable.MESES_ATRASO_PARA_CARTERA_VENCIDA);
		query.setParameter("estatusPeriodo", SiafaConstantes.ACTIVO);
		query.setParameter("estatusCartera", EstatusCartera.VIGENTE.getId());
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		query.setParameter("idOper", idOper);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSaldoRecibo.class);

	}
	
}
