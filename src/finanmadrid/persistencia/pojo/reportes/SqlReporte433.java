package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/05/2024
 */
public class SqlReporte433 implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3457707312116626894L;

	private Integer numeroSecuencia;
	private Long 	reporte;
	
	private String 	idCreditoAsignado;	
	private String 	nombreAcreditado;
	private String 	rfcAcreditado;
	
	private String 	idCreditoAsignadoCnbv;
	private String 	numeroDisposicion;
	private Float 	saldoInsoluto;
	private Long 	clasificacionContable;
	private Long 	clasificacionCreditos;
	private Long	IndicadorDeuda;
	private String 	identificacionPortafolioPrimeras;
	private String 	identificacionPortafolioPaso; 
		
	private Long	diasAtraso;
	private Long	etapaDeterioro;
	private Long 	perdidaEsperadaCreditosEstr;
	private Double	reservasMetGenEstHor12;
	private Double	reservasGarMetGenEstHor12;
	private Double	reservasAcrMetGenEstHor12;
	private Double	reservasMetGenEstLifeTime;
	private Double	reservasTotalesMetGenEst;
	private Double	reservasMetGenEstConst;
	private Double	reservasMetGenEstDeconst;
	private Float 	probabilidadIncumplimientoTotal;
	private Float 	probabilidadIncumplimientoGarante;
	private Float 	probabilidadIncumplimientoAcreditado;	
	private Float 	severidadPerdidaTotal;
	private Float 	severidadPerdidaGarante;
	private Float 	severidadPerdidaAcreditado;
	private Double 	exposicionIncumplimientoTotal;
	private Float 	exposicionIncumplimientoGarante;
	private Double 	exposicionIncumplimientoAcreditado;
	private Float 	tasaDeInteres;
	private Float 	plazoOriginal;
	private Double 	plazoRemanente;
	private Long 	hipotesisPresuncion;
	private Long 	creditoPorcentajeReservas;
	private Long 	creditoSustitucionProbabilidad;
	private Long 	numeroMesesTranscurridos;
	private String 	gradoRiesgo; 	

	private Double 	reservasAdicionales; 
	private Double 	reservasAdicionalesConstituidas; 
	private Double	reservasAdicionalesDeconstituidas; 	
	private Long	segmentoMetIntBasNif;
	private Long	nombreSistemaCalMetIntBasNif;
	private Long	indicadorMetIntBasNif;
	private String	califRatingMetIntBasNif;
	private Long	etapaDeterMetIntBasNif;
	private Double	reservasMetIntBasNifH;
	private Float	reservasMetIntBasNifL;
	private Float	reservasTotalesMetIntBasNif;
	private Float	piMetIntBasNif;
	private Float	spMetIntBasNif;
	private Float	eiMetIntBasNif;
	private Float	factorDeConversion;
	private Float	tasaDctoMetIntBasNif;
	private Long	tasaInteresMetIntBasNif;
	private Float	tasaPrepagoMetIntBasNif;
	private Float	plazoCompletoMetIntBasNif;
	private Float	plazoOriginalMetIntBasNif;
	private Float	plazoRemanMetIntBasNif;
	private Long	hipotesisMetIntBasNif;
	
	private Long 	mitigante; 
	private Long 	grupoRiesgo; 
	private Float 	factorConversionRiesgo; 
	private Double 	exposicionAjustada; 
	private Double 	exposicionNeta;
	private Long 	tablaAdeudo;
	private Long 	gradoRiesgoMetodo;
	private Long 	escalaCalificacion;
	private String 	agenciaCalificadora;
	private Long 	calificacion;
	private Long 	ponderadorRiesgo;
	private Double 	requerimientoCapitalMetodEst;
	
	private Long	segmentoModInt;
	private Long	nombreSistemaCalModInt;
	private Long	enfoqueBasAva;
	private Long	indicadorModInt;
	private String	califRatingModInt;
	private Float	piModInt;
	private Float	spModInt;
	private Float	eiModInt;
	private Long	vencimiento;
	private Float	correlacion;
	private Long	ponderadorReqModInt;
	private Float	requerCapitalModInt;
	private Long	porcPisoModInt;

	
	public SqlReporte433() {
		super();
	}

	public SqlReporte433(Integer numeroSecuencia, Long reporte, String idCreditoAsignado, String nombreAcreditado,
			String rfcAcreditado, String idCreditoAsignadoCnbv, String numeroDisposicion, Float saldoInsoluto,
			Long clasificacionContable, Long clasificacionCreditos, Long indicadorDeuda,
			String identificacionPortafolioPrimeras, String identificacionPortafolioPaso, Long diasAtraso,
			Long etapaDeterioro, Long perdidaEsperadaCreditosEstr, Double reservasMetGenEstHor12,
			Double reservasGarMetGenEstHor12, Double reservasAcrMetGenEstHor12, Double reservasMetGenEstLifeTime,
			Double reservasTotalesMetGenEst, Double reservasMetGenEstConst, Double reservasMetGenEstDeconst,
			Float probabilidadIncumplimientoTotal, Float probabilidadIncumplimientoGarante,
			Float probabilidadIncumplimientoAcreditado, Float severidadPerdidaTotal, Float severidadPerdidaGarante,
			Float severidadPerdidaAcreditado, Double exposicionIncumplimientoTotal,
			Float exposicionIncumplimientoGarante, Double exposicionIncumplimientoAcreditado, Float tasaDeInteres,
			Float plazoOriginal, Double plazoRemanente, Long hipotesisPresuncion, Long creditoPorcentajeReservas,
			Long creditoSustitucionProbabilidad, Long numeroMesesTranscurridos, String gradoRiesgo,
			Double reservasAdicionales, Double reservasAdicionalesConstituidas,
			Double reservasAdicionalesDeconstituidas, Long segmentoMetIntBasNif, Long nombreSistemaCalMetIntBasNif,
			Long indicadorMetIntBasNif, String califRatingMetIntBasNif, Long etapaDeterMetIntBasNif,
			Double reservasMetIntBasNifH, Float reservasMetIntBasNifL, Float reservasTotalesMetIntBasNif,
			Float piMetIntBasNif, Float spMetIntBasNif, Float eiMetIntBasNif, Float factorDeConversion,
			Float tasaDctoMetIntBasNif, Long tasaInteresMetIntBasNif, Float tasaPrepagoMetIntBasNif,
			Float plazoCompletoMetIntBasNif, Float plazoOriginalMetIntBasNif, Float plazoRemanMetIntBasNif,
			Long hipotesisMetIntBasNif, Long mitigante, Long grupoRiesgo, Float factorConversionRiesgo,
			Double exposicionAjustada, Double exposicionNeta, Long tablaAdeudo, Long gradoRiesgoMetodo,
			Long escalaCalificacion, String agenciaCalificadora, Long calificacion, Long ponderadorRiesgo,
			Double requerimientoCapitalMetodEst, Long segmentoModInt, Long nombreSistemaCalModInt, Long enfoqueBasAva,
			Long indicadorModInt, String califRatingModInt, Float piModInt, Float spModInt, Float eiModInt,
			Long vencimiento, Float correlacion, Long ponderadorReqModInt, Float requerCapitalModInt,
			Long porcPisoModInt) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignado = idCreditoAsignado;
		this.nombreAcreditado = nombreAcreditado;
		this.rfcAcreditado = rfcAcreditado;
		this.idCreditoAsignadoCnbv = idCreditoAsignadoCnbv;
		this.numeroDisposicion = numeroDisposicion;
		this.saldoInsoluto = saldoInsoluto;
		this.clasificacionContable = clasificacionContable;
		this.clasificacionCreditos = clasificacionCreditos;
		IndicadorDeuda = indicadorDeuda;
		this.identificacionPortafolioPrimeras = identificacionPortafolioPrimeras;
		this.identificacionPortafolioPaso = identificacionPortafolioPaso;
		this.diasAtraso = diasAtraso;
		this.etapaDeterioro = etapaDeterioro;
		this.perdidaEsperadaCreditosEstr = perdidaEsperadaCreditosEstr;
		this.reservasMetGenEstHor12 = reservasMetGenEstHor12;
		this.reservasGarMetGenEstHor12 = reservasGarMetGenEstHor12;
		this.reservasAcrMetGenEstHor12 = reservasAcrMetGenEstHor12;
		this.reservasMetGenEstLifeTime = reservasMetGenEstLifeTime;
		this.reservasTotalesMetGenEst = reservasTotalesMetGenEst;
		this.reservasMetGenEstConst = reservasMetGenEstConst;
		this.reservasMetGenEstDeconst = reservasMetGenEstDeconst;
		this.probabilidadIncumplimientoTotal = probabilidadIncumplimientoTotal;
		this.probabilidadIncumplimientoGarante = probabilidadIncumplimientoGarante;
		this.probabilidadIncumplimientoAcreditado = probabilidadIncumplimientoAcreditado;
		this.severidadPerdidaTotal = severidadPerdidaTotal;
		this.severidadPerdidaGarante = severidadPerdidaGarante;
		this.severidadPerdidaAcreditado = severidadPerdidaAcreditado;
		this.exposicionIncumplimientoTotal = exposicionIncumplimientoTotal;
		this.exposicionIncumplimientoGarante = exposicionIncumplimientoGarante;
		this.exposicionIncumplimientoAcreditado = exposicionIncumplimientoAcreditado;
		this.tasaDeInteres = tasaDeInteres;
		this.plazoOriginal = plazoOriginal;
		this.plazoRemanente = plazoRemanente;
		this.hipotesisPresuncion = hipotesisPresuncion;
		this.creditoPorcentajeReservas = creditoPorcentajeReservas;
		this.creditoSustitucionProbabilidad = creditoSustitucionProbabilidad;
		this.numeroMesesTranscurridos = numeroMesesTranscurridos;
		this.gradoRiesgo = gradoRiesgo;
		this.reservasAdicionales = reservasAdicionales;
		this.reservasAdicionalesConstituidas = reservasAdicionalesConstituidas;
		this.reservasAdicionalesDeconstituidas = reservasAdicionalesDeconstituidas;
		this.segmentoMetIntBasNif = segmentoMetIntBasNif;
		this.nombreSistemaCalMetIntBasNif = nombreSistemaCalMetIntBasNif;
		this.indicadorMetIntBasNif = indicadorMetIntBasNif;
		this.califRatingMetIntBasNif = califRatingMetIntBasNif;
		this.etapaDeterMetIntBasNif = etapaDeterMetIntBasNif;
		this.reservasMetIntBasNifH = reservasMetIntBasNifH;
		this.reservasMetIntBasNifL = reservasMetIntBasNifL;
		this.reservasTotalesMetIntBasNif = reservasTotalesMetIntBasNif;
		this.piMetIntBasNif = piMetIntBasNif;
		this.spMetIntBasNif = spMetIntBasNif;
		this.eiMetIntBasNif = eiMetIntBasNif;
		this.factorDeConversion = factorDeConversion;
		this.tasaDctoMetIntBasNif = tasaDctoMetIntBasNif;
		this.tasaInteresMetIntBasNif = tasaInteresMetIntBasNif;
		this.tasaPrepagoMetIntBasNif = tasaPrepagoMetIntBasNif;
		this.plazoCompletoMetIntBasNif = plazoCompletoMetIntBasNif;
		this.plazoOriginalMetIntBasNif = plazoOriginalMetIntBasNif;
		this.plazoRemanMetIntBasNif = plazoRemanMetIntBasNif;
		this.hipotesisMetIntBasNif = hipotesisMetIntBasNif;
		this.mitigante = mitigante;
		this.grupoRiesgo = grupoRiesgo;
		this.factorConversionRiesgo = factorConversionRiesgo;
		this.exposicionAjustada = exposicionAjustada;
		this.exposicionNeta = exposicionNeta;
		this.tablaAdeudo = tablaAdeudo;
		this.gradoRiesgoMetodo = gradoRiesgoMetodo;
		this.escalaCalificacion = escalaCalificacion;
		this.agenciaCalificadora = agenciaCalificadora;
		this.calificacion = calificacion;
		this.ponderadorRiesgo = ponderadorRiesgo;
		this.requerimientoCapitalMetodEst = requerimientoCapitalMetodEst;
		this.segmentoModInt = segmentoModInt;
		this.nombreSistemaCalModInt = nombreSistemaCalModInt;
		this.enfoqueBasAva = enfoqueBasAva;
		this.indicadorModInt = indicadorModInt;
		this.califRatingModInt = califRatingModInt;
		this.piModInt = piModInt;
		this.spModInt = spModInt;
		this.eiModInt = eiModInt;
		this.vencimiento = vencimiento;
		this.correlacion = correlacion;
		this.ponderadorReqModInt = ponderadorReqModInt;
		this.requerCapitalModInt = requerCapitalModInt;
		this.porcPisoModInt = porcPisoModInt;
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

	public Float getSaldoInsoluto() {
		return saldoInsoluto;
	}

	public void setSaldoInsoluto(Float saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}

	public Long getClasificacionContable() {
		return clasificacionContable;
	}

	public void setClasificacionContable(Long clasificacionContable) {
		this.clasificacionContable = clasificacionContable;
	}

	public Long getClasificacionCreditos() {
		return clasificacionCreditos;
	}

	public void setClasificacionCreditos(Long clasificacionCreditos) {
		this.clasificacionCreditos = clasificacionCreditos;
	}

	public Long getIndicadorDeuda() {
		return IndicadorDeuda;
	}

	public void setIndicadorDeuda(Long indicadorDeuda) {
		IndicadorDeuda = indicadorDeuda;
	}

	public String getIdentificacionPortafolioPrimeras() {
		return identificacionPortafolioPrimeras;
	}

	public void setIdentificacionPortafolioPrimeras(String identificacionPortafolioPrimeras) {
		this.identificacionPortafolioPrimeras = identificacionPortafolioPrimeras;
	}

	public String getIdentificacionPortafolioPaso() {
		return identificacionPortafolioPaso;
	}

	public void setIdentificacionPortafolioPaso(String identificacionPortafolioPaso) {
		this.identificacionPortafolioPaso = identificacionPortafolioPaso;
	}

	public Long getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Long diasAtraso) {
		this.diasAtraso = diasAtraso;
	}

	public Long getEtapaDeterioro() {
		return etapaDeterioro;
	}

	public void setEtapaDeterioro(Long etapaDeterioro) {
		this.etapaDeterioro = etapaDeterioro;
	}

	public Long getPerdidaEsperadaCreditosEstr() {
		return perdidaEsperadaCreditosEstr;
	}

	public void setPerdidaEsperadaCreditosEstr(Long perdidaEsperadaCreditosEstr) {
		this.perdidaEsperadaCreditosEstr = perdidaEsperadaCreditosEstr;
	}

	public Double getReservasMetGenEstHor12() {
		return reservasMetGenEstHor12;
	}

	public void setReservasMetGenEstHor12(Double reservasMetGenEstHor12) {
		this.reservasMetGenEstHor12 = reservasMetGenEstHor12;
	}

	public Double getReservasGarMetGenEstHor12() {
		return reservasGarMetGenEstHor12;
	}

	public void setReservasGarMetGenEstHor12(Double reservasGarMetGenEstHor12) {
		this.reservasGarMetGenEstHor12 = reservasGarMetGenEstHor12;
	}

	public Double getReservasAcrMetGenEstHor12() {
		return reservasAcrMetGenEstHor12;
	}

	public void setReservasAcrMetGenEstHor12(Double reservasAcrMetGenEstHor12) {
		this.reservasAcrMetGenEstHor12 = reservasAcrMetGenEstHor12;
	}

	public Double getReservasMetGenEstLifeTime() {
		return reservasMetGenEstLifeTime;
	}

	public void setReservasMetGenEstLifeTime(Double reservasMetGenEstLifeTime) {
		this.reservasMetGenEstLifeTime = reservasMetGenEstLifeTime;
	}

	public Double getReservasTotalesMetGenEst() {
		return reservasTotalesMetGenEst;
	}

	public void setReservasTotalesMetGenEst(Double reservasTotalesMetGenEst) {
		this.reservasTotalesMetGenEst = reservasTotalesMetGenEst;
	}

	public Double getReservasMetGenEstConst() {
		return reservasMetGenEstConst;
	}

	public void setReservasMetGenEstConst(Double reservasMetGenEstConst) {
		this.reservasMetGenEstConst = reservasMetGenEstConst;
	}

	public Double getReservasMetGenEstDeconst() {
		return reservasMetGenEstDeconst;
	}

	public void setReservasMetGenEstDeconst(Double reservasMetGenEstDeconst) {
		this.reservasMetGenEstDeconst = reservasMetGenEstDeconst;
	}

	public void setExposicionIncumplimientoTotal(Double exposicionIncumplimientoTotal) {
		this.exposicionIncumplimientoTotal = exposicionIncumplimientoTotal;
	}

	public void setExposicionIncumplimientoAcreditado(Double exposicionIncumplimientoAcreditado) {
		this.exposicionIncumplimientoAcreditado = exposicionIncumplimientoAcreditado;
	}

	public void setReservasMetIntBasNifH(Double reservasMetIntBasNifH) {
		this.reservasMetIntBasNifH = reservasMetIntBasNifH;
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

	public Float getExposicionIncumplimientoGarante() {
		return exposicionIncumplimientoGarante;
	}

	public void setExposicionIncumplimientoGarante(Float exposicionIncumplimientoGarante) {
		this.exposicionIncumplimientoGarante = exposicionIncumplimientoGarante;
	}

	public Double getExposicionIncumplimientoAcreditado() {
		return exposicionIncumplimientoAcreditado;
	}

	public Float getTasaDeInteres() {
		return tasaDeInteres;
	}

	public void setTasaDeInteres(Float tasaDeInteres) {
		this.tasaDeInteres = tasaDeInteres;
	}

	public Float getPlazoOriginal() {
		return plazoOriginal;
	}

	public void setPlazoOriginal(Float plazoOriginal) {
		this.plazoOriginal = plazoOriginal;
	}

	public Double getPlazoRemanente() {
		return plazoRemanente;
	}

	public void setPlazoRemanente(Double plazoRemanente) {
		this.plazoRemanente = plazoRemanente;
	}

	public Long getHipotesisPresuncion() {
		return hipotesisPresuncion;
	}

	public void setHipotesisPresuncion(Long hipotesisPresuncion) {
		this.hipotesisPresuncion = hipotesisPresuncion;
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

	public Double getReservasAdicionales() {
		return reservasAdicionales;
	}

	public void setReservasAdicionales(Double reservasAdicionales) {
		this.reservasAdicionales = reservasAdicionales;
	}

	public Double getReservasAdicionalesConstituidas() {
		return reservasAdicionalesConstituidas;
	}

	public void setReservasAdicionalesConstituidas(Double reservasAdicionalesConstituidas) {
		this.reservasAdicionalesConstituidas = reservasAdicionalesConstituidas;
	}

	public Double getReservasAdicionalesDeconstituidas() {
		return reservasAdicionalesDeconstituidas;
	}

	public void setReservasAdicionalesDeconstituidas(Double reservasAdicionalesDeconstituidas) {
		this.reservasAdicionalesDeconstituidas = reservasAdicionalesDeconstituidas;
	}

	public Long getSegmentoMetIntBasNif() {
		return segmentoMetIntBasNif;
	}

	public void setSegmentoMetIntBasNif(Long segmentoMetIntBasNif) {
		this.segmentoMetIntBasNif = segmentoMetIntBasNif;
	}

	public Long getNombreSistemaCalMetIntBasNif() {
		return nombreSistemaCalMetIntBasNif;
	}

	public void setNombreSistemaCalMetIntBasNif(Long nombreSistemaCalMetIntBasNif) {
		this.nombreSistemaCalMetIntBasNif = nombreSistemaCalMetIntBasNif;
	}

	public Long getIndicadorMetIntBasNif() {
		return indicadorMetIntBasNif;
	}

	public void setIndicadorMetIntBasNif(Long indicadorMetIntBasNif) {
		this.indicadorMetIntBasNif = indicadorMetIntBasNif;
	}

	public String getCalifRatingMetIntBasNif() {
		return califRatingMetIntBasNif;
	}

	public void setCalifRatingMetIntBasNif(String califRatingMetIntBasNif) {
		this.califRatingMetIntBasNif = califRatingMetIntBasNif;
	}

	public Long getEtapaDeterMetIntBasNif() {
		return etapaDeterMetIntBasNif;
	}

	public void setEtapaDeterMetIntBasNif(Long etapaDeterMetIntBasNif) {
		this.etapaDeterMetIntBasNif = etapaDeterMetIntBasNif;
	}

	public Double getReservasMetIntBasNifH() {
		return reservasMetIntBasNifH;
	}

	public Float getReservasMetIntBasNifL() {
		return reservasMetIntBasNifL;
	}

	public void setReservasMetIntBasNifL(Float reservasMetIntBasNifL) {
		this.reservasMetIntBasNifL = reservasMetIntBasNifL;
	}

	public Float getReservasTotalesMetIntBasNif() {
		return reservasTotalesMetIntBasNif;
	}

	public void setReservasTotalesMetIntBasNif(Float reservasTotalesMetIntBasNif) {
		this.reservasTotalesMetIntBasNif = reservasTotalesMetIntBasNif;
	}

	public Float getPiMetIntBasNif() {
		return piMetIntBasNif;
	}

	public void setPiMetIntBasNif(Float piMetIntBasNif) {
		this.piMetIntBasNif = piMetIntBasNif;
	}

	public Float getSpMetIntBasNif() {
		return spMetIntBasNif;
	}

	public void setSpMetIntBasNif(Float spMetIntBasNif) {
		this.spMetIntBasNif = spMetIntBasNif;
	}

	public Float getEiMetIntBasNif() {
		return eiMetIntBasNif;
	}

	public void setEiMetIntBasNif(Float eiMetIntBasNif) {
		this.eiMetIntBasNif = eiMetIntBasNif;
	}

	public Float getFactorDeConversion() {
		return factorDeConversion;
	}

	public void setFactorDeConversion(Float factorDeConversion) {
		this.factorDeConversion = factorDeConversion;
	}

	public Float getTasaDctoMetIntBasNif() {
		return tasaDctoMetIntBasNif;
	}

	public void setTasaDctoMetIntBasNif(Float tasaDctoMetIntBasNif) {
		this.tasaDctoMetIntBasNif = tasaDctoMetIntBasNif;
	}

	public Long getTasaInteresMetIntBasNif() {
		return tasaInteresMetIntBasNif;
	}

	public void setTasaInteresMetIntBasNif(Long tasaInteresMetIntBasNif) {
		this.tasaInteresMetIntBasNif = tasaInteresMetIntBasNif;
	}

	public Float getTasaPrepagoMetIntBasNif() {
		return tasaPrepagoMetIntBasNif;
	}

	public void setTasaPrepagoMetIntBasNif(Float tasaPrepagoMetIntBasNif) {
		this.tasaPrepagoMetIntBasNif = tasaPrepagoMetIntBasNif;
	}

	public Float getPlazoCompletoMetIntBasNif() {
		return plazoCompletoMetIntBasNif;
	}

	public void setPlazoCompletoMetIntBasNif(Float plazoCompletoMetIntBasNif) {
		this.plazoCompletoMetIntBasNif = plazoCompletoMetIntBasNif;
	}

	public Float getPlazoOriginalMetIntBasNif() {
		return plazoOriginalMetIntBasNif;
	}

	public void setPlazoOriginalMetIntBasNif(Float plazoOriginalMetIntBasNif) {
		this.plazoOriginalMetIntBasNif = plazoOriginalMetIntBasNif;
	}

	public Float getPlazoRemanMetIntBasNif() {
		return plazoRemanMetIntBasNif;
	}

	public void setPlazoRemanMetIntBasNif(Float plazoRemanMetIntBasNif) {
		this.plazoRemanMetIntBasNif = plazoRemanMetIntBasNif;
	}

	public Long getHipotesisMetIntBasNif() {
		return hipotesisMetIntBasNif;
	}

	public void setHipotesisMetIntBasNif(Long hipotesisMetIntBasNif) {
		this.hipotesisMetIntBasNif = hipotesisMetIntBasNif;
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

	public Float getFactorConversionRiesgo() {
		return factorConversionRiesgo;
	}

	public void setFactorConversionRiesgo(Float factorConversionRiesgo) {
		this.factorConversionRiesgo = factorConversionRiesgo;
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

	public Long getSegmentoModInt() {
		return segmentoModInt;
	}

	public void setSegmentoModInt(Long segmentoModInt) {
		this.segmentoModInt = segmentoModInt;
	}

	public Long getNombreSistemaCalModInt() {
		return nombreSistemaCalModInt;
	}

	public void setNombreSistemaCalModInt(Long nombreSistemaCalModInt) {
		this.nombreSistemaCalModInt = nombreSistemaCalModInt;
	}

	public Long getEnfoqueBasAva() {
		return enfoqueBasAva;
	}

	public void setEnfoqueBasAva(Long enfoqueBasAva) {
		this.enfoqueBasAva = enfoqueBasAva;
	}

	public Long getIndicadorModInt() {
		return indicadorModInt;
	}

	public void setIndicadorModInt(Long indicadorModInt) {
		this.indicadorModInt = indicadorModInt;
	}

	public String getCalifRatingModInt() {
		return califRatingModInt;
	}

	public void setCalifRatingModInt(String califRatingModInt) {
		this.califRatingModInt = califRatingModInt;
	}

	public Float getPiModInt() {
		return piModInt;
	}

	public void setPiModInt(Float piModInt) {
		this.piModInt = piModInt;
	}

	public Float getSpModInt() {
		return spModInt;
	}

	public void setSpModInt(Float spModInt) {
		this.spModInt = spModInt;
	}

	public Float getEiModInt() {
		return eiModInt;
	}

	public void setEiModInt(Float eiModInt) {
		this.eiModInt = eiModInt;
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

	public Long getPonderadorReqModInt() {
		return ponderadorReqModInt;
	}

	public void setPonderadorReqModInt(Long ponderadorReqModInt) {
		this.ponderadorReqModInt = ponderadorReqModInt;
	}

	public Float getRequerCapitalModInt() {
		return requerCapitalModInt;
	}

	public void setRequerCapitalModInt(Float requerCapitalModInt) {
		this.requerCapitalModInt = requerCapitalModInt;
	}

	public Long getPorcPisoModInt() {
		return porcPisoModInt;
	}

	public void setPorcPisoModInt(Long porcPisoModInt) {
		this.porcPisoModInt = porcPisoModInt;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
