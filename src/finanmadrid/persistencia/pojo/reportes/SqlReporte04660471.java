package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlReporte04660471 implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1977059967295615674L;
	
	private Integer numeroSecuencia;
	
	private Long reporte;
	
	private String idCreditoAsignadoCnbv;
	private String numeroDisposicion;
	
	private Float porcentajeBrutoNoCubierto;
	private Float severidadPerdidapuntajeCrediticioTotal;
	private Double montoBrutoExposicion;
	
	private Long numeroGarantiasRealesFinancieras; 
	private Float porcentajeBrutoCoberturaFinan; 
	private Float factorAjusteHe; 
	private Float factorAjusteHfx; 
	private Long factorAjusteHc; 
	private Double valorContableGarantiaReal; 
	private Float severidadPerdidaAjustadaGarantias;
	private Double exposicionIncumplimientoAjustada;
	
	private Long numeroGarantiasRealesNoFinan = 1L;
	private Float porcentajeBrutoCoberturaNoFinan;
	private Double valorGarantiaDerechosCobro;
	private Double valorGarantiaBienesInmuebles;
	private Double valorGarantiaBienesMueble; // Columna 21
	private Double valorGarantiaFideicomisosParticipacion;
	private Double valorGarantiaFideicomisosIngresos;
	private Double valorGarantiaOtras;
	private Double flujoEstimadoDeuda;
	private Float severidadPerdidaAjustadaDerechos;
	private Float severidadPerdidaAjustadaInmuebles;
	private Float severidadPerdidaAjustadaMuebles;
	private Float severidadPerdidaAjustadaFideicomisosPart;
	private Float severidadPerdidaAjustadaFideicomisosIngr;
	private Float severidadPerdidaAjustadaOtras;
	private Float totalSeveridadPerdidaGarantias;
	
	private Long numeroGarantiasRealesPersonales = 0L; 
	private Float porcentajeBrutoCubierto; //Columna 34 - PORCENTAJE BRUTO CUBIERTO CON GARANTÍAS PERSONALES
	private String nombreObligadoSolidario; //Columna 35 - NOMBRE DEL OBLIGADO SOLIDARIO O AVAL
	private Float porcentajeCubiertoObligadoSolidario; //Columna 36 - PORCENTAJE CUBIERTO POR OBLIGADO SOLIDARIO O AVAL DISTINTO A ENTIDAD FEDERATIVA Y MUNICIPIO
	private Double montoCubiertoGarantiaPersonal;
	private Long tipoObligadoSolidario = null; // Columna 38 - TIPO DE OBLIGADO SOLIDARIO O AVAL
	private String rfcObligadoSolidario; // Columna 39 - RFC DEL OBLIGADO SOLIDARIO O AVAL 
	private Long tipoGarante = 0L; // Columna 40 - TIPO DE GARANTE 
	private Double valuacionMercadoDerivado = null; 
	private Long monedaGarantiaPersonal = null;
	
	private String nombreGaranteEsquemaCobertura = "SIN GARANTE"; // Columna 43 - NOMBRE DEL GARANTE ESQUEMA DE COBERTURA DE PASO Y MEDIDA (ECPM)	
	private String nombreGarantePrimerasPerdidas = "SIN GARANTE"; // Columna 44 - NOMBRE DEL GARANTE PRIMERAS PÉRDIDAS (PP)
	private Float porcentajeCubiertoEsquemasPaso; // Columna 45 - PORCENTAJE CUBIERTO POR ESQUEMAS DE PASO Y MEDIDA
	private Float porcentajeCubiertoEsquemasPrimeras ; // Columna 46 - PORCENTAJE CUBIERTO POR ESQUEMAS DE PRIMERAS PÉRDIDAS
	private Double montoCubiertoEsquemasPaso;	// Columna 47 - MONTO CUBIERTO POR ESQUEMAS DE PASO Y MEDIDA	
	private Double montoCubiertoEsquemasPrimeras;	// Columna 48 - MONTO CUBIERTO POR ESQUEMAS DE PRIMERAS PÉRDIDAS
	private String identificacionPortafolioPaso; // Columna 49 - IDENTIFICADOR DE PORTAFOLIO PASO Y MEDIDA
	private String identificacionPortafolioPrimeras; // Columna 50 - IDENTIFICADOR DE PORTAFOLIO PRIMERAS PÉRDIDAS
	
	private Double reservasDerivadas; // Columna 51 - RESERVAS DERIVADAS DE LA CALIFICACIÓN
	private Double reservasGarante; // Columna 52 - RESERVAS POR EL GARANTE
	private Double reservasAcreditado; // Columna 53 - RESERVAS POR EL ACREDITADO
	private Double reservasAdicionales; // Columna 54 - RESERVAS ADICIONALES
	private Double reservasDerivadasConstituidas; // Columna 55 - RESERVAS DERIVADAS DE LA CALIFICACIÓN CONSTITUIDAS O DESCONSTITUIDAS EN EL PERIODO
	private Double reservasAdicionalesConstituidas; // Columna 56 - RESERVAS ADICIONALES CONSTITUIDAS O DESCONSTITUIDAS DEL PERIODO
	private Float probabilidadIncumplimientoTotal;
	private Float probabilidadIncumplimientoGarante;
	private Float probabilidadIncumplimientoAcreditado;
	private Float severidadPerdidaTotal;
	private Float severidadPerdidaGarante;
	private Float severidadPerdidaAcreditado;
	private Double exposicionIncumplimientoTotal;
	private Double exposicionIncumplimientoGarante;
	private Double exposicionIncumplimientoAcreditado;
	private Long creditoPorcentajeReservas = 2L; // Columna 66 - CRÉDITO QUE SE ASIGNÓ UN PORCENTAJE DE RESERVAS IGUAL AL 0.5%
	private Long creditoSustitucionProbabilidad = 2L; // Columna 67 - CRÉDITO QUE APLICÓ LA SUSTITUCIÓN DE PROBABILIDAD DE INCUMPLIMIENTO PARA EL CÁLCULO DE RESERVAS
	private Long numeroMesesTranscurridos;
	private String gradoRiesgo; // Columna 69 - GRADO DE RIESGO (Art. 129 CUB)
	
	private Double reservasMetodInt; 
	private Float severidadPerdidaMetodInt;
	private Double exposicionIncumplimientoMetodInt;
	private Float probabilidadIncumplimientoMetodInt;
	
	private Long mitigante; // Columna 74 - MITIGANTE (INTEGRAL, SIMPLE O NINGUNA)
	private Long grupoRiesgo; // Columna 75 - GRUPO DE RIESGO
	private Float factorConversion; // Columna 76 - FACTOR DE CONVERSIÓN A RIESGO DE CRÉDITO
	private Double exposicionAjustada; // Columna 77 - EXPOSICIÓN AJUSTADA POR MITIGANTES
	private Double exposicionNeta;
	private Long tablaAdeudo;
	private Long gradoRiesgoMetodo;
	private Long escalaCalificacion;
	private String agenciaCalificadora;
	private Long calificacion;
	private Long ponderadorRiesgo;
	private Double requerimientoCapitalMetodEst;
	
	private Long enfoqueBasico;
	private Float probabilidadIncumplimiento;
	private Float severidadPerdida;
	private Double exposicionIncumplimiento;
	private Long vencimiento;
	private Float correlacion;
	private Float ponderadorRequerimiento;
	private Double requerimientoCapitalMetodInt;
	
	public SqlReporte04660471() {
		super();
	}

	public SqlReporte04660471(Integer numeroSecuencia, Long reporte, String idCreditoAsignadoCnbv, String numeroDisposicion, Float porcentajeBrutoNoCubierto,
			Float severidadPerdidapuntajeCrediticioTotal, Double montoBrutoExposicion, Long numeroGarantiasRealesFinancieras, Float porcentajeBrutoCoberturaFinan, Float factorAjusteHe,
			Float factorAjusteHfx, Long factorAjusteHc, Double valorContableGarantiaReal, Float severidadPerdidaAjustadaGarantias, Double exposicionIncumplimientoAjustada,
			Long numeroGarantiasRealesNoFinan, Float porcentajeBrutoCoberturaNoFinan, Double valorGarantiaDerechosCobro, Double valorGarantiaBienesInmuebles, Double valorGarantiaBienesMueble,
			Double valorGarantiaFideicomisosParticipacion, Double valorGarantiaFideicomisosIngresos, Double valorGarantiaOtras, Double flujoEstimadoDeuda, Float severidadPerdidaAjustadaDerechos,
			Float severidadPerdidaAjustadaInmuebles, Float severidadPerdidaAjustadaMuebles, Float severidadPerdidaAjustadaFideicomisosPart, Float severidadPerdidaAjustadaFideicomisosIngr,
			Float severidadPerdidaAjustadaOtras, Float totalSeveridadPerdidaGarantias, Long numeroGarantiasRealesPersonales, Float porcentajeBrutoCubierto, String nombreObligadoSolidario,
			Float porcentajeCubiertoObligadoSolidario, Double montoCubiertoGarantiaPersonal, Long tipoObligadoSolidario, String rfcObligadoSolidario, Long tipoGarante,
			Double valuacionMercadoDerivado, Long monedaGarantiaPersonal, String nombreGaranteEsquemaCobertura, String nombreGarantePrimerasPerdidas, Float porcentajeCubiertoEsquemasPaso,
			Float porcentajeCubiertoEsquemasPrimeras, Double montoCubiertoEsquemasPaso, Double montoCubiertoEsquemasPrimeras, String identificacionPortafolioPaso,
			String identificacionPortafolioPrimeras, Double reservasDerivadas, Double reservasGarante, Double reservasAcreditado, Double reservasAdicionales, Double reservasDerivadasConstituidas,
			Double reservasAdicionalesConstituidas, Float probabilidadIncumplimientoTotal, Float probabilidadIncumplimientoGarante, Float probabilidadIncumplimientoAcreditado,
			Float severidadPerdidaTotal, Float severidadPerdidaGarante, Float severidadPerdidaAcreditado, Double exposicionIncumplimientoTotal, Double exposicionIncumplimientoGarante,
			Double exposicionIncumplimientoAcreditado, Long creditoPorcentajeReservas, Long creditoSustitucionProbabilidad, Long numeroMesesTranscurridos, String gradoRiesgo, Double reservasMetodInt,
			Float severidadPerdidaMetodInt, Double exposicionIncumplimientoMetodInt, Float probabilidadIncumplimientoMetodInt, Long mitigante, Long grupoRiesgo, Float factorConversion,
			Double exposicionAjustada, Double exposicionNeta, Long tablaAdeudo, Long gradoRiesgoMetodo, Long escalaCalificacion, String agenciaCalificadora, Long calificacion, Long ponderadorRiesgo,
			Double requerimientoCapitalMetodEst, Long enfoqueBasico, Float probabilidadIncumplimiento, Float severidadPerdida, Double exposicionIncumplimiento, Long vencimiento, Float correlacion,
			Float ponderadorRequerimiento, Double requerimientoCapitalMetodInt) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignadoCnbv = idCreditoAsignadoCnbv;
		this.numeroDisposicion = numeroDisposicion;
		this.porcentajeBrutoNoCubierto = porcentajeBrutoNoCubierto;
		this.severidadPerdidapuntajeCrediticioTotal = severidadPerdidapuntajeCrediticioTotal;
		this.montoBrutoExposicion = montoBrutoExposicion;
		this.numeroGarantiasRealesFinancieras = numeroGarantiasRealesFinancieras;
		this.porcentajeBrutoCoberturaFinan = porcentajeBrutoCoberturaFinan;
		this.factorAjusteHe = factorAjusteHe;
		this.factorAjusteHfx = factorAjusteHfx;
		this.factorAjusteHc = factorAjusteHc;
		this.valorContableGarantiaReal = valorContableGarantiaReal;
		this.severidadPerdidaAjustadaGarantias = severidadPerdidaAjustadaGarantias;
		this.exposicionIncumplimientoAjustada = exposicionIncumplimientoAjustada;
		this.numeroGarantiasRealesNoFinan = numeroGarantiasRealesNoFinan;
		this.porcentajeBrutoCoberturaNoFinan = porcentajeBrutoCoberturaNoFinan;
		this.valorGarantiaDerechosCobro = valorGarantiaDerechosCobro;
		this.valorGarantiaBienesInmuebles = valorGarantiaBienesInmuebles;
		this.valorGarantiaBienesMueble = valorGarantiaBienesMueble;
		this.valorGarantiaFideicomisosParticipacion = valorGarantiaFideicomisosParticipacion;
		this.valorGarantiaFideicomisosIngresos = valorGarantiaFideicomisosIngresos;
		this.valorGarantiaOtras = valorGarantiaOtras;
		this.flujoEstimadoDeuda = flujoEstimadoDeuda;
		this.severidadPerdidaAjustadaDerechos = severidadPerdidaAjustadaDerechos;
		this.severidadPerdidaAjustadaInmuebles = severidadPerdidaAjustadaInmuebles;
		this.severidadPerdidaAjustadaMuebles = severidadPerdidaAjustadaMuebles;
		this.severidadPerdidaAjustadaFideicomisosPart = severidadPerdidaAjustadaFideicomisosPart;
		this.severidadPerdidaAjustadaFideicomisosIngr = severidadPerdidaAjustadaFideicomisosIngr;
		this.severidadPerdidaAjustadaOtras = severidadPerdidaAjustadaOtras;
		this.totalSeveridadPerdidaGarantias = totalSeveridadPerdidaGarantias;
		this.numeroGarantiasRealesPersonales = numeroGarantiasRealesPersonales;
		this.porcentajeBrutoCubierto = porcentajeBrutoCubierto;
		this.nombreObligadoSolidario = nombreObligadoSolidario;
		this.porcentajeCubiertoObligadoSolidario = porcentajeCubiertoObligadoSolidario;
		this.montoCubiertoGarantiaPersonal = montoCubiertoGarantiaPersonal;
		this.tipoObligadoSolidario = tipoObligadoSolidario;
		this.rfcObligadoSolidario = rfcObligadoSolidario;
		this.tipoGarante = tipoGarante;
		this.valuacionMercadoDerivado = valuacionMercadoDerivado;
		this.monedaGarantiaPersonal = monedaGarantiaPersonal;
		this.nombreGaranteEsquemaCobertura = nombreGaranteEsquemaCobertura;
		this.nombreGarantePrimerasPerdidas = nombreGarantePrimerasPerdidas;
		this.porcentajeCubiertoEsquemasPaso = porcentajeCubiertoEsquemasPaso;
		this.porcentajeCubiertoEsquemasPrimeras = porcentajeCubiertoEsquemasPrimeras;
		this.montoCubiertoEsquemasPaso = montoCubiertoEsquemasPaso;
		this.montoCubiertoEsquemasPrimeras = montoCubiertoEsquemasPrimeras;
		this.identificacionPortafolioPaso = identificacionPortafolioPaso;
		this.identificacionPortafolioPrimeras = identificacionPortafolioPrimeras;
		this.reservasDerivadas = reservasDerivadas;
		this.reservasGarante = reservasGarante;
		this.reservasAcreditado = reservasAcreditado;
		this.reservasAdicionales = reservasAdicionales;
		this.reservasDerivadasConstituidas = reservasDerivadasConstituidas;
		this.reservasAdicionalesConstituidas = reservasAdicionalesConstituidas;
		this.probabilidadIncumplimientoTotal = probabilidadIncumplimientoTotal;
		this.probabilidadIncumplimientoGarante = probabilidadIncumplimientoGarante;
		this.probabilidadIncumplimientoAcreditado = probabilidadIncumplimientoAcreditado;
		this.severidadPerdidaTotal = severidadPerdidaTotal;
		this.severidadPerdidaGarante = severidadPerdidaGarante;
		this.severidadPerdidaAcreditado = severidadPerdidaAcreditado;
		this.exposicionIncumplimientoTotal = exposicionIncumplimientoTotal;
		this.exposicionIncumplimientoGarante = exposicionIncumplimientoGarante;
		this.exposicionIncumplimientoAcreditado = exposicionIncumplimientoAcreditado;
		this.creditoPorcentajeReservas = creditoPorcentajeReservas;
		this.creditoSustitucionProbabilidad = creditoSustitucionProbabilidad;
		this.numeroMesesTranscurridos = numeroMesesTranscurridos;
		this.gradoRiesgo = gradoRiesgo;
		this.reservasMetodInt = reservasMetodInt;
		this.severidadPerdidaMetodInt = severidadPerdidaMetodInt;
		this.exposicionIncumplimientoMetodInt = exposicionIncumplimientoMetodInt;
		this.probabilidadIncumplimientoMetodInt = probabilidadIncumplimientoMetodInt;
		this.mitigante = mitigante;
		this.grupoRiesgo = grupoRiesgo;
		this.factorConversion = factorConversion;
		this.exposicionAjustada = exposicionAjustada;
		this.exposicionNeta = exposicionNeta;
		this.tablaAdeudo = tablaAdeudo;
		this.gradoRiesgoMetodo = gradoRiesgoMetodo;
		this.escalaCalificacion = escalaCalificacion;
		this.agenciaCalificadora = agenciaCalificadora;
		this.calificacion = calificacion;
		this.ponderadorRiesgo = ponderadorRiesgo;
		this.requerimientoCapitalMetodEst = requerimientoCapitalMetodEst;
		this.enfoqueBasico = enfoqueBasico;
		this.probabilidadIncumplimiento = probabilidadIncumplimiento;
		this.severidadPerdida = severidadPerdida;
		this.exposicionIncumplimiento = exposicionIncumplimiento;
		this.vencimiento = vencimiento;
		this.correlacion = correlacion;
		this.ponderadorRequerimiento = ponderadorRequerimiento;
		this.requerimientoCapitalMetodInt = requerimientoCapitalMetodInt;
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

	public String getIdCreditoAsignadoCnbv() {
		return idCreditoAsignadoCnbv;
	}

	public void setIdCreditoAsignadoCnbv(String idCreditoAsignadoCnbv) {
		this.idCreditoAsignadoCnbv = idCreditoAsignadoCnbv;
	}

	public String getNumeroDisposicion() {
		return numeroDisposicion;
	}

	public void setNumeroDisposicion(String numeroDisposicion) {
		this.numeroDisposicion = numeroDisposicion;
	}

	public Float getPorcentajeBrutoNoCubierto() {
		return porcentajeBrutoNoCubierto;
	}

	public void setPorcentajeBrutoNoCubierto(Float porcentajeBrutoNoCubierto) {
		this.porcentajeBrutoNoCubierto = porcentajeBrutoNoCubierto;
	}

	public Float getSeveridadPerdidapuntajeCrediticioTotal() {
		return severidadPerdidapuntajeCrediticioTotal;
	}

	public void setSeveridadPerdidapuntajeCrediticioTotal(Float severidadPerdidapuntajeCrediticioTotal) {
		this.severidadPerdidapuntajeCrediticioTotal = severidadPerdidapuntajeCrediticioTotal;
	}

	public Double getMontoBrutoExposicion() {
		return montoBrutoExposicion;
	}

	public void setMontoBrutoExposicion(Double montoBrutoExposicion) {
		this.montoBrutoExposicion = montoBrutoExposicion;
	}

	public Long getNumeroGarantiasRealesFinancieras() {
		return numeroGarantiasRealesFinancieras;
	}

	public void setNumeroGarantiasRealesFinancieras(Long numeroGarantiasRealesFinancieras) {
		this.numeroGarantiasRealesFinancieras = numeroGarantiasRealesFinancieras;
	}

	public Float getPorcentajeBrutoCoberturaFinan() {
		return porcentajeBrutoCoberturaFinan;
	}

	public void setPorcentajeBrutoCoberturaFinan(Float porcentajeBrutoCoberturaFinan) {
		this.porcentajeBrutoCoberturaFinan = porcentajeBrutoCoberturaFinan;
	}

	public Float getFactorAjusteHe() {
		return factorAjusteHe;
	}

	public void setFactorAjusteHe(Float factorAjusteHe) {
		this.factorAjusteHe = factorAjusteHe;
	}

	public Float getFactorAjusteHfx() {
		return factorAjusteHfx;
	}

	public void setFactorAjusteHfx(Float factorAjusteHfx) {
		this.factorAjusteHfx = factorAjusteHfx;
	}

	public Long getFactorAjusteHc() {
		return factorAjusteHc;
	}

	public void setFactorAjusteHc(Long factorAjusteHc) {
		this.factorAjusteHc = factorAjusteHc;
	}

	public Double getValorContableGarantiaReal() {
		return valorContableGarantiaReal;
	}

	public void setValorContableGarantiaReal(Double valorContableGarantiaReal) {
		this.valorContableGarantiaReal = valorContableGarantiaReal;
	}

	public Float getSeveridadPerdidaAjustadaGarantias() {
		return severidadPerdidaAjustadaGarantias;
	}

	public void setSeveridadPerdidaAjustadaGarantias(Float severidadPerdidaAjustadaGarantias) {
		this.severidadPerdidaAjustadaGarantias = severidadPerdidaAjustadaGarantias;
	}

	public Double getExposicionIncumplimientoAjustada() {
		return exposicionIncumplimientoAjustada;
	}

	public void setExposicionIncumplimientoAjustada(Double exposicionIncumplimientoAjustada) {
		this.exposicionIncumplimientoAjustada = exposicionIncumplimientoAjustada;
	}

	public Long getNumeroGarantiasRealesNoFinan() {
		return numeroGarantiasRealesNoFinan;
	}

	public void setNumeroGarantiasRealesNoFinan(Long numeroGarantiasRealesNoFinan) {
		this.numeroGarantiasRealesNoFinan = numeroGarantiasRealesNoFinan;
	}

	public Float getPorcentajeBrutoCoberturaNoFinan() {
		return porcentajeBrutoCoberturaNoFinan;
	}

	public void setPorcentajeBrutoCoberturaNoFinan(Float porcentajeBrutoCoberturaNoFinan) {
		this.porcentajeBrutoCoberturaNoFinan = porcentajeBrutoCoberturaNoFinan;
	}

	public Double getValorGarantiaDerechosCobro() {
		return valorGarantiaDerechosCobro;
	}

	public void setValorGarantiaDerechosCobro(Double valorGarantiaDerechosCobro) {
		this.valorGarantiaDerechosCobro = valorGarantiaDerechosCobro;
	}

	public Double getValorGarantiaBienesInmuebles() {
		return valorGarantiaBienesInmuebles;
	}

	public void setValorGarantiaBienesInmuebles(Double valorGarantiaBienesInmuebles) {
		this.valorGarantiaBienesInmuebles = valorGarantiaBienesInmuebles;
	}

	public Double getValorGarantiaBienesMueble() {
		return valorGarantiaBienesMueble;
	}

	public void setValorGarantiaBienesMueble(Double valorGarantiaBienesMueble) {
		this.valorGarantiaBienesMueble = valorGarantiaBienesMueble;
	}

	public Double getValorGarantiaFideicomisosParticipacion() {
		return valorGarantiaFideicomisosParticipacion;
	}

	public void setValorGarantiaFideicomisosParticipacion(Double valorGarantiaFideicomisosParticipacion) {
		this.valorGarantiaFideicomisosParticipacion = valorGarantiaFideicomisosParticipacion;
	}

	public Double getValorGarantiaFideicomisosIngresos() {
		return valorGarantiaFideicomisosIngresos;
	}

	public void setValorGarantiaFideicomisosIngresos(Double valorGarantiaFideicomisosIngresos) {
		this.valorGarantiaFideicomisosIngresos = valorGarantiaFideicomisosIngresos;
	}

	public Double getValorGarantiaOtras() {
		return valorGarantiaOtras;
	}

	public void setValorGarantiaOtras(Double valorGarantiaOtras) {
		this.valorGarantiaOtras = valorGarantiaOtras;
	}

	public Double getFlujoEstimadoDeuda() {
		return flujoEstimadoDeuda;
	}

	public void setFlujoEstimadoDeuda(Double flujoEstimadoDeuda) {
		this.flujoEstimadoDeuda = flujoEstimadoDeuda;
	}

	public Float getSeveridadPerdidaAjustadaDerechos() {
		return severidadPerdidaAjustadaDerechos;
	}

	public void setSeveridadPerdidaAjustadaDerechos(Float severidadPerdidaAjustadaDerechos) {
		this.severidadPerdidaAjustadaDerechos = severidadPerdidaAjustadaDerechos;
	}

	public Float getSeveridadPerdidaAjustadaInmuebles() {
		return severidadPerdidaAjustadaInmuebles;
	}

	public void setSeveridadPerdidaAjustadaInmuebles(Float severidadPerdidaAjustadaInmuebles) {
		this.severidadPerdidaAjustadaInmuebles = severidadPerdidaAjustadaInmuebles;
	}

	public Float getSeveridadPerdidaAjustadaMuebles() {
		return severidadPerdidaAjustadaMuebles;
	}

	public void setSeveridadPerdidaAjustadaMuebles(Float severidadPerdidaAjustadaMuebles) {
		this.severidadPerdidaAjustadaMuebles = severidadPerdidaAjustadaMuebles;
	}

	public Float getSeveridadPerdidaAjustadaFideicomisosPart() {
		return severidadPerdidaAjustadaFideicomisosPart;
	}

	public void setSeveridadPerdidaAjustadaFideicomisosPart(Float severidadPerdidaAjustadaFideicomisosPart) {
		this.severidadPerdidaAjustadaFideicomisosPart = severidadPerdidaAjustadaFideicomisosPart;
	}

	public Float getSeveridadPerdidaAjustadaFideicomisosIngr() {
		return severidadPerdidaAjustadaFideicomisosIngr;
	}

	public void setSeveridadPerdidaAjustadaFideicomisosIngr(Float severidadPerdidaAjustadaFideicomisosIngr) {
		this.severidadPerdidaAjustadaFideicomisosIngr = severidadPerdidaAjustadaFideicomisosIngr;
	}

	public Float getSeveridadPerdidaAjustadaOtras() {
		return severidadPerdidaAjustadaOtras;
	}

	public void setSeveridadPerdidaAjustadaOtras(Float severidadPerdidaAjustadaOtras) {
		this.severidadPerdidaAjustadaOtras = severidadPerdidaAjustadaOtras;
	}

	public Float getTotalSeveridadPerdidaGarantias() {
		return totalSeveridadPerdidaGarantias;
	}

	public void setTotalSeveridadPerdidaGarantias(Float totalSeveridadPerdidaGarantias) {
		this.totalSeveridadPerdidaGarantias = totalSeveridadPerdidaGarantias;
	}

	public Long getNumeroGarantiasRealesPersonales() {
		return numeroGarantiasRealesPersonales;
	}

	public void setNumeroGarantiasRealesPersonales(Long numeroGarantiasRealesPersonales) {
		this.numeroGarantiasRealesPersonales = numeroGarantiasRealesPersonales;
	}

	public Float getPorcentajeBrutoCubierto() {
		return porcentajeBrutoCubierto;
	}

	public void setPorcentajeBrutoCubierto(Float porcentajeBrutoCubierto) {
		this.porcentajeBrutoCubierto = porcentajeBrutoCubierto;
	}

	public String getNombreObligadoSolidario() {
		return nombreObligadoSolidario;
	}

	public void setNombreObligadoSolidario(String nombreObligadoSolidario) {
		this.nombreObligadoSolidario = nombreObligadoSolidario;
	}

	public Float getPorcentajeCubiertoObligadoSolidario() {
		return porcentajeCubiertoObligadoSolidario;
	}

	public void setPorcentajeCubiertoObligadoSolidario(Float porcentajeCubiertoObligadoSolidario) {
		this.porcentajeCubiertoObligadoSolidario = porcentajeCubiertoObligadoSolidario;
	}

	public Double getMontoCubiertoGarantiaPersonal() {
		return montoCubiertoGarantiaPersonal;
	}

	public void setMontoCubiertoGarantiaPersonal(Double montoCubiertoGarantiaPersonal) {
		this.montoCubiertoGarantiaPersonal = montoCubiertoGarantiaPersonal;
	}

	public Long getTipoObligadoSolidario() {
		return tipoObligadoSolidario;
	}

	public void setTipoObligadoSolidario(Long tipoObligadoSolidario) {
		this.tipoObligadoSolidario = tipoObligadoSolidario;
	}

	public String getRfcObligadoSolidario() {
		return rfcObligadoSolidario;
	}

	public void setRfcObligadoSolidario(String rfcObligadoSolidario) {
		this.rfcObligadoSolidario = rfcObligadoSolidario;
	}

	public Long getTipoGarante() {
		return tipoGarante;
	}

	public void setTipoGarante(Long tipoGarante) {
		this.tipoGarante = tipoGarante;
	}

	public Double getValuacionMercadoDerivado() {
		return valuacionMercadoDerivado;
	}

	public void setValuacionMercadoDerivado(Double valuacionMercadoDerivado) {
		this.valuacionMercadoDerivado = valuacionMercadoDerivado;
	}

	public Long getMonedaGarantiaPersonal() {
		return monedaGarantiaPersonal;
	}

	public void setMonedaGarantiaPersonal(Long monedaGarantiaPersonal) {
		this.monedaGarantiaPersonal = monedaGarantiaPersonal;
	}

	public String getNombreGaranteEsquemaCobertura() {
		return nombreGaranteEsquemaCobertura;
	}

	public void setNombreGaranteEsquemaCobertura(String nombreGaranteEsquemaCobertura) {
		this.nombreGaranteEsquemaCobertura = nombreGaranteEsquemaCobertura;
	}

	public String getNombreGarantePrimerasPerdidas() {
		return nombreGarantePrimerasPerdidas;
	}

	public void setNombreGarantePrimerasPerdidas(String nombreGarantePrimerasPerdidas) {
		this.nombreGarantePrimerasPerdidas = nombreGarantePrimerasPerdidas;
	}

	public Float getPorcentajeCubiertoEsquemasPaso() {
		return porcentajeCubiertoEsquemasPaso;
	}

	public void setPorcentajeCubiertoEsquemasPaso(Float porcentajeCubiertoEsquemasPaso) {
		this.porcentajeCubiertoEsquemasPaso = porcentajeCubiertoEsquemasPaso;
	}

	public Float getPorcentajeCubiertoEsquemasPrimeras() {
		return porcentajeCubiertoEsquemasPrimeras;
	}

	public void setPorcentajeCubiertoEsquemasPrimeras(Float porcentajeCubiertoEsquemasPrimeras) {
		this.porcentajeCubiertoEsquemasPrimeras = porcentajeCubiertoEsquemasPrimeras;
	}

	public Double getMontoCubiertoEsquemasPaso() {
		return montoCubiertoEsquemasPaso;
	}

	public void setMontoCubiertoEsquemasPaso(Double montoCubiertoEsquemasPaso) {
		this.montoCubiertoEsquemasPaso = montoCubiertoEsquemasPaso;
	}

	public Double getMontoCubiertoEsquemasPrimeras() {
		return montoCubiertoEsquemasPrimeras;
	}

	public void setMontoCubiertoEsquemasPrimeras(Double montoCubiertoEsquemasPrimeras) {
		this.montoCubiertoEsquemasPrimeras = montoCubiertoEsquemasPrimeras;
	}

	public String getIdentificacionPortafolioPaso() {
		return identificacionPortafolioPaso;
	}

	public void setIdentificacionPortafolioPaso(String identificacionPortafolioPaso) {
		this.identificacionPortafolioPaso = identificacionPortafolioPaso;
	}

	public String getIdentificacionPortafolioPrimeras() {
		return identificacionPortafolioPrimeras;
	}

	public void setIdentificacionPortafolioPrimeras(String identificacionPortafolioPrimeras) {
		this.identificacionPortafolioPrimeras = identificacionPortafolioPrimeras;
	}

	public Double getReservasDerivadas() {
		return reservasDerivadas;
	}

	public void setReservasDerivadas(Double reservasDerivadas) {
		this.reservasDerivadas = reservasDerivadas;
	}

	public Double getReservasGarante() {
		return reservasGarante;
	}

	public void setReservasGarante(Double reservasGarante) {
		this.reservasGarante = reservasGarante;
	}

	public Double getReservasAcreditado() {
		return reservasAcreditado;
	}

	public void setReservasAcreditado(Double reservasAcreditado) {
		this.reservasAcreditado = reservasAcreditado;
	}

	public Double getReservasAdicionales() {
		return reservasAdicionales;
	}

	public void setReservasAdicionales(Double reservasAdicionales) {
		this.reservasAdicionales = reservasAdicionales;
	}

	public Double getReservasDerivadasConstituidas() {
		return reservasDerivadasConstituidas;
	}

	public void setReservasDerivadasConstituidas(Double reservasDerivadasConstituidas) {
		this.reservasDerivadasConstituidas = reservasDerivadasConstituidas;
	}

	public Double getReservasAdicionalesConstituidas() {
		return reservasAdicionalesConstituidas;
	}

	public void setReservasAdicionalesConstituidas(Double reservasAdicionalesConstituidas) {
		this.reservasAdicionalesConstituidas = reservasAdicionalesConstituidas;
	}

	public Float getProbabilidadIncumplimientoTotal() {
		return probabilidadIncumplimientoTotal;
	}

	public void setProbabilidadIncumplimientoTotal(Float probabilidadIncumplimientoTotal) {
		this.probabilidadIncumplimientoTotal = probabilidadIncumplimientoTotal;
	}

	public Float getProbabilidadIncumplimientoGarante() {
		return probabilidadIncumplimientoGarante;
	}

	public void setProbabilidadIncumplimientoGarante(Float probabilidadIncumplimientoGarante) {
		this.probabilidadIncumplimientoGarante = probabilidadIncumplimientoGarante;
	}

	public Float getProbabilidadIncumplimientoAcreditado() {
		return probabilidadIncumplimientoAcreditado;
	}

	public void setProbabilidadIncumplimientoAcreditado(Float probabilidadIncumplimientoAcreditado) {
		this.probabilidadIncumplimientoAcreditado = probabilidadIncumplimientoAcreditado;
	}

	public Float getSeveridadPerdidaTotal() {
		return severidadPerdidaTotal;
	}

	public void setSeveridadPerdidaTotal(Float severidadPerdidaTotal) {
		this.severidadPerdidaTotal = severidadPerdidaTotal;
	}

	public Float getSeveridadPerdidaGarante() {
		return severidadPerdidaGarante;
	}

	public void setSeveridadPerdidaGarante(Float severidadPerdidaGarante) {
		this.severidadPerdidaGarante = severidadPerdidaGarante;
	}

	public Float getSeveridadPerdidaAcreditado() {
		return severidadPerdidaAcreditado;
	}

	public void setSeveridadPerdidaAcreditado(Float severidadPerdidaAcreditado) {
		this.severidadPerdidaAcreditado = severidadPerdidaAcreditado;
	}

	public Double getExposicionIncumplimientoTotal() {
		return exposicionIncumplimientoTotal;
	}

	public void setExposicionIncumplimientoTotal(Double exposicionIncumplimientoTotal) {
		this.exposicionIncumplimientoTotal = exposicionIncumplimientoTotal;
	}

	public Double getExposicionIncumplimientoGarante() {
		return exposicionIncumplimientoGarante;
	}

	public void setExposicionIncumplimientoGarante(Double exposicionIncumplimientoGarante) {
		this.exposicionIncumplimientoGarante = exposicionIncumplimientoGarante;
	}

	public Double getExposicionIncumplimientoAcreditado() {
		return exposicionIncumplimientoAcreditado;
	}

	public void setExposicionIncumplimientoAcreditado(Double exposicionIncumplimientoAcreditado) {
		this.exposicionIncumplimientoAcreditado = exposicionIncumplimientoAcreditado;
	}

	public Long getCreditoPorcentajeReservas() {
		return creditoPorcentajeReservas;
	}

	public void setCreditoPorcentajeReservas(Long creditoPorcentajeReservas) {
		this.creditoPorcentajeReservas = creditoPorcentajeReservas;
	}

	public Long getCreditoSustitucionProbabilidad() {
		return creditoSustitucionProbabilidad;
	}

	public void setCreditoSustitucionProbabilidad(Long creditoSustitucionProbabilidad) {
		this.creditoSustitucionProbabilidad = creditoSustitucionProbabilidad;
	}

	public Long getNumeroMesesTranscurridos() {
		return numeroMesesTranscurridos;
	}

	public void setNumeroMesesTranscurridos(Long numeroMesesTranscurridos) {
		this.numeroMesesTranscurridos = numeroMesesTranscurridos;
	}

	public String getGradoRiesgo() {
		return gradoRiesgo;
	}

	public void setGradoRiesgo(String gradoRiesgo) {
		this.gradoRiesgo = gradoRiesgo;
	}

	public Double getReservasMetodInt() {
		return reservasMetodInt;
	}

	public void setReservasMetodInt(Double reservasMetodInt) {
		this.reservasMetodInt = reservasMetodInt;
	}

	public Float getSeveridadPerdidaMetodInt() {
		return severidadPerdidaMetodInt;
	}

	public void setSeveridadPerdidaMetodInt(Float severidadPerdidaMetodInt) {
		this.severidadPerdidaMetodInt = severidadPerdidaMetodInt;
	}

	public Double getExposicionIncumplimientoMetodInt() {
		return exposicionIncumplimientoMetodInt;
	}

	public void setExposicionIncumplimientoMetodInt(Double exposicionIncumplimientoMetodInt) {
		this.exposicionIncumplimientoMetodInt = exposicionIncumplimientoMetodInt;
	}

	public Float getProbabilidadIncumplimientoMetodInt() {
		return probabilidadIncumplimientoMetodInt;
	}

	public void setProbabilidadIncumplimientoMetodInt(Float probabilidadIncumplimientoMetodInt) {
		this.probabilidadIncumplimientoMetodInt = probabilidadIncumplimientoMetodInt;
	}

	public Long getMitigante() {
		return mitigante;
	}

	public void setMitigante(Long mitigante) {
		this.mitigante = mitigante;
	}

	public Long getGrupoRiesgo() {
		return grupoRiesgo;
	}

	public void setGrupoRiesgo(Long grupoRiesgo) {
		this.grupoRiesgo = grupoRiesgo;
	}

	public Float getFactorConversion() {
		return factorConversion;
	}

	public void setFactorConversion(Float factorConversion) {
		this.factorConversion = factorConversion;
	}

	public Double getExposicionAjustada() {
		return exposicionAjustada;
	}

	public void setExposicionAjustada(Double exposicionAjustada) {
		this.exposicionAjustada = exposicionAjustada;
	}

	public Double getExposicionNeta() {
		return exposicionNeta;
	}

	public void setExposicionNeta(Double exposicionNeta) {
		this.exposicionNeta = exposicionNeta;
	}

	public Long getTablaAdeudo() {
		return tablaAdeudo;
	}

	public void setTablaAdeudo(Long tablaAdeudo) {
		this.tablaAdeudo = tablaAdeudo;
	}

	public Long getGradoRiesgoMetodo() {
		return gradoRiesgoMetodo;
	}

	public void setGradoRiesgoMetodo(Long gradoRiesgoMetodo) {
		this.gradoRiesgoMetodo = gradoRiesgoMetodo;
	}

	public Long getEscalaCalificacion() {
		return escalaCalificacion;
	}

	public void setEscalaCalificacion(Long escalaCalificacion) {
		this.escalaCalificacion = escalaCalificacion;
	}

	public String getAgenciaCalificadora() {
		return agenciaCalificadora;
	}

	public void setAgenciaCalificadora(String agenciaCalificadora) {
		this.agenciaCalificadora = agenciaCalificadora;
	}

	public Long getCalificacion() {
		return calificacion;
	}

	public void setCalificacion(Long calificacion) {
		this.calificacion = calificacion;
	}

	public Long getPonderadorRiesgo() {
		return ponderadorRiesgo;
	}

	public void setPonderadorRiesgo(Long ponderadorRiesgo) {
		this.ponderadorRiesgo = ponderadorRiesgo;
	}

	public Double getRequerimientoCapitalMetodEst() {
		return requerimientoCapitalMetodEst;
	}

	public void setRequerimientoCapitalMetodEst(Double requerimientoCapitalMetodEst) {
		this.requerimientoCapitalMetodEst = requerimientoCapitalMetodEst;
	}

	public Long getEnfoqueBasico() {
		return enfoqueBasico;
	}

	public void setEnfoqueBasico(Long enfoqueBasico) {
		this.enfoqueBasico = enfoqueBasico;
	}

	public Float getProbabilidadIncumplimiento() {
		return probabilidadIncumplimiento;
	}

	public void setProbabilidadIncumplimiento(Float probabilidadIncumplimiento) {
		this.probabilidadIncumplimiento = probabilidadIncumplimiento;
	}

	public Float getSeveridadPerdida() {
		return severidadPerdida;
	}

	public void setSeveridadPerdida(Float severidadPerdida) {
		this.severidadPerdida = severidadPerdida;
	}

	public Double getExposicionIncumplimiento() {
		return exposicionIncumplimiento;
	}

	public void setExposicionIncumplimiento(Double exposicionIncumplimiento) {
		this.exposicionIncumplimiento = exposicionIncumplimiento;
	}

	public Long getVencimiento() {
		return vencimiento;
	}

	public void setVencimiento(Long vencimiento) {
		this.vencimiento = vencimiento;
	}

	public Float getCorrelacion() {
		return correlacion;
	}

	public void setCorrelacion(Float correlacion) {
		this.correlacion = correlacion;
	}

	public Float getPonderadorRequerimiento() {
		return ponderadorRequerimiento;
	}

	public void setPonderadorRequerimiento(Float ponderadorRequerimiento) {
		this.ponderadorRequerimiento = ponderadorRequerimiento;
	}

	public Double getRequerimientoCapitalMetodInt() {
		return requerimientoCapitalMetodInt;
	}

	public void setRequerimientoCapitalMetodInt(Double requerimientoCapitalMetodInt) {
		this.requerimientoCapitalMetodInt = requerimientoCapitalMetodInt;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
