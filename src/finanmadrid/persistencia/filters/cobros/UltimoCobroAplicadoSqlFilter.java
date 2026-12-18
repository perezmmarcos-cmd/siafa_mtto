package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class UltimoCobroAplicadoSqlFilter extends SqlFilter {
	
	
	public UltimoCobroAplicadoSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select max(dc.fecha_aplicacion) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cobros c ");
		stringSqlQuery.append("inner join det_cobros dc on c.id_cobro = dc.id_cobro and dc.fecha_aplicacion is not null ");
		stringSqlQuery.append("inner join cobros_amortizacion ca on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("where dc.id_tipo_aplicacion_cobro in (1,2,3,4,5,6,11,12) ");
		stringSqlQuery.append("and ( ");
			stringSqlQuery.append("dc.id_det_cobro in ( select ca.id_det_cobro from cobros_amortizacion ca ) ");
			stringSqlQuery.append("or dc.id_det_cobro in (select cp.id_det_cobro from cobros_penalizacion cp) ");
		stringSqlQuery.append(") ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
	}

}
