package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * 
 * @author 
 */
public class VwSolicitanteSimple implements java.io.Serializable {
	
	private static final long serialVersionUID = 7400284486101932190L;
	
	private VwSolicitanteSimpleId id;
	
	private Long idRol;
	private Date fechaActivacion;
	private Long idPuc;
	
	private String paterno;
	private String materno;
	private String nombre;
	private String rfc;
	
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public Long getIdPuc() {
		return idPuc;
	}
	public void setIdPuc(Long idPuc) {
		this.idPuc = idPuc;
	}
	public VwSolicitanteSimpleId getId() {
		return id;
	}
	public void setId(VwSolicitanteSimpleId id) {
		this.id = id;
	}
	public Long getIdRol() {
		return idRol;
	}
	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}


}
