package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTimpagoMoraCalculado;

public class BorrarImpagoMoratorioCalculadoSqlFilter extends SqlFilter {

	public BorrarImpagoMoratorioCalculadoSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTimpagoMoraCalculado.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" delete from fmatf_t_impago_mora_calculado ");
		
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

}
