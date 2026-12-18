package org.fmm.procesos;



@SuppressWarnings("serial")
public class ProcesoNegocio implements java.io.Serializable {


	private Long idProceso;
	private String descripcion;

	// Constructors

	/** default constructor */
	public ProcesoNegocio() {
	}
	
	public ProcesoNegocio(Long idProceso) {
		super();
		this.idProceso = idProceso;
	}

	/** minimal constructor */
	public ProcesoNegocio(String descripcion) {
		this.descripcion = descripcion;
	}

	// Property accessors
	public Long getIdProceso() {
		return this.idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}
	
	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


}