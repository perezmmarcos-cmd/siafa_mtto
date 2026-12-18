package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.fmm.archivos.batch.ObjetoLoteable;
import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCConsumo implements Serializable, ObjetoLoteable {

	private	Long	idReporte;
	private	Long	idOper;
	private	String	idPropietario;
	private	Date	fechaEntrega;
	private	Long	consecutivo;
	private	Date	fechaReg;
	private	Date	fechaVto;
	private	Long	numContrato;
	private	String	nombreCte;
	private	String	numCte;
	private	String	tipoCredito;
	private	Double	saldoCapital;
	private	Double	interesesDev;
	private	Float	reserva;
	private	Double	importeFinanciado;
	private	Long	vigencia;
	private	Date	fechaPago;
	private	Date	fechaVtoPago;
	private	Long	diasAtraso;
	private	Long	atr;
	private	Double	exigibleT4;
	private	Double	exigibleSpT4;
	private	Double	pagoT4;
	private	Double	exigibleT3;
	private	Double	exigibleSpT3;
	private	Double	pagoT3;
	private	Double	exigibleT2;
	private	Double	exigibleSpT2;
	private	Double	pagoT2;
	private	Double	exigibleT1;
	private	Double	exigibleSpT1;
	private	Double	pagoT1;
	private	Double	exigibleT0;
	private	Double	exigibleSpT0;
	private	Double	pagoT0;
	private	Double	porcPago;
	private	Double	ppa;
	private	Double	pi;
	private	Double	vbf;
	private	Double	eiCubierto;
	private	Double	montoReserva;
	private	Double	sp;
	private	Long	idPeriodo;
	private	Double	eiExpuesto;
	private	String	idTipoCartera;
	private String  estatus;
	private	Double	carteraTotal;
	private	Double	porcentajeCubierto;
	private	Double	porcentajeExpuesto;
	private	Double	reservaCubierta;
	private	Double	reservaExpuesta;
	
	private	Float	tasaAnual;
	private	Double	mensualidad;
	
	public SqlEPRCConsumo() {
		super();
	}


	@Id
	@Column(name="ID_REPORTE")
	public Long getIdReporte() {
		return idReporte;
	}
	
	public void setIdReporte(Long idReporte) {
		this.idReporte = idReporte;
	}
	
	@Column(name="ID_OPER")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	@Column(name="ID_PROPIETARIO")
	public String getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(String idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Column(name="FECHA_ENTREGA")
	public Date getFechaEntrega() {
		return fechaEntrega;
	}

	public void setFechaEntrega(Date fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}

	@Column(name="CONSECUTIVO")
	public Long getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(Long consecutivo) {
		this.consecutivo = consecutivo;
	}

	@Column(name="FECHA_REG")
	public Date getFechaReg() {
		return fechaReg;
	}

	public void setFechaReg(Date fechaReg) {
		this.fechaReg = fechaReg;
	}

	@Column(name="FECHA_VTO")
	public Date getFechaVto() {
		return fechaVto;
	}

	public void setFechaVto(Date fechaVto) {
		this.fechaVto = fechaVto;
	}

	@Column(name="NUM_CONTRATO")
	public Long getNumContrato() {
		return numContrato;
	}

	public void setNumContrato(Long numContrato) {
		this.numContrato = numContrato;
	}

	@Column(name="NOMBRE_CTE")
	public String getNombreCte() {
		return nombreCte;
	}

	public void setNombreCte(String nombreCte) {
		this.nombreCte = nombreCte;
	}

	@Column(name="NUM_CTE")
	public String getNumCte() {
		return numCte;
	}

	public void setNumCte(String numCte) {
		this.numCte = numCte;
	}

	@Column(name="TIPO_CREDITO")
	public String getTipoCredito() {
		return tipoCredito;
	}

	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

	@Column(name="SALDO_CAPITAL")
	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	@Column(name="INTERESES_DEV")
	public Double getInteresesDev() {
		return interesesDev;
	}

	public void setInteresesDev(Double interesesDev) {
		this.interesesDev = interesesDev;
	}

	@Column(name="reserva")
	public Float getReserva() {
		return reserva;
	}

	public void setReserva(Float reserva) {
		this.reserva = reserva;
	}

	@Column(name="IMPORTE_FINANCIADO")
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	@Column(name="VIGENCIA")
	public Long getVigencia() {
		return vigencia;
	}

	public void setVigencia(Long vigencia) {
		this.vigencia = vigencia;
	}

	@Column(name="FECHA_PAGO")
	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	@Column(name="FECHA_VTO_PAGO")
	public Date getFechaVtoPago() {
		return fechaVtoPago;
	}

	public void setFechaVtoPago(Date fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}

	@Column(name="DIAS_ATRASO")
	public Long getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Long diasAtraso) {
		this.diasAtraso = diasAtraso;
	}

	@Column(name="ATR")
	public Long getAtr() {
		return atr;
	}

	public void setAtr(Long atr) {
		this.atr = atr;
	}

	@Column(name="EXIGIBLE_T4")
	public Double getExigibleT4() {
		return exigibleT4;
	}

	public void setExigibleT4(Double exigibleT4) {
		this.exigibleT4 = exigibleT4;
	}

	@Column(name="EXIGIBLE_SP_T4")
	public Double getExigibleSpT4() {
		return exigibleSpT4;
	}

	public void setExigibleSpT4(Double exigibleSpT4) {
		this.exigibleSpT4 = exigibleSpT4;
	}

	@Column(name="PAGO_T4")
	public Double getPagoT4() {
		return pagoT4;
	}

	public void setPagoT4(Double pagoT4) {
		this.pagoT4 = pagoT4;
	}

	@Column(name="EXIGIBLE_T3")
	public Double getExigibleT3() {
		return exigibleT3;
	}

	public void setExigibleT3(Double exigibleT3) {
		this.exigibleT3 = exigibleT3;
	}

	@Column(name="EXIGIBLE_SP_T3")
	public Double getExigibleSpT3() {
		return exigibleSpT3;
	}

	public void setExigibleSpT3(Double exigibleSpT3) {
		this.exigibleSpT3 = exigibleSpT3;
	}

	@Column(name="PAGO_T3")
	public Double getPagoT3() {
		return pagoT3;
	}

	public void setPagoT3(Double pagoT3) {
		this.pagoT3 = pagoT3;
	}

	@Column(name="EXIGIBLE_T2")
	public Double getExigibleT2() {
		return exigibleT2;
	}

	public void setExigibleT2(Double exigibleT2) {
		this.exigibleT2 = exigibleT2;
	}

	@Column(name="EXIGIBLE_SP_T2")
	public Double getExigibleSpT2() {
		return exigibleSpT2;
	}

	public void setExigibleSpT2(Double exigibleSpT2) {
		this.exigibleSpT2 = exigibleSpT2;
	}

	@Column(name="PAGO_T2")
	public Double getPagoT2() {
		return pagoT2;
	}

	public void setPagoT2(Double pagoT2) {
		this.pagoT2 = pagoT2;
	}

	@Column(name="EXIGIBLE_T1")
	public Double getExigibleT1() {
		return exigibleT1;
	}

	public void setExigibleT1(Double exigibleT1) {
		this.exigibleT1 = exigibleT1;
	}

	@Column(name="EXIGIBLE_SP_T1")
	public Double getExigibleSpT1() {
		return exigibleSpT1;
	}

	public void setExigibleSpT1(Double exigibleSpT1) {
		this.exigibleSpT1 = exigibleSpT1;
	}

	@Column(name="PAGO_T1")
	public Double getPagoT1() {
		return pagoT1;
	}

	public void setPagoT1(Double pagoT1) {
		this.pagoT1 = pagoT1;
	}

	@Column(name="EXIGIBLE_T0")
	public Double getExigibleT0() {
		return exigibleT0;
	}

	public void setExigibleT0(Double exigibleT0) {
		this.exigibleT0 = exigibleT0;
	}

	@Column(name="EXIGIBLE_SP_T0")
	public Double getExigibleSpT0() {
		return exigibleSpT0;
	}

	public void setExigibleSpT0(Double exigibleSpT0) {
		this.exigibleSpT0 = exigibleSpT0;
	}

	@Column(name="PAGO_T0")
	public Double getPagoT0() {
		return pagoT0;
	}

	public void setPagoT0(Double pagoT0) {
		this.pagoT0 = pagoT0;
	}

	@Column(name="PORC_PAGO")
	public Double getPorcPago() {
		return porcPago;
	}

	public void setPorcPago(Double porcPago) {
		this.porcPago = porcPago;
	}

	@Column(name="PPA")
	public Double getPpa() {
		return ppa;
	}

	public void setPpa(Double ppa) {
		this.ppa = ppa;
	}

	@Column(name="PI")
	public Double getPi() {
		return pi;
	}

	public void setPi(Double pi) {
		this.pi = pi;
	}

	@Column(name="VBF")
	public Double getVbf() {
		return vbf;
	}

	public void setVbf(Double vbf) {
		this.vbf = vbf;
	}

	@Column(name="EI_CUBIERTO")
	public Double getEiCubierto() {
		return eiCubierto;
	}

	public void setEiCubierto(Double eiCubierto) {
		this.eiCubierto = eiCubierto;
	}

	@Column(name="MONTO_RESERVA")
	public Double getMontoReserva() {
		return montoReserva;
	}

	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}

	@Column(name="SP")
	public Double getSp() {
		return sp;
	}

	public void setSp(Double sp) {
		this.sp = sp;
	}

	@Column(name="ID_PERIODO")
	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	@Column(name="EI_EXPUESTO")
	public Double getEiExpuesto() {
		return eiExpuesto;
	}

	public void setEiExpuesto(Double eiExpuesto) {
		this.eiExpuesto = eiExpuesto;
	}

	@Column(name="ID_TIPO_CARTERA")
	public String getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(String idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	@Column(name="ESTATUS")
	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	@Column(name="CARTERA_TOTAL")
	public Double getCarteraTotal() {
		return carteraTotal;
	}

	public void setCarteraTotal(Double carteraTotal) {
		this.carteraTotal = carteraTotal;
	}

	@Column(name="PORCENTAJE_CUBIERTO")
	public Double getPorcentajeCubierto() {
		return porcentajeCubierto;
	}

	public void setPorcentajeCubierto(Double porcentajeCubierto) {
		this.porcentajeCubierto = porcentajeCubierto;
	}

	@Column(name="PORCENTAJE_EXPUESTO")
	public Double getPorcentajeExpuesto() {
		return porcentajeExpuesto;
	}

	public void setPorcentajeExpuesto(Double porcentajeExpuesto) {
		this.porcentajeExpuesto = porcentajeExpuesto;
	}

	@Column(name="RESERVA_CUBIERTA")
	public Double getReservaCubierta() {
		return reservaCubierta;
	}

	public void setReservaCubierta(Double reservaCubierta) {
		this.reservaCubierta = reservaCubierta;
	}

	@Column(name="RESERVA_EXPUESTA")
	public Double getReservaExpuesta() {
		return reservaExpuesta;
	}

	public void setReservaExpuesta(Double reservaExpuesta) {
		this.reservaExpuesta = reservaExpuesta;
	}

	@Override
	public String identificador() {
		return this.numContrato+"";
	}

	@Column(name="tasa_anual")
	public Float getTasaAnual() {
		return tasaAnual;
	}

	public void setTasaAnual(Float tasaAnual) {
		this.tasaAnual = tasaAnual;
	}

	@Column(name="mensualidad")
	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
}
