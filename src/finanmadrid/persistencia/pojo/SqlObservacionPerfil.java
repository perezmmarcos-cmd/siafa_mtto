package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * @author MCHAVEZ 
 */
public class SqlObservacionPerfil implements java.io.Serializable {

	private static final long serialVersionUID = -2193252471951508544L;

	public static final String ID = "idObservacionOperacion";
	// Fields

	private Long idObservacionOperacion;
	private Date fechaObservacion;
	private String observacion;
	private String usuario;
	private String perfil;
	
	// Constructors

	/** default constructor */
	public SqlObservacionPerfil() {
	}

	/** full constructor */
	public SqlObservacionPerfil(Long idObservacionOperacion, Date fechaObservacion, String observacion, String usuario, String perfil) {
		this.idObservacionOperacion = idObservacionOperacion;
		this.fechaObservacion = fechaObservacion;
		this.observacion = observacion;
		this.usuario = usuario;
		this.perfil = perfil;
	}

	// Property accessors

	public Long getIdObservacionOperacion() {
		return this.idObservacionOperacion;
	}

	public void setIdObservacionOperacion(Long idObservacionOperacion) {
		this.idObservacionOperacion = idObservacionOperacion;
	}

	public Date getFechaObservacion() {
		return this.fechaObservacion;
	}

	public void setFechaObservacion(Date fechaObservacion) {
		this.fechaObservacion = fechaObservacion;
	}

	public String getObservacion() {
		return this.observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getUsuario() {
		return this.usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPerfil() {
		return perfil;
	}

	public void setPerfil(String perfil) {
		this.perfil = perfil;
	}

}