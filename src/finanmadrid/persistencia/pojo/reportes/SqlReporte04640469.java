package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlReporte04640469 implements Serializable {


	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2872908299613212259L;
	
	private Integer	numeroSecuencia;
	private Long reporte;
	private String idCreditoAsignado;
	private Long clasificacionContable;
	private Long creditoEvaluado;
	private Long fechaDisposicionCredito;
	private Long fechaVencimientoDispCredito;
	private Long monedaDisposicion;
	private String numeroDisposicion;
	private String nombreFactorado;
	private String rfcFactorado;
	private Double saldoPrincipalInicioPeriodo;
	private Float tasaInteresBrutaPeriodo;
	private Long tasaInteresDisposicion;
	private Float diferencialTasaReferencia;
	private Long operacionDiferenciaTasaReferencia;
	private Long frecuenciaRevisionTasa;
	private Double montoDispuestoLineaCredito;
	private Double montoPagoTotalExigible;
	private Double montoCapitalPagado;
	private Double montoInteresPagados;
	private Double montoComisionesPagadas;
	private Double montoInteresMoratorios;
	private Double montoTotalPagado;
	private Double montoReconocidoCondonacion;
	private Double montoReconocidoQuitas;
	private Double montoBonificadoSociedad;
	private Double montoReconocidoDescuentos;
	private Double montoOtrosAumentosDecrementos;
	private Double saldoDelPrincipal;
	private Double saldoBaseCalculoIntereses;
	private Long numDiasCalculoIntereses;
	private Double interesesResultantes;
	private Double saldoInsoluto;
	private Long situacionCredito;
	private Long numDiasAtraso;
	private Long fechaUltimoPagoCompletoExigible;
	private Double montoFondeado;
	private String institucionBancaria;

	public SqlReporte04640469() {
		super();
	}

	public SqlReporte04640469(Integer numeroSecuencia, Long reporte, String idCreditoAsignado, Long clasificacionContable, Long creditoEvaluado,
			Long fechaDisposicionCredito, Long fechaVencimientoDispCredito,	Long monedaDisposicion, 
			String numeroDisposicion, String nombreFactorado, String rfcFactorado,
			Double saldoPrincipalInicioPeriodo, Float tasaInteresBrutaPeriodo,	Long tasaInteresDisposicion, 
			Float diferencialTasaReferencia,	Long operacionDiferenciaTasaReferencia,	Long frecuenciaRevisionTasa, 
			Double montoDispuestoLineaCredito, Double montoPagoTotalExigible, Double montoCapitalPagado,
			Double montoInteresPagados, Double montoComisionesPagadas, Double montoInteresMoratorios, 
			Double montoTotalPagado, Double montoReconocidoCondonacion, Double montoReconocidoQuitas,
			Double montoBonificadoSociedad, Double montoReconocidoDescuentos, Double montoOtrosAumentosDecrementos, 
			Double saldoDelPrincipal, Double saldoBaseCalculoIntereses, Long numDiasCalculoIntereses,
			Double interesesResultantes, Double saldoInsoluto, Long situacionCredito, Long numDiasAtraso,
			Long fechaUltimoPagoCompletoExigible, Double montoFondeado, String institucionBancaria) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignado = idCreditoAsignado;
		this.clasificacionContable = clasificacionContable;
		this.creditoEvaluado = creditoEvaluado;
		this.fechaDisposicionCredito = fechaDisposicionCredito;
		this.fechaVencimientoDispCredito = fechaVencimientoDispCredito;
		this.monedaDisposicion = monedaDisposicion;
		this.numeroDisposicion = numeroDisposicion;
		this.nombreFactorado = nombreFactorado;
		this.rfcFactorado = rfcFactorado;
		this.saldoPrincipalInicioPeriodo = saldoPrincipalInicioPeriodo;
		this.tasaInteresBrutaPeriodo = tasaInteresBrutaPeriodo;
		this.tasaInteresDisposicion = tasaInteresDisposicion;
		this.diferencialTasaReferencia = diferencialTasaReferencia;
		this.operacionDiferenciaTasaReferencia = operacionDiferenciaTasaReferencia;
		this.frecuenciaRevisionTasa = frecuenciaRevisionTasa;
		this.montoDispuestoLineaCredito = montoDispuestoLineaCredito;
		this.montoPagoTotalExigible = montoPagoTotalExigible;
		this.montoCapitalPagado = montoCapitalPagado;
		this.montoInteresPagados = montoInteresPagados;
		this.montoComisionesPagadas = montoComisionesPagadas;
		this.montoInteresMoratorios = montoInteresMoratorios;
		this.montoTotalPagado = montoTotalPagado;
		this.montoReconocidoCondonacion = montoReconocidoCondonacion;
		this.montoReconocidoQuitas = montoReconocidoQuitas;
		this.montoBonificadoSociedad = montoBonificadoSociedad;
		this.montoReconocidoDescuentos = montoReconocidoDescuentos;
		this.montoOtrosAumentosDecrementos = montoOtrosAumentosDecrementos;
		this.saldoDelPrincipal = saldoDelPrincipal;
		this.saldoBaseCalculoIntereses = saldoBaseCalculoIntereses;
		this.numDiasCalculoIntereses = numDiasCalculoIntereses;
		this.interesesResultantes = interesesResultantes;
		this.saldoInsoluto = saldoInsoluto;
		this.situacionCredito = situacionCredito;
		this.numDiasAtraso = numDiasAtraso;
		this.fechaUltimoPagoCompletoExigible = fechaUltimoPagoCompletoExigible;
		this.montoFondeado = montoFondeado;
		this.institucionBancaria = institucionBancaria;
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

	public String getIdCreditoAsignado() {
		return idCreditoAsignado;
	}

	public void setIdCreditoAsignado(String idCreditoAsignado) {
		this.idCreditoAsignado = idCreditoAsignado;
	}

	public Long getClasificacionContable() {
		return clasificacionContable;
	}

	public void setClasificacionContable(Long clasificacionContable) {
		this.clasificacionContable = clasificacionContable;
	}

	public Long getCreditoEvaluado() {
		return creditoEvaluado;
	}

	public void setCreditoEvaluado(Long creditoEvaluado) {
		this.creditoEvaluado = creditoEvaluado;
	}

	public Long getFechaDisposicionCredito() {
		return fechaDisposicionCredito;
	}

	public void setFechaDisposicionCredito(Long fechaDisposicionCredito) {
		this.fechaDisposicionCredito = fechaDisposicionCredito;
	}

	public Long getFechaVencimientoDispCredito() {
		return fechaVencimientoDispCredito;
	}

	public void setFechaVencimientoDispCredito(Long fechaVencimientoDispCredito) {
		this.fechaVencimientoDispCredito = fechaVencimientoDispCredito;
	}

	public Long getMonedaDisposicion() {
		return monedaDisposicion;
	}

	public void setMonedaDisposicion(Long monedaDisposicion) {
		this.monedaDisposicion = monedaDisposicion;
	}

	public String getNumeroDisposicion() {
		return numeroDisposicion;
	}

	public void setNumeroDisposicion(String numeroDisposicion) {
		this.numeroDisposicion = numeroDisposicion;
	}

	public String getNombreFactorado() {
		return nombreFactorado;
	}

	public void setNombreFactorado(String nombreFactorado) {
		this.nombreFactorado = nombreFactorado;
	}

	public String getRfcFactorado() {
		return rfcFactorado;
	}

	public void setRfcFactorado(String rfcFactorado) {
		this.rfcFactorado = rfcFactorado;
	}

	public Double getSaldoPrincipalInicioPeriodo() {
		return saldoPrincipalInicioPeriodo;
	}

	public void setSaldoPrincipalInicioPeriodo(Double saldoPrincipalInicioPeriodo) {
		this.saldoPrincipalInicioPeriodo = saldoPrincipalInicioPeriodo;
	}

	public Float getTasaInteresBrutaPeriodo() {
		return tasaInteresBrutaPeriodo;
	}

	public void setTasaInteresBrutaPeriodo(Float tasaInteresBrutaPeriodo) {
		this.tasaInteresBrutaPeriodo = tasaInteresBrutaPeriodo;
	}

	public Long getTasaInteresDisposicion() {
		return tasaInteresDisposicion;
	}

	public void setTasaInteresDisposicion(Long tasaInteresDisposicion) {
		this.tasaInteresDisposicion = tasaInteresDisposicion;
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

	public Double getMontoDispuestoLineaCredito() {
		return montoDispuestoLineaCredito;
	}

	public void setMontoDispuestoLineaCredito(Double montoDispuestoLineaCredito) {
		this.montoDispuestoLineaCredito = montoDispuestoLineaCredito;
	}

	public Double getMontoPagoTotalExigible() {
		return montoPagoTotalExigible;
	}

	public void setMontoPagoTotalExigible(Double montoPagoTotalExigible) {
		this.montoPagoTotalExigible = montoPagoTotalExigible;
	}

	public Double getMontoCapitalPagado() {
		return montoCapitalPagado;
	}

	public void setMontoCapitalPagado(Double montoCapitalPagado) {
		this.montoCapitalPagado = montoCapitalPagado;
	}

	public Double getMontoInteresPagados() {
		return montoInteresPagados;
	}

	public void setMontoInteresPagados(Double montoInteresPagados) {
		this.montoInteresPagados = montoInteresPagados;
	}

	public Double getMontoComisionesPagadas() {
		return montoComisionesPagadas;
	}

	public void setMontoComisionesPagadas(Double montoComisionesPagadas) {
		this.montoComisionesPagadas = montoComisionesPagadas;
	}

	public Double getMontoInteresMoratorios() {
		return montoInteresMoratorios;
	}

	public void setMontoInteresMoratorios(Double montoInteresMoratorios) {
		this.montoInteresMoratorios = montoInteresMoratorios;
	}

	public Double getMontoTotalPagado() {
		return montoTotalPagado;
	}

	public void setMontoTotalPagado(Double montoTotalPagado) {
		this.montoTotalPagado = montoTotalPagado;
	}

	public Double getMontoReconocidoCondonacion() {
		return montoReconocidoCondonacion;
	}

	public void setMontoReconocidoCondonacion(Double montoReconocidoCondonacion) {
		this.montoReconocidoCondonacion = montoReconocidoCondonacion;
	}

	public Double getMontoReconocidoQuitas() {
		return montoReconocidoQuitas;
	}

	public void setMontoReconocidoQuitas(Double montoReconocidoQuitas) {
		this.montoReconocidoQuitas = montoReconocidoQuitas;
	}

	public Double getMontoBonificadoSociedad() {
		return montoBonificadoSociedad;
	}

	public void setMontoBonificadoSociedad(Double montoBonificadoSociedad) {
		this.montoBonificadoSociedad = montoBonificadoSociedad;
	}

	public Double getMontoReconocidoDescuentos() {
		return montoReconocidoDescuentos;
	}

	public void setMontoReconocidoDescuentos(Double montoReconocidoDescuentos) {
		this.montoReconocidoDescuentos = montoReconocidoDescuentos;
	}

	public Double getMontoOtrosAumentosDecrementos() {
		return montoOtrosAumentosDecrementos;
	}

	public void setMontoOtrosAumentosDecrementos(
			Double montoOtrosAumentosDecrementos) {
		this.montoOtrosAumentosDecrementos = montoOtrosAumentosDecrementos;
	}

	public Double getSaldoDelPrincipal() {
		return saldoDelPrincipal;
	}

	public void setSaldoDelPrincipal(Double saldoDelPrincipal) {
		this.saldoDelPrincipal = saldoDelPrincipal;
	}

	public Double getSaldoBaseCalculoIntereses() {
		return saldoBaseCalculoIntereses;
	}

	public void setSaldoBaseCalculoIntereses(Double saldoBaseCalculoIntereses) {
		this.saldoBaseCalculoIntereses = saldoBaseCalculoIntereses;
	}

	public Long getNumDiasCalculoIntereses() {
		return numDiasCalculoIntereses;
	}

	public void setNumDiasCalculoIntereses(Long numDiasCalculoIntereses) {
		this.numDiasCalculoIntereses = numDiasCalculoIntereses;
	}

	public Double getInteresesResultantes() {
		return interesesResultantes;
	}

	public void setInteresesResultantes(Double interesesResultantes) {
		this.interesesResultantes = interesesResultantes;
	}

	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}

	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}

	public Long getSituacionCredito() {
		return situacionCredito;
	}

	public void setSituacionCredito(Long situacionCredito) {
		this.situacionCredito = situacionCredito;
	}

	public Long getNumDiasAtraso() {
		return numDiasAtraso;
	}

	public void setNumDiasAtraso(Long numDiasAtraso) {
		this.numDiasAtraso = numDiasAtraso;
	}

	public Long getFechaUltimoPagoCompletoExigible() {
		return fechaUltimoPagoCompletoExigible;
	}

	public void setFechaUltimoPagoCompletoExigible(
			Long fechaUltimoPagoCompletoExigible) {
		this.fechaUltimoPagoCompletoExigible = fechaUltimoPagoCompletoExigible;
	}

	public Double getMontoFondeado() {
		return montoFondeado;
	}

	public void setMontoFondeado(Double montoFondeado) {
		this.montoFondeado = montoFondeado;
	}

	public String getInstitucionBancaria() {
		return institucionBancaria;
	}

	public void setInstitucionBancaria(String institucionBancaria) {
		this.institucionBancaria = institucionBancaria;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
