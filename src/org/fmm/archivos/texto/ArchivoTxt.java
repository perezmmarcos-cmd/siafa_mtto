package org.fmm.archivos.texto;

import org.fmm.archivos.Archivo;
import org.fmm.archivos.TipoArchivo;

/**
 * Abstraccion de los elementos configurables de un archivo de texto   
 * que soporta el generador y lector de archivos nativo de SIAFA  (Pojo)
 * 
 * @author MCHAVEZ
 *
 */

public class ArchivoTxt extends Archivo implements java.io.Serializable{

	private static final long serialVersionUID = -1242486227931010187L;

	private String titulo;
	private Short columnas;
	private Short numFilasEncabezado;
	private String encabezado;
	private String contenido;
	private String clase;
		
	public ArchivoTxt() {
	}

	public ArchivoTxt(Long idArchivo, TipoArchivo tipoArchivo,	String nombreArchivo, String descripcion) {
		super(idArchivo, tipoArchivo, nombreArchivo, descripcion);
	}

	public ArchivoTxt(Long idArchivo, TipoArchivo tipoArchivo, String nombreArchivo, String descripcion, String titulo, Short columnas, Short numFilasEncabezado, String encabezado, String contenido, String clase) {
		super(idArchivo, tipoArchivo, nombreArchivo, descripcion);
		this.titulo = titulo;
		this.columnas = columnas;
		this.numFilasEncabezado = numFilasEncabezado;
		this.encabezado = encabezado;
		this.contenido = contenido;
		this.clase = clase;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Short getColumnas() {
		return columnas;
	}

	public void setColumnas(Short columnas) {
		this.columnas = columnas;
	}

	public Short getNumFilasEncabezado() {
		return numFilasEncabezado;
	}

	public void setNumFilasEncabezado(Short numFilasEncabezado) {
		this.numFilasEncabezado = numFilasEncabezado;
	}

	public String getEncabezado() {
		return encabezado;
	}

	public void setEncabezado(String encabezado) {
		this.encabezado = encabezado;
	}

	public String getContenido() {
		return contenido;
	}

	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	public String getClase() {
		return clase;
	}

	public void setClase(String clase) {
		this.clase = clase;
	}
	
	
}
