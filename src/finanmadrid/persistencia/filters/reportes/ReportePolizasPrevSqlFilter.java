package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.FmatfTConfigPolOracle;
import finanmadrid.persistencia.pojo.reportes.ReportePolizasPrev;

public class ReportePolizasPrevSqlFilter extends SqlFilter {

	private Long periodo;
	FmatfTConfigPolOracle configuracion;
	
	
	public ReportePolizasPrevSqlFilter(Long periodo, FmatfTConfigPolOracle configuracion){
		this.periodo = periodo;
		this.configuracion= configuracion;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select "+periodo+" periodo  "
				+ "                     , '"+configuracion.getId().getIdColumna().toString()+configuracion.getId().getCuenta()+configuracion.getId().getEtapa()+configuracion.getId().getCartera()+"' ID "
				+ "						, '"+configuracion.getProceso()+"' proceso");
		stringSqlQuery.append(" , '"+configuracion.getId().getCuenta()+" ' cuenta  "); 
		stringSqlQuery.append(" , '"+configuracion.getDescripcion() +"' descripcion "); 
		
		if("ABONO".equals(configuracion.getNaturaleza())) {
			stringSqlQuery.append(" ,  to_char(abs(nvl(sum("+ configuracion.getColumnaTabla()+" ),0))) abono  ");
			stringSqlQuery.append(" , 0  cargo ");
		}else {
			stringSqlQuery.append(" ,  to_char(abs(nvl(sum("+ configuracion.getColumnaTabla()+" ),0))) cargo  ");
			stringSqlQuery.append(" , 0  abono ");
		}
		
		if(configuracion.getCondicion().contains("CONSUMO")) {
			stringSqlQuery.append(" ,'CONSUMO'    cartera ");
		}else if(configuracion.getCondicion().contains("COMERCIAL")) {
			stringSqlQuery.append(" ,'COMERCIAL'    cartera ");
		}else {
			stringSqlQuery.append(" ,'AMBAS'    cartera ");
		}
		
		stringSqlQuery.append(" ,'"+configuracion.getId().getEtapa()+"'    etapa ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from FMATF_T_REPORTE_COBRANZA rep_cob ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where rep_cob.id_periodo ="+ periodo+"  ");
		stringSqlQuery.append(  configuracion.getCondicion());
System.out.println("QUERY:" + stringSqlQuery);
	}
	
	@Override
	protected void addOptionalParameters(Query query) {

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReportePolizasPrev.class);
	}
}



