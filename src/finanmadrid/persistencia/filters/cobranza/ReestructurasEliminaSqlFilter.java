package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReestructurasElimina;

public class ReestructurasEliminaSqlFilter extends SqlFilter {
	
	public ReestructurasEliminaSqlFilter() {
	
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReestructurasElimina.class);
		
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

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("  ree.id_oper             operacion_vieja ");
		stringSqlQuery.append(" ,estaViejo.descripcion   estatus_operacion_vieja ");
		stringSqlQuery.append(" ,estaViejo.cve_status    clave_estatus_operacion_vieja ");

		stringSqlQuery.append(" ,ree.id_pros_oper        solicitud_nueva ");
		stringSqlQuery.append(" ,esta.descripcion        estatus_solicitud_nueva ");
		stringSqlQuery.append(" ,esta.cve_status         clave_estatus_solicitud_nueva ");
		stringSqlQuery.append(" ,ree.fecha               fecha_aplicacion_reestructura ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from fmatf_t_rel_reestructurados ree ");
		stringSqlQuery.append(" inner join operaciones o on ree.id_oper = o.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones prosViejo on o.id_pros_oper = prosViejo.id_pros_oper ");
		stringSqlQuery.append(" inner join cat_status_operacion estaViejo on prosViejo.cve_status = estaViejo.cve_status ");

		stringSqlQuery.append(" inner join prospecto_operaciones pros on ree.id_pros_oper = pros.id_pros_oper ");
		stringSqlQuery.append(" inner join cat_status_operacion esta on pros.cve_status = esta.cve_status ");
		stringSqlQuery.append(" where estaViejo.cve_status != 31 ");
		stringSqlQuery.append(" order by ree.fecha asc ");
		
	}

	
	
}
