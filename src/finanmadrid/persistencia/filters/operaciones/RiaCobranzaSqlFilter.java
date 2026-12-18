package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRIA;

/**
 * 
 * @author amarroqu
 *
 */
public class RiaCobranzaSqlFilter extends SqlFilter {

	private Long idOper;
	
	public RiaCobranzaSqlFilter(final Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT a.id_oper ");
		stringSqlQuery.append("    ,MIN(a.numero_recibo) recibo     ");
		stringSqlQuery.append("    ,max(a.insoluto) saldo_capital ");
		stringSqlQuery.append("    ,MAX(NVL(cobros_a.cobro_amort_capital,0)) capital_cobrado ");
		stringSqlQuery.append("    ,MAX(NVL(cobros_a.cobro_amort_iva,0)) iva_cobrado ");
		stringSqlQuery.append("    ,MAX(NVL(cobros_a.cobro_amort_interes,0)) interes_cobrado ");
		stringSqlQuery.append("    ,MONTHS_BETWEEN(TRUNC(MIN(vf.Fecha_fin)),MIN(a.fecha_fin)) meses_atraso ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("FROM amortizaciones a  ");
		stringSqlQuery.append("LEFT OUTER JOIN (  ");
		stringSqlQuery.append("        SELECT  ");
		stringSqlQuery.append("            ca.id_oper,  ");
		stringSqlQuery.append("            ca.numero_recibo ,  ");
		stringSqlQuery.append("            SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ,  ");
		stringSqlQuery.append("            SUM(NVL(ca.iva,0)) cobro_amort_iva ,  ");
		stringSqlQuery.append("            SUM(NVL(ca.interes,0)) cobro_amort_interes ,  ");
		stringSqlQuery.append("            SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe  ");
		stringSqlQuery.append("        FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("        GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append(") cobros_a ON cobros_a.id_oper = a.id_oper AND cobros_a.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("LEFT OUTER JOIN vw_fecha_periodo_conta vf ON vf.abierto = :estatusPeriodo  ");
		stringSqlQuery.append("WHERE ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)   ");
		stringSqlQuery.append("and a.id_oper = :idOper ");
		stringSqlQuery.append("GROUP BY a.id_oper ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("estatusPeriodo", SiafaConstantes.ACTIVO);
		query.setParameter("idOper", idOper);
		
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRIA.class);
	}

}
