package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosPorAdelantarDetalleHqlFilter extends HqlFilter {

	private Long idOper;
	private Date fechaCobro;
	private Integer numAdelantos;
	private Date fechaTopeContingencia;
	public RecibosPorAdelantarDetalleHqlFilter(Long idOper, Date fechaCobro) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
	}

	public RecibosPorAdelantarDetalleHqlFilter(Long idOper, Date fechaCobro, Integer numAdelantos) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
		this.numAdelantos = numAdelantos;
	}
	
	
	public RecibosPorAdelantarDetalleHqlFilter(Long idOper, Date fechaCobro,
			Integer numAdelantos, Date fechaTopeContingencia) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
		this.numAdelantos = numAdelantos;
		this.fechaTopeContingencia = fechaTopeContingencia;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("	select new finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle( a.id.idOper ");
		stringHqlQuery.append("	, a.id.numeroRecibo ");
		stringHqlQuery.append("	, a.id.idAccesorio ");
		
		stringHqlQuery.append("	, a.fechaInicio ");
		stringHqlQuery.append("	, a.fechaFin ");
		
		stringHqlQuery.append("	, max(a.insoluto) ");
		stringHqlQuery.append("	, max(a.capital) + max(a.extraordinario) - sum(case when ca.capital is null then 0 else ca.capital end)  ");
		stringHqlQuery.append("	, max(a.interes) - sum(case when ca.interes is null then 0 else ca.interes end)  ");
		stringHqlQuery.append("	, max(a.iva) - sum(case when ca.iva is null then 0 else ca.iva end)  ");
		stringHqlQuery.append("	, max(a.capital) + max(a.extraordinario) + max(a.interes) +max(a.iva) ");
		
		stringHqlQuery.append("	) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from FmatfTAmortizacionesDetalle as a ");
		stringHqlQuery.append("left join a.fmatfTCobroAmortizaDetalles as ca ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where a.id.idOper = :idOper ");
		
		
//		if(fechaTopeContingencia!= null){
//			stringHqlQuery.append("and a.fechaFin between last_day(trunc(:fechaCobro)) and last_day(trunc(:fechaTopeContingencia)) ");
//
//		}else{
			if (numAdelantos != null) {
				stringHqlQuery.append("and a.fechaFin between last_day(trunc(:fechaCobro)) and add_months(last_day(trunc(:fechaCobro)),:numAdelantos-1) ");
			} else {
				stringHqlQuery.append("and a.fechaFin >= last_day(trunc(:fechaCobro)) ");
			}
//		}
		
	
		stringHqlQuery.append("group by a.id.idOper, a.id.numeroRecibo, a.id.idAccesorio, a.fechaInicio, a.fechaFin ");
		
		stringHqlQuery.append("having (max(a.capital) + max(a.extraordinario) + max(a.interes) + max(a.iva)) ");
		stringHqlQuery.append("- (sum(case when ca.capital is null then 0 else ca.capital end) ");
		stringHqlQuery.append("+ sum(case when ca.interes is null then 0 else ca.interes end) ");
		stringHqlQuery.append("+ sum(case when ca.iva is null then 0 else ca.iva end)) >= 0.000001 ");
		stringHqlQuery.append("order by a.id.numeroRecibo asc ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
//		 if(fechaTopeContingencia != null){
//			 query.setParameter("idOper",idOper);
//			 query.setParameter("fechaCobro",fechaCobro);
//			 query.setParameter("fechaTopeContingencia",fechaTopeContingencia);
//					 
//		 }else{
			 query.setParameter("idOper",idOper);
			 query.setParameter("fechaCobro",fechaCobro);
			 if (numAdelantos != null) {
				 query.setParameter("numAdelantos",numAdelantos);
			 }
			 
//		 }
		 
	}

}
