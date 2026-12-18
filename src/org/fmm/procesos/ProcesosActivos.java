package org.fmm.procesos;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatUsuarios;


@SuppressWarnings("serial")
public class ProcesosActivos implements java.io.Serializable {


	private Long id;
	private CatUsuarios catUsuarios;
	private ProcesoNegocio procesosNegocio;
	private String activo;
	private Date inicio;
	private Date fin;
	private String descripcion;

	/** default constructor */
	public ProcesosActivos() {
	}

	/** minimal constructor */
	public ProcesosActivos(CatUsuarios catUsuarios, ProcesoNegocio procesosNegocio, String activo) {
		this.catUsuarios = catUsuarios;
		this.procesosNegocio = procesosNegocio;
		this.activo = activo;
	}

	/** full constructor */
	public ProcesosActivos(CatUsuarios catUsuarios, ProcesoNegocio procesosNegocio, String activo, Date inicio, Date fin) {
		this.catUsuarios = catUsuarios;
		this.procesosNegocio = procesosNegocio;
		this.activo = activo;
		this.inicio = inicio;
		this.fin = fin;
	}

	// Property accessors
	
	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public ProcesoNegocio getProcesosNegocio() {
		return procesosNegocio;
	}

	public void setProcesosNegocio(ProcesoNegocio procesosNegocio) {
		this.procesosNegocio = procesosNegocio;
	}

	public String getActivo() {
		return this.activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public Date getInicio() {
		return this.inicio;
	}

	public void setInicio(Date inicio) {
		this.inicio = inicio;
	}

	public Date getFin() {
		return this.fin;
	}

	public void setFin(Date fin) {
		this.fin = fin;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	
}