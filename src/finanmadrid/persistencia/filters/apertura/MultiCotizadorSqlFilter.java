package finanmadrid.persistencia.filters.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlMultiCotizador;

public class MultiCotizadorSqlFilter extends SqlFilter {
	

	public MultiCotizadorSqlFilter() {
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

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
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlMultiCotizador.class);
	}

}
