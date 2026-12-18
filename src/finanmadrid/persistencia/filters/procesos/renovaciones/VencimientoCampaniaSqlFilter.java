package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.seguros.FmatfTSeguimientoRenSeg;

public class VencimientoCampaniaSqlFilter extends SqlFilter {
	
	private Long dias;
	
	public VencimientoCampaniaSqlFilter(Long dias){
		super();
		this.dias = dias;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTSeguimientoRenSeg.class);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	where a.id_status_efectivo is null ");
		stringSqlQuery.append(" and trunc(SYSDATE - ca.fecha_creacion) >= "+dias);
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	 a.id_poliza_seguros ");
		stringSqlQuery.append("	,a.id_poliza_anterior ");
		stringSqlQuery.append("	,a.plazo_total ");
		stringSqlQuery.append("	,a.plazo_remanente ");
		stringSqlQuery.append("	,a.fecha_inicial_credito ");
		stringSqlQuery.append("	,a.fecha_final_credito ");
		stringSqlQuery.append("	,a.mensualidad_anterior ");
		stringSqlQuery.append("	,a.mensualidad_nueva ");
		stringSqlQuery.append("	,a.id_contactado ");
		stringSqlQuery.append("	,a.id_tipo_contacto ");
		stringSqlQuery.append("	,a.id_estatus_seguimiento ");
		stringSqlQuery.append("	,a.id_motivo_rechazo ");
		stringSqlQuery.append("	,a.observaciones ");
		stringSqlQuery.append("	,a.correo_seguimiento ");
		stringSqlQuery.append("	,a.status_envio_correo ");
		stringSqlQuery.append("	,a.id_carga_archivo ");
		stringSqlQuery.append("	,a.id_status_efectivo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from fmatf_t_seguimiento_ren_seg a ");
		stringSqlQuery.append(" inner join fmatf_t_carga_archivo ca on ca.id_carga_archivo = a.id_carga_archivo ");
	}

}
