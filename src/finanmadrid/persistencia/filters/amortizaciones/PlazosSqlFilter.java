/**
 * 
 */
package finanmadrid.persistencia.filters.amortizaciones;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * @author AMARROQUIN
 *
 */
public class PlazosSqlFilter extends HqlFilter {

	private Long idOper;
	private Date fecha;
	
	public PlazosSqlFilter(Long idOper, Date fecha) {
		super();
		this.idOper = idOper;
		this.fecha = fecha;
	}
	

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("        SELECT new finanmadrid.persistencia.pojo.amortizacion.SqlPlazos(  ");
//		stringHqlQuery.append("        SELECT ");
		stringHqlQuery.append("               a.id.operaciones.idOper ");
		stringHqlQuery.append("             , trunc(max(CASE WHEN a.id.numeroRecibo = 1 THEN add_months(a.fechaFin,-1) else null  END)) "); //fecha_inicio 
		stringHqlQuery.append("             , trunc(max(CASE WHEN a.id.numeroRecibo = 1 THEN add_months(a.fechaFin,0) else null END)) "); //primer_exigible 
		stringHqlQuery.append("             , trunc(max(add_months(a.fechaFin,0))) "); //ultimo_exigible 
		stringHqlQuery.append("           	, ceil(months_between(max( a.fechaFin ), add_months(max( CASE WHEN a.id.numeroRecibo = 1 THEN a.fechaFin  END), -1))) "); //plazo_actual 
		stringHqlQuery.append("             , case when max( a.fechaFin ) > last_day(:fecha) then ceil(months_between(max( a.fechaFin ), add_months(last_day(trunc(:fecha)), -1))) else 0 end "); //plazo_remanente
		stringHqlQuery.append(" )");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("        FROM finanmadrid.persistencia.pojo.Amortizaciones a  ");
		stringHqlQuery.append("        left join a.cobrosAmortizacions ca  ");

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("        where a.id.operaciones.idOper = :idOper ");
		stringHqlQuery.append("        group by a.id.operaciones.idOper ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		query.setParameter("fecha", fecha);

	}

}
