package org.fmm.archivos.carga;

import java.util.HashSet;
import java.util.Set;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class EstatusArchivoCargado implements java.io.Serializable {

	private static final long serialVersionUID = -2438241708396996957L;
	
	private Long idEstatusArchivo;
	private String descripcion;
	private Set<ArchivoCargado> archivosCargados = new HashSet<ArchivoCargado>(0);

	public EstatusArchivoCargado() {
	}

	public EstatusArchivoCargado(Long idEstatusArchivo) {
		this.idEstatusArchivo = idEstatusArchivo;
	}

	public EstatusArchivoCargado(Long idEstatusArchivo, String descripcion, Set<ArchivoCargado> archivosCargados) {
		this.idEstatusArchivo = idEstatusArchivo;
		this.descripcion = descripcion;
		this.archivosCargados = archivosCargados;
	}

	public Long getIdEstatusArchivo() {
		return this.idEstatusArchivo;
	}

	public void setIdEstatusArchivo(Long idEstatusArchivo) {
		this.idEstatusArchivo = idEstatusArchivo;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<ArchivoCargado> getArchivosCargados() {
		return archivosCargados;
	}

	public void setArchivosCargados(Set<ArchivoCargado> archivosCargados) {
		this.archivosCargados = archivosCargados;
	}

}