package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlFactura;

public class ConsultaFacturasSinEmitirSqlFilter extends SqlFilter {

	private Long idPropietario;
	private Long idPeriodo;
	
	public ConsultaFacturasSinEmitirSqlFilter(Long idPeriodo, Long idPropietario){
		super();
		this.idPeriodo = idPeriodo;
		this.idPropietario = idPropietario;
	}
	
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select fac.id_factura ");
		stringSqlQuery.append(" , fac.fecha_emision ");
		stringSqlQuery.append(" , fac.xml ");
		stringSqlQuery.append(" , fac.id_propietario ");
		stringSqlQuery.append(" , fac.id_periodo ");
		stringSqlQuery.append(" , null cat ");
		stringSqlQuery.append(" , null id_oper ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_facturas fac ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_propietario = :id_propietario and fac.fecha_emision is null and fac.xml is not null ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("id_periodo",idPeriodo);
		query.setParameter("id_propietario", idPropietario);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlFactura.class);
		
	}
}
