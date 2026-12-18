package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author dhernandez
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class SqlGestionesAutomaticas implements Serializable, Comparable<SqlGestionesAutomaticas> {
	
	private Long id;
	private Long idOper;
	private String usuario;
	private Date fechaGestion;
	private String accion;
	private String respuesta;
	private String seguimiento;
	private String observacion;

	@Override
	public int compareTo(SqlGestionesAutomaticas o) {
		Long indexThis = this.idOper * this.fechaGestion.getTime();
		Long indexO = this.getIdOper() * o.getFechaGestion().getTime();
		int result = 0;
		
		if (indexThis > indexO){
			result = -1;
		}else if (indexThis < indexO){
			result = 1;
		}
		return result;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Date getFechaGestion() {
		return fechaGestion;
	}
	public void setFechaGestion(Date fechaGestion) {
		this.fechaGestion = fechaGestion;
	}
	public String getAccion() {
		return accion;
	}
	public void setAccion(String accion) {
		this.accion = accion;
	}
	public String getRespuesta() {
		return respuesta;
	}
	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}
	public String getSeguimiento() {
		return seguimiento;
	}
	public void setSeguimiento(String seguimiento) {
		this.seguimiento = seguimiento;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	
	
}