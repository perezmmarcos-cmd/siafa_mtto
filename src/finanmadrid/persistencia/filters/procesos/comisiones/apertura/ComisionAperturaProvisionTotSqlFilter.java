package finanmadrid.persistencia.filters.procesos.comisiones.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionAperturaProvisionTot;
/**
 * 
 * @author amarroqu
 *
 */
public class ComisionAperturaProvisionTotSqlFilter extends SqlFilter {
	
	private Long idOper;
	

	public ComisionAperturaProvisionTotSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  select conta.id_oper, ");
		stringSqlQuery.append("         conta.id_periodo,   ");
		stringSqlQuery.append("         conta.id_transaccion  ");
		stringSqlQuery.append("        , sum(conta.pendiente) pendiente  ");
		stringSqlQuery.append("        , sum(conta.pendiente_iva)  iva_pendiente  ");
		stringSqlQuery.append("        ,conta.Fecha_inicio as fecha_inicial, conta.Fecha_fin as fecha_final ");
		stringSqlQuery.append("  from (  ");
		stringSqlQuery.append("       select ac.id_oper  ");
		stringSqlQuery.append("      , c.id_periodo  ");
		stringSqlQuery.append("      , ac.id_transaccion  ");
		stringSqlQuery.append("		 , vfpc.Fecha_inicio, vfpc.Fecha_fin ");
		stringSqlQuery.append("      , nvl(sum(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente             ");
		stringSqlQuery.append("      , nvl(sum(case when ac.id_cuenta = 14080201 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente_iva  ");
		stringSqlQuery.append("      , nvl(sum(case when ac.id_cuenta = 53050002 and ac.id_transaccion in (114,214) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  provision  ");
		stringSqlQuery.append("      , nvl(sum(case when ac.id_cuenta = 24030702 and ac.id_transaccion in (114,214)  then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  iva_provision  ");
		stringSqlQuery.append("      from contabilidad c   ");
		stringSqlQuery.append("      inner join asientos_contables ac on c.id_contabilidad = ac.id_contabilidad  ");
		stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper ");
		stringSqlQuery.append("      inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER   ");
		stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (7,1,11)  ");
		stringSqlQuery.append("      inner join VW_FECHA_PERIODO_CONTA vfpc ON  c.id_periodo =  vfpc.ID_PERIODO "); 

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("      where ac.id_cuenta in (14080200,14080201,53050002,24030702)    ");
		stringSqlQuery.append("      and ac.id_oper in ("+ this.idOper.toString() +")  ");
		stringSqlQuery.append("      group by ac.id_oper,c.id_periodo, ac.id_transaccion, vfpc.Fecha_inicio, vfpc.Fecha_fin  ");
		stringSqlQuery.append("  ) conta  ");
		stringSqlQuery.append(" where conta.pendiente >0 ");
		stringSqlQuery.append("  group by conta.id_oper, conta.id_periodo, conta.id_transaccion,conta.Fecha_inicio, conta.Fecha_fin  ");
		stringSqlQuery.append("  order by  conta.id_periodo, conta.id_transaccion asc  ");
//	System.out.println(stringSqlQuery);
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
		query.addEntity(SqlComisionAperturaProvisionTot.class);
	}

}
