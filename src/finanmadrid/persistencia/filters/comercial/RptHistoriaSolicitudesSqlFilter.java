package finanmadrid.persistencia.filters.comercial;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptHistoriaSolicitudes;
/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptHistoriaSolicitudesSqlFilter  extends SqlFilter{
	
	private Long idPeriodoInicio;
	private Long idPeriodoFin
	;
	
	
	
	public RptHistoriaSolicitudesSqlFilter(Long idPeriodoInicio,Long idPeriodoFin) {
		super();
		this.idPeriodoInicio = idPeriodoInicio;
		this.idPeriodoFin = idPeriodoFin;
	}

	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select vfpc.ID_PERIODO, to_char(po.fecha_entrada,'mm-yyyy') mes ");
		stringSqlQuery.append(", count(*) no_solicitudes_ingresadas ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'VIGENTE' then 1 else 0 end) vigentes ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'LIQUIDADO' then 1 else 0 end) liquidados ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'RECHAZADO' then 1 else 0 end) rechazados ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'CANCELADO' then 1 else 0 end) cancelados ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'ANULADO' then 1 else 0 end) anulados ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'RECONSIDERAR' then 1 else 0 end) reconsiderar ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'CONDICIONADA' then 1 else 0 end) condicionada ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'INGRESADA' then 1 else 0 end) ingresada ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'PARCIAL' then 1 else 0 end) parcial ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'APROBADO' then 1 else 0 end) aprobado ");
		stringSqlQuery.append(", sum(case when cso.descripcion = 'IMPRESO' then 1 else 0 end) impreso ");
		
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospecto_operaciones po ");
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on trunc(last_day(po.fecha_entrada)) = vfpc.Fecha_fin ");
			
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where vfpc.ID_PERIODO between :idPeriodoInicio and :idPeriodoFin ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idPeriodoInicio", idPeriodoInicio);
		query.setParameter("idPeriodoFin", idPeriodoFin);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by vfpc.ID_PERIODO, to_char(po.fecha_entrada,'mm-yyyy') ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptHistoriaSolicitudes.class);
	}
}
