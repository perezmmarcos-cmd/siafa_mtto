package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCuentasContabilidad;

/**
 * 
 * @author amarroqu
 */
public class LiquidadosInconsistentesSqlFilter extends SqlFilter {
	
	private String estatus;
	
	
	public LiquidadosInconsistentesSqlFilter() {
	}
	public LiquidadosInconsistentesSqlFilter(String estatus) {
		this.estatus = estatus;
	}
	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select xx.id_oper ");
		stringSqlQuery.append(", xx.numero_contrato ");
		stringSqlQuery.append(", xx.status estatus ");
		stringSqlQuery.append(", null fecha_ria ");
		stringSqlQuery.append(", null meses_dif ");
		
		stringSqlQuery.append(", xx.capital_no_exigible cap_vig_no_ex ");
		stringSqlQuery.append(", xx.interes_no_exigible int_vig_no_ex ");
		stringSqlQuery.append(", xx.iva_interes_no_exigible iva_vig_no_ex ");
		
		stringSqlQuery.append(", xx.capital_exigible cap_vig_ex ");
		stringSqlQuery.append(", xx.interes_exigible int_vig_ex ");
		stringSqlQuery.append(", xx.iva_interes_exigible iva_vig_ex ");
		
		stringSqlQuery.append(", xx.capital_vdo_no_exigible cap_ven_no_ex");
		stringSqlQuery.append(", null int_ven_no_ex");
		
		stringSqlQuery.append(", xx.capital_vdo_exigible cap_ven_ex ");
		stringSqlQuery.append(", xx.interes_vdo_exigible int_ven_ex ");
		stringSqlQuery.append(", xx.iva_interes_vdo_exigible iva_ven_ex ");
		
		stringSqlQuery.append(", xx.otros_gastos balance_perdida ");
		stringSqlQuery.append(", null balance_ganancia ");
		stringSqlQuery.append(", null capital_perdida ");
		stringSqlQuery.append(", null interes_perdida ");
		stringSqlQuery.append(", null iva_perdida ");
		stringSqlQuery.append(", xx.provision_especifica prov_esp ");
		stringSqlQuery.append(", xx.fondo_de_provision fond_prov_esp ");
		stringSqlQuery.append(", xx.cuenta_orden cerdito_incobrable_1 ");
		stringSqlQuery.append(", xx.cuenta_orden_2 credito_incobrable_2 ");
	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_cartera_xx xx ");
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (Str.esVacio(estatus)){
			stringSqlQuery.append("where trim(xx.status) in ('ANULADO', 'LIQUIDACION POR SINIESTRO', 'LIQUIDACION X REFINANCIAMIENTO', 'LIQUIDADO') ");
		} else {
			stringSqlQuery.append("where trim(xx.status) like :estatus ");
		}
		stringSqlQuery.append("and (xx.capital_no_exigible <> 0 ");
		stringSqlQuery.append("or xx.interes_no_exigible <> 0 ");
		stringSqlQuery.append("or xx.iva_interes_no_exigible <> 0 ");
		stringSqlQuery.append("or xx.capital_exigible <> 0 ");
		stringSqlQuery.append("or xx.interes_exigible <> 0 ");
		stringSqlQuery.append("or xx.iva_interes_exigible <> 0 ");
		stringSqlQuery.append("or xx.capital_vdo_no_exigible <> 0 ");
		stringSqlQuery.append("or xx.capital_vdo_exigible <> 0 ");
		stringSqlQuery.append("or xx.interes_vdo_exigible <> 0 ");
		stringSqlQuery.append("or xx.iva_interes_vdo_exigible <> 0)");
	}
	
	protected void addOptionalParameters(Query query) {
		if (!Str.esVacio(estatus)) {
			query.setParameter("estatus", estatus);
		}
	}
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCuentasContabilidad.class);
	}
	
}
