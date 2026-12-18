package finanmadrid.persistencia.pojo.seguros;

import java.util.Date;

import org.fmm.archivos.carga.ArchivoCargado;

/**
 * FmatfTSeguimientoRenSeg entity. @author MyEclipse Persistence Tools
 */

public class FmatfTSeguimientoRenSeg implements java.io.Serializable {


	private static final long serialVersionUID = 3493073259481142354L;
	
	// Fields
	private Long idPolizaSeguros;
	private FmatfTPolizaSeguros fmatfTPolizaSeguros;
	private ArchivoCargado fmatfTCargaArchivo;
	private Long idPolizaAnterior;
	private Long plazoTotal;
	private Long plazoRemanente;
	private Date fechaInicialCredito;
	private Date fechaFinalCredito;
	private Double mensualidadAnterior;
	private Double mensualidadNueva;
	private Long idContactado;
	private Long idTipoContacto;
	private Long idEstatusSeguimiento;
	private Long idMotivoRechazo;
	private String observaciones;
	private String correoSeguimiento;
	private String statusEnvioCorreo;
	private Long idStatusEfectivo;
	
	// Constructors

	/** default constructor */
	public FmatfTSeguimientoRenSeg() {
	}

	public FmatfTSeguimientoRenSeg(Long idPolizaSeguros) {
		super();
		this.idPolizaSeguros = idPolizaSeguros;
	}

	public FmatfTSeguimientoRenSeg(Long idPolizaSeguros,
			FmatfTPolizaSeguros fmatfTPolizaSeguros,
			ArchivoCargado fmatfTCargaArchivo, Long idPolizaAnterior,
			Long plazoTotal, Long plazoRemanente, Date fechaInicialCredito,
			Date fechaFinalCredito, Double mensualidadAnterior,
			Double mensualidadNueva, Long idContactado, Long idTipoContacto,
			Long idEstatusSeguimiento, Long idMotivoRechazo,
			String observaciones, String correoSeguimiento,
			String statusEnvioCorreo,
			Long idStatusEfectivo) {
		super();
		this.idPolizaSeguros = idPolizaSeguros;
		this.fmatfTPolizaSeguros = fmatfTPolizaSeguros;
		this.fmatfTCargaArchivo = fmatfTCargaArchivo;
		this.idPolizaAnterior = idPolizaAnterior;
		this.plazoTotal = plazoTotal;
		this.plazoRemanente = plazoRemanente;
		this.fechaInicialCredito = fechaInicialCredito;
		this.fechaFinalCredito = fechaFinalCredito;
		this.mensualidadAnterior = mensualidadAnterior;
		this.mensualidadNueva = mensualidadNueva;
		this.idContactado = idContactado;
		this.idTipoContacto = idTipoContacto;
		this.idEstatusSeguimiento = idEstatusSeguimiento;
		this.idMotivoRechazo = idMotivoRechazo;
		this.observaciones = observaciones;
		this.correoSeguimiento = correoSeguimiento;
		this.statusEnvioCorreo = statusEnvioCorreo;
		this.idStatusEfectivo =idStatusEfectivo; 
	}

	public Long getIdPolizaSeguros() {
		return idPolizaSeguros;
	}

	public void setIdPolizaSeguros(Long idPolizaSeguros) {
		this.idPolizaSeguros = idPolizaSeguros;
	}

	public FmatfTPolizaSeguros getFmatfTPolizaSeguros() {
		return fmatfTPolizaSeguros;
	}

	public void setFmatfTPolizaSeguros(FmatfTPolizaSeguros fmatfTPolizaSeguros) {
		this.fmatfTPolizaSeguros = fmatfTPolizaSeguros;
	}

	public ArchivoCargado getFmatfTCargaArchivo() {
		return fmatfTCargaArchivo;
	}

	public void setFmatfTCargaArchivo(ArchivoCargado fmatfTCargaArchivo) {
		this.fmatfTCargaArchivo = fmatfTCargaArchivo;
	}

	public Long getIdPolizaAnterior() {
		return idPolizaAnterior;
	}

	public void setIdPolizaAnterior(Long idPolizaAnterior) {
		this.idPolizaAnterior = idPolizaAnterior;
	}

	public Long getPlazoTotal() {
		return plazoTotal;
	}

	public void setPlazoTotal(Long plazoTotal) {
		this.plazoTotal = plazoTotal;
	}

	public Long getPlazoRemanente() {
		return plazoRemanente;
	}

	public void setPlazoRemanente(Long plazoRemanente) {
		this.plazoRemanente = plazoRemanente;
	}

	public Date getFechaInicialCredito() {
		return fechaInicialCredito;
	}

	public void setFechaInicialCredito(Date fechaInicialCredito) {
		this.fechaInicialCredito = fechaInicialCredito;
	}

	public Date getFechaFinalCredito() {
		return fechaFinalCredito;
	}

	public void setFechaFinalCredito(Date fechaFinalCredito) {
		this.fechaFinalCredito = fechaFinalCredito;
	}

	public Double getMensualidadAnterior() {
		return mensualidadAnterior;
	}

	public void setMensualidadAnterior(Double mensualidadAnterior) {
		this.mensualidadAnterior = mensualidadAnterior;
	}

	public Double getMensualidadNueva() {
		return mensualidadNueva;
	}

	public void setMensualidadNueva(Double mensualidadNueva) {
		this.mensualidadNueva = mensualidadNueva;
	}

	public Long getIdContactado() {
		return idContactado;
	}

	public void setIdContactado(Long idContactado) {
		this.idContactado = idContactado;
	}

	public Long getIdTipoContacto() {
		return idTipoContacto;
	}

	public void setIdTipoContacto(Long idTipoContacto) {
		this.idTipoContacto = idTipoContacto;
	}

	public Long getIdEstatusSeguimiento() {
		return idEstatusSeguimiento;
	}

	public void setIdEstatusSeguimiento(Long idEstatusSeguimiento) {
		this.idEstatusSeguimiento = idEstatusSeguimiento;
	}

	public Long getIdMotivoRechazo() {
		return idMotivoRechazo;
	}

	public void setIdMotivoRechazo(Long idMotivoRechazo) {
		this.idMotivoRechazo = idMotivoRechazo;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getCorreoSeguimiento() {
		return correoSeguimiento;
	}

	public void setCorreoSeguimiento(String correoSeguimiento) {
		this.correoSeguimiento = correoSeguimiento;
	}

	public String getStatusEnvioCorreo() {
		return statusEnvioCorreo;
	}

	public void setStatusEnvioCorreo(String statusEnvioCorreo) {
		this.statusEnvioCorreo = statusEnvioCorreo;
	}

	public Long getIdStatusEfectivo() {
		return idStatusEfectivo;
	}

	public void setIdStatusEfectivo(Long idStatusEfectivo) {
		this.idStatusEfectivo = idStatusEfectivo;
	}



	

}