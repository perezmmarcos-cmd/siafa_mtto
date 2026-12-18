package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatFtBitMensualidadNivelada implements java.io.Serializable {

	private Long idBitMensualidadNivelada;
	private Operaciones operaciones;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatFtCatProcesoMensNivelada fmatFtCatProcesoMensNivelada;
	private Long numeroRecibo;
	
	private Double mensualidadNormalAnterior;
	private Double mensualidadAutoAnterior;
	private Double mensualidadVidaAnterior;
	
	private Double mensualidadNormalActual;
	private Double mensualidadAutoActual;
	private Double mensualidadVidaActual;
	
	private Double mensualidadTotalActual;
	private Double mensualidadTotalAnterior;
	
	private Long plazoAnterior;
	private Long plazoActual;
	
	private Date fecha;
	
	private Double insolutoPrincipal;
	private Double insolutoComisionApertura;
	private Double insolutoComisionAperturaIva;
	
	private Date fechaInicioPrimerAnio;
	private Date fechaFinPrimerAnio;
	

	public FmatFtBitMensualidadNivelada() {

	}

	public FmatFtBitMensualidadNivelada(Long idBitMensualidadNivelada, Operaciones operaciones,
			ProspectoOperaciones prospectoOperaciones, FmatFtCatProcesoMensNivelada fmatFtCatProcesoMensNivelada,
			Long numeroRecibo, Double mensualidadNormalAnterior, Double mensualidadAutoAnterior,
			Double mensualidadVidaAnterior, Double mensualidadNormalActual, Double mensualidadAutoActual,
			Double mensualidadVidaActual, Double mensualidadTotalActual, Double mensualidadTotalAnterior,
			Long plazoAnterior, Long plazoActual, Date fecha, Double insolutoPrincipal, Double insolutoComisionApertura,
			Double insolutoComisionAperturaIva, Date fechaInicioPrimerAnio, Date fechaFinPrimerAnio) {
		super();
		this.idBitMensualidadNivelada = idBitMensualidadNivelada;
		this.operaciones = operaciones;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatFtCatProcesoMensNivelada = fmatFtCatProcesoMensNivelada;
		this.numeroRecibo = numeroRecibo;
		this.mensualidadNormalAnterior = mensualidadNormalAnterior;
		this.mensualidadAutoAnterior = mensualidadAutoAnterior;
		this.mensualidadVidaAnterior = mensualidadVidaAnterior;
		this.mensualidadNormalActual = mensualidadNormalActual;
		this.mensualidadAutoActual = mensualidadAutoActual;
		this.mensualidadVidaActual = mensualidadVidaActual;
		this.mensualidadTotalActual = mensualidadTotalActual;
		this.mensualidadTotalAnterior = mensualidadTotalAnterior;
		this.plazoAnterior = plazoAnterior;
		this.plazoActual = plazoActual;
		this.fecha = fecha;
		this.insolutoPrincipal = insolutoPrincipal;
		this.insolutoComisionApertura = insolutoComisionApertura;
		this.insolutoComisionAperturaIva = insolutoComisionAperturaIva;
		this.fechaInicioPrimerAnio = fechaInicioPrimerAnio;
		this.fechaFinPrimerAnio = fechaFinPrimerAnio;
	}


	public Long getIdBitMensualidadNivelada() {
		return idBitMensualidadNivelada;
	}

	public void setIdBitMensualidadNivelada(Long idBitMensualidadNivelada) {
		this.idBitMensualidadNivelada = idBitMensualidadNivelada;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public FmatFtCatProcesoMensNivelada getFmatFtCatProcesoMensNivelada() {
		return fmatFtCatProcesoMensNivelada;
	}

	public void setFmatFtCatProcesoMensNivelada(FmatFtCatProcesoMensNivelada fmatFtCatProcesoMensNivelada) {
		this.fmatFtCatProcesoMensNivelada = fmatFtCatProcesoMensNivelada;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Double getMensualidadNormalAnterior() {
		return mensualidadNormalAnterior;
	}

	public void setMensualidadNormalAnterior(Double mensualidadNormalAnterior) {
		this.mensualidadNormalAnterior = mensualidadNormalAnterior;
	}

	public Double getMensualidadAutoAnterior() {
		return mensualidadAutoAnterior;
	}

	public void setMensualidadAutoAnterior(Double mensualidadAutoAnterior) {
		this.mensualidadAutoAnterior = mensualidadAutoAnterior;
	}

	public Double getMensualidadVidaAnterior() {
		return mensualidadVidaAnterior;
	}

	public void setMensualidadVidaAnterior(Double mensualidadVidaAnterior) {
		this.mensualidadVidaAnterior = mensualidadVidaAnterior;
	}

	public Double getMensualidadNormalActual() {
		return mensualidadNormalActual;
	}

	public void setMensualidadNormalActual(Double mensualidadNormalActual) {
		this.mensualidadNormalActual = mensualidadNormalActual;
	}

	public Double getMensualidadAutoActual() {
		return mensualidadAutoActual;
	}

	public void setMensualidadAutoActual(Double mensualidadAutoActual) {
		this.mensualidadAutoActual = mensualidadAutoActual;
	}

	public Double getMensualidadVidaActual() {
		return mensualidadVidaActual;
	}

	public void setMensualidadVidaActual(Double mensualidadVidaActual) {
		this.mensualidadVidaActual = mensualidadVidaActual;
	}

	public Long getPlazoAnterior() {
		return plazoAnterior;
	}

	public void setPlazoAnterior(Long plazoAnterior) {
		this.plazoAnterior = plazoAnterior;
	}

	public Long getPlazoActual() {
		return plazoActual;
	}

	public void setPlazoActual(Long plazoActual) {
		this.plazoActual = plazoActual;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Double getMensualidadTotalActual() {
		return mensualidadTotalActual;
	}

	public void setMensualidadTotalActual(Double mensualidadTotalActual) {
		this.mensualidadTotalActual = mensualidadTotalActual;
	}

	public Double getMensualidadTotalAnterior() {
		return mensualidadTotalAnterior;
	}

	public void setMensualidadTotalAnterior(Double mensualidadTotalAnterior) {
		this.mensualidadTotalAnterior = mensualidadTotalAnterior;
	}

	public Double getInsolutoPrincipal() {
		return insolutoPrincipal;
	}

	public void setInsolutoPrincipal(Double insolutoPrincipal) {
		this.insolutoPrincipal = insolutoPrincipal;
	}

	public Double getInsolutoComisionApertura() {
		return insolutoComisionApertura;
	}

	public void setInsolutoComisionApertura(Double insolutoComisionApertura) {
		this.insolutoComisionApertura = insolutoComisionApertura;
	}

	public Double getInsolutoComisionAperturaIva() {
		return insolutoComisionAperturaIva;
	}

	public void setInsolutoComisionAperturaIva(Double insolutoComisionAperturaIva) {
		this.insolutoComisionAperturaIva = insolutoComisionAperturaIva;
	}

	public Date getFechaInicioPrimerAnio() {
		return fechaInicioPrimerAnio;
	}

	public void setFechaInicioPrimerAnio(Date fechaInicioPrimerAnio) {
		this.fechaInicioPrimerAnio = fechaInicioPrimerAnio;
	}

	public Date getFechaFinPrimerAnio() {
		return fechaFinPrimerAnio;
	}

	public void setFechaFinPrimerAnio(Date fechaFinPrimerAnio) {
		this.fechaFinPrimerAnio = fechaFinPrimerAnio;
	}
	
	
}