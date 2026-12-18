package org.fmm.archivos.carga;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CargaArchivoErrores implements java.io.Serializable {

	private static final long serialVersionUID = 2906048924349773807L;
	
	private Long idCargaArchivoErrores;
	private Long fila;
	private String campo;
	private String descripcion;
	private ArchivoCargado archivoCargado;

	public CargaArchivoErrores() {
		super();
	}
	
	public CargaArchivoErrores(Long idCargaArchivoErrores, Long fila, String campo, String descripcion, ArchivoCargado archivoCargado) {
		super();
		this.idCargaArchivoErrores = idCargaArchivoErrores;
		this.fila = fila;
		this.campo = campo;
		this.descripcion = descripcion;
		this.archivoCargado = archivoCargado;
	}


	public Long getIdCargaArchivoErrores() {
		return idCargaArchivoErrores;
	}
	public void setIdCargaArchivoErrores(Long idCargaArchivoErrores) {
		this.idCargaArchivoErrores = idCargaArchivoErrores;
	}
	public String getCampo() {
		return campo;
	}
	public void setCampo(String campo) {
		this.campo = campo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public ArchivoCargado getArchivoCargado() {
		return archivoCargado;
	}
	public void setArchivoCargado(ArchivoCargado archivoCargado) {
		this.archivoCargado = archivoCargado;
	}

	public Long getFila() {
		return fila;
	}

	public void setFila(Long fila) {
		this.fila = fila;
	}
	
	
}