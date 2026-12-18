package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatfTBitacoraNotificaCliente implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7636859431884170929L;
	/**
	 *  id_oper                  NUMBER(6) not null,
  usuario               NUMBER(6) not null,
  fecha_envio       DATE,
  descripcion_envio VARCHAR2(150)
	 */
	
	
	private Long idOper;
	private String usuario;
	private Date fechaEnvio;
	private String descripcionEnvio;
	private String estatus;
	
	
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
	public Date getFechaEnvio() {
		return fechaEnvio;
	}
	public void setFechaEnvio(Date fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}
	
	public String getDescripcionEnvio() {
		return descripcionEnvio;
	}
	public void setDescripcionEnvio(String descripcionEnvio) {
		this.descripcionEnvio = descripcionEnvio;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	
}