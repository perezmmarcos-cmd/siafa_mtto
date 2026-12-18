/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioMoralesSumatoriaIntf;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class RptBuroDiarioMoralesFinSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	private Long periodo;
	private SqlBuroDiarioMoralesSumatoriaIntf sumatoria;
	
	public RptBuroDiarioMoralesFinSqlFilter(final String fecha, final String id_propietario, final Long periodo, final SqlBuroDiarioMoralesSumatoriaIntf sumatoria){
		this.id_propietario = id_propietario;
		this.fecha = fecha;
		this.periodo = periodo;
		this.sumatoria = sumatoria;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBuroDiarioIntf.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		//Fin de archivo
		stringSqlQuery.append("    select 999999 id_oper, ");
		stringSqlQuery.append("      "+periodo+" id_periodo, ");
		stringSqlQuery.append("      f_format_morales('TS', 'TS', 2, 'T')|| ");
		stringSqlQuery.append("      f_format_morales("+sumatoria.getCountIdOper()+", '00', 7, 'N')|| ");
		stringSqlQuery.append("      f_format_morales("+sumatoria.getSumCantidad()+", '01', 30, 'N')|| ");
		stringSqlQuery.append("      f_format_morales(' ', '02', 53, 'T') Linea ");
		stringSqlQuery.append("    from dual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	

}
