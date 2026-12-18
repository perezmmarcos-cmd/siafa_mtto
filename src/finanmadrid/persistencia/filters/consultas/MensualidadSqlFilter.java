package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Regresa la cuota de cada mensualidad sin IVA, considerando penalizaciones y entregas a capital
 * 
 * @author AMARROQUIN
 *
 */
public class MensualidadSqlFilter  extends SqlFilter{
	private Long idOper;
	private Long recibo;
	
	public MensualidadSqlFilter(Long idOper) {
			super();
			this.idOper = idOper;
	}

	public MensualidadSqlFilter(Long idOper, Long recibo) {
		super();
		this.idOper = idOper;
		this.recibo = recibo;
}

	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("sum(a.amortizacion + a.extra + a.interes + nvl(m.penalizacion,0)) mensualidad ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from amortizaciones a "); 
		stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("select p.id_oper, p.aux_1 recibo, sum(cp.importe) penalizacion ");
			stringSqlQuery.append("from penalizaciones p  ");
			stringSqlQuery.append("inner join cobros_penalizacion cp on p.id_penalizacion = cp.id_penalizacion ");  
			stringSqlQuery.append("group by p.id_oper, p.aux_1 "); 
		stringSqlQuery.append(") m on a.id_oper = m.id_oper and a.numero_recibo = m.recibo ");
		stringSqlQuery.append(" where a.id_oper = :idOper ");
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (recibo != null){
			stringSqlQuery.append(" and a.numero_recibo = :recibo ");	
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		
		if (recibo != null){
			query.setParameter("recibo", recibo);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by last_day(a.fecha_fin) ");
		stringSqlQuery.append(" order by last_day(a.fecha_fin) ");
	}



	
	@Override
	protected void addEntidad(SQLQuery query) {
	}

}
