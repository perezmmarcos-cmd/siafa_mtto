	package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReversoMasivo;

public class ReversosMasivosSqlFilter extends SqlFilter {
	private String contratos;
	
	public ReversosMasivosSqlFilter(String contratos) {
		super();
		this.contratos = contratos;
	}

	public ReversosMasivosSqlFilter() {
	
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" sum(gg.comision) comision_interes ");
		stringSqlQuery.append(" ,sum(gg.iva_comision) comision_iva ");
		stringSqlQuery.append(" ,gg.id_oper ");
		stringSqlQuery.append(" ,DET.id_det_cobro  ");
				
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes gg ");
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" max(det.id_det_cobro)id_det_cobro ");
		stringSqlQuery.append(" ,o.id_oper ");
		stringSqlQuery.append(" from det_cobros det ");
		stringSqlQuery.append(" inner join operaciones o on det.referencia = o.referencia_unica ");
		stringSqlQuery.append(" where o.id_oper not in ("+contratos+") ");
		stringSqlQuery.append(" and det.fecha_aplicacion is not null group by o.id_oper ");
		stringSqlQuery.append(" )DET on gg.id_oper = DET.id_oper ");
		stringSqlQuery.append(" where gg.id_oper not in ("+contratos+") ");
		stringSqlQuery.append(" group by gg.id_oper ");
		stringSqlQuery.append(" ,gg.id_det_cobro ");
		stringSqlQuery.append(" ,DET.id_det_cobro ");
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
		query.addEntity(SqlReversoMasivo.class);

	}
	
}
