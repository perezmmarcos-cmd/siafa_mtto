package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.DetalleFactura;

public class BorrarDetalleFacturaSqlFilter extends SqlFilter {

	private Long idPropietario;
	private Long idPeriodo;
	
	public BorrarDetalleFacturaSqlFilter(Long idPropietario, Long idPeriodo){
		super();
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(DetalleFactura.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" delete from fmatf_t_det_factura dfac ");
		stringSqlQuery.append(" where dfac.id_factura in ");
		stringSqlQuery.append(" (select fac.id_factura from fmatf_t_facturas fac ");
		stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_propietario = :id_propietario) ");
		stringSqlQuery.append(" and dfa.id_concepto_fact = 6 ");
		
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
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
