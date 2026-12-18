package org.fmm.archivos.excel;

/**
 * Abstraccion de los elementos confirgurables de una plantilla Excel  
 * que soporta el generador y lector de archivos nativo de SIAFA  (Pojo)
 * 
 * @author AMARROQUIN
 *
 */
public class ArchivoXlsPlantilla implements java.io.Serializable {
	private static final long serialVersionUID = -3028085990316983042L;
	
	private Long idPlantilla;
	private String nombre;
	private String descripcion;

	public ArchivoXlsPlantilla() {
	}
	
	public ArchivoXlsPlantilla(Long idPlantilla) {
		this.idPlantilla = idPlantilla;
	}

	public ArchivoXlsPlantilla(Long idPlantilla, String nombre) {
		this.idPlantilla = idPlantilla;
		this.nombre = nombre;
	}

	public ArchivoXlsPlantilla(Long idPlantilla, String nombre, String descripcion) {
		this.idPlantilla = idPlantilla;
		this.nombre = nombre;
		this.descripcion = descripcion;
	}


	public Long getIdPlantilla() {
		return this.idPlantilla;
	}

	public void setIdPlantilla(Long idPlantilla) {
		this.idPlantilla = idPlantilla;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}