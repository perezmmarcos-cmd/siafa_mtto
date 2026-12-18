package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class TerceroPUC implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4580850590324835456L;
	/**
	 * 
	 */
	Integer	secuencia	;
	Integer	idTercero	;
	
	String	apePaterno	;
	String	apeMaterno	;
	String	nombre	;
	List <DomicilioPUC> domicilios;
	public Integer getSecuencia() {
		return secuencia;
	}
	public void setSecuencia(Integer secuencia) {
		this.secuencia = secuencia;
	}
	public Integer getIdTercero() {
		return idTercero;
	}
	public void setIdTercero(Integer idTercero) {
		this.idTercero = idTercero;
	}
	public String getApePaterno() {
		return apePaterno;
	}
	public void setApePaterno(String apePaterno) {
		this.apePaterno = apePaterno;
	}
	public String getApeMaterno() {
		return apeMaterno;
	}
	public void setApeMaterno(String apeMaterno) {
		this.apeMaterno = apeMaterno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public List<DomicilioPUC> getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(List<DomicilioPUC> domicilios) {
		this.domicilios = domicilios;
	}
	@Override
	public String toString() {
		return "TerceroPUC ["
				+ (secuencia != null ? "secuencia=" + secuencia + ", " : "")
				+ (idTercero != null ? "idTercero=" + idTercero + ", " : "")
				+ (apePaterno != null ? "apePaterno=" + apePaterno + ", " : "")
				+ (apeMaterno != null ? "apeMaterno=" + apeMaterno + ", " : "")
				+ (nombre != null ? "nombre=" + nombre + ", " : "")
				+ (domicilios != null ? "domicilios=" + domicilios : "") + "]";
	}
	
	
}