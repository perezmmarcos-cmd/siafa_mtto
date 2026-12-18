package finanmadrid.persistencia.filters.catalogos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.catalogos.SqlGestores;

public class GestoresSqlFilter extends SqlFilter {

	public GestoresSqlFilter(){
		super();
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlGestores.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cu.id_usuario ");
		stringSqlQuery.append(" , cp.cve_perfil ");
		stringSqlQuery.append(" , cp.descripcion ");
		stringSqlQuery.append(" , dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno nombre ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from cat_usuarios cu ");
		stringSqlQuery.append("	inner join rel_usuario_nivel run on run.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("	inner join rel_usuario_perfiles rup on rup.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("	inner join datos_per_niveles dpn on dpn.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append("	inner join cat_perfiles cp on cp.cve_perfil = rup.cve_perfil ");
		stringSqlQuery.append("	where cp.cve_perfil in (94,105,106,107,108) and cu.cve_status_usuario = 1 ");
		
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





