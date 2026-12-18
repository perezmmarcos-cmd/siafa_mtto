package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
/**
 * 
 * 
 * @author jbernal
 */
public class OperVencidasEstatusVigenteSqlFilter extends SqlFilter {

	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		//--Consulta las solicitudes con estatus Vigente cuando su RIA tiene 4 meses de impagado 
		stringSqlQuery.append("SELECT ");
		stringSqlQuery.append("po.ID_PROS_OPER ");
		stringSqlQuery.append(",po.RFC ");
		stringSqlQuery.append(",po.FECHA_ENTRADA ");
		stringSqlQuery.append(",po.CVE_STATUS ");
		stringSqlQuery.append(",po.ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append(",po.id_tipo_poliza ");
		stringSqlQuery.append(",po.cve_status_formatopago ");
		stringSqlQuery.append(",po.fecha_formatopago ");
		stringSqlQuery.append(",po.id_Tipo_Broker ");
		stringSqlQuery.append(",po.nombre_aseguradora ");
		stringSqlQuery.append(",po.NOMBRE_PAQUETE ");
		stringSqlQuery.append(",po.url_Emision_Poliza_Auto ");
		stringSqlQuery.append(",po.url_Emision_Poliza_Vida ");
		stringSqlQuery.append(",po.fecha_tesoreria ");
		stringSqlQuery.append(",po.id_tipo_financiamiento ");
		stringSqlQuery.append(",po.seguro_gratis ");
		stringSqlQuery.append(",po.derecho_poliza ");
		
}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("FROM operaciones op ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON po.id_pros_oper = op.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("INNER JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("            a.id_oper, ");
		stringSqlQuery.append("            MONTHS_BETWEEN(TRUNC(MIN(vf.Fecha_fin)),MIN(a.fecha_fin)) meses_atraso_ria, ");
		stringSqlQuery.append("            MIN(a.numero_recibo) RIA , ");
		stringSqlQuery.append("            MAX(NVL(cobros_a.cobro_amort_capital,0)) capital_cobrado_en_RIA , ");
		stringSqlQuery.append("            MAX(NVL(cobros_a.cobro_amort_iva,0)) iva_cobrado_en_RIA , ");
		stringSqlQuery.append("            MAX(NVL(cobros_a.cobro_amort_interes,0)) interes_cobrado_en_RIA , ");
		stringSqlQuery.append("            MIN(vf.Fecha_fin) ");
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
		stringSqlQuery.append("        ) cobros_a ON cobros_a.id_oper = a.id_oper AND cobros_a.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("        LEFT OUTER JOIN vw_fecha_periodo_conta vf ON vf.abierto = :estatusPeriodo ");
		//Parte Comisión e IVA Comisión (No COVID) INICIO
		stringSqlQuery.append("            left join (select oo.id_oper, ");
		stringSqlQuery.append("                               nvl(aa.comision,0) comision, ");
		stringSqlQuery.append("                               nvl(RIO.comision, 0) comision_pagada, ");
		  stringSqlQuery.append("                               nvl(aa.iva_comision,0) iva_comision, ");
		  stringSqlQuery.append("                               nvl(RIO.iva_comision, 0) comision_iva_pagada, ");
		  stringSqlQuery.append("                               aa.recibo ");
		  stringSqlQuery.append("                          from operaciones oo ");
		  stringSqlQuery.append("                          LEFT join fmatf_t_bit_comision_interes aa on oo.id_oper =aa.id_oper  ");
		  stringSqlQuery.append("                          left join (select bb.id_pros_oper, ");
		  stringSqlQuery.append("                                           bb.recibo, ");
		  stringSqlQuery.append("                                           bb.id_oper, ");
//		  stringSqlQuery.append("                                           bb.id_det_cobro, ");
		  stringSqlQuery.append("                                           nvl(sum(bb.comision), 0) comision, ");
		  stringSqlQuery.append("                                           nvl(sum(bb.iva_comision), 0) iva_comision ");
		  stringSqlQuery.append("                                      from fmatf_t_saldo_comision_interes bb ");
		  stringSqlQuery.append("                                     group by bb.id_pros_oper, ");
		  stringSqlQuery.append("                                              bb.recibo, ");
		  stringSqlQuery.append("                                              bb.id_oper ");
//		  stringSqlQuery.append("                                              bb.id_det_cobro) RIO on aa.id_pros_oper = RIO.id_pros_oper ");
		  stringSqlQuery.append("                                              ) RIO on aa.id_pros_oper = RIO.id_pros_oper ");
		  stringSqlQuery.append("                                                                   and aa.recibo = RIO.recibo ");
		  stringSqlQuery.append("                        ) COMI on a.id_oper = COMI.id_oper and  a.numero_recibo = COMI.recibo "); 

		stringSqlQuery.append("        WHERE ROUND(NVL(cobros_a.importe,0) +NVL(COMI.comision_pagada,0)+NVL(COMI.comision_iva_pagada,0),2) < "
				+ "ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)+NVL(COMI.comision,0) +NVL(COMI.iva_comision,0),2) "); 
		//Parte Comisión e IVA Comisión (No COVID) FIN
		
		/*stringSqlQuery.append("        WHERE ROUND(NVL(cobros_a.importe,0),2) < "
				+ "ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)");*/		
		
		stringSqlQuery.append("		   and a.interes > 0 ");
		stringSqlQuery.append("        GROUP BY a.id_oper ");
		stringSqlQuery.append("        HAVING TRUNC(MIN(vf.Fecha_fin)) - MIN(a.fecha_fin) >= :mesesAtraso ");
		stringSqlQuery.append("    ) riaven ON riaven.id_oper = op.id_oper ");
		stringSqlQuery.append("LEFT OUTER JOIN vw_fecha_periodo_conta vf2 ON vf2.abierto = :estatusPeriodo ");
		stringSqlQuery.append("left join FMATF_T_CONTINGENCIA_DETALLE cd on op.id_oper = cd.id_oper ");
		stringSqlQuery.append("WHERE op.id_estatus_cartera = :estatusCartera and cd.id_oper is null ");
		
		//Parte Comisión e IVA Comisión (COVID) INICIO
		stringSqlQuery.append("UNION ALL ");
		
		stringSqlQuery.append("SELECT ");
		stringSqlQuery.append("po.ID_PROS_OPER ");
		stringSqlQuery.append(",po.RFC ");
		stringSqlQuery.append(",po.FECHA_ENTRADA ");
		stringSqlQuery.append(",po.CVE_STATUS ");
		stringSqlQuery.append(",po.ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append(",po.id_tipo_poliza ");
		stringSqlQuery.append(",po.cve_status_formatopago ");
		stringSqlQuery.append(",po.fecha_formatopago ");
		stringSqlQuery.append(",po.id_Tipo_Broker ");
		stringSqlQuery.append(",po.nombre_aseguradora ");
		stringSqlQuery.append(",po.NOMBRE_PAQUETE ");
		stringSqlQuery.append(",po.url_Emision_Poliza_Auto ");
		stringSqlQuery.append(",po.url_Emision_Poliza_Vida ");
		stringSqlQuery.append(",po.fecha_tesoreria ");
		stringSqlQuery.append(",po.id_tipo_financiamiento ");
		stringSqlQuery.append(",po.seguro_gratis ");
		stringSqlQuery.append(",po.derecho_poliza ");		
		
		stringSqlQuery.append("FROM operaciones op ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON po.id_pros_oper = op.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("INNER JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("            a.id_oper, ");
		stringSqlQuery.append("            MONTHS_BETWEEN(TRUNC(MIN(vf.Fecha_fin)),MIN(a.fecha_fin)) meses_atraso_ria, ");
		stringSqlQuery.append("            MIN(a.numero_recibo) RIA , ");
		stringSqlQuery.append("            MAX(NVL(cobros_a.cobro_amort_capital,0)) capital_cobrado_en_RIA , ");
		stringSqlQuery.append("            MAX(NVL(cobros_a.cobro_amort_iva,0)) iva_cobrado_en_RIA , ");
		stringSqlQuery.append("            MAX(NVL(cobros_a.cobro_amort_interes,0)) interes_cobrado_en_RIA , ");
		stringSqlQuery.append("            MIN(vf.Fecha_fin) ");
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
		stringSqlQuery.append("        ) cobros_a ON cobros_a.id_oper = a.id_oper AND cobros_a.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("        LEFT OUTER JOIN vw_fecha_periodo_conta vf ON vf.abierto = :estatusPeriodo ");
		stringSqlQuery.append("            left join (select oo.id_oper, ");
		stringSqlQuery.append("                               nvl(aa.comision,0) comision, ");
		stringSqlQuery.append("                               nvl(sum(RIO.comision), 0) comision_pagada, ");
		  stringSqlQuery.append("                               nvl(aa.iva_comision,0) iva_comision, ");
		  stringSqlQuery.append("                               nvl(sum(RIO.iva_comision), 0) comision_iva_pagada, ");
		  stringSqlQuery.append("                               aa.recibo ");
		  stringSqlQuery.append("                          from operaciones oo ");
		  stringSqlQuery.append("                          LEFT join fmatf_t_bit_comision_interes aa on oo.id_oper =aa.id_oper  ");
		  stringSqlQuery.append("                          left join (select bb.id_pros_oper, ");
		  stringSqlQuery.append("                                           bb.recibo, ");
		  stringSqlQuery.append("                                           bb.id_oper, ");
//		  stringSqlQuery.append("                                           bb.id_det_cobro, ");
		  stringSqlQuery.append("                                           nvl(sum(bb.comision), 0) comision, ");
		  stringSqlQuery.append("                                           nvl(sum(bb.iva_comision), 0) iva_comision ");
		  stringSqlQuery.append("                                      from fmatf_t_saldo_comision_interes bb ");
		  stringSqlQuery.append("                                     group by bb.id_pros_oper, ");
		  stringSqlQuery.append("                                              bb.recibo, ");
		  stringSqlQuery.append("                                              bb.id_oper ");
		  stringSqlQuery.append("                                              ) RIO on aa.id_pros_oper = RIO.id_pros_oper ");
//		  stringSqlQuery.append("                                              bb.id_det_cobro) RIO on aa.id_pros_oper = RIO.id_pros_oper ");
		  stringSqlQuery.append("                                                                   and aa.recibo = RIO.recibo ");
		  stringSqlQuery.append("                        group by oo.id_oper, ");
		  stringSqlQuery.append("                        nvl(aa.comision,0), ");		  
		  stringSqlQuery.append("                        nvl(aa.iva_comision,0), ");
		  stringSqlQuery.append("                        aa.recibo ");		  
		  stringSqlQuery.append("                        ) COMI on a.id_oper = COMI.id_oper and  a.numero_recibo = COMI.recibo ");

		stringSqlQuery.append("        WHERE ROUND(NVL(cobros_a.importe,0) +NVL(COMI.comision_pagada,0)+NVL(COMI.comision_iva_pagada,0),2) < "
				+ "ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)+NVL(COMI.comision,0) +NVL(COMI.iva_comision,0),2)");
		stringSqlQuery.append("		   and a.interes > 0 ");
		stringSqlQuery.append("        GROUP BY a.id_oper ");
		stringSqlQuery.append("        HAVING TRUNC(MIN(vf.Fecha_fin)) - MIN(a.fecha_fin) >= :mesesAtraso ");
		stringSqlQuery.append("    ) riaven ON riaven.id_oper = op.id_oper ");
		stringSqlQuery.append("LEFT OUTER JOIN vw_fecha_periodo_conta vf2 ON vf2.abierto = :estatusPeriodo ");
		stringSqlQuery.append("left join FMATF_T_CONTINGENCIA_DETALLE cd on op.id_oper = cd.id_oper ");
		stringSqlQuery.append("WHERE op.id_estatus_cartera = :estatusCartera and cd.id_oper is not null ");
		//stringSqlQuery.append("and (riaven.meses_atraso_ria - cd.meses) >= 3 ");
		
		//Parte Comisión e IVA Comisión (COVID) FIN
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("mesesAtraso", ConstantesContable.DIAS_ATRASO_PARA_CARTERA_VENCIDA);
		query.setParameter("estatusPeriodo", SiafaConstantes.ACTIVO);
		query.setParameter("estatusCartera", EstatusCartera.VIGENTE.getId());
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ProspectoOperaciones.class);

	}
}
