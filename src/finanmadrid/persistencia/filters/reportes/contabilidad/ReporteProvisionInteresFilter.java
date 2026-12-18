package finanmadrid.persistencia.filters.reportes.contabilidad;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptProvisionIntereses;

/**
 * 
 * @author jesugonz
 *
 */
public class ReporteProvisionInteresFilter  extends SqlFilter{
	
	private  String fecha_contable;	
	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
	
	/**
	 * 
	 * @param periodo
	 */
	public ReporteProvisionInteresFilter(String fecha_contable, Long[] id_propietario, Long[] carterasCIBanco){
		super();
		this.fecha_contable=fecha_contable;	
		this.idPropietariosArray = id_propietario;
		this.carterasCIBanco = carterasCIBanco;
	}



	protected void addProjection(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append("SELECT ");
		stringSqlQuery.append("    o.numero_contrato, ");
		stringSqlQuery.append("    propietario.descripcion AS cartera , ");
		stringSqlQuery.append("    NVL(pim.numero_recibo,0) numero_recibo, ");
		stringSqlQuery.append("    ia.interes_amortiza, ");
		stringSqlQuery.append("    sci.interes_acumulado, ");
		stringSqlQuery.append("    ia.iva_amortiza, ");
		stringSqlQuery.append("    sci.iva_acumulado, ");
		stringSqlQuery.append("    pim.interes_rpt, ");
		stringSqlQuery.append("    pim.iva_rpt, ");
		stringSqlQuery.append("    ci.cobro_interes, ");
		stringSqlQuery.append("    ci.cobro_iva, ");
		stringSqlQuery.append("    so.descripcion ");
		
	
	}

	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("FROM operaciones o ");
		stringSqlQuery.append("INNER JOIN fmatf_t_cat_propietario propietario ON o.id_propietario = propietario.id_propietario ");
		stringSqlQuery.append("LEFT JOIN ( ");
		stringSqlQuery.append("        SELECT ");
		stringSqlQuery.append("            ac.id_oper, ");
		stringSqlQuery.append("            ac.numero_recibo, ");
		stringSqlQuery.append("            SUM( ");
		stringSqlQuery.append("                CASE ");
		stringSqlQuery.append("                    WHEN ac.id_cuenta = 51400000 ");
		stringSqlQuery.append("                    THEN ");
		stringSqlQuery.append("                        CASE ");
		stringSqlQuery.append("                            WHEN ac.naturaleza = 'D' ");
		stringSqlQuery.append("                            THEN ac.importe ");
		stringSqlQuery.append("                            ELSE -ac.importe ");
		stringSqlQuery.append("                        END ");
		stringSqlQuery.append("                    ELSE 0 ");
		stringSqlQuery.append("                END) interes_rpt, ");
		stringSqlQuery.append("            SUM( ");
		stringSqlQuery.append("                CASE ");
		stringSqlQuery.append("                    WHEN ac.id_cuenta = 24030804 ");
		stringSqlQuery.append("                    THEN ");
		stringSqlQuery.append("                        CASE ");
		stringSqlQuery.append("                            WHEN ac.naturaleza = 'D' ");
		stringSqlQuery.append("                            THEN ac.importe ");
		stringSqlQuery.append("                            ELSE -ac.importe ");
		stringSqlQuery.append("                        END ");
		stringSqlQuery.append("                    ELSE 0 ");
		stringSqlQuery.append("                END) iva_rpt ");
		stringSqlQuery.append("        FROM asientos_contables ac ");
		stringSqlQuery.append("        INNER JOIN contabilidad c ON ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("        WHERE TO_CHAR(c.fecha_contable, 'rrrrmm') = :fecha_contable ");
		stringSqlQuery.append("        AND ac.id_transaccion IN (107,108,109,110) ");
		stringSqlQuery.append("        GROUP BY ac.id_oper, ac.numero_recibo ");
		stringSqlQuery.append("    ) pim ON o.id_oper = pim.id_oper ");
		stringSqlQuery.append("LEFT JOIN ( ");
		stringSqlQuery.append("        SELECT ac.id_oper, ac.numero_recibo, ");
		stringSqlQuery.append("            SUM( ");
		stringSqlQuery.append("                CASE ");
		stringSqlQuery.append("                    WHEN ac.id_transaccion IN (550,210,212,220) ");
		stringSqlQuery.append("                    AND ac.id_cuenta IN (13190500,13190800,13720100,13720200) ");
		stringSqlQuery.append("                    THEN ");
		stringSqlQuery.append("                        CASE ");
		stringSqlQuery.append("                            WHEN ac.naturaleza = 'D' ");
		stringSqlQuery.append("                            THEN ac.importe ");
		stringSqlQuery.append("                            ELSE -ac.importe ");
		stringSqlQuery.append("                        END ");
		stringSqlQuery.append("                    ELSE 0 ");
		stringSqlQuery.append("                END) cobro_interes, ");
		stringSqlQuery.append("            SUM( ");
		stringSqlQuery.append("                CASE ");
		stringSqlQuery.append("                    WHEN ac.id_transaccion IN (550,210,212,220) ");
		stringSqlQuery.append("                    AND ac.id_cuenta IN (14030100,14030002,14030200,14040200) ");
		stringSqlQuery.append("                    THEN ");
		stringSqlQuery.append("                        CASE ");
		stringSqlQuery.append("                            WHEN ac.naturaleza = 'D' ");
		stringSqlQuery.append("                            THEN ac.importe ");
		stringSqlQuery.append("                            ELSE -ac.importe ");
		stringSqlQuery.append("                        END ");
		stringSqlQuery.append("                    ELSE 0 ");
		stringSqlQuery.append("                END) cobro_iva ");
		stringSqlQuery.append("        FROM asientos_contables ac ");
		stringSqlQuery.append("        INNER JOIN contabilidad c ON ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("        WHERE ac.id_cuenta IN (13190500,13190800,13720100,13720200,14030100,14030002,14030200,14040200) ");
		stringSqlQuery.append("        GROUP BY ac.id_oper, ac.numero_recibo ");
		stringSqlQuery.append("    ) ci ON o.id_oper = ci.id_oper ");
		stringSqlQuery.append("AND pim.numero_recibo = ci.numero_recibo ");
		stringSqlQuery.append("LEFT JOIN ( ");
		stringSqlQuery.append("        SELECT a.id_oper, ");
		stringSqlQuery.append("            SUM(a.interes) interes_amortiza, ");
		stringSqlQuery.append("            SUM(a.iva) iva_amortiza ");
		stringSqlQuery.append("        FROM amortizaciones a ");
		stringSqlQuery.append("        GROUP BY a.id_oper ");
		stringSqlQuery.append(") ia ON o.id_oper = ia.id_oper ");
		stringSqlQuery.append("LEFT JOIN ( ");
		stringSqlQuery.append("        SELECT ac.id_oper, ");
		stringSqlQuery.append("            SUM( ");
		stringSqlQuery.append("                CASE ");
		stringSqlQuery.append("                    WHEN ac.id_cuenta = 51400000 ");
		stringSqlQuery.append("                    THEN ");
		stringSqlQuery.append("                        CASE ");
		stringSqlQuery.append("                            WHEN ac.naturaleza = 'D' ");
		stringSqlQuery.append("                            THEN ac.importe ");
		stringSqlQuery.append("                            ELSE -ac.importe ");
		stringSqlQuery.append("                        END ");
		stringSqlQuery.append("                    ELSE 0 ");
		stringSqlQuery.append("                END) interes_acumulado, ");
		stringSqlQuery.append("            SUM( ");
		stringSqlQuery.append("                CASE ");
		stringSqlQuery.append("                    WHEN ac.id_cuenta = 24030804 ");
		stringSqlQuery.append("                    THEN ");
		stringSqlQuery.append("                        CASE ");
		stringSqlQuery.append("                            WHEN ac.naturaleza = 'D' ");
		stringSqlQuery.append("                            THEN ac.importe ");
		stringSqlQuery.append("                            ELSE -ac.importe ");
		stringSqlQuery.append("                        END ");
		stringSqlQuery.append("                    ELSE 0 ");
		stringSqlQuery.append("                END) iva_acumulado ");
		stringSqlQuery.append("        FROM asientos_contables ac ");
		stringSqlQuery.append("        WHERE ac.id_cuenta IN (51400000,24030804) ");
		stringSqlQuery.append("        GROUP BY ac.id_oper ");
		stringSqlQuery.append("    ) sci ON sci.id_oper = o.id_oper ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("LEFT JOIN cat_Status_operacion so ON po.cve_status = so.cve_status ");

	}

	protected void addGrouping(StringBuilder stringSqlQuery) {}

	


	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0){
			stringSqlQuery.append("where o.id_propietario in (:idPropietario) ");
		}
	}

	protected void addOptionalParameters(Query query) {
		query.setParameter("fecha_contable", fecha_contable);
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			
			Long[] propietarios = new Long[0];	
			for (Long id: idPropietariosArray) {
				if(Propietario.CIBANCO.getId().equals(id)) {
					if (carterasCIBanco != null && carterasCIBanco.length > 0){
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, carterasCIBanco);
					} else {
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.CIBANCO.getClavesCatalogo());
					}
				} else {
					propietarios = (Long[]) ArrayUtils.add(propietarios,id);
				}
			}
			query.setParameterList("idPropietario", propietarios);
		}
	}
	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(RptProvisionIntereses.class);
}
}
