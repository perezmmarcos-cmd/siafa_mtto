package finanmadrid.persistencia.filters.amortizaciones;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosNoExigiblesSqlFilter extends SqlFilter {

	private Long idOper;
	private Date fechaCobro;
	

	public RecibosNoExigiblesSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public RecibosNoExigiblesSqlFilter(Long idOper, Date fechaCobro) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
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
//		stringSqlQuery.append("     , add_months(last_day(a.fecha_fin),-1)+1 fecha_inicio ");
//		stringSqlQuery.append("     , last_day(a.fecha_fin) fecha_fin ");
		stringSqlQuery.append("     , a.fecha_inicio ");
		stringSqlQuery.append("     , a.fecha_fin ");

		stringSqlQuery.append("     , min(a.insoluto) insoluto ");
		//stringSqlQuery.append("     , max(a.numero_recibo) numero_recibo ");
		stringSqlQuery.append("     , sum(a.amortizacion) capital ");
		stringSqlQuery.append("     , sum(a.extra) extraordinario ");
		stringSqlQuery.append("     , sum(a.interes) interes ");
		stringSqlQuery.append("     , sum(a.iva) iva ");
		stringSqlQuery.append("     , sum(a.amortizacion + a.extra + a.interes+ a.iva) mensualidad ");
		stringSqlQuery.append("    from amortizaciones a ");
		stringSqlQuery.append("    group by a.id_oper, a.numero_recibo, a.fecha_inicio , a.fecha_fin ");
		stringSqlQuery.append(") am on op.id_oper = am.id_oper ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		//stringSqlQuery.append("where am.interes > 0 ");
		
		String aux = "where ";
		if (idOper != null) {
			stringSqlQuery.append(aux + "op.id_oper = :idOper ");
			aux = "and ";
		}
		if (fechaCobro != null) {
			stringSqlQuery.append(aux + "last_day(trunc(am.fecha_fin)) >= trunc(:fechaCobro) ");
		}
				
		stringSqlQuery.append("order by am.fecha_fin ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper != null) {
			query.setParameter("idOper",idOper);
		}
		 
		 if (fechaCobro != null) {
			 query.setParameter("fechaCobro",fechaCobro);	 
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
