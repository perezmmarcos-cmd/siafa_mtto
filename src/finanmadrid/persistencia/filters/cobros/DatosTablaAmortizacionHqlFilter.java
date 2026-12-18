package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class DatosTablaAmortizacionHqlFilter extends HqlFilter {

	private Long idOper;

	public DatosTablaAmortizacionHqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
//		stringHqlQuery.append("	select  ");
		stringHqlQuery.append("	select new finanmadrid.beans.amortizador.PlazosBean( ");
		stringHqlQuery.append("   a.id.operaciones.idOper ");
//		stringHqlQuery.append("	, max( CASE WHEN a.id.numeroRecibo = 1 THEN add_months(a.fechaFin , -1) END)+1 "); // fecha_inicio
		stringHqlQuery.append("	, max( CASE WHEN a.id.numeroRecibo = 1 THEN a.fechaFin  END)+1 "); // primer_exigible 	
		stringHqlQuery.append("	, max( a.fechaFin )+1 "); // ultimo_exigible
		stringHqlQuery.append("	, ceil(months_between(max( a.fechaFin ), add_months(max( CASE WHEN a.id.numeroRecibo = 1 THEN a.fechaFin  END), -1))) "); //plazo_actual
		stringHqlQuery.append("	, case when max( a.fechaFin ) > last_day(sysdate) then ceil(months_between(max( a.fechaFin ), add_months(min(case when ca.id.detCobros is null then a.fechaFin else null end), -1))) else 0 end "); //plazo_remanente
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
		stringHqlQuery.append("group by a.id.operaciones.idOper ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		 query.setParameter("idOper",idOper);
	}

}
