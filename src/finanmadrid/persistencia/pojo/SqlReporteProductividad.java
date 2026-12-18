package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	27/Nov/2015
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteProductividad implements Serializable {

	private Long idProd;
	private String usuario;   
	private String nombre;
	private String paterno;
	private String materno;
	private String contrato;
	private String fechaGestion;
	private String resultadoGestion;
	private String comentario;
	
	public SqlReporteProductividad(){
		super();
	}
	
	public SqlReporteProductividad(Long idProd){
		super();
		this.idProd = idProd;
	}

	public SqlReporteProductividad(Long idProd, String usuario,
			String nombre, String paterno, String materno, String fechaGestion, 
			String resultadoGestion, String comentario) {
		super();
		this.idProd = idProd;
		this.usuario = usuario;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.fechaGestion = fechaGestion;
		this.resultadoGestion = resultadoGestion;
		this.comentario = comentario;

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

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getFechaGestion() {
		return fechaGestion;
	}

	public void setFechaGestion(String fechaGestion) {
		this.fechaGestion = fechaGestion;
	}

	public String getResultadoGestion() {
		return resultadoGestion;
	}

	public void setResultadoGestion(String resultadoGestion) {
		this.resultadoGestion = resultadoGestion;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

}

