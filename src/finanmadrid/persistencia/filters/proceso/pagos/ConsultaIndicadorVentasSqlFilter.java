package finanmadrid.persistencia.filters.proceso.pagos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaIndicadorVenta;

public class ConsultaIndicadorVentasSqlFilter extends SqlFilter {

	public ConsultaIndicadorVentasSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" SELECT DISTINCT  ");
		stringSqlQuery.append(" o.id_propietario,  ");
		stringSqlQuery.append(" repo.id_periodo,  ");
		stringSqlQuery.append(" prop.descripcion AS propietario,  ");
		stringSqlQuery.append(" cont.periodo  ");
		stringSqlQuery.append(" FROM fmatf_t_historico_mensual_reporte repo  ");
		stringSqlQuery.append(" INNER JOIN operaciones o ON repo.id_oper = o.id_oper  ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_propietario prop ON o.id_propietario = prop.id_propietario  ");
		stringSqlQuery.append(" inner join cat_periodos_contables cont on repo.id_periodo = cont.id_periodo  ");
		stringSqlQuery.append(" WHERE o.id_propietario NOT IN (1, 80) AND repo.venta_cartera_estatus = 'S'  ");
		stringSqlQuery.append(" ORDER BY o.id_propietario desc ");
		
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
		query.addEntity(SqlConsultaIndicadorVenta.class);		
	}

}
