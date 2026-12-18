package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class SQLObserv implements java.io.Serializable {
	
	private Long idObservacionOperacion;
	private Date fechaObservacion;
	private String observacion;
	private String usuario;
	
	public SQLObserv(){
		
	}
	
	///Full constructor
	
	public SQLObserv(Long idObservacionOperacion, Date fechaObservacion, String observacion, String usuario){
		this.idObservacionOperacion = idObservacionOperacion;
		this.fechaObservacion = fechaObservacion;
		this.observacion = observacion;
		this.usuario = usuario;
		
	}
	
	
	public Long getIdObservacionOperacion() {
		return idObservacionOperacion;
	}
	public void setIdObservacionOperacion(Long idObservacionOperacion) {
		this.idObservacionOperacion = idObservacionOperacion;
	}
	public Date getFechaObservacion() {
		return fechaObservacion;
	}
	public void setFechaObservacion(Date fechaObservacion) {
		this.fechaObservacion = fechaObservacion;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	

}
