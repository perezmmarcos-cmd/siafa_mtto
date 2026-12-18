package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTCalidadBitacora implements java.io.Serializable {
	private Long idCalidadBitacora;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatfTCatStatusCalidad fmatfTCatStatusCalidad;
	private CatUsuarios catUsuarios;
	private String descripcion;
	private Date fechaProgramacion;
	private Date fechaAnalisis;

	public FmatfTCalidadBitacora() {
		super();
	}

	
	
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	public FmatfTCalidadBitacora(Long idCalidadBitacora) {
		this.idCalidadBitacora = idCalidadBitacora;
	}
	
	public Date getFechaAnalisis() {
		return fechaAnalisis;
	}

	public void setFechaAnalisis(Date fechaAnalisis) {
		this.fechaAnalisis = fechaAnalisis;
	}

	public FmatfTCatStatusCalidad getFmatfTCatStatusCalidad() {
		return fmatfTCatStatusCalidad;
	}
	public void setFmatfTCatStatusCalidad(
			FmatfTCatStatusCalidad fmatfTCatStatusCalidad) {
		this.fmatfTCatStatusCalidad = fmatfTCatStatusCalidad;
	}
	public Long getIdCalidadBitacora() {
		return idCalidadBitacora;
	}
	public void setIdCalidadBitacora(Long idCalidadBitacora) {
		this.idCalidadBitacora = idCalidadBitacora;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Date getFechaProgramacion() {
		return fechaProgramacion;
	}
	public void setFechaProgramacion(Date fechaProgramacion) {
		this.fechaProgramacion = fechaProgramacion;
	}
	
	
	
	
	
}
