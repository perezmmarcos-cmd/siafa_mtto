package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaDeudaComisionInteres;

public class AgrupadorSaldoComisionInteresSqlFilter extends SqlFilter {
	
	private String contratos;

	public AgrupadorSaldoComisionInteresSqlFilter(String contratos) {
		super();
		this.contratos = contratos;
	}

	public AgrupadorSaldoComisionInteresSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" sum(nvl(aa.comision,0)) comision_deuda ");
		stringSqlQuery.append(" ,sum(nvl(aa.iva_comision,0)) comision_iva_deuda ");
		stringSqlQuery.append(" ,aa.id_oper ");
		stringSqlQuery.append(" ,DET.id_det_cobro id_det_cobro ");
		
		stringSqlQuery.append(" ,null id_pros_oper ");
		stringSqlQuery.append(" ,null id_estatus_cartera ");
		stringSqlQuery.append(" ,aa.recibo ");
		stringSqlQuery.append(" ,null id_tipo_cartera ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes aa ");
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" max(det.id_det_cobro)id_det_cobro ");
		stringSqlQuery.append(" ,o.id_oper ");
		stringSqlQuery.append(" from det_cobros det ");
		stringSqlQuery.append(" inner join operaciones o on det.referencia = o.referencia_unica ");
		stringSqlQuery.append(" where o.id_oper not in ("+contratos+") ");
		stringSqlQuery.append(" and det.fecha_aplicacion is not null ");
		stringSqlQuery.append(" group by o.id_oper ");
		stringSqlQuery.append(" )DET on aa.id_oper = DET.id_oper ");
		stringSqlQuery.append(" where aa.id_oper not in ("+contratos+") ");
		stringSqlQuery.append(" group by aa.id_oper, DET.id_det_cobro ,aa.recibo");
		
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
		query.addEntity(SqlConsultaDeudaComisionInteres.class);		
	}

}
