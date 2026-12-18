package org.fmm.archivos.carga;

import java.util.HashSet;
import java.util.Set;

/**
 * 
 * @author AMARROQUIN
 *
 */
@Deprecated
public class TipoCarga implements java.io.Serializable {


	private static final long serialVersionUID = 3258306367388724785L;
	
	private Long idTipoCarga;
	private String descripcion;
	private Set<ArchivoCargado> archivosCargados = new HashSet<ArchivoCargado>(0);


	public TipoCarga() {
	}

	public TipoCarga(Long idTipoCarga) {
		this.idTipoCarga = idTipoCarga;
	}

	public TipoCarga(Long idTipoCarga, String descripcion, Set<ArchivoCargado> archivosCargados) {
		this.idTipoCarga = idTipoCarga;
		this.descripcion = descripcion;
		this.archivosCargados = archivosCargados;
	}

	public Long getIdTipoCarga() {
		return this.idTipoCarga;
	}

	public void setIdTipoCarga(Long idTipoCarga) {
		this.idTipoCarga = idTipoCarga;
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