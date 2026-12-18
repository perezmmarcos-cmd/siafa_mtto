package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlReporteAdminCobranza implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long   idOper;
	private String numeroContrato;
	private String nombreCliente;
	private String nombreEjecutivo;
	private String agencia;
	private String fechaInicio;
	private Date   fechaTermino;
	private String tipoPlan;
	private Long   plazo;
	private String autoGarantia;
	private String subMarcaVersion;
	private Long   modelo;
	private Double valorGarantia;
	private String rfcCliente;
	private String tasaInteres;
	private Double totalAfinanciar;
	private Double comisionApertura;
	private Double saldoInsoluto;
	private Date   fechaSigPago;
	private Double montoSigPago;
	private Double totalVencido;
	private Double moratorios;
	private Long   diasDeImpago;
	private Double intDevengadoMes;
	private Double saldoTotalAliquidar;
	private String propietario;
	private String estatusCredito;
	private Date   fechaUltGestion;
	private String resultadoGestion;
	private String telefonoCasa;
	private String telefonoOficina;
	private String telefonoCelular;
	private String telefonoNextel;
	private String telefonoOtros;
	private String correo;
	private Double totalVencidoCovid;
	private Double deudaTotalCovid;
	public SqlReporteAdminCobranza() {

	}

	
	
	public SqlReporteAdminCobranza(Long idOper, String numeroContrato,
			String nombreCliente, String nombreEjecutivo, String agencia,
			String fechaInicio, Date fechaTermino, String tipoPlan, Long plazo,
			String autoGarantia, String subMarcaVersion, Long modelo,
			Double valorGarantia, String rfcCliente, String tasaInteres,
			Double totalAfinanciar, Double comisionApertura,
			Double saldoInsoluto, Date fechaSigPago, Double montoSigPago,
			Double totalVencido, Double moratorios, Long diasDeImpago,
			Double intDevengadoMes, Double saldoTotalAliquidar,
			String propietario, String estatusCredito, Date fechaUltGestion,
			String resultadoGestion, String telefonoCasa,
			String telefonoOficina, String telefonoCelular,
			String telefonoNextel, String telefonoOtros, String correo,
			Double totalVencidoCovid, Double deudaTotalCovid) {
		super();
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.nombreCliente = nombreCliente;
		this.nombreEjecutivo = nombreEjecutivo;
		this.agencia = agencia;
		this.fechaInicio = fechaInicio;
		this.fechaTermino = fechaTermino;
		this.tipoPlan = tipoPlan;
		this.plazo = plazo;
		this.autoGarantia = autoGarantia;
		this.subMarcaVersion = subMarcaVersion;
		this.modelo = modelo;
		this.valorGarantia = valorGarantia;
		this.rfcCliente = rfcCliente;
		this.tasaInteres = tasaInteres;
		this.totalAfinanciar = totalAfinanciar;
		this.comisionApertura = comisionApertura;
		this.saldoInsoluto = saldoInsoluto;
		this.fechaSigPago = fechaSigPago;
		this.montoSigPago = montoSigPago;
		this.totalVencido = totalVencido;
		this.moratorios = moratorios;
		this.diasDeImpago = diasDeImpago;
		this.intDevengadoMes = intDevengadoMes;
		this.saldoTotalAliquidar = saldoTotalAliquidar;
		this.propietario = propietario;
		this.estatusCredito = estatusCredito;
		this.fechaUltGestion = fechaUltGestion;
		this.resultadoGestion = resultadoGestion;
		this.telefonoCasa = telefonoCasa;
		this.telefonoOficina = telefonoOficina;
		this.telefonoCelular = telefonoCelular;
		this.telefonoNextel = telefonoNextel;
		this.telefonoOtros = telefonoOtros;
		this.correo = correo;
		this.totalVencidoCovid = totalVencidoCovid;
		this.deudaTotalCovid = deudaTotalCovid;
	}



	public Double getDeudaTotalCovid() {
		return deudaTotalCovid;
	}



	public void setDeudaTotalCovid(Double deudaTotalCovid) {
		this.deudaTotalCovid = deudaTotalCovid;
	}



	public Double getTotalVencidoCovid() {
		return totalVencidoCovid;
	}

	public void setTotalVencidoCovid(Double totalVencidoCovid) {
		this.totalVencidoCovid = totalVencidoCovid;
	}

	public Double getValorGarantia() {
		return valorGarantia;
	}

	public void setValorGarantia(Double valorGarantia) {
		this.valorGarantia = valorGarantia;
	}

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

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getNombreEjecutivo() {
		return nombreEjecutivo;
	}

	public void setNombreEjecutivo(String nombreEjecutivo) {
		this.nombreEjecutivo = nombreEjecutivo;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public Date getFechaTermino() {
		return fechaTermino;
	}

	public void setFechaTermino(Date fechaTermino) {
		this.fechaTermino = fechaTermino;
	}

	public String getTipoPlan() {
		return tipoPlan;
	}

	public void setTipoPlan(String tipoPlan) {
		this.tipoPlan = tipoPlan;
	}

  	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getAutoGarantia() {
		return autoGarantia;
	}

	public void setAutoGarantia(String autoGarantia) {
		this.autoGarantia = autoGarantia;
	}

	public String getSubMarcaVersion() {
		return subMarcaVersion;
	}

	public void setSubMarcaVersion(String subMarcaVersion) {
		this.subMarcaVersion = subMarcaVersion;
	}
	


	public String getRfcCliente() {
		return rfcCliente;
	}

	public void setRfcCliente(String rfcCliente) {
		this.rfcCliente = rfcCliente;
	}

	public String getTasaInteres() {
		return tasaInteres;
	}

	public void setTasaInteres(String tasaInteres) {
		this.tasaInteres = tasaInteres;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getEstatusCredito() {
		return estatusCredito;
	}

	public void setEstatusCredito(String estatusCredito) {
		this.estatusCredito = estatusCredito;
	}

	public String getResultadoGestion() {
		return resultadoGestion;
	}

	public void setResultadoGestion(String resultadoGestion) {
		this.resultadoGestion = resultadoGestion;
	}

	public Date getFechaSigPago() {
		return fechaSigPago;
	}

	public void setFechaSigPago(Date fechaSigPago) {
		this.fechaSigPago = fechaSigPago;
	}

	public Date getFechaUltGestion() {
		return fechaUltGestion;
	}

	public void setFechaUltGestion(Date fechaUltGestion) {
		this.fechaUltGestion = fechaUltGestion;
	}

	public Long getModelo() {
		return modelo;
	}

	public void setModelo(Long modelo) {
		this.modelo = modelo;
	}

	public Double getTotalAfinanciar() {
		return totalAfinanciar;
	}

	public void setTotalAfinanciar(Double totalAfinanciar) {
		this.totalAfinanciar = totalAfinanciar;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}

	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}

	public Double getMontoSigPago() {
		return montoSigPago;
	}

	public void setMontoSigPago(Double montoSigPago) {
		this.montoSigPago = montoSigPago;
	}

	public Double getTotalVencido() {
		return totalVencido;
	}

	public void setTotalVencido(Double totalVencido) {
		this.totalVencido = totalVencido;
	}

	public Double getMoratorios() {
		return moratorios;
	}

	public void setMoratorios(Double moratorios) {
		this.moratorios = moratorios;
	}

	public Long getDiasDeImpago() {
		return diasDeImpago;
	}

	public void setDiasDeImpago(Long diasDeImpago) {
		this.diasDeImpago = diasDeImpago;
	}

	public Double getIntDevengadoMes() {
		return intDevengadoMes;
	}

	public void setIntDevengadoMes(Double intDevengadoMes) {
		this.intDevengadoMes = intDevengadoMes;
	}

	public Double getSaldoTotalAliquidar() {
		return saldoTotalAliquidar;
	}

	public void setSaldoTotalAliquidar(Double saldoTotalAliquidar) {
		this.saldoTotalAliquidar = saldoTotalAliquidar;
	}

	public String getTelefonoCasa() {
		return telefonoCasa;
	}

	public void setTelefonoCasa(String telefonoCasa) {
		this.telefonoCasa = telefonoCasa;
	}

	public String getTelefonoOficina() {
		return telefonoOficina;
	}

	public void setTelefonoOficina(String telefonoOficina) {
		this.telefonoOficina = telefonoOficina;
	}

	public String getTelefonoCelular() {
		return telefonoCelular;
	}

	public void setTelefonoCelular(String telefonoCelular) {
		this.telefonoCelular = telefonoCelular;
	}

	public String getTelefonoNextel() {
		return telefonoNextel;
	}

	public void setTelefonoNextel(String telefonoNextel) {
		this.telefonoNextel = telefonoNextel;
	}

	public String getTelefonoOtros() {
		return telefonoOtros;
	}

	public void setTelefonoOtros(String telefonoOtros) {
		this.telefonoOtros = telefonoOtros;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	
}
