package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;

/**
 * FmatfTEprcConsumo entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTEprcBancoppelCiConsumo implements java.io.Serializable {

	// Fields

	private Long idReporte;
	private Date fechaCalculo;
	private Long idUsuario;
	private Long idPeriodo;
	private Long idTipoCartera;
	private Long idPropietario;
	
	private Long idOper;
	private Long idEstatusCartera;
	private String folioRug;
	
	private Integer facturacionesAtrasadas;
	private Double ingresos;
	private Integer mesesSics;
	private Integer antiguedadSics;
	private Double montoPagarSics;
	private Double saldoCapital;
	private Double interesesDev;
	private Double carteraTotal;
	
	private Double exigibleT3;
	private Double exigibleSpT3;
	private Double pagoT3;
	private Double volPagoT3;
	private Double pendienteT3;
	private Double exigibleT2;
	private Double exigibleSpT2;
	private Double pagoT2;
	private Double volPagoT2;
	private Double pendienteT2;
	private Double exigibleT1;
	private Double exigibleSpT1;
	private Double pagoT1;
	private Double volPagoT1;
	private Double pendienteT1;
	private Double exigibleT0;
	private Double exigibleSpT0;
	private Double pagoT0;
	private Double volPagoT0;
	private Double pendienteT0;
	
	private Double porcPago;
	private Integer atr;
	private Boolean alto;
	private Boolean medio;
	private Boolean bajo;
	private Integer meses;
	private Double z;
	
	private Double piCalculada;
	private Double pi;	
	
	private Double coberturaGarantia;
	
	private Double ei;
	private Double eiCubierto;
	private Double eiExpuesto;

	private Double sp;
	private Double spCubierto;
	private Double spExpuesto;
	
	private Double montoReservaCubierta;
	private Double montoReservaExpuesta;
	private Double montoReserva;
	
	private Double reserva;
	
	private Integer etapaActual;
	private Integer etapaAnterior;
	
	 private Date 	fechaVtoActual;
	 private Date	fechaVtoPago;
	 private Integer diasAtraso;
	 
	private Date fechaCreacion;
	private String informacionSic;	 

	// Constructors

	/** default constructor */
	public FmatfTEprcBancoppelCiConsumo() {
	}

	/** minimal constructor */
	public FmatfTEprcBancoppelCiConsumo(Long idUsuario, Long idPeriodo, Long idTipoCartera, Long idPropietario, Long idOper, Long idEstatusCartera) {
		this.idUsuario = idUsuario;
		this.idPeriodo = idPeriodo;
		this.idTipoCartera = idTipoCartera;
		this.idPropietario = idPropietario;
		this.idOper = idOper;
		this.idEstatusCartera = idEstatusCartera;
	}

	/** full constructor */
	public FmatfTEprcBancoppelCiConsumo(Date fechaCalculo, Long idUsuario, Long idPeriodo, Long idTipoCartera, Long idPropietario, Long idOper, Long idEstatusCartera,
			Integer facturacionesAtrasadas, Double ingresos, Integer mesesSics, Integer antiguedadSics, Double montoPagarSics, Double saldoCapital, Double interesesDev, Double carteraTotal,
			Double exigibleT3, Double exigibleSpT3, Double pagoT3, Double volPagoT3, Double pendienteT3, Double exigibleT2, Double exigibleSpT2, Double pagoT2, Double volPagoT2, Double pendienteT2,
			Double exigibleT1, Double exigibleSpT1, Double pagoT1, Double volPagoT1, Double pendienteT1, Double exigibleT0, Double exigibleSpT0, Double pagoT0, Double volPagoT0, Double pendienteT0,
			Double porcPago, Integer atr, Boolean alto, Boolean medio, Boolean bajo, Double z, Double piCalculada, Double pi, Double ei, Double sp, Double reserva, Double montoReserva, Integer meses,
			Integer etapaActual, Integer etapaAnterior, Date fechaVtoActual, Date fechaVtoPago, Integer diasAtraso, Date fechaCreacion, String informacionSic) {
		this.fechaCalculo = fechaCalculo;
		this.idUsuario = idUsuario;
		this.idPeriodo = idPeriodo;
		this.idTipoCartera = idTipoCartera;
		this.idPropietario = idPropietario;
		this.idOper = idOper;
		this.idEstatusCartera = idEstatusCartera;
		this.facturacionesAtrasadas = facturacionesAtrasadas;
		this.ingresos = ingresos;
		this.mesesSics = mesesSics;
		this.antiguedadSics = antiguedadSics;
		this.montoPagarSics = montoPagarSics;
		this.saldoCapital = saldoCapital;
		this.interesesDev = interesesDev;
		this.carteraTotal = carteraTotal;
		this.exigibleT3 = exigibleT3;
		this.exigibleSpT3 = exigibleSpT3;
		this.pagoT3 = pagoT3;
		this.volPagoT3 = volPagoT3;
		this.pendienteT3 = pendienteT3;
		this.exigibleT2 = exigibleT2;
		this.exigibleSpT2 = exigibleSpT2;
		this.pagoT2 = pagoT2;
		this.volPagoT2 = volPagoT2;
		this.pendienteT2 = pendienteT2;
		this.exigibleT1 = exigibleT1;
		this.exigibleSpT1 = exigibleSpT1;
		this.pagoT1 = pagoT1;
		this.volPagoT1 = volPagoT1;
		this.pendienteT1 = pendienteT1;
		this.exigibleT0 = exigibleT0;
		this.exigibleSpT0 = exigibleSpT0;
		this.pagoT0 = pagoT0;
		this.volPagoT0 = volPagoT0;
		this.pendienteT0 = pendienteT0;
		this.porcPago = porcPago;
		this.atr = atr;
		this.alto = alto;
		this.medio = medio;
		this.bajo = bajo;
		this.z = z;
		this.piCalculada = piCalculada;
		this.pi = pi;
		this.ei = ei;
		this.sp = sp;
		this.reserva = reserva;
		this.montoReserva = montoReserva;
		this.meses = meses;
		this.etapaActual = etapaActual;
		this.etapaAnterior = etapaAnterior;
        this.fechaVtoActual = fechaVtoActual;
        this.fechaVtoPago = fechaVtoPago;
        this.diasAtraso = diasAtraso;	
        this.fechaCreacion = fechaCreacion;
        this.informacionSic = informacionSic;
	}

	// Property accessors

	public Long getIdReporte() {
		return this.idReporte;
	}

	public void setIdReporte(Long idReporte) {
		this.idReporte = idReporte;
	}

	public Date getFechaCalculo() {
		return this.fechaCalculo;
	}

	public void setFechaCalculo(Date fechaCalculo) {
		this.fechaCalculo = fechaCalculo;
	}

	public Long getIdUsuario() {
		return this.idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Long getIdPeriodo() {
		return this.idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIdTipoCartera() {
		return this.idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public Long getIdPropietario() {
		return this.idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdEstatusCartera() {
		return this.idEstatusCartera;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	public Integer getFacturacionesAtrasadas() {
		return this.facturacionesAtrasadas;
	}

	public void setFacturacionesAtrasadas(Integer facturacionesAtrasadas) {
		this.facturacionesAtrasadas = facturacionesAtrasadas;
	}

	public Double getIngresos() {
		return this.ingresos;
	}

	public void setIngresos(Double ingresos) {
		this.ingresos = ingresos;
	}

	public Integer getMesesSics() {
		return this.mesesSics;
	}

	public void setMesesSics(Integer mesesSics) {
		this.mesesSics = mesesSics;
	}

	public Integer getAntiguedadSics() {
		return this.antiguedadSics;
	}

	public void setAntiguedadSics(Integer antiguedadSics) {
		this.antiguedadSics = antiguedadSics;
	}

	public Double getMontoPagarSics() {
		return this.montoPagarSics;
	}

	public void setMontoPagarSics(Double montoPagarSics) {
		this.montoPagarSics = montoPagarSics;
	}

	public Double getSaldoCapital() {
		return this.saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	public Double getInteresesDev() {
		return this.interesesDev;
	}

	public void setInteresesDev(Double interesesDev) {
		this.interesesDev = interesesDev;
	}

	public Double getCarteraTotal() {
		return this.carteraTotal;
	}

	public void setCarteraTotal(Double carteraTotal) {
		this.carteraTotal = carteraTotal;
	}

	public Double getExigibleT3() {
		return this.exigibleT3;
	}

	public void setExigibleT3(Double exigibleT3) {
		this.exigibleT3 = exigibleT3;
	}

	public Double getExigibleSpT3() {
		return this.exigibleSpT3;
	}

	public void setExigibleSpT3(Double exigibleSpT3) {
		this.exigibleSpT3 = exigibleSpT3;
	}

	public Double getPagoT3() {
		return this.pagoT3;
	}

	public void setPagoT3(Double pagoT3) {
		this.pagoT3 = pagoT3;
	}

	public Double getVolPagoT3() {
		return this.volPagoT3;
	}

	public void setVolPagoT3(Double volPagoT3) {
		this.volPagoT3 = volPagoT3;
	}

	public Double getPendienteT3() {
		return this.pendienteT3;
	}

	public void setPendienteT3(Double pendienteT3) {
		this.pendienteT3 = pendienteT3;
	}

	public Double getExigibleT2() {
		return this.exigibleT2;
	}

	public void setExigibleT2(Double exigibleT2) {
		this.exigibleT2 = exigibleT2;
	}

	public Double getExigibleSpT2() {
		return this.exigibleSpT2;
	}

	public void setExigibleSpT2(Double exigibleSpT2) {
		this.exigibleSpT2 = exigibleSpT2;
	}

	public Double getPagoT2() {
		return this.pagoT2;
	}

	public void setPagoT2(Double pagoT2) {
		this.pagoT2 = pagoT2;
	}

	public Double getVolPagoT2() {
		return this.volPagoT2;
	}

	public void setVolPagoT2(Double volPagoT2) {
		this.volPagoT2 = volPagoT2;
	}

	public Double getPendienteT2() {
		return this.pendienteT2;
	}

	public void setPendienteT2(Double pendienteT2) {
		this.pendienteT2 = pendienteT2;
	}

	public Double getExigibleT1() {
		return this.exigibleT1;
	}

	public void setExigibleT1(Double exigibleT1) {
		this.exigibleT1 = exigibleT1;
	}

	public Double getExigibleSpT1() {
		return this.exigibleSpT1;
	}

	public void setExigibleSpT1(Double exigibleSpT1) {
		this.exigibleSpT1 = exigibleSpT1;
	}

	public Double getPagoT1() {
		return this.pagoT1;
	}

	public void setPagoT1(Double pagoT1) {
		this.pagoT1 = pagoT1;
	}

	public Double getVolPagoT1() {
		return this.volPagoT1;
	}

	public void setVolPagoT1(Double volPagoT1) {
		this.volPagoT1 = volPagoT1;
	}

	public Double getPendienteT1() {
		return this.pendienteT1;
	}

	public void setPendienteT1(Double pendienteT1) {
		this.pendienteT1 = pendienteT1;
	}

	public Double getExigibleT0() {
		return this.exigibleT0;
	}

	public void setExigibleT0(Double exigibleT0) {
		this.exigibleT0 = exigibleT0;
	}

	public Double getExigibleSpT0() {
		return this.exigibleSpT0;
	}

	public void setExigibleSpT0(Double exigibleSpT0) {
		this.exigibleSpT0 = exigibleSpT0;
	}

	public Double getPagoT0() {
		return this.pagoT0;
	}

	public void setPagoT0(Double pagoT0) {
		this.pagoT0 = pagoT0;
	}

	public Double getVolPagoT0() {
		return this.volPagoT0;
	}

	public void setVolPagoT0(Double volPagoT0) {
		this.volPagoT0 = volPagoT0;
	}

	public Double getPendienteT0() {
		return this.pendienteT0;
	}

	public void setPendienteT0(Double pendienteT0) {
		this.pendienteT0 = pendienteT0;
	}

	public Double getPorcPago() {
		return this.porcPago;
	}

	public void setPorcPago(Double porcPago) {
		this.porcPago = porcPago;
	}

	public Integer getAtr() {
		return this.atr;
	}

	public void setAtr(Integer atr) {
		this.atr = atr;
	}

	public Boolean getAlto() {
		return this.alto;
	}

	public void setAlto(Boolean alto) {
		this.alto = alto;
	}

	public Boolean getMedio() {
		return this.medio;
	}

	public void setMedio(Boolean medio) {
		this.medio = medio;
	}

	public Boolean getBajo() {
		return this.bajo;
	}

	public void setBajo(Boolean bajo) {
		this.bajo = bajo;
	}

	public Double getZ() {
		return this.z;
	}

	public void setZ(Double z) {
		this.z = z;
	}

	public Double getPiCalculada() {
		return this.piCalculada;
	}

	public void setPiCalculada(Double piCalculada) {
		this.piCalculada = piCalculada;
	}

	public Double getPi() {
		return this.pi;
	}

	public void setPi(Double pi) {
		this.pi = pi;
	}

	public Double getEi() {
		return this.ei;
	}

	public void setEi(Double ei) {
		this.ei = ei;
	}

	public Double getSp() {
		return this.sp;
	}

	public void setSp(Double sp) {
		this.sp = sp;
	}

	public Double getReserva() {
		return this.reserva;
	}

	public void setReserva(Double reserva) {
		this.reserva = reserva;
	}

	public Double getMontoReserva() {
		return this.montoReserva;
	}

	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}

	public Integer getMeses() {
		return this.meses;
	}

	public void setMeses(Integer meses) {
		this.meses = meses;
	}

	public Double getCoberturaGarantia() {
		return coberturaGarantia;
	}

	public void setCoberturaGarantia(Double coberturaGarantia) {
		this.coberturaGarantia = coberturaGarantia;
	}

	public Double getEiCubierto() {
		return eiCubierto;
	}

	public void setEiCubierto(Double eiCubierto) {
		this.eiCubierto = eiCubierto;
	}

	public Double getEiExpuesto() {
		return eiExpuesto;
	}

	public void setEiExpuesto(Double eiExpuesto) {
		this.eiExpuesto = eiExpuesto;
	}

	public Double getSpCubierto() {
		return spCubierto;
	}

	public void setSpCubierto(Double spCubierto) {
		this.spCubierto = spCubierto;
	}

	public Double getSpExpuesto() {
		return spExpuesto;
	}

	public void setSpExpuesto(Double spExpuesto) {
		this.spExpuesto = spExpuesto;
	}

	public Double getMontoReservaCubierta() {
		return montoReservaCubierta;
	}

	public void setMontoReservaCubierta(Double montoReservaCubierta) {
		this.montoReservaCubierta = montoReservaCubierta;
	}

	public Double getMontoReservaExpuesta() {
		return montoReservaExpuesta;
	}

	public void setMontoReservaExpuesta(Double montoReservaExpuesta) {
		this.montoReservaExpuesta = montoReservaExpuesta;
	}

	public String getFolioRug() {
		return folioRug;
	}

	public void setFolioRug(String folioRug) {
		this.folioRug = folioRug;
	}

	public Integer getEtapaActual() {
		return etapaActual;
	}

	public void setEtapaActual(Integer etapaActual) {
		this.etapaActual = etapaActual;
	}

	public Integer getEtapaAnterior() {
		return etapaAnterior;
	}

	public void setEtapaAnterior(Integer etapaAnterior) {
		this.etapaAnterior = etapaAnterior;
	}

	public Date getFechaVtoActual() {
		return fechaVtoActual;
	}

	public void setFechaVtoActual(Date fechaVtoActual) {
		this.fechaVtoActual = fechaVtoActual;
	}

	public Date getFechaVtoPago() {
		return fechaVtoPago;
	}

	public void setFechaVtoPago(Date fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}

	public Integer getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Integer diasAtraso) {
		this.diasAtraso = diasAtraso;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getInformacionSic() {
		return informacionSic;
	}

	public void setInformacionSic(String informacionSic) {
		this.informacionSic = informacionSic;
	}

}