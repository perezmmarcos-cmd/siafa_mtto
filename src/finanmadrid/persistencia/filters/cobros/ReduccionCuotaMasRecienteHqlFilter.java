package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class ReduccionCuotaMasRecienteHqlFilter extends HqlFilter {

	private Long idOper;
	

	public ReduccionCuotaMasRecienteHqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
//		stringHqlQuery.append("	select ca.id.amortizaciones.id.operaciones.idOper as idOper");
		stringHqlQuery.append("	select max(ca.id.amortizaciones.id.numeroRecibo) as numeroRecibo ");		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from DetCobros as dc ");
		stringHqlQuery.append("inner join dc.cobrosAmortizacions as ca ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where dc.catTipoAplicacionCobro.idTipoAplicacionCobro in (3,12) ");
		stringHqlQuery.append("and ca.id.amortizaciones.id.operaciones.idOper = :idOper ");
		stringHqlQuery.append("group by ca.id.amortizaciones.id.operaciones.idOper ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		 query.setParameter("idOper",idOper);
	}

}
