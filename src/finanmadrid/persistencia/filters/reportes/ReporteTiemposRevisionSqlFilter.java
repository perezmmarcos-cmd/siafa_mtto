package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteTiemposRevision;

public class ReporteTiemposRevisionSqlFilter extends SqlFilter{

	private Date fechaIni = null;
	private Date fechaFin = null;
	
	public ReporteTiemposRevisionSqlFilter(){
		super();
	}
	
	public ReporteTiemposRevisionSqlFilter(Date fechaIni, Date fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteTiemposRevision.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT fbf.id_bitacora_formatopago ");
		stringSqlQuery.append(", fbf.contrato contrato");
		stringSqlQuery.append(", fbf.cliente cliente");
		stringSqlQuery.append(", fbf.oficina oficina");
		stringSqlQuery.append(", fbf.area area");
		stringSqlQuery.append(", fbf.fecha_inicial fecha_inicio");
		stringSqlQuery.append(", fbf.fecha_final fecha_fin");
		stringSqlQuery.append(", fbf.duracion duracion");
		stringSqlQuery.append(", fcf.descripcion estatus ");
		stringSqlQuery.append(", nvl(da.nombre,'')||' '||nvl(da.paterno,'')||' '||nvl(da.materno,'') formalizador  ");
		stringSqlQuery.append(", fcr.descripcion motivo   ");
	
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_bitacora_formatopago fbf ");
		stringSqlQuery.append("inner join fmatf_t_cat_rechazos fcr on fcr.id_rechazo = fbf.id_rechazo ");
		stringSqlQuery.append("left join cat_usuarios usu on fbf.id_usuario = usu.id_usuario ");
		stringSqlQuery.append("left join rel_usuario_nivel rela on usu.id_usuario = rela.id_usuario ");
		stringSqlQuery.append("left join datos_per_niveles da on rela.id_datos_per_nivel = da.id_datos_per_nivel ");
		stringSqlQuery.append("inner join fmatf_t_cat_status_formatopago fcf on fcf.id_status_formatopago = fbf.id_estatus_formatopago ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(fechaIni != null && fechaFin != null){
			stringSqlQuery.append("where TRUNC(fbf.fecha_inicial) >= :fechaIni and TRUNC(fecha_final) <= :fechaFin ");
			stringSqlQuery.append("order by fbf.contrato, fbf.fecha_inicial ");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(fechaIni != null){
			query.setParameter("fechaIni", fechaIni);
		}
		if(fechaFin != null){
			query.setParameter("fechaFin", fechaFin);
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
