package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/05/2024
 *
 */
public class SqlReporte431 implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2528893860787530025L;
	
	private Integer	numeroSecuencia;
	private Long 	reporte;
	private String 	idCreditoAsignado;
	private String 	nombreAcreditado;
	private String 	rfcAcreditado;
	private String 	idCreditoCnbv;
	private Long 	clasificacionContable;
	private Long 	creditoEvaluado;
	private String	numeroRegistroUnico; 
	private String 	numeroRegistroObl;
	private String 	numeroDisposicion;	
	private Long 	fechaDisposicionCredito;
	private Long 	fechaVencimientoDispCredito;
	private Long 	monedaDisposicion;
	private Long 	tasaInteresDisposicion;
	private Float 	diferencialTasaReferencia;
	private Long 	operacionDiferenciaTasaReferencia;
	private Long 	frecuenciaRevisionTasa;
	private String 	nombreFactorado;
	private String 	rfcFactorado;
	private Double 	saldoPrincipalInicioPeriodo;	
	private Float 	tasaInteresAnualOrdPeriodo;
	private Float 	tasaInteresAnualMorPeriodo;
	private Double 	montoDispuestoLineaCredito;
	private Double 	montoPagoTotalExigible;
	private Double 	montoCapitalPagado;
	private Double 	montoInteresPagados;
	private Double 	montoComisionesPagadas;
	private Double 	montoInteresMoratorios;
	private Double	montoOtrosPagados;
	private Double 	montoTotalPagado;
	private Double 	montoReconocidoCondonacion;
	private Double 	montoReconocidoQuitas;
	private Double 	montoBonificadoSociedad;
	private Double 	montoReconocidoDescuentos;
	private Double	montoInteresesDevengados;
	private Double 	montoOtrosAumentosDecrementos;
	private Double 	saldoDelPrincipal;
	private Double 	saldoBaseCalculoIntereses;
	private Long 	numDiasCalculoIntereses;
	private Double 	interesesResultantes;
	private Double 	saldoInsoluto;
	private Double	saldoComprometido;
	private Long 	etapaDetMetGen;
	private Long 	etapaDetMetInt;
	private Long 	numDiasAtraso;
	private Long 	fechaUltimoPagoCompletoExigible;	
	private Long 	tamanioAcreditado;
	private Long 	numEmpleados;
	private Double 	ventasAnuales;

	public SqlReporte431() {
		super();
	}

	public SqlReporte431(Integer numeroSecuencia, Long reporte, String idCreditoAsignado, String nombreAcreditado,
			String rfcAcreditado, String idCreditoCnbv, Long clasificacionContable, Long creditoEvaluado,
			String numeroRegistroUnico, String numeroRegistroObl, String numeroDisposicion,
			Long fechaDisposicionCredito, Long fechaVencimientoDispCredito, Long monedaDisposicion,
			Long tasaInteresDisposicion, Float diferencialTasaReferencia, Long operacionDiferenciaTasaReferencia,
			Long frecuenciaRevisionTasa, String nombreFactorado, String rfcFactorado,
			Double saldoPrincipalInicioPeriodo, Float tasaInteresAnualOrdPeriodo, Float tasaInteresAnualMorPeriodo,
			Double montoDispuestoLineaCredito, Double montoPagoTotalExigible, Double montoCapitalPagado,
			Double montoInteresPagados, Double montoComisionesPagadas, Double montoInteresMoratorios,
			Double montoOtrosPagados, Double montoTotalPagado, Double montoReconocidoCondonacion,
			Double montoReconocidoQuitas, Double montoBonificadoSociedad, Double montoReconocidoDescuentos,
			Double montoInteresesDevengados, Double montoOtrosAumentosDecrementos, Double saldoDelPrincipal,
			Double saldoBaseCalculoIntereses, Long numDiasCalculoIntereses, Double interesesResultantes,
			Double saldoInsoluto, Double saldoComprometido, Long etapaDetMetGen, Long etapaDetMetInt,
			Long numDiasAtraso, Long fechaUltimoPagoCompletoExigible, Long tamanioAcreditado, Long numEmpleados,
			Double ventasAnuales) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignado = idCreditoAsignado;
		this.nombreAcreditado = nombreAcreditado;
		this.rfcAcreditado = rfcAcreditado;
		this.idCreditoCnbv = idCreditoCnbv;
		this.clasificacionContable = clasificacionContable;
		this.creditoEvaluado = creditoEvaluado;
		this.numeroRegistroUnico = numeroRegistroUnico;
		this.numeroRegistroObl = numeroRegistroObl;
		this.numeroDisposicion = numeroDisposicion;
		this.fechaDisposicionCredito = fechaDisposicionCredito;
		this.fechaVencimientoDispCredito = fechaVencimientoDispCredito;
		this.monedaDisposicion = monedaDisposicion;
		this.tasaInteresDisposicion = tasaInteresDisposicion;
		this.diferencialTasaReferencia = diferencialTasaReferencia;
		this.operacionDiferenciaTasaReferencia = operacionDiferenciaTasaReferencia;
		this.frecuenciaRevisionTasa = frecuenciaRevisionTasa;
		this.nombreFactorado = nombreFactorado;
		this.rfcFactorado = rfcFactorado;
		this.saldoPrincipalInicioPeriodo = saldoPrincipalInicioPeriodo;
		this.tasaInteresAnualOrdPeriodo = tasaInteresAnualOrdPeriodo;
		this.tasaInteresAnualMorPeriodo = tasaInteresAnualMorPeriodo;
		this.montoDispuestoLineaCredito = montoDispuestoLineaCredito;
		this.montoPagoTotalExigible = montoPagoTotalExigible;
		this.montoCapitalPagado = montoCapitalPagado;
		this.montoInteresPagados = montoInteresPagados;
		this.montoComisionesPagadas = montoComisionesPagadas;
		this.montoInteresMoratorios = montoInteresMoratorios;
		this.montoOtrosPagados = montoOtrosPagados;
		this.montoTotalPagado = montoTotalPagado;
		this.montoReconocidoCondonacion = montoReconocidoCondonacion;
		this.montoReconocidoQuitas = montoReconocidoQuitas;
		this.montoBonificadoSociedad = montoBonificadoSociedad;
		this.montoReconocidoDescuentos = montoReconocidoDescuentos;
		this.montoInteresesDevengados = montoInteresesDevengados;
		this.montoOtrosAumentosDecrementos = montoOtrosAumentosDecrementos;
		this.saldoDelPrincipal = saldoDelPrincipal;
		this.saldoBaseCalculoIntereses = saldoBaseCalculoIntereses;
		this.numDiasCalculoIntereses = numDiasCalculoIntereses;
		this.interesesResultantes = interesesResultantes;
		this.saldoInsoluto = saldoInsoluto;
		this.saldoComprometido = saldoComprometido;
		this.etapaDetMetGen = etapaDetMetGen;
		this.etapaDetMetInt = etapaDetMetInt;
		this.numDiasAtraso = numDiasAtraso;
		this.fechaUltimoPagoCompletoExigible = fechaUltimoPagoCompletoExigible;
		this.tamanioAcreditado = tamanioAcreditado;
		this.numEmpleados = numEmpleados;
		this.ventasAnuales = ventasAnuales;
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

	public String getNombreAcreditado() {
		return nombreAcreditado;
	}

	public void setNombreAcreditado(String nombreAcreditado) {
		this.nombreAcreditado = nombreAcreditado;
	}

	public String getRfcAcreditado() {
		return rfcAcreditado;
	}

	public void setRfcAcreditado(String rfcAcreditado) {
		this.rfcAcreditado = rfcAcreditado;
	}

	public String getIdCreditoCnbv() {
		return idCreditoCnbv;
	}

	public void setIdCreditoCnbv(String idCreditoCnbv) {
		this.idCreditoCnbv = idCreditoCnbv;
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

	public String getNumeroRegistroUnico() {
		return numeroRegistroUnico;
	}

	public void setNumeroRegistroUnico(String numeroRegistroUnico) {
		this.numeroRegistroUnico = numeroRegistroUnico;
	}

	public String getNumeroRegistroObl() {
		return numeroRegistroObl;
	}

	public void setNumeroRegistroObl(String numeroRegistroObl) {
		this.numeroRegistroObl = numeroRegistroObl;
	}

	public String getNumeroDisposicion() {
		return numeroDisposicion;
	}

	public void setNumeroDisposicion(String numeroDisposicion) {
		this.numeroDisposicion = numeroDisposicion;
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

	public void setOperacionDiferenciaTasaReferencia(Long operacionDiferenciaTasaReferencia) {
		this.operacionDiferenciaTasaReferencia = operacionDiferenciaTasaReferencia;
	}

	public Long getFrecuenciaRevisionTasa() {
		return frecuenciaRevisionTasa;
	}

	public void setFrecuenciaRevisionTasa(Long frecuenciaRevisionTasa) {
		this.frecuenciaRevisionTasa = frecuenciaRevisionTasa;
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

	public Float getTasaInteresAnualOrdPeriodo() {
		return tasaInteresAnualOrdPeriodo;
	}

	public void setTasaInteresAnualOrdPeriodo(Float tasaInteresAnualOrdPeriodo) {
		this.tasaInteresAnualOrdPeriodo = tasaInteresAnualOrdPeriodo;
	}

	public Float getTasaInteresAnualMorPeriodo() {
		return tasaInteresAnualMorPeriodo;
	}

	public void setTasaInteresAnualMorPeriodo(Float tasaInteresAnualMorPeriodo) {
		this.tasaInteresAnualMorPeriodo = tasaInteresAnualMorPeriodo;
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

	public Double getMontoOtrosPagados() {
		return montoOtrosPagados;
	}

	public void setMontoOtrosPagados(Double montoOtrosPagados) {
		this.montoOtrosPagados = montoOtrosPagados;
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

	public Double getMontoInteresesDevengados() {
		return montoInteresesDevengados;
	}

	public void setMontoInteresesDevengados(Double montoInteresesDevengados) {
		this.montoInteresesDevengados = montoInteresesDevengados;
	}

	public Double getMontoOtrosAumentosDecrementos() {
		return montoOtrosAumentosDecrementos;
	}

	public void setMontoOtrosAumentosDecrementos(Double montoOtrosAumentosDecrementos) {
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

	public Double getSaldoComprometido() {
		return saldoComprometido;
	}

	public void setSaldoComprometido(Double saldoComprometido) {
		this.saldoComprometido = saldoComprometido;
	}

	public Long getEtapaDetMetGen() {
		return etapaDetMetGen;
	}

	public void setEtapaDetMetGen(Long etapaDetMetGen) {
		this.etapaDetMetGen = etapaDetMetGen;
	}

	public Long getEtapaDetMetInt() {
		return etapaDetMetInt;
	}

	public void setEtapaDetMetInt(Long etapaDetMetInt) {
		this.etapaDetMetInt = etapaDetMetInt;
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

	public void setFechaUltimoPagoCompletoExigible(Long fechaUltimoPagoCompletoExigible) {
		this.fechaUltimoPagoCompletoExigible = fechaUltimoPagoCompletoExigible;
	}

	public Long getTamanioAcreditado() {
		return tamanioAcreditado;
	}

	public void setTamanioAcreditado(Long tamanioAcreditado) {
		this.tamanioAcreditado = tamanioAcreditado;
	}

	public Long getNumEmpleados() {
		return numEmpleados;
	}

	public void setNumEmpleados(Long numEmpleados) {
		this.numEmpleados = numEmpleados;
	}

	public Double getVentasAnuales() {
		return ventasAnuales;
	}

	public void setVentasAnuales(Double ventasAnuales) {
		this.ventasAnuales = ventasAnuales;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
