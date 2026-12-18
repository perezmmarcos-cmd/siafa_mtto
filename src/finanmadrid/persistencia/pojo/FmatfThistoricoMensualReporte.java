package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatfThistoricoMensualReporte implements java.io.Serializable {
	private static final long serialVersionUID = 4280785725935452860L;

	private FmatfThistoricoMensualReporteId id;
	private Double comisionApertura;
	private Double ivaComisionApertura;
	private Double capitalVigenteNoExigible;
	private Double capitalVigenteExigible;
	private Double capitalVencidoNoExigible;
	private Double capitalVencidoExigible;
	private Double interesVigenteNoExigible;
	private Double interesVigenteExigible;
	private Double interesVencidoNoExigible;
	private Double interesVencidoExigible;
	private Double ivaVigenteNoExigible;
	private Double ivaVigenteExigible;
	private Double ivaVencidoNoExigible;
	private Double ivaVencidoExigible;
	private Double comisionInteresDiferidoVigenteNoExigible;
	private Double comisionInteresDiferidoVigenteExigible;
	private Double comisionInteresDiferidoVencidoNoExigible;
	private Double comisionInteresDiferidoVencidoExigible;
	private Double comisionIvaDiferidoVigenteNoExigible;
	private Double comisionIvaDiferidoVigenteExigible;
	private Double comisionIvaDiferidoVencidoNoExigible;
	private Double comisionIvaDiferidoVencidoExigible;
	private Double comisionPorCobrar;
	private Double ivaComisionPorCobrar;
	private Double montoReserva;
	private FmatfCatSubEstatus fmatfCatSubEstatus;
	private Date fecha;
	private String ventaCarteraEstatus;
	private Long   diasAtraso;
	
	
	public FmatfThistoricoMensualReporte() {
		super();
	}

	

	public FmatfThistoricoMensualReporte(FmatfThistoricoMensualReporteId id, Double comisionApertura,
			Double ivaComisionApertura, Double capitalVigenteNoExigible, Double capitalVigenteExigible,
			Double capitalVencidoNoExigible, Double capitalVencidoExigible, Double interesVigenteNoExigible,
			Double interesVigenteExigible, Double interesVencidoNoExigible, Double interesVencidoExigible,
			Double ivaVigenteNoExigible, Double ivaVigenteExigible, Double ivaVencidoNoExigible,
			Double ivaVencidoExigible, Double comisionInteresDiferidoVigenteNoExigible,
			Double comisionInteresDiferidoVigenteExigible, Double comisionInteresDiferidoVencidoNoExigible,
			Double comisionInteresDiferidoVencidoExigible, Double comisionIvaDiferidoVigenteNoExigible,
			Double comisionIvaDiferidoVigenteExigible, Double comisionIvaDiferidoVencidoNoExigible,
			Double comisionIvaDiferidoVencidoExigible, Double comisionPorCobrar, Double ivaComisionPorCobrar,
			Double montoReserva, FmatfCatSubEstatus fmatfCatSubEstatus, Date fecha, String ventaCarteraEstatus, Long diasAtraso) {
		super();
		this.id = id;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
		this.capitalVigenteNoExigible = capitalVigenteNoExigible;
		this.capitalVigenteExigible = capitalVigenteExigible;
		this.capitalVencidoNoExigible = capitalVencidoNoExigible;
		this.capitalVencidoExigible = capitalVencidoExigible;
		this.interesVigenteNoExigible = interesVigenteNoExigible;
		this.interesVigenteExigible = interesVigenteExigible;
		this.interesVencidoNoExigible = interesVencidoNoExigible;
		this.interesVencidoExigible = interesVencidoExigible;
		this.ivaVigenteNoExigible = ivaVigenteNoExigible;
		this.ivaVigenteExigible = ivaVigenteExigible;
		this.ivaVencidoNoExigible = ivaVencidoNoExigible;
		this.ivaVencidoExigible = ivaVencidoExigible;
		this.comisionInteresDiferidoVigenteNoExigible = comisionInteresDiferidoVigenteNoExigible;
		this.comisionInteresDiferidoVigenteExigible = comisionInteresDiferidoVigenteExigible;
		this.comisionInteresDiferidoVencidoNoExigible = comisionInteresDiferidoVencidoNoExigible;
		this.comisionInteresDiferidoVencidoExigible = comisionInteresDiferidoVencidoExigible;
		this.comisionIvaDiferidoVigenteNoExigible = comisionIvaDiferidoVigenteNoExigible;
		this.comisionIvaDiferidoVigenteExigible = comisionIvaDiferidoVigenteExigible;
		this.comisionIvaDiferidoVencidoNoExigible = comisionIvaDiferidoVencidoNoExigible;
		this.comisionIvaDiferidoVencidoExigible = comisionIvaDiferidoVencidoExigible;
		this.comisionPorCobrar = comisionPorCobrar;
		this.ivaComisionPorCobrar = ivaComisionPorCobrar;
		this.montoReserva = montoReserva;
		this.fmatfCatSubEstatus = fmatfCatSubEstatus;
		this.fecha = fecha;
		this.ventaCarteraEstatus = ventaCarteraEstatus;
		this.diasAtraso = diasAtraso;
	}



	public FmatfThistoricoMensualReporteId getId() {
		return id;
	}

	public void setId(FmatfThistoricoMensualReporteId id) {
		this.id = id;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getIvaComisionApertura() {
		return ivaComisionApertura;
	}

	public void setIvaComisionApertura(Double ivaComisionApertura) {
		this.ivaComisionApertura = ivaComisionApertura;
	}

	public Double getCapitalVigenteNoExigible() {
		return capitalVigenteNoExigible;
	}

	public void setCapitalVigenteNoExigible(Double capitalVigenteNoExigible) {
		this.capitalVigenteNoExigible = capitalVigenteNoExigible;
	}

	public Double getCapitalVigenteExigible() {
		return capitalVigenteExigible;
	}

	public void setCapitalVigenteExigible(Double capitalVigenteExigible) {
		this.capitalVigenteExigible = capitalVigenteExigible;
	}

	public Double getCapitalVencidoNoExigible() {
		return capitalVencidoNoExigible;
	}

	public void setCapitalVencidoNoExigible(Double capitalVencidoNoExigible) {
		this.capitalVencidoNoExigible = capitalVencidoNoExigible;
	}

	public Double getCapitalVencidoExigible() {
		return capitalVencidoExigible;
	}

	public void setCapitalVencidoExigible(Double capitalVencidoExigible) {
		this.capitalVencidoExigible = capitalVencidoExigible;
	}

	public Double getInteresVigenteNoExigible() {
		return interesVigenteNoExigible;
	}

	public void setInteresVigenteNoExigible(Double interesVigenteNoExigible) {
		this.interesVigenteNoExigible = interesVigenteNoExigible;
	}

	public Double getInteresVigenteExigible() {
		return interesVigenteExigible;
	}

	public void setInteresVigenteExigible(Double interesVigenteExigible) {
		this.interesVigenteExigible = interesVigenteExigible;
	}

	public Double getInteresVencidoNoExigible() {
		return interesVencidoNoExigible;
	}

	public void setInteresVencidoNoExigible(Double interesVencidoNoExigible) {
		this.interesVencidoNoExigible = interesVencidoNoExigible;
	}

	public Double getInteresVencidoExigible() {
		return interesVencidoExigible;
	}

	public void setInteresVencidoExigible(Double interesVencidoExigible) {
		this.interesVencidoExigible = interesVencidoExigible;
	}

	public Double getIvaVigenteNoExigible() {
		return ivaVigenteNoExigible;
	}

	public void setIvaVigenteNoExigible(Double ivaVigenteNoExigible) {
		this.ivaVigenteNoExigible = ivaVigenteNoExigible;
	}

	public Double getIvaVigenteExigible() {
		return ivaVigenteExigible;
	}

	public void setIvaVigenteExigible(Double ivaVigenteExigible) {
		this.ivaVigenteExigible = ivaVigenteExigible;
	}

	public Double getIvaVencidoNoExigible() {
		return ivaVencidoNoExigible;
	}

	public void setIvaVencidoNoExigible(Double ivaVencidoNoExigible) {
		this.ivaVencidoNoExigible = ivaVencidoNoExigible;
	}

	public Double getIvaVencidoExigible() {
		return ivaVencidoExigible;
	}

	public void setIvaVencidoExigible(Double ivaVencidoExigible) {
		this.ivaVencidoExigible = ivaVencidoExigible;
	}

	public Double getComisionInteresDiferidoVigenteNoExigible() {
		return comisionInteresDiferidoVigenteNoExigible;
	}

	public void setComisionInteresDiferidoVigenteNoExigible(Double comisionInteresDiferidoVigenteNoExigible) {
		this.comisionInteresDiferidoVigenteNoExigible = comisionInteresDiferidoVigenteNoExigible;
	}

	public Double getComisionInteresDiferidoVigenteExigible() {
		return comisionInteresDiferidoVigenteExigible;
	}

	public void setComisionInteresDiferidoVigenteExigible(Double comisionInteresDiferidoVigenteExigible) {
		this.comisionInteresDiferidoVigenteExigible = comisionInteresDiferidoVigenteExigible;
	}

	public Double getComisionInteresDiferidoVencidoNoExigible() {
		return comisionInteresDiferidoVencidoNoExigible;
	}

	public void setComisionInteresDiferidoVencidoNoExigible(Double comisionInteresDiferidoVencidoNoExigible) {
		this.comisionInteresDiferidoVencidoNoExigible = comisionInteresDiferidoVencidoNoExigible;
	}

	public Double getComisionInteresDiferidoVencidoExigible() {
		return comisionInteresDiferidoVencidoExigible;
	}

	public void setComisionInteresDiferidoVencidoExigible(Double comisionInteresDiferidoVencidoExigible) {
		this.comisionInteresDiferidoVencidoExigible = comisionInteresDiferidoVencidoExigible;
	}

	public Double getComisionIvaDiferidoVigenteNoExigible() {
		return comisionIvaDiferidoVigenteNoExigible;
	}

	public void setComisionIvaDiferidoVigenteNoExigible(Double comisionIvaDiferidoVigenteNoExigible) {
		this.comisionIvaDiferidoVigenteNoExigible = comisionIvaDiferidoVigenteNoExigible;
	}

	public Double getComisionIvaDiferidoVigenteExigible() {
		return comisionIvaDiferidoVigenteExigible;
	}

	public void setComisionIvaDiferidoVigenteExigible(Double comisionIvaDiferidoVigenteExigible) {
		this.comisionIvaDiferidoVigenteExigible = comisionIvaDiferidoVigenteExigible;
	}

	public Double getComisionIvaDiferidoVencidoNoExigible() {
		return comisionIvaDiferidoVencidoNoExigible;
	}

	public void setComisionIvaDiferidoVencidoNoExigible(Double comisionIvaDiferidoVencidoNoExigible) {
		this.comisionIvaDiferidoVencidoNoExigible = comisionIvaDiferidoVencidoNoExigible;
	}

	public Double getComisionIvaDiferidoVencidoExigible() {
		return comisionIvaDiferidoVencidoExigible;
	}

	public void setComisionIvaDiferidoVencidoExigible(Double comisionIvaDiferidoVencidoExigible) {
		this.comisionIvaDiferidoVencidoExigible = comisionIvaDiferidoVencidoExigible;
	}

	public Double getComisionPorCobrar() {
		return comisionPorCobrar;
	}

	public void setComisionPorCobrar(Double comisionPorCobrar) {
		this.comisionPorCobrar = comisionPorCobrar;
	}

	public Double getIvaComisionPorCobrar() {
		return ivaComisionPorCobrar;
	}

	public void setIvaComisionPorCobrar(Double ivaComisionPorCobrar) {
		this.ivaComisionPorCobrar = ivaComisionPorCobrar;
	}

	public Double getMontoReserva() {
		return montoReserva;
	}

	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}

	public FmatfCatSubEstatus getFmatfCatSubEstatus() {
		return fmatfCatSubEstatus;
	}

	public void setFmatfCatSubEstatus(FmatfCatSubEstatus fmatfCatSubEstatus) {
		this.fmatfCatSubEstatus = fmatfCatSubEstatus;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getVentaCarteraEstatus() {
		return ventaCarteraEstatus;
	}

	public void setVentaCarteraEstatus(String ventaCarteraEstatus) {
		this.ventaCarteraEstatus = ventaCarteraEstatus;
	}

	public Long getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Long diasAtraso) {
		this.diasAtraso = diasAtraso;
	}
	
}