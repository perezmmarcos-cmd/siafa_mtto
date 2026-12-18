/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaSumatoriaIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class RptBuroDiarioFisicasEncSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	private Long periodo;
	private SqlBuroDiarioFisicaSumatoriaIntf sumatoria;
	
	public RptBuroDiarioFisicasEncSqlFilter(final String fecha, final String id_propietario, final Long periodo, final SqlBuroDiarioFisicaSumatoriaIntf sumatoria){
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
		stringSqlQuery.append(" select -1 id_oper, "+periodo+" id_periodo ");
		stringSqlQuery.append("     ,case when "+id_propietario+" = 1 ");
		stringSqlQuery.append("               then 'INTF14AF24250001FINANMADRID       ' ");
		stringSqlQuery.append("           ||to_char(TO_DATE('"+fecha+"','DDMMRRRR'), 'ddmmrrrr') ");
		stringSqlQuery.append("           ||rpad('0',10,'0') ");
		stringSqlQuery.append("           ||rpad(' ',98,' ') ");
		stringSqlQuery.append("           when "+id_propietario+" = 2 ");
		stringSqlQuery.append("               then 'INTF14BA15450001CIBANCO           ' ");
		stringSqlQuery.append("           ||to_char(TO_DATE('"+fecha+"','DDMMRRRR'), 'ddmmrrrr') ");
		stringSqlQuery.append("           ||rpad('0',10,'0') ");
		stringSqlQuery.append("           ||rpad(' ',98,' ') ");
		
		stringSqlQuery.append("           when "+id_propietario+" = 39 ");
		stringSqlQuery.append("               then 'INTF14BA30560001BANCOPPEL         ' ");
		stringSqlQuery.append("           ||to_char(TO_DATE('"+fecha+"','DDMMRRRR'), 'ddmmrrrr') ");
		stringSqlQuery.append("           ||rpad('0',10,'0') ");
		stringSqlQuery.append("           ||rpad(' ',98,' ') ");
		
		stringSqlQuery.append("           when "+id_propietario+" = 40 ");
		stringSqlQuery.append("               then 'INTF14BA30560001BANCOPPEL         ' ");
		stringSqlQuery.append("           ||to_char(TO_DATE('"+fecha+"','DDMMRRRR'), 'ddmmrrrr') ");
		stringSqlQuery.append("           ||rpad('0',10,'0') ");
		stringSqlQuery.append("           ||rpad(' ',98,' ') ");		
		
		stringSqlQuery.append("               else 'REPORTE SOLO INFORMATIVO PARA MOSTRAR DATOS DE CIBANCO Y FINANMADRID        ' ");
		stringSqlQuery.append("           ||to_char(TO_DATE('"+fecha+"','DDMMRRRR'), 'ddmmrrrr') ");
		stringSqlQuery.append("           ||rpad('0',10,'0') ");
		stringSqlQuery.append("           ||rpad(' ',98,' ') ");
		stringSqlQuery.append("             end Linea ");
		stringSqlQuery.append("    from dual   ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	

}
