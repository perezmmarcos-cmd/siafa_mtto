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
 * @author MCHAVEZ
 *
 */
public class RptBuroDiarioFisicasFinSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	private Long periodo;
	private SqlBuroDiarioFisicaSumatoriaIntf sumatoria;
	
	public RptBuroDiarioFisicasFinSqlFilter(final String fecha, final String id_propietario, final Long periodo, final SqlBuroDiarioFisicaSumatoriaIntf sumatoria){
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
		
		stringSqlQuery.append("    select 999999 id_oper ");
		stringSqlQuery.append("         , "+periodo+" id_periodo ");
		stringSqlQuery.append("            ,case when "+id_propietario+" = 1 ");
		stringSqlQuery.append("              then ");
		stringSqlQuery.append("                'TRLR'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoPendiente()+", '00000000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoVencido()+", '00000000000000'))|| ");
		stringSqlQuery.append("            '001'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            '000000'|| ");
		stringSqlQuery.append("            rpad('FINANMADRID', 16, ' ')|| ");
		//stringSqlQuery.append("            rpad('AV.MAGNOCENTRO NO5 COL. CENTRO URBANO INTERLOMAS 52760 HUIXQUILUCAN, EDO. DE MEXICO MEXICO', 160, ' ') ");
		stringSqlQuery.append("            rpad('BLVD. MANUEL AVILA CAMACHO NO50 4TO Y 5TO PISO COL. LOMAS DE CHAPULTEPEC MIGUEL HIDALGO 11000 CIUDAD DE MEXICO', 160, ' ') ");
		stringSqlQuery.append("            when "+id_propietario+" = 2 ");
		stringSqlQuery.append("              then ");
		stringSqlQuery.append("                'TRLR'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoPendiente()+", '00000000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoVencido()+", '00000000000000'))|| ");
		stringSqlQuery.append("            '001'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            '000000'|| ");
		stringSqlQuery.append("            rpad('CIBANCO', 16, ' ')|| ");
		stringSqlQuery.append("            rpad('AV.DE LAS PALMAS NO215 COL. LOMAS DE CHAPULTEPEC MIGUEL HIDALGO 11000 CIUDAD DE MEXICO', 160, ' ') ");
		
		stringSqlQuery.append("            when "+id_propietario+" = 39 ");
		stringSqlQuery.append("              then ");
		stringSqlQuery.append("                'TRLR'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoPendiente()+", '00000000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoVencido()+", '00000000000000'))|| ");
		stringSqlQuery.append("            '001'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            '000000'|| ");
		stringSqlQuery.append("            rpad('BANCOPPEL', 16, ' ')|| ");
		stringSqlQuery.append("            rpad('AV. INSURGENTES SUR, COL ESCANDON No. EXT. 553 INTERIOR DESP. 601 CP. 11800', 160, ' ') ");
		
		stringSqlQuery.append("            when "+id_propietario+" = 40 ");
		stringSqlQuery.append("              then ");
		stringSqlQuery.append("                'TRLR'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoPendiente()+", '00000000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoVencido()+", '00000000000000'))|| ");
		stringSqlQuery.append("            '001'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            '000000'|| ");
		stringSqlQuery.append("            rpad('BANCOPPEL', 16, ' ')|| ");
		stringSqlQuery.append("            rpad('AV. INSURGENTES SUR, COL ESCANDON No. EXT. 553 INTERIOR DESP. 601 CP. 11800', 160, ' ') ");		
		
		stringSqlQuery.append("              else ");
		stringSqlQuery.append("                'TRLR'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoPendiente()+", '00000000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getSumSaldoVencido()+", '00000000000000'))|| ");
		stringSqlQuery.append("            '001'|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            trim(to_char("+sumatoria.getCountIdOper()+", '000000000'))|| ");
		stringSqlQuery.append("            '000000'|| ");
		stringSqlQuery.append("            rpad('FINANMADRID', 16, ' ')|| ");
		stringSqlQuery.append("            rpad('FINANMADRID-AV.MAGNOCENTRO    CIBANCO-AV.DE LAS PALMAS', 160, ' ') ");
		stringSqlQuery.append("            end Linea ");
		stringSqlQuery.append("    from dual  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	

}
