package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlReporte04630468 implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1752737104126241369L;
	
	private Integer	numeroSecuencia;
	private Long reporte;
	private String idAcreditado;
	private String rfcAcreditado;
	private String nombreAcreditado;
	private Long tipoCartera;
	private String actividadEconomica;
	private String grupoRiesgo;
	private String localidadAcreditado;
	private Long municipioAcreditado;
	private Long estadoAcreditado;
	private Long nacionalidadAcreditado;
	private String numeroConsulta;
	private String curpAcreditado;
	private String claveLei;
	private Long tamanioAcreditado;
	private Long tipoAltaCredito;
	private Long tipoProducto;
	private Long tipoOperacion;
	private Long destinoCredito;
	private String idCreditoAsignadoSoc;
	private String idCreditoAsignadoCnbv;
	private String idCreditoLineaGrupalCnbv;
	private Double montoLineaCreditoAutorizadoPesos;
	private Double montoLineaCreditoAutorizadoOrigen;
	private Long fechaMaximaDispRecursos;
	private Long fechaVencimientoLineaCredito;
	private Long monedaLineaCredito;
	private Long formaDisposicion;
	private Long lineaCredito;
	private Long prelacionPago;
	private String numeroRegistroUnico;
	private Long acreditadoRelacionado;
	private String cveInstitucionAgenciaExterior;
	private Long tasaInteresLineaCredito;
	private Float diferencialTasaReferencia;
	private Long operacionDiferenciaTasaReferencia;
	private Long frecuenciaRevisionTasa;
	private Long periodicidadPagosCapital;
	private Long periodicidadPagoIntereses;
	private Long numMesesGraciaAmortizar;
	private Long numMesesGraciaPagoIntereses;
	private Float comisionAperturaCreditoTasa;
	private Double comisionAperturaCreditoMonto;
	private Float comisionDisposicionCreditoTasa;
	private Double comisionDisposicionCreditoMonto;
	private Float catOtorgamientoLineaCredito;
	private Double montoCreditoSimple;
	private Double montoPrimasAnuales;
	private String localidadDestinoCredito;
	private Long municipioDestinoCredito;
	private Long estadoDestinoCredito;
	private String actividadEconomicaDestinoCredito;
	
	public SqlReporte04630468() {
		super();
	}

	public SqlReporte04630468(Integer numeroSecuencia, Long reporte, String idAcreditado, String rfcAcreditado, String nombreAcreditado, Long tipoCartera,
			String actividadEconomica, String grupoRiesgo, String localidadAcreditado, Long municipioAcreditado,
			Long estadoAcreditado, Long nacionalidadAcreditado,	String numeroConsulta, String curpAcreditado, String claveLei,
			Long tamanioAcreditado, Long tipoAltaCredito, Long tipoProducto, Long tipoOperacion, Long destinoCredito,
			String idCreditoAsignadoSoc, String idCreditoAsignadoCnbv, String idCreditoLineaGrupalCnbv,
			Double montoLineaCreditoAutorizadoPesos, Double montoLineaCreditoAutorizadoOrigen,
			Long fechaMaximaDispRecursos, Long fechaVencimientoLineaCredito, Long monedaLineaCredito, Long formaDisposicion, 
			Long lineaCredito, Long prelacionPago, String numeroRegistroUnico, Long acreditadoRelacionado, 
			String cveInstitucionAgenciaExterior, Long tasaInteresLineaCredito, Float diferencialTasaReferencia,
			Long operacionDiferenciaTasaReferencia,	Long frecuenciaRevisionTasa, Long periodicidadPagosCapital,
			Long periodicidadPagoIntereses, Long numMesesGraciaAmortizar, Long numMesesGraciaPagoIntereses,
			Float comisionAperturaCreditoTasa, Double comisionAperturaCreditoMonto, Float comisionDisposicionCreditoTasa,
			Double comisionDisposicionCreditoMonto,	Float catOtorgamientoLineaCredito, Double montoCreditoSimple,
			Double montoPrimasAnuales, String localidadDestinoCredito, Long municipioDestinoCredito, Long estadoDestinoCredito,
			String actividadEconomicaDestinoCredito) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idAcreditado = idAcreditado;
		this.rfcAcreditado = rfcAcreditado;
		this.nombreAcreditado = nombreAcreditado;
		this.tipoCartera = tipoCartera;
		this.actividadEconomica = actividadEconomica;
		this.grupoRiesgo = grupoRiesgo;
		this.localidadAcreditado = localidadAcreditado;
		this.municipioAcreditado = municipioAcreditado;
		this.estadoAcreditado = estadoAcreditado;
		this.nacionalidadAcreditado = nacionalidadAcreditado;
		this.numeroConsulta = numeroConsulta;
		this.curpAcreditado = curpAcreditado;
		this.claveLei = claveLei;
		this.tamanioAcreditado = tamanioAcreditado;
		this.tipoAltaCredito = tipoAltaCredito;
		this.tipoProducto = tipoProducto;
		this.tipoOperacion = tipoOperacion;
		this.destinoCredito = destinoCredito;
		this.idCreditoAsignadoSoc = idCreditoAsignadoSoc;
		this.idCreditoAsignadoCnbv = idCreditoAsignadoCnbv;
		this.idCreditoLineaGrupalCnbv = idCreditoLineaGrupalCnbv;
		this.montoLineaCreditoAutorizadoPesos = montoLineaCreditoAutorizadoPesos;
		this.montoLineaCreditoAutorizadoOrigen = montoLineaCreditoAutorizadoOrigen;
		this.fechaMaximaDispRecursos = fechaMaximaDispRecursos;
		this.fechaVencimientoLineaCredito = fechaVencimientoLineaCredito;
		this.monedaLineaCredito = monedaLineaCredito;
		this.formaDisposicion = formaDisposicion;
		this.lineaCredito = lineaCredito;
		this.prelacionPago = prelacionPago;
		this.numeroRegistroUnico = numeroRegistroUnico;
		this.acreditadoRelacionado = acreditadoRelacionado;
		this.cveInstitucionAgenciaExterior = cveInstitucionAgenciaExterior;
		this.tasaInteresLineaCredito = tasaInteresLineaCredito;
		this.diferencialTasaReferencia = diferencialTasaReferencia;
		this.operacionDiferenciaTasaReferencia = operacionDiferenciaTasaReferencia;
		this.frecuenciaRevisionTasa = frecuenciaRevisionTasa;
		this.periodicidadPagosCapital = periodicidadPagosCapital;
		this.periodicidadPagoIntereses = periodicidadPagoIntereses;
		this.numMesesGraciaAmortizar = numMesesGraciaAmortizar;
		this.numMesesGraciaPagoIntereses = numMesesGraciaPagoIntereses;
		this.comisionAperturaCreditoTasa = comisionAperturaCreditoTasa;
		this.comisionAperturaCreditoMonto = comisionAperturaCreditoMonto;
		this.comisionDisposicionCreditoTasa = comisionDisposicionCreditoTasa;
		this.comisionDisposicionCreditoMonto = comisionDisposicionCreditoMonto;
		this.catOtorgamientoLineaCredito = catOtorgamientoLineaCredito;
		this.montoCreditoSimple = montoCreditoSimple;
		this.montoPrimasAnuales = montoPrimasAnuales;
		this.localidadDestinoCredito = localidadDestinoCredito;
		this.municipioDestinoCredito = municipioDestinoCredito;
		this.estadoDestinoCredito = estadoDestinoCredito;
		this.actividadEconomicaDestinoCredito = actividadEconomicaDestinoCredito;
	}

	public Integer getNumeroSecuencia() {
		return numeroSecuencia;
	}

	public void setNumeroSecuencia(Integer numeroSecuencia) {
		this.numeroSecuencia = numeroSecuencia;
	}

	public Long getReporte() {
		return reporte;
	}

	public void setReporte(Long reporte) {
		this.reporte = reporte;
	}

	public String getIdAcreditado() {
		return idAcreditado;
	}

	public void setIdAcreditado(String idAcreditado) {
		this.idAcreditado = idAcreditado;
	}

	public String getRfcAcreditado() {
		return rfcAcreditado;
	}

	public void setRfcAcreditado(String rfcAcreditado) {
		this.rfcAcreditado = rfcAcreditado;
	}

	public String getNombreAcreditado() {
		return nombreAcreditado;
	}

	public void setNombreAcreditado(String nombreAcreditado) {
		this.nombreAcreditado = nombreAcreditado;
	}

	public Long getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(Long tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public String getActividadEconomica() {
		return actividadEconomica;
	}

	public void setActividadEconomica(String actividadEconomica) {
		this.actividadEconomica = actividadEconomica;
	}

	public String getGrupoRiesgo() {
		return grupoRiesgo;
	}

	public void setGrupoRiesgo(String grupoRiesgo) {
		this.grupoRiesgo = grupoRiesgo;
	}

	public String getLocalidadAcreditado() {
		return localidadAcreditado;
	}

	public void setLocalidadAcreditado(String localidadAcreditado) {
		this.localidadAcreditado = localidadAcreditado;
	}

	public Long getMunicipioAcreditado() {
		return municipioAcreditado;
	}

	public void setMunicipioAcreditado(Long municipioAcreditado) {
		this.municipioAcreditado = municipioAcreditado;
	}

	public Long getEstadoAcreditado() {
		return estadoAcreditado;
	}

	public void setEstadoAcreditado(Long estadoAcreditado) {
		this.estadoAcreditado = estadoAcreditado;
	}

	public Long getNacionalidadAcreditado() {
		return nacionalidadAcreditado;
	}

	public void setNacionalidadAcreditado(Long nacionalidadAcreditado) {
		this.nacionalidadAcreditado = nacionalidadAcreditado;
	}

	public String getNumeroConsulta() {
		return numeroConsulta;
	}

	public void setNumeroConsulta(String numeroConsulta) {
		this.numeroConsulta = numeroConsulta;
	}

	public String getCurpAcreditado() {
		return curpAcreditado;
	}

	public void setCurpAcreditado(String curpAcreditado) {
		this.curpAcreditado = curpAcreditado;
	}

	public String getClaveLei() {
		return claveLei;
	}

	public void setClaveLei(String claveLei) {
		this.claveLei = claveLei;
	}

	public Long getTamanioAcreditado() {
		return tamanioAcreditado;
	}

	public void setTamanioAcreditado(Long tamanioAcreditado) {
		this.tamanioAcreditado = tamanioAcreditado;
	}

	public Long getTipoAltaCredito() {
		return tipoAltaCredito;
	}

	public void setTipoAltaCredito(Long tipoAltaCredito) {
		this.tipoAltaCredito = tipoAltaCredito;
	}

	public Long getTipoProducto() {
		return tipoProducto;
	}

	public void setTipoProducto(Long tipoProducto) {
		this.tipoProducto = tipoProducto;
	}

	public Long getTipoOperacion() {
		return tipoOperacion;
	}

	public void setTipoOperacion(Long tipoOperacion) {
		this.tipoOperacion = tipoOperacion;
	}

	public Long getDestinoCredito() {
		return destinoCredito;
	}

	public void setDestinoCredito(Long destinoCredito) {
		this.destinoCredito = destinoCredito;
	}

	public String getIdCreditoAsignadoSoc() {
		return idCreditoAsignadoSoc;
	}

	public void setIdCreditoAsignadoSoc(String idCreditoAsignadoSoc) {
		this.idCreditoAsignadoSoc = idCreditoAsignadoSoc;
	}

	public String getIdCreditoAsignadoCnbv() {
		return idCreditoAsignadoCnbv;
	}

	public void setIdCreditoAsignadoCnbv(String idCreditoAsignadoCnbv) {
		this.idCreditoAsignadoCnbv = idCreditoAsignadoCnbv;
	}

	public String getIdCreditoLineaGrupalCnbv() {
		return idCreditoLineaGrupalCnbv;
	}

	public void setIdCreditoLineaGrupalCnbv(String idCreditoLineaGrupalCnbv) {
		this.idCreditoLineaGrupalCnbv = idCreditoLineaGrupalCnbv;
	}

	public Double getMontoLineaCreditoAutorizadoPesos() {
		return montoLineaCreditoAutorizadoPesos;
	}

	public void setMontoLineaCreditoAutorizadoPesos(
			Double montoLineaCreditoAutorizadoPesos) {
		this.montoLineaCreditoAutorizadoPesos = montoLineaCreditoAutorizadoPesos;
	}

	public Double getMontoLineaCreditoAutorizadoOrigen() {
		return montoLineaCreditoAutorizadoOrigen;
	}

	public void setMontoLineaCreditoAutorizadoOrigen(
			Double montoLineaCreditoAutorizadoOrigen) {
		this.montoLineaCreditoAutorizadoOrigen = montoLineaCreditoAutorizadoOrigen;
	}

	public Long getFechaMaximaDispRecursos() {
		return fechaMaximaDispRecursos;
	}

	public void setFechaMaximaDispRecursos(Long fechaMaximaDispRecursos) {
		this.fechaMaximaDispRecursos = fechaMaximaDispRecursos;
	}

	public Long getFechaVencimientoLineaCredito() {
		return fechaVencimientoLineaCredito;
	}

	public void setFechaVencimientoLineaCredito(Long fechaVencimientoLineaCredito) {
		this.fechaVencimientoLineaCredito = fechaVencimientoLineaCredito;
	}

	public Long getMonedaLineaCredito() {
		return monedaLineaCredito;
	}

	public void setMonedaLineaCredito(Long monedaLineaCredito) {
		this.monedaLineaCredito = monedaLineaCredito;
	}

	public Long getFormaDisposicion() {
		return formaDisposicion;
	}

	public void setFormaDisposicion(Long formaDisposicion) {
		this.formaDisposicion = formaDisposicion;
	}

	public Long getLineaCredito() {
		return lineaCredito;
	}

	public void setLineaCredito(Long lineaCredito) {
		this.lineaCredito = lineaCredito;
	}

	public Long getPrelacionPago() {
		return prelacionPago;
	}

	public void setPrelacionPago(Long prelacionPago) {
		this.prelacionPago = prelacionPago;
	}

	public String getNumeroRegistroUnico() {
		return numeroRegistroUnico;
	}

	public void setNumeroRegistroUnico(String numeroRegistroUnico) {
		this.numeroRegistroUnico = numeroRegistroUnico;
	}

	public Long getAcreditadoRelacionado() {
		return acreditadoRelacionado;
	}

	public void setAcreditadoRelacionado(Long acreditadoRelacionado) {
		this.acreditadoRelacionado = acreditadoRelacionado;
	}

	public String getCveInstitucionAgenciaExterior() {
		return cveInstitucionAgenciaExterior;
	}

	public void setCveInstitucionAgenciaExterior(
			String cveInstitucionAgenciaExterior) {
		this.cveInstitucionAgenciaExterior = cveInstitucionAgenciaExterior;
	}

	public Long getTasaInteresLineaCredito() {
		return tasaInteresLineaCredito;
	}

	public void setTasaInteresLineaCredito(Long tasaInteresLineaCredito) {
		this.tasaInteresLineaCredito = tasaInteresLineaCredito;
	}

	public Float getDiferencialTasaReferencia() {
		return diferencialTasaReferencia;
	}

	public void setDiferencialTasaReferencia(Float diferencialTasaReferencia) {
		this.diferencialTasaReferencia = diferencialTasaReferencia;
	}

	public Long getOperacionDiferenciaTasaReferencia() {
		return operacionDiferenciaTasaReferencia;
	}

	public void setOperacionDiferenciaTasaReferencia(
			Long operacionDiferenciaTasaReferencia) {
		this.operacionDiferenciaTasaReferencia = operacionDiferenciaTasaReferencia;
	}

	public Long getFrecuenciaRevisionTasa() {
		return frecuenciaRevisionTasa;
	}

	public void setFrecuenciaRevisionTasa(Long frecuenciaRevisionTasa) {
		this.frecuenciaRevisionTasa = frecuenciaRevisionTasa;
	}

	public Long getPeriodicidadPagosCapital() {
		return periodicidadPagosCapital;
	}

	public void setPeriodicidadPagosCapital(Long periodicidadPagosCapital) {
		this.periodicidadPagosCapital = periodicidadPagosCapital;
	}

	public Long getPeriodicidadPagoIntereses() {
		return periodicidadPagoIntereses;
	}

	public void setPeriodicidadPagoIntereses(Long periodicidadPagoIntereses) {
		this.periodicidadPagoIntereses = periodicidadPagoIntereses;
	}

	public Long getNumMesesGraciaAmortizar() {
		return numMesesGraciaAmortizar;
	}

	public void setNumMesesGraciaAmortizar(Long numMesesGraciaAmortizar) {
		this.numMesesGraciaAmortizar = numMesesGraciaAmortizar;
	}

	public Long getNumMesesGraciaPagoIntereses() {
		return numMesesGraciaPagoIntereses;
	}

	public void setNumMesesGraciaPagoIntereses(Long numMesesGraciaPagoIntereses) {
		this.numMesesGraciaPagoIntereses = numMesesGraciaPagoIntereses;
	}

	public Float getComisionAperturaCreditoTasa() {
		return comisionAperturaCreditoTasa;
	}

	public void setComisionAperturaCreditoTasa(Float comisionAperturaCreditoTasa) {
		this.comisionAperturaCreditoTasa = comisionAperturaCreditoTasa;
	}

	public Double getComisionAperturaCreditoMonto() {
		return comisionAperturaCreditoMonto;
	}

	public void setComisionAperturaCreditoMonto(Double comisionAperturaCreditoMonto) {
		this.comisionAperturaCreditoMonto = comisionAperturaCreditoMonto;
	}

	public Float getComisionDisposicionCreditoTasa() {
		return comisionDisposicionCreditoTasa;
	}

	public void setComisionDisposicionCreditoTasa(Float comisionDisposicionCreditoTasa) {
		this.comisionDisposicionCreditoTasa = comisionDisposicionCreditoTasa;
	}

	public Double getComisionDisposicionCreditoMonto() {
		return comisionDisposicionCreditoMonto;
	}

	public void setComisionDisposicionCreditoMonto(
			Double comisionDisposicionCreditoMonto) {
		this.comisionDisposicionCreditoMonto = comisionDisposicionCreditoMonto;
	}

	public Float getCatOtorgamientoLineaCredito() {
		return catOtorgamientoLineaCredito;
	}

	public void setCatOtorgamientoLineaCredito(Float catOtorgamientoLineaCredito) {
		this.catOtorgamientoLineaCredito = catOtorgamientoLineaCredito;
	}

	public Double getMontoCreditoSimple() {
		return montoCreditoSimple;
	}

	public void setMontoCreditoSimple(Double montoCreditoSimple) {
		this.montoCreditoSimple = montoCreditoSimple;
	}

	public Double getMontoPrimasAnuales() {
		return montoPrimasAnuales;
	}

	public void setMontoPrimasAnuales(Double montoPrimasAnuales) {
		this.montoPrimasAnuales = montoPrimasAnuales;
	}

	public String getLocalidadDestinoCredito() {
		return localidadDestinoCredito;
	}

	public void setLocalidadDestinoCredito(String localidadDestinoCredito) {
		this.localidadDestinoCredito = localidadDestinoCredito;
	}

	public Long getMunicipioDestinoCredito() {
		return municipioDestinoCredito;
	}

	public void setMunicipioDestinoCredito(Long municipioDestinoCredito) {
		this.municipioDestinoCredito = municipioDestinoCredito;
	}

	public Long getEstadoDestinoCredito() {
		return estadoDestinoCredito;
	}

	public void setEstadoDestinoCredito(Long estadoDestinoCredito) {
		this.estadoDestinoCredito = estadoDestinoCredito;
	}

	public String getActividadEconomicaDestinoCredito() {
		return actividadEconomicaDestinoCredito;
	}

	public void setActividadEconomicaDestinoCredito(
			String actividadEconomicaDestinoCredito) {
		this.actividadEconomicaDestinoCredito = actividadEconomicaDestinoCredito;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
