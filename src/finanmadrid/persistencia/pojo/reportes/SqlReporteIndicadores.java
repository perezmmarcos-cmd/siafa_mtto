package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	22/08/2017
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteIndicadores implements Serializable {

	private Long idProd;
	private String usuario;   
	private String nombre;
	private String paterno;
	private String materno;
	private Long subTotal;
	private String descripcion;
	
	public SqlReporteIndicadores(){
		super();
	}

	public SqlReporteIndicadores(Long idProd) {
		super();
		this.idProd = idProd;
	}

	public SqlReporteIndicadores(Long idProd, String usuario, String nombre,
			String paterno, String materno, Long subTotal, String descripcion) {
		super();
		this.idProd = idProd;
		this.usuario = usuario;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.subTotal = subTotal;
		this.descripcion = descripcion;
	}

	public Long getIdProd() {
		return idProd;
	}

	public void setIdProd(Long idProd) {
		this.idProd = idProd;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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

	public Long getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(Long subTotal) {
		this.subTotal = subTotal;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}

