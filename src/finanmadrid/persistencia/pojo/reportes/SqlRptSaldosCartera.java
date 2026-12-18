package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
public class SqlRptSaldosCartera implements Serializable {

	private String propietario;
	private Long numeroContrato;
	private String nombreCliente;
	private Double saldoCapital;
	private Double comPendiente;
	private Double comPendienteIva;
	private Double interesImpagado;
	private Double ivaImpagado;
	private Double exCapitalAnticipado;
	private Double exInteresAnticipado;
	private Double exIvaAnticipado;
	private Date fechaLiquidacion;
	private String estatusOperativo;
	private Date fechaVencimientoRia;
	private Long recibosImpagados;
	private Long mesesAtraso;
	private Long plazoRemanente;
	private Date ultimoExigiblef;


	public SqlRptSaldosCartera() {
		super();
	}


	public SqlRptSaldosCartera(String propietario, Long numeroContrato, String nombreCliente, Double saldoCapital, Double comPendiente, Double comPendienteIva, Double interesImpagado, Double ivaImpagado,
			Double exCapitalAnticipado, Double exInteresAnticipado, Double exIvaAnticipado, Date fechaLiquidacion, String estatusOperativo, Date fechaVencimientoRia, Long recibosImpagados,
			Long mesesAtraso, Long plazoRemanente, Date ultimoExigiblef) {
		super();
		this.propietario = propietario;
		this.numeroContrato = numeroContrato;
		this.nombreCliente = nombreCliente;
		this.saldoCapital = saldoCapital;
		this.comPendiente = comPendiente;
		this.comPendienteIva = comPendienteIva;
		this.interesImpagado = interesImpagado;
		this.ivaImpagado = ivaImpagado;
		this.exCapitalAnticipado = exCapitalAnticipado;
		this.exInteresAnticipado = exInteresAnticipado;
		this.exIvaAnticipado = exIvaAnticipado;
		this.fechaLiquidacion = fechaLiquidacion;
		this.estatusOperativo = estatusOperativo;
		this.fechaVencimientoRia = fechaVencimientoRia;
		this.recibosImpagados = recibosImpagados;
		this.mesesAtraso = mesesAtraso;
		this.plazoRemanente = plazoRemanente;
		this.ultimoExigiblef = ultimoExigiblef;
	}


	public String getPropietario() {
		return propietario;
	}


	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}


	public Long getNumeroContrato() {
		return numeroContrato;
	}


	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}


	public String getNombreCliente() {
		return nombreCliente;
	}


	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}


	public Double getSaldoCapital() {
		return saldoCapital;
	}


	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}


	public Double getComPendiente() {
		return comPendiente;
	}


	public void setComPendiente(Double comPendiente) {
		this.comPendiente = comPendiente;
	}


	public Double getComPendienteIva() {
		return comPendienteIva;
	}


	public void setComPendienteIva(Double comPendienteIva) {
		this.comPendienteIva = comPendienteIva;
	}


	public Double getInteresImpagado() {
		return interesImpagado;
	}


	public void setInteresImpagado(Double interesImpagado) {
		this.interesImpagado = interesImpagado;
	}


	public Double getIvaImpagado() {
		return ivaImpagado;
	}


	public void setIvaImpagado(Double ivaImpagado) {
		this.ivaImpagado = ivaImpagado;
	}


	public Double getExCapitalAnticipado() {
		return exCapitalAnticipado;
	}


	public void setExCapitalAnticipado(Double exCapitalAnticipado) {
		this.exCapitalAnticipado = exCapitalAnticipado;
	}


	public Double getExInteresAnticipado() {
		return exInteresAnticipado;
	}


	public void setExInteresAnticipado(Double exInteresAnticipado) {
		this.exInteresAnticipado = exInteresAnticipado;
	}


	public Double getExIvaAnticipado() {
		return exIvaAnticipado;
	}


	public void setExIvaAnticipado(Double exIvaAnticipado) {
		this.exIvaAnticipado = exIvaAnticipado;
	}


	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}


	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}


	public String getEstatusOperativo() {
		return estatusOperativo;
	}


	public void setEstatusOperativo(String estatusOperativo) {
		this.estatusOperativo = estatusOperativo;
	}


	public Date getFechaVencimientoRia() {
		return fechaVencimientoRia;
	}


	public void setFechaVencimientoRia(Date fechaVencimientoRia) {
		this.fechaVencimientoRia = fechaVencimientoRia;
	}


	public Long getRecibosImpagados() {
		return recibosImpagados;
	}


	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}


	public Long getMesesAtraso() {
		return mesesAtraso;
	}


	public void setMesesAtraso(Long mesesAtraso) {
		this.mesesAtraso = mesesAtraso;
	}


	public Long getPlazoRemanente() {
		return plazoRemanente;
	}


	public void setPlazoRemanente(Long plazoRemanente) {
		this.plazoRemanente = plazoRemanente;
	}


	public Date getUltimoExigiblef() {
		return ultimoExigiblef;
	}


	public void setUltimoExigiblef(Date ultimoExigiblef) {
		this.ultimoExigiblef = ultimoExigiblef;
	}

}
