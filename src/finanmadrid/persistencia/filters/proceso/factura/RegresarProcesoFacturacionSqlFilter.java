package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFactura;

public class RegresarProcesoFacturacionSqlFilter extends SqlFilter {

	private Long idPropietario;
	private Long idPeriodo;
	private Long estatus;
	
	public RegresarProcesoFacturacionSqlFilter(Long idPropietario, Long idPeriodo, Long estatus){
		super();
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
		this.estatus = estatus;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTStatusPeriodoFactura.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 3 ");
		stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_propietario = :id_propietario and fac.id_estatus_factura = :id_estatus_factura ");
		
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
		query.setParameter("id_propietario", idPropietario);
		query.setParameter("id_estatus_factura", estatus);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
