package finanmadrid.persistencia.pojo;

import finanmadrid.bo.VO.ValueObject;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlTelefonos implements ValueObject {

	private static final long serialVersionUID = 1L;
	
	private Long idTelefono;
	private Long cveTipoTelefono;
	private String lada;
	private String telefono;
	private String extension;
	
	public Long getIdTelefono() {
		return idTelefono;
	}
	public void setIdTelefono(Long idTelefono) {
		this.idTelefono = idTelefono;
	}
	public Long getCveTipoTelefono() {
		return cveTipoTelefono;
	}
	public void setCveTipoTelefono(Long cveTipoTelefono) {
		this.cveTipoTelefono = cveTipoTelefono;
	}
	public String getLada() {
		return lada;
	}
	public void setLada(String lada) {
		this.lada = lada;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	
}
