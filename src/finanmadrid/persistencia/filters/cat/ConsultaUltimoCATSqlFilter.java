package finanmadrid.persistencia.filters.cat;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Regresa el calculo mas reciente de CAT registrado en el periodo dado
 * 
 * @author AMARROQUIN
 *
 */
public class ConsultaUltimoCATSqlFilter extends SqlFilter{
	
	
	private Long idOper;
	private Long periodo;
	
	public ConsultaUltimoCATSqlFilter(Long idOper, Long periodo) {
		super();
		this.idOper = idOper;
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select  max(ccd.cat) keep (dense_rank first order by cc.fecha desc) cat ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_calculo_cat_detalle ccd ");
		stringSqlQuery.append("inner join fmatf_t_calculo_cat cc on ccd.id_cat = cc.id_cat ");	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where ccd.id_oper = :idOper ");
		stringSqlQuery.append("and cc.id_periodo = :periodo ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		query.setParameter("periodo", periodo);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by ccd.id_oper ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		
	}
}
