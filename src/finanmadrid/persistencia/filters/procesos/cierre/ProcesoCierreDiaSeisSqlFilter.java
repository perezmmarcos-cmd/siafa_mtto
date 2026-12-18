package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlProcesoCierreDiaSeis;

/**
 * Regresa los recibos exigibles mas recientes de los contratos vigentes
 * 
 * 
 * @author jobernal
 *
 * @author amarroquin
 * @version 20141014 - Se corrige defecto: ya no extraera recibos pagados por anticipado y entregas a capital 
 */
public class ProcesoCierreDiaSeisSqlFilter extends SqlFilter {

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("        SELECT a.id_oper, a.numero_recibo, po.id_pros_oper, a.fecha_fin, po.cve_status, 0 meses_atraso_ria  ");
		stringSqlQuery.append("        , sum(a.insoluto) insoluto ");
		stringSqlQuery.append("        , sum(case when a.id_accesorio in (1,2,3) then round(a.capital + a.extraordinario - NVL(cobros_a.cobro_amort_capital,0),2) else 0 end) restante_capital  ");
		stringSqlQuery.append("        , sum(round(a.interes - NVL(cobros_a.cobro_amort_interes,0),2)) restante_interes  ");
		stringSqlQuery.append("        , sum(round(a.iva - NVL(cobros_a.cobro_amort_iva,0),2)) restante_iva 	 ");
		stringSqlQuery.append("	        , max(nvl(COMISIONES_CARENCIA.comision,0) - nvl(COMISIONES_CARENCIA.comision_pagada,0)) COMISION_INTERES	");
		stringSqlQuery.append("	        , max(nvl(COMISIONES_CARENCIA.iva_comision,0) - nvl(COMISIONES_CARENCIA.comision_iva_pagada,0)) comision_iva	");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("        FROM fmatf_T_amortizaciones_detalle a   ");
		stringSqlQuery.append("        INNER JOIN operaciones op ON op.id_oper = a.id_oper and op.id_estatus_cartera = :estatusCartera  ");
		stringSqlQuery.append("        INNER JOIN prospecto_operaciones po ON po.id_pros_oper = op.id_pros_oper and po.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("        LEFT JOIN (   ");
		stringSqlQuery.append("              SELECT ca.id_oper, ca.numero_recibo, ca.id_accesorio ");
		stringSqlQuery.append("              ,SUM(NVL(ca.capital,0)) cobro_amort_capital   ");
		stringSqlQuery.append("              ,SUM(NVL(ca.iva,0)) cobro_amort_iva   ");
		stringSqlQuery.append("              ,SUM(NVL(ca.interes,0)) cobro_amort_interes   ");
		stringSqlQuery.append("              ,SUM(NVL(ca.capital,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("              FROM FMATF_T_COBRO_AMORTIZA_DETALLE ca ");
		stringSqlQuery.append("              INNER JOIN operaciones op ON op.id_oper = ca.id_oper and op.id_estatus_cartera = :estatusCartera  ");
		stringSqlQuery.append("              INNER JOIN prospecto_operaciones po ON po.id_pros_oper = op.id_pros_oper and po.cve_status in (:carteraViva)        ");
		stringSqlQuery.append("              GROUP BY ca.id_oper, ca.numero_recibo, ca.id_accesorio   ");
		stringSqlQuery.append("        ) cobros_a ON cobros_a.id_oper = a.id_oper AND cobros_a.numero_recibo = a.numero_recibo and  cobros_a.id_accesorio = a.id_accesorio ");
		stringSqlQuery.append("        LEFT OUTER JOIN vw_fecha_periodo_conta vf ON vf.abierto = 'S'  ");
		
		stringSqlQuery.append("	        left join (select oo.id_oper,	");
		stringSqlQuery.append("	                              nvl(bci.comision,0) comision,	");
		stringSqlQuery.append("	                              nvl(cobro_comision.comision, 0) comision_pagada,	");
		stringSqlQuery.append("	                              nvl(bci.iva_comision,0) iva_comision,	");
		stringSqlQuery.append("	                              nvl(cobro_comision.iva_comision, 0) comision_iva_pagada,	");
		stringSqlQuery.append("	                              nvl(bci.recibo,0) recibo	");
		stringSqlQuery.append("	                         from operaciones oo	");
		stringSqlQuery.append("	                         LEFT join fmatf_t_bit_comision_interes bci on oo.id_oper =bci.id_oper 	");
		stringSqlQuery.append("	                         left join (select 	");
		stringSqlQuery.append("	                                          scin.recibo,	");
		stringSqlQuery.append("	                                          scin.id_oper,	");

		stringSqlQuery.append("	                                          nvl(sum(scin.comision), 0) comision,	");
		stringSqlQuery.append("	                                          nvl(sum(scin.iva_comision), 0) iva_comision	");
		stringSqlQuery.append("	                                     from fmatf_t_saldo_comision_interes scin	");
		stringSqlQuery.append("	                                    group by scin.id_pros_oper,	");
		stringSqlQuery.append("	                                             scin.recibo,	");
		stringSqlQuery.append("	                                             scin.id_oper	");
		stringSqlQuery.append("	                                             ) cobro_comision on bci.id_oper = cobro_comision.id_oper	");
		stringSqlQuery.append("	                                                                  and bci.recibo = cobro_comision.recibo	");
		stringSqlQuery.append("	                       ) COMISIONES_CARENCIA on a.id_oper = COMISIONES_CARENCIA.id_oper and  a.numero_recibo = COMISIONES_CARENCIA.recibo	");
		stringSqlQuery.append("	        WHERE ROUND((NVL(a.capital,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extraordinario,0) +nvl(COMISIONES_CARENCIA.comision,0) + nvl(COMISIONES_CARENCIA.iva_comision,0))	");
		stringSqlQuery.append("	                                        - NVL(cobros_a.importe,0)+nvl(COMISIONES_CARENCIA.comision_pagada,0)+nvl(COMISIONES_CARENCIA.comision_iva_pagada,0),2) >= 0.01	");

//		stringSqlQuery.append("        WHERE ROUND((NVL(a.capital,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extraordinario,0)) - NVL(cobros_a.importe,0),2) >= 0.01 ");
		stringSqlQuery.append("        and ROUND(a.interes,2) > 0  ");
		stringSqlQuery.append("        AND a.fecha_fin = add_months(vf.Fecha_fin,-1) ");
		stringSqlQuery.append("        group by a.id_oper, a.numero_recibo, po.id_pros_oper, a.fecha_fin, po.cve_status ");
		
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("estatusCartera", EstatusCartera.VIGENTE.getId());
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlProcesoCierreDiaSeis.class);

	}
	
}
