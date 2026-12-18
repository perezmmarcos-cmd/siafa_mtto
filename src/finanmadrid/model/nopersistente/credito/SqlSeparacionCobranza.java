package finanmadrid.model.nopersistente.credito;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlSeparacionCobranza implements Serializable {

	private Long idOper;
	private String contrato;
	private String tipoCartera;
	private Date fechaActivacion;
	private String estatus;
	private String nombreCliente; 
	private String numeroCliente;
	private Double saldoCapital;
	private Double incremento;
	private Double interesDev;
	private Double interesDevHasta90dias;
	private Double ivaDev;
	private Double ivaDevHasta90dias;
	private Double provInteres;
	private Double capital;
	private Double comision;
	private Double interes;
	private Double iva;
	private Double comisionProvMasIva;
	private Double capitalAnticipado;
	private Double comisionAnticipada;
	private Double interesAnticipado;
	private Double ivaAnticipado;
	
	private Double comiIntAnticipado;
	private Double ivaComiIntAnticipado;
	private Double comisionInteresCconta;
	private Double ivaComiIntCconta;
	
	private Double comisionAperturaPendienteAm;//comision_aper_pendiente_am;
	private Double saldoCapitalPlusCom;//saldo_capital_plus_com;
	
	
	@Column(name="comision_aper_pendiente_am")
	public Double getComisionAperturaPendienteAm() {
		return comisionAperturaPendienteAm;
	}

	public void setComisionAperturaPendienteAm(Double comisionAperturaPendienteAm) {
		this.comisionAperturaPendienteAm = comisionAperturaPendienteAm;
	}
	@Column(name="saldo_capital_plus_com")
	public Double getSaldoCapitalPlusCom() {
		return saldoCapitalPlusCom;
	}

	public void setSaldoCapitalPlusCom(Double saldoCapitalPlusCom) {
		this.saldoCapitalPlusCom = saldoCapitalPlusCom;
	}

	public SqlSeparacionCobranza() {
		super();
	}

	@Id
	@Column(name="ID_OPER")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="CONTRATO")
	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	@Column(name="TIPO_CARTERA")
	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	@Column(name="FECHA_ACTIVACION")
	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	@Column(name="ESTATUS")
	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	@Column(name="NOMBRE_CLIENTE")
	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	
	@Column(name="NUMERO_CLIENTE")
	public String getNumeroCliente() {
		return numeroCliente;
	}

	public void setNumeroCliente(String numeroCliente) {
		this.numeroCliente = numeroCliente;
	}

	@Column(name="SALDO_CAPITAL")
	public Double getSaldoCapital() {
		return saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	@Column(name="INCREMENTO")
	public Double getIncremento() {
		return incremento;
	}

	public void setIncremento(Double incremento) {
		this.incremento = incremento;
	}

	@Column(name="INTERES_DEV")
	public Double getInteresDev() {
		return interesDev;
	}

	public void setInteresDev(Double interesDev) {
		this.interesDev = interesDev;
	}

	@Column(name="interes_dev_hasta90dias")
	public Double getInteresDevHasta90dias() {
		return interesDevHasta90dias;
	}

	public void setInteresDevHasta90dias(Double interesDevHasta90dias) {
		this.interesDevHasta90dias = interesDevHasta90dias;
	}

	@Column(name="iva_dev")
	public Double getIvaDev() {
		return ivaDev;
	}

	public void setIvaDev(Double ivaDev) {
		this.ivaDev = ivaDev;
	}

	@Column(name="iva_dev_hasta90dias")
	public Double getIvaDevHasta90dias() {
		return ivaDevHasta90dias;
	}

	public void setIvaDevHasta90dias(Double ivaDevHasta90dias) {
		this.ivaDevHasta90dias = ivaDevHasta90dias;
	}

	@Column(name="prov_interes")
	public Double getProvInteres() {
		return provInteres;
	}

	public void setProvInteres(Double provInteres) {
		this.provInteres = provInteres;
	}

	@Column(name="capital")
	public Double getCapital() {
		return capital;
	}

	public void setCapital(Double capital) {
		this.capital = capital;
	}

	@Column(name="interes")
	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	@Column(name="iva")
	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	@Column(name="comision_prov_mas_iva")
	public Double getComisionProvMasIva() {
		return comisionProvMasIva;
	}

	public void setComisionProvMasIva(Double comisionProvMasIva) {
		this.comisionProvMasIva = comisionProvMasIva;
	}

	@Column(name="capital_anticipado")
	public Double getCapitalAnticipado() {
		return capitalAnticipado;
	}

	public void setCapitalAnticipado(Double capitalAnticipado) {
		this.capitalAnticipado = capitalAnticipado;
	}

	@Column(name="interes_anticipado")
	public Double getInteresAnticipado() {
		return interesAnticipado;
	}

	public void setInteresAnticipado(Double interesAnticipado) {
		this.interesAnticipado = interesAnticipado;
	}

	@Column(name="iva_anticipado")
	public Double getIvaAnticipado() {
		return ivaAnticipado;
	}

	public void setIvaAnticipado(Double ivaAnticipado) {
		this.ivaAnticipado = ivaAnticipado;
	}

	@Column(name="comision")
	public Double getComision() {
		return comision;
	}

	public void setComision(Double comision) {
		this.comision = comision;
	}

	@Column(name="comision_anticipada")
	public Double getComisionAnticipada() {
		return comisionAnticipada;
	}

	public void setComisionAnticipada(Double comisionAnticipada) {
		this.comisionAnticipada = comisionAnticipada;
	}
	
	@Column(name="comi_int_anticipado")
	public Double getComiIntAnticipado() {
		return comiIntAnticipado;
	}

	public void setComiIntAnticipado(Double comiIntAnticipado) {
		this.comiIntAnticipado = comiIntAnticipado;
	}

	@Column(name="iva_comi_int_anticipado")
	public Double getIvaComiIntAnticipado() {
		return ivaComiIntAnticipado;
	}

	public void setIvaComiIntAnticipado(Double ivaComiIntAnticipado) {
		this.ivaComiIntAnticipado = ivaComiIntAnticipado;
	}

	@Column(name="comision_interes_cconta")
	public Double getComisionInteresCconta() {
		return comisionInteresCconta;
	}

	public void setComisionInteresCconta(Double comisionInteresCconta) {
		this.comisionInteresCconta = comisionInteresCconta;
	}

	@Column(name="iva_comi_int_cconta")
	public Double getIvaComiIntCconta() {
		return ivaComiIntCconta;
	}

	public void setIvaComiIntCconta(Double ivaComiIntCconta) {
		this.ivaComiIntCconta = ivaComiIntCconta;
	}

	
	
}
