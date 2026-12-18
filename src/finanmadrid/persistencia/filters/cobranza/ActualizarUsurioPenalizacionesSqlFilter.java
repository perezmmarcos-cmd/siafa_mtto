package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCalculadoContraAsignado;

public class ActualizarUsurioPenalizacionesSqlFilter extends SqlFilter {
	
	public ActualizarUsurioPenalizacionesSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
				
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	update penalizaciones " +
		  " set aud_usuario = null ");						



	}

}
