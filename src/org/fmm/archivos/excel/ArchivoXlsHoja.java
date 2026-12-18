package org.fmm.archivos.excel;

import org.fmm.archivos.Archivo;
import org.fmm.archivos.TipoArchivo;


/**
 * Abstraccion de los elementos configurables de una hoja excel   
 * que soporta el generador y lector de archivos nativo de SIAFA  (Pojo)
 * 
 * @author AMARROQUIN
 *
 */
public class ArchivoXlsHoja extends Archivo implements java.io.Serializable {

	private static final long serialVersionUID = 2778619733203109902L;
	
	private ArchivoXlsPlantilla archivoXlsPlantilla;
	private String titulo;
	private Short columnas;
	private Short numFilasEncabezado;
	private String encabezado;
	private String contenido;
	private String clase;

	
	
	public ArchivoXlsHoja() {
	}

	public ArchivoXlsHoja(Long idArchivo, TipoArchivo tipoArchivo, String nombreArchivo, String descripcion){
		super(idArchivo, tipoArchivo, nombreArchivo, descripcion);
	}

	public ArchivoXlsHoja(Long idArchivo, TipoArchivo tipoArchivo, String nombreArchivo, String descripcion,ArchivoXlsPlantilla archivoXlsPlantilla, String titulo, Short columnas, Short numFilasEncabezado, String encabezado, String contenido, String clase) {
		super(idArchivo, tipoArchivo, nombreArchivo, descripcion);
		this.archivoXlsPlantilla = archivoXlsPlantilla;
		this.titulo = titulo;
		this.columnas = columnas;
		this.numFilasEncabezado = numFilasEncabezado;
		this.encabezado = encabezado;
		this.contenido = contenido;
		this.clase = clase;
	}


	public ArchivoXlsPlantilla getArchivoXlsPlantilla() {
		return archivoXlsPlantilla;
	}

	public void setArchivoXlsPlantilla(ArchivoXlsPlantilla archivoXlsPlantilla) {
		this.archivoXlsPlantilla = archivoXlsPlantilla;
	}

	public String getTitulo() {
		return this.titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Short getColumnas() {
		return this.columnas;
	}

	public void setColumnas(Short columnas) {
		this.columnas = columnas;
	}

	public Short getNumFilasEncabezado() {
		return this.numFilasEncabezado;
	}

	public void setNumFilasEncabezado(Short numFilasEncabezado) {
		this.numFilasEncabezado = numFilasEncabezado;
	}

	public String getEncabezado() {
		return this.encabezado;
	}

	public void setEncabezado(String encabezado) {
		this.encabezado = encabezado;
	}

	public String getContenido() {
		return this.contenido;
	}

	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	public String getClase() {
		return this.clase;
	}

	public void setClase(String clase) {
		this.clase = clase;
	}

}