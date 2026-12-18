package finanmadrid.persistencia.pojo;

import java.util.Date;

public class SqlComisionAperturaReporte {
	private Long idOper;
	private String numeroContrato;
	private Date fechaActivacion;
	private String estatus;
	private Double financiado;
	private Double comisionApertura;
	private Double acumulado;
	private Double pendiente;
	private Double provisionPeriodo;
	private String cartera;
	
	private Double baseComisionApertura;//base_comision_apert,
	private Double tasaComisionApertura;//tasa_comision_apert,
	private Double ivaApertura;//iva_apertura,
	private Double ivaAcumulado;//iva_acumulado,
	private Double ivaPendiente;//iva_pendiente,
	private Double ivaProvision;//iva_provision,    
	private Double totalComisionCobrada;//total_comision_cobrada
	private Double totalIvaComisionCobrada;//total_iva_comision_cobrada,
	private Double comisionPorCobrar;//comision_por_cobrar,
	private Double ivaComisionPorCobrar;//iva_comision_por_cobrar,
	private Date 	fechaUltimoPago;//fec_ultimo_pago
	private Long recibosImpagados;//recibos_impagados
	private String tipoCartera;
	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Double getFinanciado() {
		return financiado;
	}

	public void setFinanciado(Double financiado) {
		this.financiado = financiado;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getAcumulado() {
		return acumulado;
	}

	public void setAcumulado(Double acumulado) {
		this.acumulado = acumulado;
	}

	public Double getPendiente() {
		return pendiente;
	}

	public void setPendiente(Double pendiente) {
		this.pendiente = pendiente;
	}

	public Double getProvisionPeriodo() {
		return provisionPeriodo;
	}

	public void setProvisionPeriodo(Double provisionPeriodo) {
		this.provisionPeriodo = provisionPeriodo;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	public Double getBaseComisionApertura() {
		return baseComisionApertura;
	}

	public void setBaseComisionApertura(Double baseComisionApertura) {
		this.baseComisionApertura = baseComisionApertura;
	}

	public Double getTasaComisionApertura() {
		return tasaComisionApertura;
	}

	public void setTasaComisionApertura(Double tasaComisionApertura) {
		this.tasaComisionApertura = tasaComisionApertura;
	}

	public Double getIvaApertura() {
		return ivaApertura;
	}

	public void setIvaApertura(Double ivaApertura) {
		this.ivaApertura = ivaApertura;
	}

	public Double getIvaAcumulado() {
		return ivaAcumulado;
	}

	public void setIvaAcumulado(Double ivaAcumulado) {
		this.ivaAcumulado = ivaAcumulado;
	}

	public Double getIvaPendiente() {
		return ivaPendiente;
	}

	public void setIvaPendiente(Double ivaPendiente) {
		this.ivaPendiente = ivaPendiente;
	}

	public Double getIvaProvision() {
		return ivaProvision;
	}

	public void setIvaProvision(Double ivaProvision) {
		this.ivaProvision = ivaProvision;
	}

	public Double getTotalComisionCobrada() {
		return totalComisionCobrada;
	}

	public void setTotalComisionCobrada(Double totalComisionCobrada) {
		this.totalComisionCobrada = totalComisionCobrada;
	}

	public Double getTotalIvaComisionCobrada() {
		return totalIvaComisionCobrada;
	}

	public void setTotalIvaComisionCobrada(Double totalIvaComisionCobrada) {
		this.totalIvaComisionCobrada = totalIvaComisionCobrada;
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

	public Date getFechaUltimoPago() {
		return fechaUltimoPago;
	}

	public void setFechaUltimoPago(Date fechaUltimoPago) {
		this.fechaUltimoPago = fechaUltimoPago;
	}

	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}



}
