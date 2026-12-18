package org.fmm.archivos.carga;


public class CargaArchivoEstatus implements java.io.Serializable {

	private static final long serialVersionUID = -3969596639887225546L;
	
	private Long idEstatusArchivo;
	private String descripcion;

	
	public CargaArchivoEstatus(){
		
	}

	public CargaArchivoEstatus(Long idEstatusArchivo){
		this.idEstatusArchivo =  idEstatusArchivo;
	}
	
	public CargaArchivoEstatus(Long idEstatusArchivo, String descripcion) {
		super();
		this.idEstatusArchivo = idEstatusArchivo;
		this.descripcion = descripcion;
	}

	public Long getIdEstatusArchivo() {
		return idEstatusArchivo;
	}

	public void setIdEstatusArchivo(Long idEstatusArchivo) {
		this.idEstatusArchivo = idEstatusArchivo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}