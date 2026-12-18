package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosNoExigibles2SqlFilter extends SqlFilter {

	private Long idOper;
	private Long numeroRecibo;
	

	public RecibosNoExigibles2SqlFilter(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select am.id_oper, am.numero_recibo, am.fecha_inicio, am.fecha_fin ");
		stringSqlQuery.append(", am.insoluto ");
		stringSqlQuery.append(", am.capital ");
		stringSqlQuery.append(", am.extraordinario ");
		stringSqlQuery.append(", am.interes ");
		stringSqlQuery.append(", am.iva ");
		stringSqlQuery.append(", am.mensualidad ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("inner join ( ");
		stringSqlQuery.append("    select a.id_oper, a.numero_recibo ");
		stringSqlQuery.append("     , a.fecha_inicio ");
		stringSqlQuery.append("     , a.fecha_fin ");
		stringSqlQuery.append("     , min(a.insoluto) insoluto ");
		stringSqlQuery.append("     , sum(a.amortizacion) capital ");
		stringSqlQuery.append("     , sum(a.extra) extraordinario ");
		stringSqlQuery.append("     , sum(a.interes) interes ");
		stringSqlQuery.append("     , sum(a.iva) iva ");
		stringSqlQuery.append("     , sum(a.amortizacion + a.extra + a.interes+ a.iva) mensualidad ");
		stringSqlQuery.append("    from amortizaciones a ");
		stringSqlQuery.append("    where a.id_oper = :idOper  ");
		stringSqlQuery.append("    group by a.id_oper, a.numero_recibo, a.fecha_inicio , a.fecha_fin ");
		stringSqlQuery.append(") am on op.id_oper = am.id_oper ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where am.numero_recibo >= :numeroRecibo ");

		if (idOper != null) {
			stringSqlQuery.append("and op.id_oper = :idOper ");
		}
		
		
//		if (fechaCobro != null) {
//			stringSqlQuery.append(aux + "last_day(trunc(am.fecha_fin)) >= trunc(:fechaCobro) ");
//		}
				
		stringSqlQuery.append("order by am.fecha_fin ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("numeroRecibo",numeroRecibo);	
		
		if (idOper != null) {
			query.setParameter("idOper",idOper);
		}
		 
			  
		 
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRecibo.class);
		
	}

}
