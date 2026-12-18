package finanmadrid.persistencia.pojo;

import java.util.Date;



@SuppressWarnings("serial")
public class ArchivoDocumentum implements java.io.Serializable {

	private String idDocto;
	private String archivo;
	private String categoria;
	private String numeroContrato;
	private String rfc;
	private Date fechaCreacion;
	private String ordenadorDatos;
	
	public String getOrdenadorDatos() {
		return ordenadorDatos;
	}
	public void setOrdenadorDatos(String ordenadorDatos) {
		this.ordenadorDatos = ordenadorDatos;
	}
	
	public String getIdDocto() {
		return idDocto;
	}
	public void setIdDocto(String idDocto) {
		this.idDocto = idDocto;
	}
	public String getArchivo() {
		return archivo;
	}
	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
		
	
	
}