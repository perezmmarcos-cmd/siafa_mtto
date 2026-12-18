package org.fmm.logger;

/**
 * FmatfTLoggerNiveles entity. @author MyEclipse Persistence Tools
 */

public class LoggerNivelesConf implements java.io.Serializable {

	private static final long serialVersionUID = 6543649585540054795L;

	private Long idNivel;
	private Boolean activo;

	// Constructors

	/** default constructor */
	public LoggerNivelesConf() {
	}

	/** minimal constructor */
	public LoggerNivelesConf(Long idNivel) {
		this.idNivel = idNivel;
	}

	/** full constructor */
	public LoggerNivelesConf(Long idNivel, Boolean activo) {
		this.idNivel = idNivel;
		this.activo = activo;
	}

	// Property accessors

	public Long getIdNivel() {
		return this.idNivel;
	}

	public void setIdNivel(Long idNivel) {
		this.idNivel = idNivel;
	}

	public Boolean getActivo() {
		return this.activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

}