package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.fmm.archivos.batch.ObjetoLoteable;
import org.hibernate.annotations.Immutable;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlEPRCBaseConsumo implements Serializable, ObjetoLoteable {

	private Long idPropietario;
	private Long tipoPersona;

	private Date fechaRegistro;
	private Date fechaActivacion;
	private Date fechaVencimiento;

	private Long numeroContrato;
	private String estatus;
	private String nombreCliente;
	private String numeroCliente;

	private Double saldoCapital;
	private Double comisionApertura;
	private Double interesDevengado;

	private Date vtoContrato;
	private Double valorFactura;
	private Double importeFinanciado;
	private Integer vigencia;

	private Date fechaPago;
	private Date vtoPeriodoActual;
	private Long mesesAtrasoRIA;

	private Double t4Exigible;
	private Double t4ExigibleMasPendiente;
	private Double t4Pago;
	private Double t4VolPago;
	private Double t4Pendiente;

	private Double t3Exigible;
	private Double t3ExigibleMasPendiente;
	private Double t3Pago;
	private Double t3VolPago;
	private Double t3Pendiente;

	private Double t2Exigible;
	private Double t2ExigibleMasPendiente;
	private Double t2Pago;
	private Double t2VolPago;
	private Double t2Pendiente;

	private Double t1Exigible;
	private Double t1ExigibleMasPendiente;
	private Double t1Pago;
	private Double t1VolPago;
	private Double t1Pendiente;

	private Double t0Exigible;
	private Double t0ExigibleMasPendiente;
	private Double t0Pago;
	private Double t0VolPago;
	private Double t0Pendiente;

	private Double ppa;
	private Double vbf;
	private Double facturacionesImpagadas;
	
	private Date covidFechaInicio;
	private Date covidFechaFin;

	public SqlEPRCBaseConsumo() {
		super();
	}

	public SqlEPRCBaseConsumo(Long idPropietario, Long tipoPersona, Date fechaRegistro, Date fechaActivacion, Date fechaVencimiento, Long numeroContrato, String estatus, String nombreCliente, String numeroCliente, Double saldoCapital, Double comisionApertura, Double interesDevengado, Date vtoContrato,
			Double valorFactura, Double importeFinanciado, Integer vigencia, Date fechaPago, Date vtoPeriodoActual, Long mesesAtrasoRIA, Double t4Exigible, Double t4ExigibleMasPendiente, Double t4Pago, Double t4VolPago, Double t4Pendiente, Double t3Exigible, Double t3ExigibleMasPendiente,
			Double t3Pago, Double t3VolPago, Double t3Pendiente, Double t2Exigible, Double t2ExigibleMasPendiente, Double t2Pago, Double t2VolPago, Double t2Pendiente, Double t1Exigible, Double t1ExigibleMasPendiente, Double t1Pago, Double t1VolPago, Double t1Pendiente, Double t0Exigible,
			Double t0ExigibleMasPendiente, Double t0Pago, Double t0VolPago, Double t0Pendiente, Double ppa, Double vbf) {
		super();
		this.idPropietario = idPropietario;
		this.tipoPersona = tipoPersona;
		this.fechaRegistro = fechaRegistro;
		this.fechaActivacion = fechaActivacion;
		this.fechaVencimiento = fechaVencimiento;
		this.numeroContrato = numeroContrato;
		this.estatus = estatus;
		this.nombreCliente = nombreCliente;
		this.numeroCliente = numeroCliente;
		this.saldoCapital = saldoCapital;
		this.comisionApertura = comisionApertura;
		this.interesDevengado = interesDevengado;
		this.vtoContrato = vtoContrato;
		this.valorFactura = valorFactura;
		this.importeFinanciado = importeFinanciado;
		this.vigencia = vigencia;
		this.fechaPago = fechaPago;
		this.vtoPeriodoActual = vtoPeriodoActual;
		this.mesesAtrasoRIA = mesesAtrasoRIA;
		this.t4Exigible = t4Exigible;
		this.t4ExigibleMasPendiente = t4ExigibleMasPendiente;
		this.t4Pago = t4Pago;
		this.t4VolPago = t4VolPago;
		this.t4Pendiente = t4Pendiente;
		this.t3Exigible = t3Exigible;
		this.t3ExigibleMasPendiente = t3ExigibleMasPendiente;
		this.t3Pago = t3Pago;
		this.t3VolPago = t3VolPago;
		this.t3Pendiente = t3Pendiente;
		this.t2Exigible = t2Exigible;
		this.t2ExigibleMasPendiente = t2ExigibleMasPendiente;
		this.t2Pago = t2Pago;
		this.t2VolPago = t2VolPago;
		this.t2Pendiente = t2Pendiente;
		this.t1Exigible = t1Exigible;
		this.t1ExigibleMasPendiente = t1ExigibleMasPendiente;
		this.t1Pago = t1Pago;
		this.t1VolPago = t1VolPago;
		this.t1Pendiente = t1Pendiente;
		this.t0Exigible = t0Exigible;
		this.t0ExigibleMasPendiente = t0ExigibleMasPendiente;
		this.t0Pago = t0Pago;
		this.t0VolPago = t0VolPago;
		this.t0Pendiente = t0Pendiente;
		this.ppa = ppa;
		this.vbf = vbf;
	}

	
	@Id
	@Column(name="NUMERO_CONTRATO")
	public Long getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	
	@Override
	public String identificador() {
		return this.numeroContrato.toString();
	}
	
	@Column(name="id_propietario")
	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Column(name="tipo_persona")
	public Long getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	@Column(name="fecha_registro")
	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	@Column(name="fecha_activacion")
	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	@Column(name="fecha_vencimiento")
	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	@Column(name="estatus")
	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	@Column(name="nombre_cliente")
	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	@Column(name="numero_cliente")
	public String getNumeroCliente() {
		return numeroCliente;
	}

	public void setNumeroCliente(String numeroCliente) {
		this.numeroCliente = numeroCliente;
	}

	@Column(name="saldo_capital")
	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	@Column(name="comision_apertura")
	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	@Column(name="interes_devengado")
	public Double getInteresDevengado() {
		return interesDevengado;
	}

	public void setInteresDevengado(Double interesDevengado) {
		this.interesDevengado = interesDevengado;
	}

	@Column(name="vto_contrato")
	public Date getVtoContrato() {
		return vtoContrato;
	}

	public void setVtoContrato(Date vtoContrato) {
		this.vtoContrato = vtoContrato;
	}

	@Column(name="valor_factura")
	public Double getValorFactura() {
		return valorFactura;
	}

	public void setValorFactura(Double valorFactura) {
		this.valorFactura = valorFactura;
	}

	@Column(name="importe_financiado")
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	@Column(name="vigencia")
	public Integer getVigencia() {
		return vigencia;
	}

	public void setVigencia(Integer vigencia) {
		this.vigencia = vigencia;
	}

	@Column(name="fecha_pago")
	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	@Column(name="vto_periodo_actual")
	public Date getVtoPeriodoActual() {
		return vtoPeriodoActual;
	}

	public void setVtoPeriodoActual(Date vtoPeriodoActual) {
		this.vtoPeriodoActual = vtoPeriodoActual;
	}

	@Column(name="meses_atraso_ria")
	public Long getMesesAtrasoRIA() {
		return mesesAtrasoRIA;
	}

	public void setMesesAtrasoRIA(Long mesesAtrasoRIA) {
		this.mesesAtrasoRIA = mesesAtrasoRIA;
	}

	@Column(name="t4_exigible")
	public Double getT4Exigible() {
		return t4Exigible;
	}

	public void setT4Exigible(Double t4Exigible) {
		this.t4Exigible = t4Exigible;
	}

	@Column(name="t4_exigible_mas_pendiente")
	public Double getT4ExigibleMasPendiente() {
		return t4ExigibleMasPendiente;
	}

	public void setT4ExigibleMasPendiente(Double t4ExigibleMasPendiente) {
		this.t4ExigibleMasPendiente = t4ExigibleMasPendiente;
	}

	@Column(name="t4_pago")
	public Double getT4Pago() {
		return t4Pago;
	}

	public void setT4Pago(Double t4Pago) {
		this.t4Pago = t4Pago;
	}

	@Column(name="t4_vol_pago")
	public Double getT4VolPago() {
		return t4VolPago;
	}

	public void setT4VolPago(Double t4VolPago) {
		this.t4VolPago = t4VolPago;
	}

	@Column(name="t4_pendiente")
	public Double getT4Pendiente() {
		return t4Pendiente;
	}

	public void setT4Pendiente(Double t4Pendiente) {
		this.t4Pendiente = t4Pendiente;
	}

	@Column(name="t3_exigible")
	public Double getT3Exigible() {
		return t3Exigible;
	}

	public void setT3Exigible(Double t3Exigible) {
		this.t3Exigible = t3Exigible;
	}

	@Column(name="t3_exigible_mas_pendiente")
	public Double getT3ExigibleMasPendiente() {
		return t3ExigibleMasPendiente;
	}

	public void setT3ExigibleMasPendiente(Double t3ExigibleMasPendiente) {
		this.t3ExigibleMasPendiente = t3ExigibleMasPendiente;
	}

	@Column(name="t3_pago")
	public Double getT3Pago() {
		return t3Pago;
	}

	public void setT3Pago(Double t3Pago) {
		this.t3Pago = t3Pago;
	}

	@Column(name="t3_vol_pago")
	public Double getT3VolPago() {
		return t3VolPago;
	}

	public void setT3VolPago(Double t3VolPago) {
		this.t3VolPago = t3VolPago;
	}

	@Column(name="t3_pendiente")
	public Double getT3Pendiente() {
		return t3Pendiente;
	}

	public void setT3Pendiente(Double t3Pendiente) {
		this.t3Pendiente = t3Pendiente;
	}

	@Column(name="t2_exigible")
	public Double getT2Exigible() {
		return t2Exigible;
	}

	public void setT2Exigible(Double t2Exigible) {
		this.t2Exigible = t2Exigible;
	}

	@Column(name="t2_exigible_mas_pendiente")
	public Double getT2ExigibleMasPendiente() {
		return t2ExigibleMasPendiente;
	}

	public void setT2ExigibleMasPendiente(Double t2ExigibleMasPendiente) {
		this.t2ExigibleMasPendiente = t2ExigibleMasPendiente;
	}

	@Column(name="t2_pago")
	public Double getT2Pago() {
		return t2Pago;
	}

	public void setT2Pago(Double t2Pago) {
		this.t2Pago = t2Pago;
	}

	@Column(name="t2_vol_pago")
	public Double getT2VolPago() {
		return t2VolPago;
	}

	public void setT2VolPago(Double t2VolPago) {
		this.t2VolPago = t2VolPago;
	}

	@Column(name="t2_pendiente")
	public Double getT2Pendiente() {
		return t2Pendiente;
	}

	public void setT2Pendiente(Double t2Pendiente) {
		this.t2Pendiente = t2Pendiente;
	}

	@Column(name="t1_exigible")
	public Double getT1Exigible() {
		return t1Exigible;
	}

	public void setT1Exigible(Double t1Exigible) {
		this.t1Exigible = t1Exigible;
	}

	@Column(name="t1_exigible_mas_pendiente")
	public Double getT1ExigibleMasPendiente() {
		return t1ExigibleMasPendiente;
	}

	public void setT1ExigibleMasPendiente(Double t1ExigibleMasPendiente) {
		this.t1ExigibleMasPendiente = t1ExigibleMasPendiente;
	}

	@Column(name="t1_pago")
	public Double getT1Pago() {
		return t1Pago;
	}

	public void setT1Pago(Double t1Pago) {
		this.t1Pago = t1Pago;
	}

	@Column(name="t1_vol_pago")
	public Double getT1VolPago() {
		return t1VolPago;
	}

	public void setT1VolPago(Double t1VolPago) {
		this.t1VolPago = t1VolPago;
	}

	@Column(name="t1_pendiente")
	public Double getT1Pendiente() {
		return t1Pendiente;
	}

	public void setT1Pendiente(Double t1Pendiente) {
		this.t1Pendiente = t1Pendiente;
	}

	@Column(name="t0_exigible")
	public Double getT0Exigible() {
		return t0Exigible;
	}

	public void setT0Exigible(Double t0Exigible) {
		this.t0Exigible = t0Exigible;
	}

	@Column(name="t0_exigible_mas_pendiente")
	public Double getT0ExigibleMasPendiente() {
		return t0ExigibleMasPendiente;
	}

	public void setT0ExigibleMasPendiente(Double t0ExigibleMasPendiente) {
		this.t0ExigibleMasPendiente = t0ExigibleMasPendiente;
	}

	@Column(name="t0_pago")
	public Double getT0Pago() {
		return t0Pago;
	}

	public void setT0Pago(Double t0Pago) {
		this.t0Pago = t0Pago;
	}

	@Column(name="t0_vol_pago")
	public Double getT0VolPago() {
		return t0VolPago;
	}

	public void setT0VolPago(Double t0VolPago) {
		this.t0VolPago = t0VolPago;
	}

	@Column(name="t0_pendiente")
	public Double getT0Pendiente() {
		return t0Pendiente;
	}

	public void setT0Pendiente(Double t0Pendiente) {
		this.t0Pendiente = t0Pendiente;
	}

	@Column(name="ppa")
	public Double getPpa() {
		return ppa;
	}

	public void setPpa(Double ppa) {
		this.ppa = ppa;
	}

	@Column(name="vbf")
	public Double getVbf() {
		return vbf;
	}

	public void setVbf(Double vbf) {
		this.vbf = vbf;
	}

	@Column(name="facturaciones_impagadas")
	public Double getFacturacionesImpagadas() {
		return facturacionesImpagadas;
	}

	public void setFacturacionesImpagadas(Double facturacionesImpagadas) {
		this.facturacionesImpagadas = facturacionesImpagadas;
	}

	@Column(name="covid_fecha_inicio")
	public Date getCovidFechaInicio() {
		return covidFechaInicio;
	}

	public void setCovidFechaInicio(Date covidFechaInicio) {
		this.covidFechaInicio = covidFechaInicio;
	}

	@Column(name="covid_fecha_fin")
	public Date getCovidFechaFin() {
		return covidFechaFin;
	}

	public void setCovidFechaFin(Date covidFechaFin) {
		this.covidFechaFin = covidFechaFin;
	}


}
