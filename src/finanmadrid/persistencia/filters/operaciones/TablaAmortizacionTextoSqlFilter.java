package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Regresa las mensualidades (capital e interes) de la tabla de amortizacion actual en formato texto.
 * 
 * @author AMARROQUIN
 *
 */
public class TablaAmortizacionTextoSqlFilter extends SqlFilter {

	private Long idOper;
	
	public TablaAmortizacionTextoSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("		select LISTAGG(am.mensualidad, '|') WITHIN GROUP (ORDER BY am.fecha_fin)  mensualidades "); 		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		     
		stringSqlQuery.append("		from ( ");
		stringSqlQuery.append("			select a.id_oper,last_day(a.fecha_fin) fecha_fin ");
		stringSqlQuery.append("			, sum(a.amortizacion + a.extra + a.interes + nvl(m.penalizacion,0)) mensualidad "); 
		stringSqlQuery.append("			from amortizaciones a ");
		stringSqlQuery.append("			left join ( ");
		stringSqlQuery.append("				select p.id_oper, p.aux_1 recibo, sum(cp.importe) penalizacion "); 
		stringSqlQuery.append("				from penalizaciones p ");
		stringSqlQuery.append("				inner join cobros_penalizacion cp on p.id_penalizacion = cp.id_penalizacion ");   
		stringSqlQuery.append("				group by p.id_oper, p.aux_1 ");
		stringSqlQuery.append("			) m on a.id_oper = m.id_oper and a.numero_recibo = m.recibo ");     
		stringSqlQuery.append("			group by a.id_oper,last_day(a.fecha_fin) ");
		stringSqlQuery.append("			order by a.id_oper,last_day(a.fecha_fin) ");
		stringSqlQuery.append("		) am ");
		stringSqlQuery.append("		group by am.id_oper ");            
 		
			
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where op.id_oper = :idOper ");	
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);	
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		
		
	}

}
