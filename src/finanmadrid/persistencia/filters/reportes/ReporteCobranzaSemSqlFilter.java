package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranzaSem;

public class ReporteCobranzaSemSqlFilter extends SqlFilter {
	private String fechaInicio;
	private String fechaFin;
	
	public ReporteCobranzaSemSqlFilter(String fechaInicio, String fechaFin){
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteCobranzaSem.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select to_number(op.numero_contrato) contrato ");
		stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente ");
		stringSqlQuery.append(" , cso.descripcion estatus ");
		stringSqlQuery.append(" , op.id_propietario ");
		stringSqlQuery.append(" , sum(nvl(exg.mensualidad,0))  exigible ");
		stringSqlQuery.append(" , sum(nvl(cbr.cobros,0)) cobros ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (18,21,9,7,8,19,20,23,25) ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append(" select a.id_oper "); 
		stringSqlQuery.append(" , sum(nvl(case when a.interes > 0 then a.amortizacion + a.extra + a.interes + a.iva else 0 end,0)) mensualidad "); 
		stringSqlQuery.append(" from  amortizaciones a  ");
		stringSqlQuery.append(" where trunc(a.fecha_fin) between to_date('"+ fechaInicio +"','dd/mm/yyyy') and to_date('"+ fechaFin +"','dd/mm/yyyy') ");
		stringSqlQuery.append(" and a.interes > 0 ");
		stringSqlQuery.append(" group by a.id_oper ");
		stringSqlQuery.append(" ) exg on op.id_oper = exg.id_oper ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select a.id_oper ");
		stringSqlQuery.append(" , sum(nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0)) cobros ");
		stringSqlQuery.append(" from cobros_amortizacion ca  ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo and a.interes > 0 and  a.fecha_fin between to_date('"+ fechaInicio +"','dd/mm/yyyy') and to_date('" + fechaFin+ "','dd/mm/yyyy') ");
		stringSqlQuery.append(" inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append(" inner join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append(" group by a.id_oper  ");
		stringSqlQuery.append(" ) cbr on op.id_oper = cbr.id_oper ");
		stringSqlQuery.append(" group by to_number(op.numero_contrato) ");
		stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END, cso.descripcion, op.id_propietario ");
		stringSqlQuery.append(" order by op.id_propietario asc, to_number(op.numero_contrato) ");
	}
}
