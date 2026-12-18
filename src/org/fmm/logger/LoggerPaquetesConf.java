package org.fmm.logger;

/**
 * FmatfTLoggerPaquetes entity. @author MyEclipse Persistence Tools
 */

public class LoggerPaquetesConf implements java.io.Serializable {

	private static final long serialVersionUID = -2121176585507434940L;
	
	private Long idPaquete;
	private String nombreCanonico;
	private String descripcion;
	private Long idNivel;

	// Constructors

	/** default constructor */
	public LoggerPaquetesConf() {
	}

	/** minimal constructor */
	public LoggerPaquetesConf(Long idPaquete) {
		this.idPaquete = idPaquete;
	}

	/** full constructor */
	public LoggerPaquetesConf(Long idPaquete, String nombreCanonico, String descripcion, Long idNivel) {
		this.idPaquete = idPaquete;
		this.nombreCanonico = nombreCanonico;
		this.descripcion = descripcion;
		this.idNivel = idNivel;
	}

	// Property accessors

	public Long getIdPaquete() {
		return this.idPaquete;
	}

	public void setIdPaquete(Long idPaquete) {
		this.idPaquete = idPaquete;
	}

	public String getNombreCanonico() {
		return this.nombreCanonico;
	}

	public void setNombreCanonico(String nombreCanonico) {
		this.nombreCanonico = nombreCanonico;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getIdNivel() {
		return this.idNivel;
	}

	public void setIdNivel(Long idNivel) {
		this.idNivel = idNivel;
	}

}