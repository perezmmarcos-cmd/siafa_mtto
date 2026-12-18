package finanmadrid.dominio.servicios.wsRest.pojo;

import java.io.Serializable;
import java.util.Date;

import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.annotate.JsonProperty;

//@JsonAutoDetect
public class ClienteRes implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 8198941379084222789L;
//	@JsonProperty
	private Long idPersona;
//	@JsonProperty
	private String paterno;
//	@JsonProperty
	private String materno;
//	@JsonProperty
	private String rfc;
//	@JsonProperty
	private Integer idPuc;

	private String nombre;
	private Respuesta respuesta;

	private String bloqueoPermanenteDescripcion;


	public String getBloqueoPermanenteDescripcion() {
		return bloqueoPermanenteDescripcion;
	}
	public void setBloqueoPermanenteDescripcion(String bloqueoPermanenteDescripcion) {
		this.bloqueoPermanenteDescripcion = bloqueoPermanenteDescripcion;
	}
	public Respuesta getRespuesta() {
		return respuesta;
	}
	public void setRespuesta(Respuesta respuesta) {
		this.respuesta = respuesta;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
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
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public Integer getIdPuc() {
		return idPuc;
	}
	public void setIdPuc(Integer idPuc) {
		this.idPuc = idPuc;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
}
