package org.fmm.archivos;



/**
 * Abstraccion de los elementos generales configurables de un archivo 
 * que soporta el generador y lector de archivos nativo de SIAFA  (Pojo)
 * 
 * @author AMARROQUIN
 *
 */
public class Archivo implements java.io.Serializable {

	private static final long serialVersionUID = 3197209402807649201L;
	private Long idArchivo;
	private TipoArchivo tipoArchivo;
	private String nombreArchivo;
	private String descripcion;

	public Archivo() {
	}

	public Archivo(Long idArchivo) {
		super();
		this.idArchivo = idArchivo;
	}


	public Archivo(Long idArchivo, String nombreArchivo, String descripcion) {
		this.idArchivo = idArchivo;
		this.nombreArchivo = nombreArchivo;
		this.descripcion = descripcion;
	}

	public Archivo(Long idArchivo, TipoArchivo tipoArchivo, String nombreArchivo, String descripcion) {
		this.idArchivo = idArchivo;
		this.tipoArchivo = tipoArchivo;
		this.nombreArchivo = nombreArchivo;
		this.descripcion = descripcion;
	}


	public Long getIdArchivo() {
		return this.idArchivo;
	}

	public void setIdArchivo(Long idArchivo) {
		this.idArchivo = idArchivo;
	}

	public TipoArchivo getTipoArchivo() {
		return tipoArchivo;
	}

	public void setTipoArchivo(TipoArchivo tipoArchivo) {
		this.tipoArchivo = tipoArchivo;
	}

	public String getNombreArchivo() {
		return this.nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


}