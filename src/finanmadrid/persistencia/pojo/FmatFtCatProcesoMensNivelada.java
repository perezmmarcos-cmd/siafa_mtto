package finanmadrid.persistencia.pojo;

public class FmatFtCatProcesoMensNivelada implements java.io.Serializable {
	
	private Long idProcesoMensNivelada;
	private String descripcion;

	public FmatFtCatProcesoMensNivelada() {
	
	}
	
	public FmatFtCatProcesoMensNivelada(Long idProcesoMensNivelada) {
		this.idProcesoMensNivelada = idProcesoMensNivelada;
	}

	
	public FmatFtCatProcesoMensNivelada(Long idProcesoMensNivelada, String descripcion) {
		this.idProcesoMensNivelada = idProcesoMensNivelada;
		this.descripcion = descripcion;
	}

	public Long getIdProcesoMensNivelada() {
		return idProcesoMensNivelada;
	}

	public void setIdProcesoMensNivelada(Long idProcesoMensNivelada) {
		this.idProcesoMensNivelada = idProcesoMensNivelada;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}