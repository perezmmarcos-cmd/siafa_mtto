package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * Regresa el recibo proximo NO exigible, considerando como base la fecha pivote.
 * 
 * @author amarroqu
 *
 */
public class ReciboIncrementoHqlFilter extends HqlFilter {

	private Long idOper;
	private Date fechaPivote;
	private Integer numAdelantos;
	
	public ReciboIncrementoHqlFilter(Long idOper, Date fechaPivote) {
		super();
		this.idOper = idOper;
		this.fechaPivote = fechaPivote;
	}

	public ReciboIncrementoHqlFilter(Long idOper, Date fechaPivote, Integer numAdelantos) {
		super();
		this.idOper = idOper;
		this.fechaPivote = fechaPivote;
		this.numAdelantos = numAdelantos;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("	select new finanmadrid.persistencia.pojo.amortizacion.SqlRecibo( a.id.operaciones.idOper ");
		stringHqlQuery.append("	, a.id.numeroRecibo ");
		stringHqlQuery.append("	, a.fechaInicio ");
		stringHqlQuery.append("	, a.fechaFin ");
		stringHqlQuery.append("	, max(a.insoluto) ");
		stringHqlQuery.append("	, max(a.amortizacion) + max(a.extra) - sum(case when ca.amortizacion is null then 0 else ca.amortizacion end)  ");
		stringHqlQuery.append("	, max(a.interes) - sum(case when ca.interes is null then 0 else ca.interes end)  ");
		stringHqlQuery.append("	, max(a.iva) - sum(case when ca.iva is null then 0 else ca.iva end)  ");
		stringHqlQuery.append("	, max(a.amortizacion) + max(a.extra) + max(a.interes) +max(a.iva) ");
		
		stringHqlQuery.append("	) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Amortizaciones as a ");
		stringHqlQuery.append("left join a.cobrosAmortizacions as ca ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where a.id.operaciones.idOper = :idOper ");
		
		if (numAdelantos != null) {
			stringHqlQuery.append("and a.fechaFin between last_day(trunc(:fechaPivote)) and add_months(last_day(trunc(:fechaPivote)),:numAdelantos-1) ");
		} else {
			stringHqlQuery.append("and a.fechaFin >= last_day(trunc(:fechaPivote)) ");
		}

		stringHqlQuery.append("group by a.id.operaciones.idOper, a.id.numeroRecibo, a.fechaInicio, a.fechaFin ");
		
		stringHqlQuery.append("having  ");
		stringHqlQuery.append("( sum(case when ca.amortizacion is null then 0 else ca.amortizacion end) ");
		stringHqlQuery.append("+ sum(case when ca.interes is null then 0 else ca.interes end) ");
		stringHqlQuery.append("+ sum(case when ca.iva is null then 0 else ca.iva end)) <= 0 ");
		stringHqlQuery.append("order by a.id.numeroRecibo asc ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		 query.setParameter("idOper",idOper);
		 query.setParameter("fechaPivote",fechaPivote);
		 
		 if (numAdelantos != null) {
			 query.setParameter("numAdelantos",numAdelantos);
		 }
		 
	}

}
