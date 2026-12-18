package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SaldosAccesoriosFinanciadosSqlFilter extends HqlFilter {
	
	private Long idOper; 
	private Long numeroRecibo;
	
	public SaldosAccesoriosFinanciadosSqlFilter(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
	
				
		stringHqlQuery.append("        select ad.id_oper ");
		stringHqlQuery.append("        , sum(case when ad.id_accesorio = 1 then ad.capital + ad.extraordinario else 0 end) principal  ");
		stringHqlQuery.append("        , sum(case when ad.id_accesorio = 2 then ad.capital + ad.extraordinario else 0 end) Seguro_auto  ");
		stringHqlQuery.append("        , sum(case when ad.id_accesorio = 3 then ad.capital + ad.extraordinario else 0 end) Seguro_vida  ");
		stringHqlQuery.append("        , sum(case when ad.id_accesorio = 4 then ad.capital + ad.extraordinario else 0 end) comision ");
		stringHqlQuery.append("        , sum(case when ad.id_accesorio = 5 then ad.capital + ad.extraordinario else 0 end) iva_comision  ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("        from fmatf_t_amortizaciones_detalle ad ");
		stringHqlQuery.append("        where ad.id_oper = :idOper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (numeroRecibo != null) {
			stringHqlQuery.append("        and ad.numero_recibo <= :numeroRecibo ");
		}
		
		stringHqlQuery.append("        group by ad.id_oper ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idOper", idOper);
		
		if (numeroRecibo != null) {
			query.setParameter("numeroRecibo", numeroRecibo);	
		}
		
	}
	
	
}
