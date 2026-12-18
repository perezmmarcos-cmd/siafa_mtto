package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionCedidaCuentasContables;

/**
 * Regresa los saldos de las cuentas contables que intervienen en la comision cedida.
 * 
 * 
 * @author amarroqu
 *
 */
public class ComisionCedidaCuentasContablesSqlFilter extends SqlFilter {
	private Long idOper;

	public ComisionCedidaCuentasContablesSqlFilter(){
	}
	
	public ComisionCedidaCuentasContablesSqlFilter(final long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.numero_contrato ");
		stringSqlQuery.append(", sum(conta.cedida) comision_cedida "); 
		stringSqlQuery.append(", sum(conta.acumulado) acumulado "); 
		stringSqlQuery.append(", sum(conta.pendiente) pendiente ");
		stringSqlQuery.append(", case when sum(conta.pagada_siafa) <> 0 then  sum(conta.pagada_siafa) else sum(conta.pagada_abona) end comision_pagada ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("left outer join ( "); 
			stringSqlQuery.append("select ac.id_oper "); 
			stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020500 and ac.id_transaccion in (122,422,423,424,425) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  cedida "); 
			stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 63014000 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  acumulado ");
			stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020500 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente "); 
			stringSqlQuery.append(", 0 pagada_abona ");
			stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020300 and ac.id_transaccion in (500) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0) pagada_siafa ");  
			stringSqlQuery.append("from asientos_contables ac ");
			stringSqlQuery.append("left outer join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");  
			stringSqlQuery.append("where ac.id_cuenta in (63014000,24020500,24020300) ");
			stringSqlQuery.append("and ac.id_transaccion in (500,103,122,403,422,115,215,423,424,425) ");
			stringSqlQuery.append("group by ac.id_oper "); 
			stringSqlQuery.append("union all ");
			stringSqlQuery.append("select sid.id_oper "); 
			stringSqlQuery.append(", 0 cedida ");
			stringSqlQuery.append(", nvl(sid.c_63014000,0) acumulado ");
			stringSqlQuery.append(", nvl(sid.c_24020500,0) pendiente ");
			stringSqlQuery.append(", nvl(sid.c_24020300_500,0) pagada_abona "); 
			stringSqlQuery.append(", 0 pagada_siafa ");
			stringSqlQuery.append("from saldos_iniciales_diciembre sid ");
		stringSqlQuery.append(") conta on op.id_oper = conta.id_oper ");
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		 if (idOper != null){
			 stringSqlQuery.append("where op.id_oper = :idOper ");	 
		 }
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper != null){
			query.setParameter("idOper", idOper);	
		}
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by  op.id_oper ");
		stringSqlQuery.append(", op.numero_contrato ");
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComisionCedidaCuentasContables.class);
	}


}
