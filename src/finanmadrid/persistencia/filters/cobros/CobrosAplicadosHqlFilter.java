package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CobrosAplicadosHqlFilter extends HqlFilter {

	private Long idOper;
	private Long numeroRecibo;
	
	
	public CobrosAplicadosHqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public CobrosAplicadosHqlFilter(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}
	

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.persistencia.pojo.cobros.SqlCobros( ");
		stringHqlQuery.append(" ca.id.amortizaciones.id.operaciones.idOper ");
		stringHqlQuery.append(", ca.id.amortizaciones.id.numeroRecibo ");
		stringHqlQuery.append(", ca.id.detCobros.idDetCobro ");
		stringHqlQuery.append(", ca.amortizacion ");
		stringHqlQuery.append(", ca.interes ");
		stringHqlQuery.append(", ca.iva ");
		stringHqlQuery.append(")  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CobrosAmortizacion ca ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where id.amortizaciones.id.operaciones.idOper = :idOper ");
		if (numeroRecibo != null) {
			stringHqlQuery.append("and id.amortizaciones.id.numeroRecibo = :numeroRecibo ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		 query.setParameter("idOper",idOper);
		 if (numeroRecibo != null) {
			 query.setParameter("numeroRecibo",numeroRecibo);
		 }
	}

}
