package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTTasaPromedio;

public class ConsultaPromedioTasaPonderadaSqlFilter extends SqlFilter{

	public ConsultaPromedioTasaPonderadaSqlFilter(){
		super();
	}
	


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select * ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from fmatf_t_tasa_promedio tp ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	
	}

	@Override
	protected void addOptionalParameters(Query query) {
	
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by tp.id_periodo desc ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTTasaPromedio.class);
		
	}
	
}
