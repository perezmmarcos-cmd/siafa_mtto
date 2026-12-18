package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlProspectoOperaciones;

public class ConsultaProspectoOperacionesSqlFilter extends SqlFilter{

	public ConsultaProspectoOperacionesSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" expe.id_pros_oper ");
		stringSqlQuery.append(",pro.rfc ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from FMATF_T_BITACORA_EXPEDIENTE expe ");
		stringSqlQuery.append("inner join prospecto_operaciones pro on expe.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" where expe.estatus = 'N' and pro.cve_status not in(7,8,19,11,25,18,21,9,58)  ");
	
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
		query.addEntity(SqlProspectoOperaciones.class);
		
	}

}
