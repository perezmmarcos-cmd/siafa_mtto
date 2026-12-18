package org.fmm.logger;

/**
 * FmatfTLoggerProcesos entity. @author MyEclipse Persistence Tools
 */

public class LoggerProcesosConf implements java.io.Serializable {

	private static final long serialVersionUID = 6408751377427082022L;
	
	private Long idProceso;
	private String proceso;
	private String descripcion;
	private Long idNivel;
	private String prefijo;

	// Constructors

	/** default constructor */
	public LoggerProcesosConf() {
	}

	/** minimal constructor */
	public LoggerProcesosConf(Long idProceso, String proceso, Long idNivel) {
		this.idProceso = idProceso;
		this.proceso = proceso;
		this.idNivel = idNivel;
	}

	/** full constructor */
	public LoggerProcesosConf(Long idProceso, String proceso, String descripcion, Long idNivel, String prefijo) {
		this.idProceso = idProceso;
		this.proceso = proceso;
		this.descripcion = descripcion;
		this.idNivel = idNivel;
		this.prefijo = prefijo;
	}

	// Property accessors

	public Long getIdProceso() {
		return this.idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}

	public String getProceso() {
		return this.proceso;
	}

	public void setProceso(String proceso) {
		this.proceso = proceso;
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

	public String getPrefijo() {
		return this.prefijo;
	}

	public void setPrefijo(String prefijo) {
		this.prefijo = prefijo;
	}

}