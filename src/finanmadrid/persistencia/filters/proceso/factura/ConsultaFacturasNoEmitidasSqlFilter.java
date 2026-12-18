package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConteoFacturas;

public class ConsultaFacturasNoEmitidasSqlFilter extends SqlFilter {

	private Long idPeriodo;
	
	public ConsultaFacturasNoEmitidasSqlFilter(Long idPeriodo){
		super();
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConteoFacturas.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select f.id_propietario, count(*) facturas, f.id_periodo from fmatf_t_facturas f  ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario cp on cp.id_propietario = f.id_propietario  ");
		stringSqlQuery.append(" where f.id_periodo = :id_periodo and f.fecha_emision is null and f.observaciones is not null  ");
		stringSqlQuery.append(" group by f.id_propietario, f.id_periodo  ");
		stringSqlQuery.append(" order by f.id_propietario ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("id_periodo",idPeriodo);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
