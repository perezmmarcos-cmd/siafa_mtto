package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.FmatfTConfigPolOracle;
import finanmadrid.persistencia.pojo.reportes.ReportePolizasPrev;

public class ReportePolizasPrevACSqlFilter extends SqlFilter {

	private Long periodo;
	FmatfTConfigPolOracle configuracion;
	
	
	public ReportePolizasPrevACSqlFilter(Long periodo, FmatfTConfigPolOracle configuracion){
		this.periodo = periodo;
		this.configuracion= configuracion;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select "+periodo+" periodo  "
				+ "                     , '"+configuracion.getColumnaTabla()+"\t"+configuracion.getId().getCuenta()+configuracion.getId().getEtapa()+configuracion.getId().getCartera()+ "' ID "
				+ "						, '"+configuracion.getProceso()+"' proceso");
		stringSqlQuery.append(" , '"+configuracion.getId().getCuenta()+"' cuenta  "); 
		stringSqlQuery.append(" , '"+configuracion.getDescripcion() +"' descripcion "); 
		stringSqlQuery.append(" , '"+configuracion.getId().getEtapa() +"' etapa ");
		
		if("ABONO".equals(configuracion.getNaturaleza())) {
			 
			stringSqlQuery.append(" ,  nvl(sum(nvl(case when (ac.id_cuenta in ('"+configuracion.getColumnaTabla()+"')) then case ac.naturaleza when 'C' then  ac.importe * -1 else ac.importe end else 0 end, 0)),0) abono  ");
			stringSqlQuery.append(" , 0  cargo ");
		}else {
			stringSqlQuery.append(" ,  nvl(sum(nvl(case when (ac.id_cuenta in ('"+configuracion.getColumnaTabla()+"')) then case ac.naturaleza when 'C' then  ac.importe * -1 else ac.importe end else 0 end, 0)),0) cargo  ");
			stringSqlQuery.append(" , 0  abono ");
		}
		
//		if(configuracion.getCondicion().contains("CONSUMO")) {
			stringSqlQuery.append(" ,'"+configuracion.getId().getCartera()+"'    cartera ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from asientos_contables ac "
				+ " inner join contabilidad co on ac.id_contabilidad = co.id_contabilidad"
				+ " inner join cat_periodos_contables pc on co.id_periodo = pc.id_periodo"
				+ " inner join cat_transacciones t    on ac.id_transaccion = t.id_transaccion"
				+ " inner join cat_procesos cp    on t.id_proceso = cp.id_proceso"
				+ " inner join operaciones op    on ac.id_oper = op.id_oper");
				
				if("cobros".equals(configuracion.getProceso())) {
					stringSqlQuery.append("   left outer join det_cobros dc    on ac.referencia = dc.id_det_cobro "
							+ "  left outer join cobros c    on dc.id_cobro = c.id_cobro ");					
				}
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where ac.importe > 0 "
				+ " and ac.id_cuenta in ('"+configuracion.getColumnaTabla()+"') "
				+ "   and op.id_propietario in (1) "
				+ "   and co.id_periodo = '"+ this.periodo+"' " );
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



