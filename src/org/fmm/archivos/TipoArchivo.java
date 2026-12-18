package org.fmm.archivos;

/**
 * Abstraccion de los elementos configurables de los tipos de archivos 
 * que soporta el generador y lector de archivos nativo de SIAFA  (Pojo)
 * 
 * @author AMARROQUIN
 *
 */
public class TipoArchivo implements java.io.Serializable {

	private static final long serialVersionUID = 8819835854145989985L;

	private Long id;
	private String nombre;
	private String extension;

	public TipoArchivo() {
	}

	public TipoArchivo(Long id) {
		this.id = id;
	}

	public TipoArchivo(Long id, String nombre, String extension) {
		this.id = id;
		this.nombre = nombre;
		this.extension = extension;
	}


	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getExtension() {
		return this.extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

}