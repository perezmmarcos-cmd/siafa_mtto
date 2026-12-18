package finanmadrid.persistencia.pojo.catalogos;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlGestores implements Serializable{

	private Long idUsuario;
	private String cvePerfil;
	private String descripcion;
	private String nombre;
	
	public SqlGestores(){
		super();
	}

	public SqlGestores(Long idUsuario){
		super();
		this.idUsuario = idUsuario;
	}
	
	public SqlGestores(Long idUsuario, String cvePerfil, String descripcion, String nombre){
		super();
		this.idUsuario = idUsuario;
		this.cvePerfil = cvePerfil;
		this.descripcion = descripcion;
		this.nombre = nombre;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getCvePerfil() {
		return cvePerfil;
	}

	public void setCvePerfil(String cvePerfil) {
		this.cvePerfil = cvePerfil;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
}
