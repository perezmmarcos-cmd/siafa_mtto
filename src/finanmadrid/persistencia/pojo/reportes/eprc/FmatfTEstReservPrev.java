package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;

import javax.validation.constraints.Size;

import org.fmm.validaciones.DecimalSize;

/**
 * FmatfTEstReservPrev entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEstReservPrev implements java.io.Serializable {

	private static final long serialVersionUID = -1534110426198062106L;
	
	private Long idReporte;
	private Long consecutivo;
	private Long idPeriodo;
	private Long idPropietario;
	private Long idTipoCartera;
	
	private Long numContrato;
	private Date fechaEntrega;
	private Date fechaReg;
	private Date fechaVto;
	private String tipoCredito;	
	private Long vigencia;
	
	private String estatus;
	
	@Size(max=255, message="Excede el límite de 255 caracteres")
	private String nombreCte;	
	@Size(max=255, message="Excede el límite de 255 caracteres")
	private String numCte;	
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double saldoCapital;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")	
	private Double interesesDev;	
	@DecimalSize(max=6,message="Número de decimales excede 6 dígitos")
	private Double reserva;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double importeFinanciado;

	private Date fechaPago;
	private Date fechaVtoPago;
	private Long diasAtraso;
	private Integer atr;
	
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleT4;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleSpT4;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double pagoT4;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleT3;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleSpT3;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double pagoT3;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleT2;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleSpT2;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double pagoT2;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleT1;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleSpT1;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double pagoT1;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleT0;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double exigibleSpT0;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double pagoT0;
	
	private Double porcPago;
	
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double ppa;
	
	@DecimalSize(max=6,message="Número de decimales excede 6 dígitos")
	private Double pi;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double vbf;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double eiCubierto;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double montoReserva;
	@DecimalSize(max=6,message="Número de decimales excede 6 dígitos")
	private Double sp;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double eiExpuesto;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double carteraTotal;
	@DecimalSize(max=6,message="Número de decimales excede 6 dígitos")
	private Double porcentajeCubierto;
	@DecimalSize(max=6,message="Número de decimales excede 6 dígitos")
	private Double porcentajeExpuesto;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")	
	private Double reservaCubierta;
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double reservaExpuesta;
	
	public FmatfTEstReservPrev() {
		super();
	}

	public FmatfTEstReservPrev(Long idReporte, Long idPropietario, Date fechaEntrega, Long consecutivo, Date fechaReg, Date fechaVto, Long numContrato, String nombreCte, String numCte,
			String tipoCredito, Double saldoCapital, Double interesesDev, Double reserva, Double importeFinanciado, Long vigencia, Date fechaPago, Date fechaVtoPago, Long diasAtraso, Integer atr,
			Double exigibleT4, Double exigibleSpT4, Double pagoT4, Double exigibleT3, Double exigibleSpT3, Double pagoT3, Double exigibleT2, Double exigibleSpT2, Double pagoT2, Double exigibleT1,
			Double exigibleSpT1, Double pagoT1, Double exigibleT0, Double exigibleSpT0, Double pagoT0, Double porcPago, Double ppa, Double pi, Double vbf, Double eiCubierto, Double montoReserva,
			Double sp, Long idPeriodo, Double eiExpuesto, Long idTipoCartera, String estatus, Double carteraTotal, Double porcentajeCubierto, Double porcentajeExpuesto, Double reservaCubierta,
			Double reservaExpuesta) {
		super();
		this.idReporte = idReporte;
		this.idPropietario = idPropietario;
		this.fechaEntrega = fechaEntrega;
		this.consecutivo = consecutivo;
		this.fechaReg = fechaReg;
		this.fechaVto = fechaVto;
		this.numContrato = numContrato;
		this.nombreCte = nombreCte;
		this.numCte = numCte;
		this.tipoCredito = tipoCredito;
		this.saldoCapital = saldoCapital;
		this.interesesDev = interesesDev;
		this.reserva = reserva;
		this.importeFinanciado = importeFinanciado;
		this.vigencia = vigencia;
		this.fechaPago = fechaPago;
		this.fechaVtoPago = fechaVtoPago;
		this.diasAtraso = diasAtraso;
		this.atr = atr;
		this.exigibleT4 = exigibleT4;
		this.exigibleSpT4 = exigibleSpT4;
		this.pagoT4 = pagoT4;
		this.exigibleT3 = exigibleT3;
		this.exigibleSpT3 = exigibleSpT3;
		this.pagoT3 = pagoT3;
		this.exigibleT2 = exigibleT2;
		this.exigibleSpT2 = exigibleSpT2;
		this.pagoT2 = pagoT2;
		this.exigibleT1 = exigibleT1;
		this.exigibleSpT1 = exigibleSpT1;
		this.pagoT1 = pagoT1;
		this.exigibleT0 = exigibleT0;
		this.exigibleSpT0 = exigibleSpT0;
		this.pagoT0 = pagoT0;
		this.porcPago = porcPago;
		this.ppa = ppa;
		this.pi = pi;
		this.vbf = vbf;
		this.eiCubierto = eiCubierto;
		this.montoReserva = montoReserva;
		this.sp = sp;
		this.idPeriodo = idPeriodo;
		this.eiExpuesto = eiExpuesto;
		this.idTipoCartera = idTipoCartera;
		this.estatus = estatus;
		this.carteraTotal = carteraTotal;
		this.porcentajeCubierto = porcentajeCubierto;
		this.porcentajeExpuesto = porcentajeExpuesto;
		this.reservaCubierta = reservaCubierta;
		this.reservaExpuesta = reservaExpuesta;
	}

	public Long getIdReporte() {
		return idReporte;
	}

	public void setIdReporte(Long idReporte) {
		this.idReporte = idReporte;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public Date getFechaEntrega() {
		return fechaEntrega;
	}

	public void setFechaEntrega(Date fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}

	public Long getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(Long consecutivo) {
		this.consecutivo = consecutivo;
	}

	public Date getFechaReg() {
		return fechaReg;
	}

	public void setFechaReg(Date fechaReg) {
		this.fechaReg = fechaReg;
	}

	public Date getFechaVto() {
		return fechaVto;
	}

	public void setFechaVto(Date fechaVto) {
		this.fechaVto = fechaVto;
	}

	public Long getNumContrato() {
		return numContrato;
	}

	public void setNumContrato(Long numContrato) {
		this.numContrato = numContrato;
	}

	public String getNombreCte() {
		return nombreCte;
	}

	public void setNombreCte(String nombreCte) {
		this.nombreCte = nombreCte;
	}

	public String getNumCte() {
		return numCte;
	}

	public void setNumCte(String numCte) {
		this.numCte = numCte;
	}

	public String getTipoCredito() {
		return tipoCredito;
	}

	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	public Double getInteresesDev() {
		return interesesDev;
	}

	public void setInteresesDev(Double interesesDev) {
		this.interesesDev = interesesDev;
	}

	public Double getReserva() {
		return reserva;
	}

	public void setReserva(Double reserva) {
		this.reserva = reserva;
	}

	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	public Long getVigencia() {
		return vigencia;
	}

	public void setVigencia(Long vigencia) {
		this.vigencia = vigencia;
	}

	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Date getFechaVtoPago() {
		return fechaVtoPago;
	}

	public void setFechaVtoPago(Date fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}

	public Long getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Long diasAtraso) {
		this.diasAtraso = diasAtraso;
	}

	public Integer getAtr() {
		return atr;
	}

	public void setAtr(Integer atr) {
		this.atr = atr;
	}

	public Double getExigibleT4() {
		return exigibleT4;
	}

	public void setExigibleT4(Double exigibleT4) {
		this.exigibleT4 = exigibleT4;
	}

	public Double getExigibleSpT4() {
		return exigibleSpT4;
	}

	public void setExigibleSpT4(Double exigibleSpT4) {
		this.exigibleSpT4 = exigibleSpT4;
	}

	public Double getPagoT4() {
		return pagoT4;
	}

	public void setPagoT4(Double pagoT4) {
		this.pagoT4 = pagoT4;
	}

	public Double getExigibleT3() {
		return exigibleT3;
	}

	public void setExigibleT3(Double exigibleT3) {
		this.exigibleT3 = exigibleT3;
	}

	public Double getExigibleSpT3() {
		return exigibleSpT3;
	}

	public void setExigibleSpT3(Double exigibleSpT3) {
		this.exigibleSpT3 = exigibleSpT3;
	}

	public Double getPagoT3() {
		return pagoT3;
	}

	public void setPagoT3(Double pagoT3) {
		this.pagoT3 = pagoT3;
	}

	public Double getExigibleT2() {
		return exigibleT2;
	}

	public void setExigibleT2(Double exigibleT2) {
		this.exigibleT2 = exigibleT2;
	}

	public Double getExigibleSpT2() {
		return exigibleSpT2;
	}

	public void setExigibleSpT2(Double exigibleSpT2) {
		this.exigibleSpT2 = exigibleSpT2;
	}

	public Double getPagoT2() {
		return pagoT2;
	}

	public void setPagoT2(Double pagoT2) {
		this.pagoT2 = pagoT2;
	}

	public Double getExigibleT1() {
		return exigibleT1;
	}

	public void setExigibleT1(Double exigibleT1) {
		this.exigibleT1 = exigibleT1;
	}

	public Double getExigibleSpT1() {
		return exigibleSpT1;
	}

	public void setExigibleSpT1(Double exigibleSpT1) {
		this.exigibleSpT1 = exigibleSpT1;
	}

	public Double getPagoT1() {
		return pagoT1;
	}

	public void setPagoT1(Double pagoT1) {
		this.pagoT1 = pagoT1;
	}

	public Double getExigibleT0() {
		return exigibleT0;
	}

	public void setExigibleT0(Double exigibleT0) {
		this.exigibleT0 = exigibleT0;
	}

	public Double getExigibleSpT0() {
		return exigibleSpT0;
	}

	public void setExigibleSpT0(Double exigibleSpT0) {
		this.exigibleSpT0 = exigibleSpT0;
	}

	public Double getPagoT0() {
		return pagoT0;
	}

	public void setPagoT0(Double pagoT0) {
		this.pagoT0 = pagoT0;
	}

	public Double getPorcPago() {
		return porcPago;
	}

	public void setPorcPago(Double porcPago) {
		this.porcPago = porcPago;
	}

	public Double getPpa() {
		return ppa;
	}

	public void setPpa(Double ppa) {
		this.ppa = ppa;
	}

	public Double getPi() {
		return pi;
	}

	public void setPi(Double pi) {
		this.pi = pi;
	}

	public Double getVbf() {
		return vbf;
	}

	public void setVbf(Double vbf) {
		this.vbf = vbf;
	}

	public Double getEiCubierto() {
		return eiCubierto;
	}

	public void setEiCubierto(Double eiCubierto) {
		this.eiCubierto = eiCubierto;
	}

	public Double getMontoReserva() {
		return montoReserva;
	}

	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}

	public Double getSp() {
		return sp;
	}

	public void setSp(Double sp) {
		this.sp = sp;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Double getEiExpuesto() {
		return eiExpuesto;
	}

	public void setEiExpuesto(Double eiExpuesto) {
		this.eiExpuesto = eiExpuesto;
	}

	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Double getCarteraTotal() {
		return carteraTotal;
	}

	public void setCarteraTotal(Double carteraTotal) {
		this.carteraTotal = carteraTotal;
	}

	public Double getPorcentajeCubierto() {
		return porcentajeCubierto;
	}

	public void setPorcentajeCubierto(Double porcentajeCubierto) {
		this.porcentajeCubierto = porcentajeCubierto;
	}

	public Double getPorcentajeExpuesto() {
		return porcentajeExpuesto;
	}

	public void setPorcentajeExpuesto(Double porcentajeExpuesto) {
		this.porcentajeExpuesto = porcentajeExpuesto;
	}

	public Double getReservaCubierta() {
		return reservaCubierta;
	}

	public void setReservaCubierta(Double reservaCubierta) {
		this.reservaCubierta = reservaCubierta;
	}

	public Double getReservaExpuesta() {
		return reservaExpuesta;
	}

	public void setReservaExpuesta(Double reservaExpuesta) {
		this.reservaExpuesta = reservaExpuesta;
	}

}