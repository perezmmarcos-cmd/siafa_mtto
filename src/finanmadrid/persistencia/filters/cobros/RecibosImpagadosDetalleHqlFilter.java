package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosImpagadosDetalleHqlFilter extends HqlFilter {

	private Long idOper;
	private Date fechaCobro;
	private Long numeroRecibo;
	

	public RecibosImpagadosDetalleHqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public RecibosImpagadosDetalleHqlFilter(Long idOper, Date fechaCobro) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
	}
	
	public RecibosImpagadosDetalleHqlFilter(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("	select new finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle( ad.id.idOper ");
		stringHqlQuery.append("	, ad.id.numeroRecibo ");
		stringHqlQuery.append("	, ad.id.idAccesorio ");
		
		stringHqlQuery.append("	, ad.fechaInicio ");
		stringHqlQuery.append("	, ad.fechaFin ");
		
		stringHqlQuery.append("	, max(ad.insoluto) ");
		stringHqlQuery.append("	, max(ad.capital) + max(ad.extraordinario) - sum(case when cad.capital is null then 0 else cad.capital end)  ");
		stringHqlQuery.append("	, max(ad.interes) - sum(case when cad.interes is null then 0 else cad.interes end)  ");
		stringHqlQuery.append("	, max(ad.iva) - sum(case when cad.iva is null then 0 else cad.iva end)  ");
		stringHqlQuery.append("	, max(ad.capital) + max(ad.extraordinario) + max(ad.interes) + max(ad.iva) ");
		stringHqlQuery.append("	) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from FmatfTAmortizacionesDetalle as ad ");
		stringHqlQuery.append("left join ad.fmatfTCobroAmortizaDetalles as cad ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where ad.id.idOper = :idOper ");
		
		if (fechaCobro != null) {
			stringHqlQuery.append("and trunc(ad.fechaFin) < trunc(:fechaCobro) ");
		}
		
		if (numeroRecibo != null) {
			stringHqlQuery.append("and ad.id.numeroRecibo = :numeroRecibo ");
		}
				
		stringHqlQuery.append("group by ad.id.idOper, ad.id.numeroRecibo, ad.id.idAccesorio, ad.fechaInicio, ad.fechaFin ");
		stringHqlQuery.append("having (max(ad.capital) + max(ad.extraordinario) + max(ad.interes) + max(ad.iva)) ");
		stringHqlQuery.append("- (sum(case when cad.capital is null then 0 else cad.capital end) ");
		stringHqlQuery.append("+ sum(case when cad.interes is null then 0 else cad.interes end) ");
		stringHqlQuery.append("+ sum(case when cad.iva is null then 0 else cad.iva end)) >= 0.000001");
		stringHqlQuery.append("order by ad.id.numeroRecibo, ad.id.idAccesorio desc ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		 query.setParameter("idOper",idOper);
		 
		 if (fechaCobro != null) {
			 query.setParameter("fechaCobro",fechaCobro);	 
		 }
		 
		 if (numeroRecibo != null) {
			 query.setParameter("numeroRecibo",numeroRecibo);
		 }
	}

}
