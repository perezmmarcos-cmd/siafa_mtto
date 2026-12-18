package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class IdFacturaHqlFilter extends HqlFilter {

	private Long periodo;
	private Long propietario;
	
	public IdFacturaHqlFilter(Long idPeriodo, Long idPropietario){
		super();
		this.periodo = idPeriodo;
		this.propietario = idPropietario;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select f.idFactura ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Factura as f ");
	
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where f.idPeriodo = :periodo and f.xml is not null and f.fechaEmision is null and f.idPropietario = :propietario ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {

		query.setParameter("periodo", periodo);	
		query.setParameter("propietario", propietario);
		
	}
}
