package finanmadrid.persistencia.filters.catalogos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoUsuarios;

public class ControlDesbloqueoUsuariosSqlFilter extends SqlFilter {
	public enum Opciones{CONSULTAR, UPDATE_USUARIOS};
	private Opciones procesamiento;
	private String limiteBloqueoUsuarios;
	private Long   controlConteo;
	private Long   idUsuario;
	private String usuario;
	

	public ControlDesbloqueoUsuariosSqlFilter(String limiteBloqueoUsuarios,
			Long controlConteo, Long idUsuario, String usuario) {
		super();
		this.limiteBloqueoUsuarios =limiteBloqueoUsuarios;
		this.controlConteo = controlConteo;
		this.idUsuario = idUsuario;
		this.usuario = usuario;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlControlDesbloqueoUsuarios.class);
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
		switch(procesamiento)
		{
		case CONSULTAR:
			stringSqlQuery.append("	select ");
			stringSqlQuery.append("	 bita.id_bitacora_logeo ");
			stringSqlQuery.append("	,bita.control_conteo ");
			stringSqlQuery.append("	,cu.id_usuario ");
			stringSqlQuery.append("	,cu.usuario ");
			stringSqlQuery.append("	,cat.id_acceso_logeo ");
			stringSqlQuery.append("	,da.nombre||' '||' '||da.paterno||' '||da.materno nombre_completo ");
			stringSqlQuery.append(" ,cat.descripcion ");
			break;
		case UPDATE_USUARIOS:
			stringSqlQuery.append("	update fmatf_t_bitacora_logeo set control_conteo = 0, id_acceso_logeo = 1, fecha_ultimo_acceso = sysdate " +
									"where id_acceso_logeo in (2,3) ");						
			break;
		
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		switch(procesamiento)
		{
		case CONSULTAR:

			stringSqlQuery.append("	from fmatf_t_bitacora_logeo bita");
			stringSqlQuery.append("	inner join cat_usuarios cu on bita.id_usuario = cu.id_usuario");
			stringSqlQuery.append("	inner join rel_usuario_nivel rel on cu.id_usuario = rel.id_usuario");
			stringSqlQuery.append("	inner join datos_per_niveles da on rel.id_datos_per_nivel = da.id_datos_per_nivel ");
			stringSqlQuery.append("	inner join fmatf_t_cat_acceso_logeo cat on bita.id_acceso_logeo = cat.id_acceso_logeo  ");
			stringSqlQuery.append("	where bita.id_bitacora_logeo is not null  and bita.id_acceso_logeo in (2,3)");
			break;
		}
		
	}

	public String getLimiteBloqueoUsuarios() {
		return limiteBloqueoUsuarios;
	}

	public void setLimiteBloqueoUsuarios(String limiteBloqueoUsuarios) {
		this.limiteBloqueoUsuarios = limiteBloqueoUsuarios;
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

	public Opciones getProcesamiento() {
		return procesamiento;
	}

	public void setProcesamiento(Opciones procesamiento) {
		this.procesamiento = procesamiento;
	}
	
}
