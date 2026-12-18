package finanmadrid.persistencia.pojo.reportes;



/**
 * FmatfTCarteraSldsOpCierre entity. @author MyEclipse Persistence Tools
 */

//@SuppressWarnings("serial")
public class FmatfTReporteCobranza implements java.io.Serializable {

	// Fields

	private static final long serialVersionUID = 7457398218554156740L;

	private FmatfTReporteCobranzaId id;
	
	private String contrato ;
	private String nombreCliente ;
	private String tipoCartera ;
	private String fechaFirma ;
	private String fechaActivacion ;
	private String fechaInicio ;
	private String fechaFin ;
	private Long plazoActual ;
	private Double tasaAnual ;
	private String etapaAnterior ;
	private String etapaActual ;
	private String subestatusFallido ;
	private String estatus ;
	private Double comisionPorDevengar ;
	private Double comisionPorCobrar ;
	private Double comisionInicioPeriodo ;
	private Double comisionNvaDisposicion ;
	private Double cobroComisionMesSinIVA ;
	private Double saldoComisionXCobrarCierreFallido;
	private Double saldoComisionXCobrarCierre;
	private Double ivaComisionPorDevengar ;
	private Double ivaComisionPorCobrar ;
	private Double ivaComisionInicioPeriodo ;
	private Double ivaComisionInicioPeriodoNvaDisp ;
	private Double cobroIvaComisionMes ;
	private Double saldoIvaComisionXCobrarCierreFallido;
	private Double saldoIvaComisionXCobrarCierre;
	private Double cobroTotalComisionMesConIVA;
	private Double ComisionRestructura ;
	private Double comisionFallidosConIVA ;
	private Double saldoComisionCierreConIVA ;
	private Double SaldoInicialEprcMasCom ;
	private Double SaldoCapitalInicioPeriodoRest ;
	private Double IncrementoRenovSegVida ;
	private Double IncrementoRenovSegAuto ;
	private Double IncrementoRenovFunerario ;
	private Double IncrementoRenovacion ;
	private Double NuevasDisposiciones ;
	private Double CobroTotalCapitalConCom;
	private Double cobroCapitalDelMes ;
	private Double capitalRestructurado ;
	private Double capitalFallidosAnuladosSinCom ;
	private Double SaldoCapitalCierreCalcConCom ;
	private Double interesEprcIni ;
	private Double ivaInteresEprcIni ;
	private Double provInteres ;
	private Double ivaProvInteres ;
	private Double interesCobrado ;
	private Double ivaInteresCobrado ;
	private Double interesFallido ;
	private Double ivaInteresFallidoP ;
	private Double saldoInteresCalc ;
	private Double ivaSaldoInteresCalcP ;
	private Double interesMoratorio ;
	private Double ivaMoratorioInteres ;
	private Double interesPenaLiqAntic ;
	private Double interesSaldoFavor ;
	private Double recuperacionFallido ;
	private Long idTipoCartera ;
	
	public FmatfTReporteCobranzaId getId() {
		return id;
	}
	public void setId(FmatfTReporteCobranzaId id) {
		this.id = id;
	}
	
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public String getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public String getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public Long getPlazoActual() {
		return plazoActual;
	}
	public void setPlazoActual(Long plazoActual) {
		this.plazoActual = plazoActual;
	}
	
	public Double getTasaAnual() {
		return tasaAnual;
	}
	public void setTasaAnual(Double tasaAnual) {
		this.tasaAnual = tasaAnual;
	}
	public String getEtapaAnterior() {
		return etapaAnterior;
	}
	public void setEtapaAnterior(String etapaAnterior) {
		this.etapaAnterior = etapaAnterior;
	}
	public String getEtapaActual() {
		return etapaActual;
	}
	public void setEtapaActual(String etapaActual) {
		this.etapaActual = etapaActual;
	}
	public String getSubestatusFallido() {
		return subestatusFallido;
	}
	public void setSubestatusFallido(String subestatusFallido) {
		this.subestatusFallido = subestatusFallido;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Double getComisionPorDevengar() {
		return comisionPorDevengar;
	}
	public void setComisionPorDevengar(Double comisionPorDevengar) {
		this.comisionPorDevengar = comisionPorDevengar;
	}
	public Double getComisionPorCobrar() {
		return comisionPorCobrar;
	}
	public void setComisionPorCobrar(Double comisionPorCobrar) {
		this.comisionPorCobrar = comisionPorCobrar;
	}
	public Double getComisionInicioPeriodo() {
		return comisionInicioPeriodo;
	}
	public void setComisionInicioPeriodo(Double comisionInicioPeriodo) {
		this.comisionInicioPeriodo = comisionInicioPeriodo;
	}
	public Double getComisionNvaDisposicion() {
		return comisionNvaDisposicion;
	}
	public void setComisionNvaDisposicion(Double comisionNvaDisposicion) {
		this.comisionNvaDisposicion = comisionNvaDisposicion;
	}
	public Double getCobroComisionMesSinIVA() {
		return cobroComisionMesSinIVA;
	}
	public void setCobroComisionMesSinIVA(Double cobroComisionMesSinIVA) {
		this.cobroComisionMesSinIVA = cobroComisionMesSinIVA;
	}
	public Double getSaldoComisionXCobrarCierreFallido() {
		return saldoComisionXCobrarCierreFallido;
	}
	public void setSaldoComisionXCobrarCierreFallido(Double saldoComisionXCobrarCierreFallido) {
		this.saldoComisionXCobrarCierreFallido = saldoComisionXCobrarCierreFallido;
	}
	public Double getSaldoComisionXCobrarCierre() {
		return saldoComisionXCobrarCierre;
	}
	public void setSaldoComisionXCobrarCierre(Double saldoComisionXCobrarCierre) {
		this.saldoComisionXCobrarCierre = saldoComisionXCobrarCierre;
	}
	public Double getIvaComisionPorDevengar() {
		return ivaComisionPorDevengar;
	}
	public void setIvaComisionPorDevengar(Double ivaComisionPorDevengar) {
		this.ivaComisionPorDevengar = ivaComisionPorDevengar;
	}
	public Double getIvaComisionPorCobrar() {
		return ivaComisionPorCobrar;
	}
	public void setIvaComisionPorCobrar(Double ivaComisionPorCobrar) {
		this.ivaComisionPorCobrar = ivaComisionPorCobrar;
	}
	public Double getIvaComisionInicioPeriodo() {
		return ivaComisionInicioPeriodo;
	}
	public void setIvaComisionInicioPeriodo(Double ivaComisionInicioPeriodo) {
		this.ivaComisionInicioPeriodo = ivaComisionInicioPeriodo;
	}
	public Double getIvaComisionInicioPeriodoNvaDisp() {
		return ivaComisionInicioPeriodoNvaDisp;
	}
	public void setIvaComisionInicioPeriodoNvaDisp(Double ivaComisionInicioPeriodoNvaDisp) {
		this.ivaComisionInicioPeriodoNvaDisp = ivaComisionInicioPeriodoNvaDisp;
	}
	public Double getCobroIvaComisionMes() {
		return cobroIvaComisionMes;
	}
	public void setCobroIvaComisionMes(Double cobroIvaComisionMes) {
		this.cobroIvaComisionMes = cobroIvaComisionMes;
	}
	public Double getSaldoIvaComisionXCobrarCierreFallido() {
		return saldoIvaComisionXCobrarCierreFallido;
	}
	public void setSaldoIvaComisionXCobrarCierreFallido(Double saldoIvaComisionXCobrarCierreFallido) {
		this.saldoIvaComisionXCobrarCierreFallido = saldoIvaComisionXCobrarCierreFallido;
	}
	public Double getSaldoIvaComisionXCobrarCierre() {
		return saldoIvaComisionXCobrarCierre;
	}
	public void setSaldoIvaComisionXCobrarCierre(Double saldoIvaComisionXCobrarCierre) {
		this.saldoIvaComisionXCobrarCierre = saldoIvaComisionXCobrarCierre;
	}
	public Double getCobroTotalComisionMesConIVA() {
		return cobroTotalComisionMesConIVA;
	}
	public void setCobroTotalComisionMesConIVA(Double cobroTotalComisionMesConIVA) {
		this.cobroTotalComisionMesConIVA = cobroTotalComisionMesConIVA;
	}
	public Double getComisionRestructura() {
		return ComisionRestructura;
	}
	public void setComisionRestructura(Double comisionRestructura) {
		ComisionRestructura = comisionRestructura;
	}
	public Double getComisionFallidosConIVA() {
		return comisionFallidosConIVA;
	}
	public void setComisionFallidosConIVA(Double comisionFallidosConIVA) {
		this.comisionFallidosConIVA = comisionFallidosConIVA;
	}
	public Double getSaldoComisionCierreConIVA() {
		return saldoComisionCierreConIVA;
	}
	public void setSaldoComisionCierreConIVA(Double saldoComisionCierreConIVA) {
		this.saldoComisionCierreConIVA = saldoComisionCierreConIVA;
	}
	public Double getSaldoInicialEprcMasCom() {
		return SaldoInicialEprcMasCom;
	}
	public void setSaldoInicialEprcMasCom(Double saldoInicialEprcMasCom) {
		SaldoInicialEprcMasCom = saldoInicialEprcMasCom;
	}
	public Double getSaldoCapitalInicioPeriodoRest() {
		return SaldoCapitalInicioPeriodoRest;
	}
	public void setSaldoCapitalInicioPeriodoRest(Double saldoCapitalInicioPeriodoRest) {
		SaldoCapitalInicioPeriodoRest = saldoCapitalInicioPeriodoRest;
	}
	public Double getIncrementoRenovSegVida() {
		return IncrementoRenovSegVida;
	}
	public void setIncrementoRenovSegVida(Double incrementoRenovSegVida) {
		IncrementoRenovSegVida = incrementoRenovSegVida;
	}
	public Double getIncrementoRenovSegAuto() {
		return IncrementoRenovSegAuto;
	}
	public void setIncrementoRenovSegAuto(Double incrementoRenovSegAuto) {
		IncrementoRenovSegAuto = incrementoRenovSegAuto;
	}
	public Double getIncrementoRenovacion() {
		return IncrementoRenovacion;
	}
	public void setIncrementoRenovacion(Double incrementoRenovacion) {
		IncrementoRenovacion = incrementoRenovacion;
	}
	public Double getNuevasDisposiciones() {
		return NuevasDisposiciones;
	}
	public void setNuevasDisposiciones(Double nuevasDisposiciones) {
		NuevasDisposiciones = nuevasDisposiciones;
	}
	public Double getCobroTotalCapitalConCom() {
		return CobroTotalCapitalConCom;
	}
	public void setCobroTotalCapitalConCom(Double cobroTotalCapitalConCom) {
		CobroTotalCapitalConCom = cobroTotalCapitalConCom;
	}
	public Double getCobroCapitalDelMes() {
		return cobroCapitalDelMes;
	}
	public void setCobroCapitalDelMes(Double cobroCapitalDelMes) {
		this.cobroCapitalDelMes = cobroCapitalDelMes;
	}
	public Double getCapitalRestructurado() {
		return capitalRestructurado;
	}
	public void setCapitalRestructurado(Double capitalRestructurado) {
		this.capitalRestructurado = capitalRestructurado;
	}
	public Double getCapitalFallidosAnuladosSinCom() {
		return capitalFallidosAnuladosSinCom;
	}
	public void setCapitalFallidosAnuladosSinCom(Double capitalFallidosAnuladosSinCom) {
		this.capitalFallidosAnuladosSinCom = capitalFallidosAnuladosSinCom;
	}
	public Double getSaldoCapitalCierreCalcConCom() {
		return SaldoCapitalCierreCalcConCom;
	}
	public void setSaldoCapitalCierreCalcConCom(Double saldoCapitalCierreCalcConCom) {
		SaldoCapitalCierreCalcConCom = saldoCapitalCierreCalcConCom;
	}
	public Double getInteresEprcIni() {
		return interesEprcIni;
	}
	public void setInteresEprcIni(Double interesEprcIni) {
		this.interesEprcIni = interesEprcIni;
	}
	public Double getIvaInteresEprcIni() {
		return ivaInteresEprcIni;
	}
	public void setIvaInteresEprcIni(Double ivaInteresEprcIni) {
		this.ivaInteresEprcIni = ivaInteresEprcIni;
	}
	public Double getProvInteres() {
		return provInteres;
	}
	public void setProvInteres(Double provInteres) {
		this.provInteres = provInteres;
	}
	public Double getIvaProvInteres() {
		return ivaProvInteres;
	}
	public void setIvaProvInteres(Double ivaProvInteres) {
		this.ivaProvInteres = ivaProvInteres;
	}
	public Double getInteresCobrado() {
		return interesCobrado;
	}
	public void setInteresCobrado(Double interesCobrado) {
		this.interesCobrado = interesCobrado;
	}
	public Double getIvaInteresCobrado() {
		return ivaInteresCobrado;
	}
	public void setIvaInteresCobrado(Double ivaInteresCobrado) {
		this.ivaInteresCobrado = ivaInteresCobrado;
	}
	public Double getInteresFallido() {
		return interesFallido;
	}
	public void setInteresFallido(Double interesFallido) {
		this.interesFallido = interesFallido;
	}
	public Double getIvaInteresFallidoP() {
		return ivaInteresFallidoP;
	}
	public void setIvaInteresFallidoP(Double ivaInteresFallidoP) {
		this.ivaInteresFallidoP = ivaInteresFallidoP;
	}
	public Double getSaldoInteresCalc() {
		return saldoInteresCalc;
	}
	public void setSaldoInteresCalc(Double saldoInteresCalc) {
		this.saldoInteresCalc = saldoInteresCalc;
	}
	public Double getIvaSaldoInteresCalcP() {
		return ivaSaldoInteresCalcP;
	}
	public void setIvaSaldoInteresCalcP(Double ivaSaldoInteresCalcP) {
		this.ivaSaldoInteresCalcP = ivaSaldoInteresCalcP;
	}
	public Double getInteresMoratorio() {
		return interesMoratorio;
	}
	public void setInteresMoratorio(Double interesMoratorio) {
		this.interesMoratorio = interesMoratorio;
	}
	public Double getIvaMoratorioInteres() {
		return ivaMoratorioInteres;
	}
	public void setIvaMoratorioInteres(Double ivaMoratorioInteres) {
		this.ivaMoratorioInteres = ivaMoratorioInteres;
	}
	public Double getInteresPenaLiqAntic() {
		return interesPenaLiqAntic;
	}
	public void setInteresPenaLiqAntic(Double interesPenaLiqAntic) {
		this.interesPenaLiqAntic = interesPenaLiqAntic;
	}
	public Double getInteresSaldoFavor() {
		return interesSaldoFavor;
	}
	public void setInteresSaldoFavor(Double interesSaldoFavor) {
		this.interesSaldoFavor = interesSaldoFavor;
	}
	public Double getRecuperacionFallido() {
		return recuperacionFallido;
	}
	public void setRecuperacionFallido(Double recuperacionFallido) {
		this.recuperacionFallido = recuperacionFallido;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}
	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}
	
	public Double getIncrementoRenovFunerario() {
		return IncrementoRenovFunerario;
	}
	public void setIncrementoRenovFunerario(Double incrementoRenovFunerario) {
		IncrementoRenovFunerario = incrementoRenovFunerario;
	}
	
	
	@Override
	public String toString() {
		return 
				contrato + "," +
				 nombreCliente + ","+ 
				 tipoCartera + "," +
				 fechaFirma + "," +
				 fechaActivacion + ","+ 
				 fechaInicio + "," +
				 fechaFin + "," +
				 plazoActual + "," +
				 tasaAnual+ "," +
				 etapaAnterior + "," +
				 etapaActual + ","+ 
				 subestatusFallido + "," +
				 estatus + "," +
				 comisionPorDevengar+ "," +
				 comisionPorCobrar + "," +
				 comisionInicioPeriodo+ "," +
				 comisionNvaDisposicion + ","+
				 cobroComisionMesSinIVA + "," +
				 saldoComisionXCobrarCierreFallido+ "," +
				 saldoComisionXCobrarCierre + ","+ 
				 ivaComisionPorDevengar + "," +
				 ivaComisionPorCobrar+ "," +
				 ivaComisionInicioPeriodo + ","+ 
				 ivaComisionInicioPeriodoNvaDisp + "," +
				 cobroIvaComisionMes+ "," +
				 saldoIvaComisionXCobrarCierreFallido+ "," +
				 saldoIvaComisionXCobrarCierre + ","+ 
				 cobroTotalComisionMesConIVA + "," +
				 ComisionRestructura+ "," +
				 comisionFallidosConIVA + ","+ 
				 saldoComisionCierreConIVA + "," +
				 SaldoInicialEprcMasCom+ "," +
				 SaldoCapitalInicioPeriodoRest + ","+ 
				 IncrementoRenovSegVida + "," +
				 IncrementoRenovFunerario + "," +
				 IncrementoRenovSegAuto+ "," +
				 IncrementoRenovacion + "," +
				 NuevasDisposiciones+ "," +
				 CobroTotalCapitalConCom + "," +
				 cobroCapitalDelMes+ "," +
				 capitalRestructurado + ","+ 
				 capitalFallidosAnuladosSinCom + "," +
				 SaldoCapitalCierreCalcConCom+ "," +
				 interesEprcIni + "," +
				 ivaInteresEprcIni + ","+ 
				 provInteres + "," +
				 ivaProvInteres + "," +
				 interesCobrado+ "," +
				 ivaInteresCobrado + "," +
				 interesFallido+ "," +
				 ivaInteresFallidoP + "," +
				 saldoInteresCalc+ "," +
				 ivaSaldoInteresCalcP + "," +
				 interesMoratorio+ "," +
				 ivaMoratorioInteres + "," +
				 interesPenaLiqAntic+ "," +
				 interesSaldoFavor + "," +
				 recuperacionFallido ;
	}


	
}
