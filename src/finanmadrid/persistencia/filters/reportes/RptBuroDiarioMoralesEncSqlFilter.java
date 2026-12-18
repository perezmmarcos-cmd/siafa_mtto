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
 * 
 * @author amarroqu
 *
 */
public class RptBuroDiarioMoralesEncSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	private Long periodo;
	private SqlBuroDiarioMoralesSumatoriaIntf sumatoria;
	
	public RptBuroDiarioMoralesEncSqlFilter(final String fecha, final String id_propietario, final Long periodo, final SqlBuroDiarioMoralesSumatoriaIntf sumatoria){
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
		
		//Encabezado
		stringSqlQuery.append(" select -1 id_oper, ");
		stringSqlQuery.append("       "+periodo+" id_periodo, ");
		stringSqlQuery.append("       f_format_morales('BNCPM', 'HD', 5, 'T')||   ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("       f_format_morales('2272', '00', 4, 'N')|| ");
		}else{
			stringSqlQuery.append("       f_format_morales('3111', '00', 4, 'N')|| ");
		}
		stringSqlQuery.append("       f_format_morales('0000', '01', 4, 'N')|| ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("       f_format_morales('005', '02', 3, 'T')|| ");
		}else{
			stringSqlQuery.append("       f_format_morales('001', '02', 3, 'T')|| ");
		}
		stringSqlQuery.append("       f_format_morales('1', '03', 1, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(TO_CHAR(TO_DATE('"+fecha+"','DDMMRRRR'),'DDMMRRRR'), '04', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(TO_CHAR(TO_DATE('"+fecha+"','DDMMRRRR'),'MMRRRR'), '05', 6, 'N')|| ");
		stringSqlQuery.append("       f_format_morales('05','06', 2, 'N') || ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("       f_format_morales('FINANMADRID','07', 75, 'T') || ");
		}else{
			stringSqlQuery.append("       f_format_morales('CI BANCO','07', 75, 'T') || ");
		}
		stringSqlQuery.append("       f_format_morales(' ', '08', 52, 'T') Linea ");
		stringSqlQuery.append("     from dual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	

}
