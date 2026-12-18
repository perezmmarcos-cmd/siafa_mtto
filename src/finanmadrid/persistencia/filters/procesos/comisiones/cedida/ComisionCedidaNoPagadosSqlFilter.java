package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionCedidaProvision;

/**
 * Regresa todas las operaciones que no se les ha hecho el pago de comisión cedida, que su primer recibo tenga entre 90 y 180 dias de vencido y que su provision acumulada sea mayor a cero. 
 * 
 * 
 * @author amarroqu
 *
 */
public class ComisionCedidaNoPagadosSqlFilter extends SqlFilter {
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.id_estatus_cartera ");
		stringSqlQuery.append(", op.id_tipo_cartera ");
		stringSqlQuery.append(", null numero_recibo ");
		stringSqlQuery.append(", conta.acumulado_abona + conta.acumulado_siafa provision_periodo ");		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join( ");
	    	stringSqlQuery.append("select ac.id_oper ");
	        stringSqlQuery.append(", max(nvl(sid.c_63014000,0)) acumulado_abona ");
	        stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 63014000 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  acumulado_siafa ");
	        stringSqlQuery.append(", max(nvl(sid.c_24020300_500,0)) pagada_abona ");
	        stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020300 and ac.id_transaccion in (500) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0) pagada_siafa "); 
	        stringSqlQuery.append("from asientos_contables ac ");
	        stringSqlQuery.append("left outer join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");
	        stringSqlQuery.append("left outer join saldos_iniciales_diciembre sid on ac.id_oper = sid.id_oper ");
	        stringSqlQuery.append("where ac.id_cuenta in (63014000, 24020300) ");                    
	        stringSqlQuery.append("group by ac.id_oper ");
	    stringSqlQuery.append(") conta on op.id_oper = conta.id_oper "); 
	    stringSqlQuery.append("inner join( ");
	    	stringSqlQuery.append("select a.id_oper ");
	        stringSqlQuery.append("from amortizaciones a ");
	        stringSqlQuery.append("where (sysdate - a.fecha_fin) between 90 and 180 ");
	        stringSqlQuery.append("and a.numero_recibo = 1 ");
	        stringSqlQuery.append("group by a.id_oper ");
	    stringSqlQuery.append(") recibo on op.id_oper = recibo.id_oper "); 
	    stringSqlQuery.append("where conta.acumulado_siafa > 0.01 and conta.pagada_siafa = 0 ");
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
		query.addEntity(SqlComisionCedidaProvision.class);
	}


}
