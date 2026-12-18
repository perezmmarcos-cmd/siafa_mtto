package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosEliminaComi;

public class ConsultarHistoricoPldSqlFilter extends SqlFilter {
	
	private String estatus;

	public ConsultarHistoricoPldSqlFilter(String estatus) {
		super();
		this.estatus = estatus;
	}

	public ConsultarHistoricoPldSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 

		stringSqlQuery.append(" select rownum indice,o.id_pros_oper, null id_oper, null recibo  ");
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" inner join operaciones o on pro.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on pro.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" where pro.cve_status in("+estatus+") ");
		stringSqlQuery.append(" and vw.TP = 1 ");
		stringSqlQuery.append(" and pro.ID_PROS_OPER not in ( ");
		stringSqlQuery.append(" select vw.id_pros_oper  ");
		stringSqlQuery.append(" from fmatf_t_pld_apertura aa ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on aa.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on aa.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" where pro.cve_status in("+estatus+") ");
		stringSqlQuery.append(" and  vw.TP = 1 ");
		stringSqlQuery.append(" ) ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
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
		query.addEntity(SqlDatosEliminaComi.class);		
	}

}
