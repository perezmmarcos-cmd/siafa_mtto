package finanmadrid.persistencia.filters.reportes.contabilidad;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasFallidos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CifrasCobrosFallidosSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	
	public CifrasCobrosFallidosSqlFilter(Long periodo, Propietario propietario){
		this.periodo = periodo;
		this.propietario = propietario;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_tipo_cartera, op.id_propietario, to_number(op.numero_contrato) contrato, po.cve_status ");
		stringSqlQuery.append(", sum(nvl(decode(ac.id_cuenta, 14010309, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14010309 ");
		stringSqlQuery.append(", sum(nvl(decode(ac.id_cuenta, 51030001, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_51030001 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 51400000, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_51400000 ");
		stringSqlQuery.append(",sum(nvl(decode(ac.id_cuenta, 24030806, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_24030806 ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from asientos_contables ac ");
		stringSqlQuery.append("inner join operaciones op on ac.id_oper = op.id_oper  ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (2) and ct.id_transaccion = 550 ");
		stringSqlQuery.append("left join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("where ac.id_cuenta in (51030001,51400000,24030806,14010309) ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("and op.id_propietario in (:propietario) ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameterList("propietario", propietario.getClavesCatalogo());
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by op.id_tipo_cartera,to_number(op.numero_contrato), op.id_propietario, po.cve_status ");
		stringSqlQuery.append("order by op.id_tipo_cartera,to_number(op.numero_contrato) , op.id_propietario, po.cve_status ");

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCifrasFallidos.class);
	}

}
