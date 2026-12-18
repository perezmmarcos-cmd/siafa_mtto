package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFactura;

public class ConsultaEstatusProcesoSqlFilter extends SqlFilter {

	//private Long idPropietario;
	private Long idPeriodo;
	
	public ConsultaEstatusProcesoSqlFilter(Long idPeriodo){
		super();
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTStatusPeriodoFactura.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select * from fmatf_t_status_periodo_factura fac ");
		stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_propietario in (select pr.id_propietario from fmatf_t_cat_propietario pr) ");
		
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
