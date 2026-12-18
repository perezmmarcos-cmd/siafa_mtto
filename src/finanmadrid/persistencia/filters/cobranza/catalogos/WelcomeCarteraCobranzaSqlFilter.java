package finanmadrid.persistencia.filters.cobranza.catalogos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlWelcomeCarteraCobranza;

public class WelcomeCarteraCobranzaSqlFilter extends SqlFilter {
	
	public WelcomeCarteraCobranzaSqlFilter() {
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
			stringHqlQuery.append(" select o.id_oper  ");			
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
			stringHqlQuery.append(" from operaciones o ");
			stringHqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper =pro.id_pros_oper ");
			stringHqlQuery.append(" where pro.CVE_STATUS in(7,8,19,20,23,25) ");
			stringHqlQuery.append(" and o.id_oper not in(  ");
			stringHqlQuery.append(" select dc.id_oper ");
			stringHqlQuery.append(" from detalle_cartera dc    ");
			stringHqlQuery.append(" inner join fmatf_t_historico_cartera hh on dc.id_cobranza = hh.id_cobranza and hh.activa = 'S'  ");
			stringHqlQuery.append(" inner join REL_DETALLE_CARTERA rdc on dc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper )  ");   
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {

	}

	@Override
	protected void addOptionalParameters(Query query) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlWelcomeCarteraCobranza.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
}
