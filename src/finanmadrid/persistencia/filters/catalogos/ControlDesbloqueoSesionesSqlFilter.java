package finanmadrid.persistencia.filters.catalogos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoSesiones;

public class ControlDesbloqueoSesionesSqlFilter extends SqlFilter {
	public enum OpcionesSesion{CONSULTAR,UPDATE_SESIONES};
	private OpcionesSesion procesamientoSesiones;

	private Long   controlConteo;
	private Long   idUsuario;
	private String usuario;
	

	public ControlDesbloqueoSesionesSqlFilter(
			Long controlConteo, Long idUsuario, String usuario) {
		super();
		this.controlConteo = controlConteo;
		this.idUsuario = idUsuario;
		this.usuario = usuario;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlControlDesbloqueoSesiones.class);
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
		switch(procesamientoSesiones)
		{
		case CONSULTAR:
			stringSqlQuery.append("	select  ");
			stringSqlQuery.append("	bita.id_bitacora_logeo  ");
			stringSqlQuery.append("	,bita.id_tipo_sesion  ");
			stringSqlQuery.append("	,cu.id_usuario  ");
			stringSqlQuery.append("	,cu.usuario  ");
			stringSqlQuery.append("	,bita.control_sesiones  ");
			stringSqlQuery.append("	,da.nombre||' '||' '||da.paterno||' '||da.materno nombre_completo  ");
			stringSqlQuery.append("	,case when (cat.descripcion='SESION_INACTIVA') then 'SESION_OCUPADA' else '' end as descripcion ");
			stringSqlQuery.append("	,bita.fecha_ultima_sesion  ");
			break;
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		switch(procesamientoSesiones)
		{
		case CONSULTAR:

			stringSqlQuery.append("	from fmatf_t_bitacora_logeo bita ");
			stringSqlQuery.append("	inner join cat_usuarios cu on bita.id_usuario = cu.id_usuario ");
			stringSqlQuery.append("	inner join rel_usuario_nivel rel on cu.id_usuario = rel.id_usuario ");
			stringSqlQuery.append("	inner join datos_per_niveles da on rel.id_datos_per_nivel = da.id_datos_per_nivel  ");
			stringSqlQuery.append("	inner join FMATF_T_CAT_TIPO_SESION cat on bita.id_tipo_sesion = cat.id_tipo_sesion   ");
			stringSqlQuery.append("	where bita.id_bitacora_logeo is not null  and bita.id_tipo_sesion > 1  ");
			break;
		case UPDATE_SESIONES:
			stringSqlQuery.append("	update fmatf_t_bitacora_logeo set id_tipo_sesion = 1, control_sesiones = 0, fecha_ultima_sesion = sysdate " +
								  " where  id_tipo_sesion = 2 ");						
			break;
		}
	}

	public Long getControlConteo() {
		return controlConteo;
	}

	public void setControlConteo(Long controlConteo) {
		this.controlConteo = controlConteo;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public OpcionesSesion getProcesamientoSesiones() {
		return procesamientoSesiones;
	}

	public void setProcesamientoSesiones(OpcionesSesion procesamientoSesiones) {
		this.procesamientoSesiones = procesamientoSesiones;
	}
	
	
}
