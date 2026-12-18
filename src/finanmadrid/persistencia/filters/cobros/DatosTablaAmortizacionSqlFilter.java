	package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DatosTablaAmortizacionSqlFilter extends SqlFilter {
	
	
	
	private final Long idOper;	

	public DatosTablaAmortizacionSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("SELECT a.id_oper ");
//		stringSqlQuery.append("     , max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio ");
		stringSqlQuery.append("     , max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible          ");
		stringSqlQuery.append("     , max( a.FECHA_FIN + 1) ultimo_exigible ");	
		stringSqlQuery.append("   	 , ceil(months_between(max( a.fecha_Fin ), add_months(max( CASE WHEN a.numero_Recibo = 1 THEN a.fecha_Fin  END), -1))) plazo_actual ");
//		stringSqlQuery.append("     , min(case when a.fecha_Fin >= last_day(trunc(sysdate)) then a.fecha_Fin else null end) prox_NO_exigible ");		
//		stringSqlQuery.append("     , min(case when ca.id_oper is null then a.fecha_Fin else null end) prox_NO_exigible_sin_cobro ");
//		stringSqlQuery.append("     , case when max(a.fecha_Fin) > last_day(trunc(sysdate)) then ceil(months_between(max( a.fecha_Fin ), add_months( min(case when ca.id_oper is null then a.fecha_Fin else null end), -1))) else 0 end  plazo_remanente ");
		stringSqlQuery.append("     , case when max(a.fecha_Fin) > last_day(trunc(sysdate)) then ceil(months_between(max( a.fecha_Fin ), add_months( min(case when ca.id_oper is null and a.fecha_Fin >= last_day(trunc(sysdate)) then a.fecha_Fin else null end), -1))) else 0 end  plazo_remanente ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("FROM amortizaciones a  ");
		stringSqlQuery.append("left join cobros_amortizacion ca on a.id_oper = ca.id_oper and a.numero_recibo = ca.numero_recibo ");
		
		
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("where a.id_oper = :idOper ");
		
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idOper", idOper);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by a.id_oper ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosTablaAmortizacion.class);

	}
	
}
