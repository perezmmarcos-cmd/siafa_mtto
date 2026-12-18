package finanmadrid.persistencia.filters.procesos.comisiones.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionApertura;

public class ComisionAperturaSqlFilter extends SqlFilter {

	@Override	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" ac.id_oper ");
		stringSqlQuery.append(" , co.ID_PERIODO  ");
		stringSqlQuery.append(" , nvl(sum(case when ac.id_cuenta in (14080200) and ac.id_transaccion in (100) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end),0)  apertura  ");
		stringSqlQuery.append(" , nvl(sum(case when ac.id_cuenta in (53050002) then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end),0)  provision ");
		stringSqlQuery.append(" from contabilidad co  ");
		stringSqlQuery.append(" inner join asientos_contables ac on ac.id_contabilidad = co.id_contabilidad     ");
		stringSqlQuery.append(" inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario between 2 and 79 ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,18,21,9,58) ");
		stringSqlQuery.append(" where ac.id_cuenta in (53050002,14080200) ");
		stringSqlQuery.append(" and ac.id_oper = 16570 ");
		stringSqlQuery.append(" group by co.id_periodo, ac.id_oper ");
		stringSqlQuery.append(" order by co.ID_PERIODO ");
		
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
		query.addEntity(SqlComisionApertura.class);
	}

}
