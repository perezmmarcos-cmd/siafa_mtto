package finanmadrid.persistencia.pojo.reportes;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

import org.hibernate.annotations.Immutable;

/**
 * FmatfTCarteraSldsOpCierre entity. @author MyEclipse Persistence Tools
 */

//@SuppressWarnings("serial")
@Entity
@Immutable
public class FmatfTReporteCobranzaDes implements java.io.Serializable {

	// Fields


	private static final long serialVersionUID = -5835100938708092459L;

	private FmatfTReporteCobranzaDesId id;
	
	private String descPropietario;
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
	@EmbeddedId	
	public FmatfTReporteCobranzaDesId getId() {
		return id;
	}
	public void setId(FmatfTReporteCobranzaDesId id) {
		this.id = id;
	}
	@Column(name="contrato")
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	@Column(name="NOMBRE_CLIENTE")
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	@Column(name="TIPO_CARTERA")
	public String getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	@Column(name="FECHA_FIRMA")
	public String getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	@Column(name="FECHA_ACTIVACION")
	public String getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	@Column(name="FECHA_INICIO")
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	@Column(name="FECHA_FIN")
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	@Column(name="PLAZO_ACTUAL")
	public Long getPlazoActual() {
		return plazoActual;
	}
	public void setPlazoActual(Long plazoActual) {
		this.plazoActual = plazoActual;
	}
	@Column(name="TASA_ANUAL")
	public Double getTasaAnual() {
		return tasaAnual;
	}
	public void setTasaAnual(Double tasaAnual) {
		this.tasaAnual = tasaAnual;
	}
	@Column(name="ETAPA_ANTERIOR")
	public String getEtapaAnterior() {
		return etapaAnterior;
	}
	public void setEtapaAnterior(String etapaAnterior) {
		this.etapaAnterior = etapaAnterior;
	}
	@Column(name="ETAPA_ACTUAL")
	public String getEtapaActual() {
		return etapaActual;
	}
	public void setEtapaActual(String etapaActual) {
		this.etapaActual = etapaActual;
	}
	@Column(name="SUB_EST_FALLIDO")
	public String getSubestatusFallido() {
		return subestatusFallido;
	}
	public void setSubestatusFallido(String subestatusFallido) {
		this.subestatusFallido = subestatusFallido;
	}
	@Column(name="ESTATUS")
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	@Column(name="COMISION_X_DEVENGAR")
	public Double getComisionPorDevengar() {
		return comisionPorDevengar;
	}
	public void setComisionPorDevengar(Double comisionPorDevengar) {
		this.comisionPorDevengar = comisionPorDevengar;
	}
	@Column(name="COMISION_POR_COBRAR")
	public Double getComisionPorCobrar() {
		return comisionPorCobrar;
	}
	public void setComisionPorCobrar(Double comisionPorCobrar) {
		this.comisionPorCobrar = comisionPorCobrar;
	}
	@Column(name="COMISION_INICIO_PERIODO")
	public Double getComisionInicioPeriodo() {
		return comisionInicioPeriodo;
	}
	public void setComisionInicioPeriodo(Double comisionInicioPeriodo) {
		this.comisionInicioPeriodo = comisionInicioPeriodo;
	}
	@Column(name="NVAS_DISPOSICIONES_COMISION")
	public Double getComisionNvaDisposicion() {
		return comisionNvaDisposicion;
	}
	public void setComisionNvaDisposicion(Double comisionNvaDisposicion) {
		this.comisionNvaDisposicion = comisionNvaDisposicion;
	}
	@Column(name="COBRO_COMISION_MES_SIN_IVA")
	public Double getCobroComisionMesSinIVA() {
		return cobroComisionMesSinIVA;
	}
	public void setCobroComisionMesSinIVA(Double cobroComisionMesSinIVA) {
		this.cobroComisionMesSinIVA = cobroComisionMesSinIVA;
	}
	@Column(name="SALDO_COMISION_X_COBRAR_CIERRE_FALLIDO")
	public Double getSaldoComisionXCobrarCierreFallido() {
		return saldoComisionXCobrarCierreFallido;
	}
	public void setSaldoComisionXCobrarCierreFallido(Double saldoComisionXCobrarCierreFallido) {
		this.saldoComisionXCobrarCierreFallido = saldoComisionXCobrarCierreFallido;
	}
	@Column(name="SALDO_COMISION_X_COBRAR_CIERRE")
	public Double getSaldoComisionXCobrarCierre() {
		return saldoComisionXCobrarCierre;
	}
	public void setSaldoComisionXCobrarCierre(Double saldoComisionXCobrarCierre) {
		this.saldoComisionXCobrarCierre = saldoComisionXCobrarCierre;
	}
	@Column(name="IVA_COMISION_X_DEVENGAR")
	public Double getIvaComisionPorDevengar() {
		return ivaComisionPorDevengar;
	}
	public void setIvaComisionPorDevengar(Double ivaComisionPorDevengar) {
		this.ivaComisionPorDevengar = ivaComisionPorDevengar;
	}
	@Column(name="IVA_COMISION_POR_COBRAR")
	public Double getIvaComisionPorCobrar() {
		return ivaComisionPorCobrar;
	}
	public void setIvaComisionPorCobrar(Double ivaComisionPorCobrar) {
		this.ivaComisionPorCobrar = ivaComisionPorCobrar;
	}
	@Column(name="IVA_COMISION_INICIO_PERIODO")
	public Double getIvaComisionInicioPeriodo() {
		return ivaComisionInicioPeriodo;
	}
	public void setIvaComisionInicioPeriodo(Double ivaComisionInicioPeriodo) {
		this.ivaComisionInicioPeriodo = ivaComisionInicioPeriodo;
	}
	@Column(name="IVA_COMISION_INICIO_PERIODO_NVA_DISP")
	public Double getIvaComisionInicioPeriodoNvaDisp() {
		return ivaComisionInicioPeriodoNvaDisp;
	}
	public void setIvaComisionInicioPeriodoNvaDisp(Double ivaComisionInicioPeriodoNvaDisp) {
		this.ivaComisionInicioPeriodoNvaDisp = ivaComisionInicioPeriodoNvaDisp;
	}
	@Column(name="COBRO_IVA_COMISION_MES")
	public Double getCobroIvaComisionMes() {
		return cobroIvaComisionMes;
	}
	public void setCobroIvaComisionMes(Double cobroIvaComisionMes) {
		this.cobroIvaComisionMes = cobroIvaComisionMes;
	}
	@Column(name="SALDO_IVA_COMISION_X_COBRAR_CIERRE_FALLIDO")
	public Double getSaldoIvaComisionXCobrarCierreFallido() {
		return saldoIvaComisionXCobrarCierreFallido;
	}
	public void setSaldoIvaComisionXCobrarCierreFallido(Double saldoIvaComisionXCobrarCierreFallido) {
		this.saldoIvaComisionXCobrarCierreFallido = saldoIvaComisionXCobrarCierreFallido;
	}
	@Column(name="SALDO_IVA_COMISION_X_COBRAR_CIERRE")
	public Double getSaldoIvaComisionXCobrarCierre() {
		return saldoIvaComisionXCobrarCierre;
	}
	public void setSaldoIvaComisionXCobrarCierre(Double saldoIvaComisionXCobrarCierre) {
		this.saldoIvaComisionXCobrarCierre = saldoIvaComisionXCobrarCierre;
	}
	@Column(name="COBRO_TOTAL_COMISION_MES_CON_IVA")
	public Double getCobroTotalComisionMesConIVA() {
		return cobroTotalComisionMesConIVA;
	}
	public void setCobroTotalComisionMesConIVA(Double cobroTotalComisionMesConIVA) {
		this.cobroTotalComisionMesConIVA = cobroTotalComisionMesConIVA;
	}
	@Column(name="COMISION_RESTRUCTURA")
	public Double getComisionRestructura() {
		return ComisionRestructura;
	}
	public void setComisionRestructura(Double comisionRestructura) {
		ComisionRestructura = comisionRestructura;
	}
	@Column(name="TOTAL_COMISION_FALLIDOS_CON_IVA")
	public Double getComisionFallidosConIVA() {
		return comisionFallidosConIVA;
	}
	public void setComisionFallidosConIVA(Double comisionFallidosConIVA) {
		this.comisionFallidosConIVA = comisionFallidosConIVA;
	}
	@Column(name="SALDO_TOTAL_COMISION_CIERRE_CON_IVA")
	public Double getSaldoComisionCierreConIVA() {
		return saldoComisionCierreConIVA;
	}
	public void setSaldoComisionCierreConIVA(Double saldoComisionCierreConIVA) {
		this.saldoComisionCierreConIVA = saldoComisionCierreConIVA;
	}
	@Column(name="SALDO_INICIAL_EPRC_MAS_COM")
	public Double getSaldoInicialEprcMasCom() {
		return SaldoInicialEprcMasCom;
	}
	public void setSaldoInicialEprcMasCom(Double saldoInicialEprcMasCom) {
		SaldoInicialEprcMasCom = saldoInicialEprcMasCom;
	}
	@Column(name="SALDO_CAPITAL_INICIO_PERIODO_REST")
	public Double getSaldoCapitalInicioPeriodoRest() {
		return SaldoCapitalInicioPeriodoRest;
	}
	public void setSaldoCapitalInicioPeriodoRest(Double saldoCapitalInicioPeriodoRest) {
		SaldoCapitalInicioPeriodoRest = saldoCapitalInicioPeriodoRest;
	}
	@Column(name="INCREMENTO_RENOV_SEG_VIDA")
	public Double getIncrementoRenovSegVida() {
		return IncrementoRenovSegVida;
	}
	public void setIncrementoRenovSegVida(Double incrementoRenovSegVida) {
		IncrementoRenovSegVida = incrementoRenovSegVida;
	}
	@Column(name="INCREMENTO_RENOV_SEG_AUTO")
	public Double getIncrementoRenovSegAuto() {
		return IncrementoRenovSegAuto;
	}
	public void setIncrementoRenovSegAuto(Double incrementoRenovSegAuto) {
		IncrementoRenovSegAuto = incrementoRenovSegAuto;
	}
	@Column(name="INCREMENTO_RENOV")
	public Double getIncrementoRenovacion() {
		return IncrementoRenovacion;
	}
	public void setIncrementoRenovacion(Double incrementoRenovacion) {
		IncrementoRenovacion = incrementoRenovacion;
	}
	@Column(name="NUEVAS_DISPOSICIONES")
	public Double getNuevasDisposiciones() {
		return NuevasDisposiciones;
	}
	public void setNuevasDisposiciones(Double nuevasDisposiciones) {
		NuevasDisposiciones = nuevasDisposiciones;
	}
	@Column(name="COBRO_TOTAL_CAPITAL_CON_COMISION")
	public Double getCobroTotalCapitalConCom() {
		return CobroTotalCapitalConCom;
	}
	public void setCobroTotalCapitalConCom(Double cobroTotalCapitalConCom) {
		CobroTotalCapitalConCom = cobroTotalCapitalConCom;
	}
	@Column(name="COBRO_CAPITAL_DEL_MES")
	public Double getCobroCapitalDelMes() {
		return cobroCapitalDelMes;
	}
	public void setCobroCapitalDelMes(Double cobroCapitalDelMes) {
		this.cobroCapitalDelMes = cobroCapitalDelMes;
	}
	@Column(name="CAPITAL_REESTRUCTURADO")
	public Double getCapitalRestructurado() {
		return capitalRestructurado;
	}
	public void setCapitalRestructurado(Double capitalRestructurado) {
		this.capitalRestructurado = capitalRestructurado;
	}
	@Column(name="CAPITAL_FALLIDOS_ANULADOS_SIN_COM")
	public Double getCapitalFallidosAnuladosSinCom() {
		return capitalFallidosAnuladosSinCom;
	}
	public void setCapitalFallidosAnuladosSinCom(Double capitalFallidosAnuladosSinCom) {
		this.capitalFallidosAnuladosSinCom = capitalFallidosAnuladosSinCom;
	}
	@Column(name="SALDO_CAPITAL_CIERRE_CALC_CON_COM")
	public Double getSaldoCapitalCierreCalcConCom() {
		return SaldoCapitalCierreCalcConCom;
	}
	public void setSaldoCapitalCierreCalcConCom(Double saldoCapitalCierreCalcConCom) {
		SaldoCapitalCierreCalcConCom = saldoCapitalCierreCalcConCom;
	}
	@Column(name="INTERES_EPRC_INI")
	public Double getInteresEprcIni() {
		return interesEprcIni;
	}
	public void setInteresEprcIni(Double interesEprcIni) {
		this.interesEprcIni = interesEprcIni;
	}
	@Column(name="IVA_INTERES_EPRC_INI_P")
	public Double getIvaInteresEprcIni() {
		return ivaInteresEprcIni;
	}
	public void setIvaInteresEprcIni(Double ivaInteresEprcIni) {
		this.ivaInteresEprcIni = ivaInteresEprcIni;
	}
	@Column(name="PROV_INTERES")
	public Double getProvInteres() {
		return provInteres;
	}
	public void setProvInteres(Double provInteres) {
		this.provInteres = provInteres;
	}
	@Column(name="IVA_PROV_INTERES_24030804")
	public Double getIvaProvInteres() {
		return ivaProvInteres;
	}
	public void setIvaProvInteres(Double ivaProvInteres) {
		this.ivaProvInteres = ivaProvInteres;
	}
	@Column(name="INTERES_COBRADO")
	public Double getInteresCobrado() {
		return interesCobrado;
	}
	public void setInteresCobrado(Double interesCobrado) {
		this.interesCobrado = interesCobrado;
	}
	@Column(name="IVA_INTERES_COBRADO")
	public Double getIvaInteresCobrado() {
		return ivaInteresCobrado;
	}
	public void setIvaInteresCobrado(Double ivaInteresCobrado) {
		this.ivaInteresCobrado = ivaInteresCobrado;
	}
	@Column(name="INTERES_FALLIDO")
	public Double getInteresFallido() {
		return interesFallido;
	}
	public void setInteresFallido(Double interesFallido) {
		this.interesFallido = interesFallido;
	}
	@Column(name="IVA_INTERES_FALLIDO_P")
	public Double getIvaInteresFallidoP() {
		return ivaInteresFallidoP;
	}
	public void setIvaInteresFallidoP(Double ivaInteresFallidoP) {
		this.ivaInteresFallidoP = ivaInteresFallidoP;
	}
	@Column(name="SALDO_INTERES_CALC")
	public Double getSaldoInteresCalc() {
		return saldoInteresCalc;
	}
	public void setSaldoInteresCalc(Double saldoInteresCalc) {
		this.saldoInteresCalc = saldoInteresCalc;
	}
	@Column(name="IVA_SALDO_INTERES_CALC_P")
	public Double getIvaSaldoInteresCalcP() {
		return ivaSaldoInteresCalcP;
	}
	public void setIvaSaldoInteresCalcP(Double ivaSaldoInteresCalcP) {
		this.ivaSaldoInteresCalcP = ivaSaldoInteresCalcP;
	}
	@Column(name="INTERESES_MORATORIOS")
	public Double getInteresMoratorio() {
		return interesMoratorio;
	}
	@Column(name="IVA_MORATORIO_INTERES")
	public void setInteresMoratorio(Double interesMoratorio) {
		this.interesMoratorio = interesMoratorio;
	}
	@Column(name="IVA_MORATORIO_INTERES")
	public Double getIvaMoratorioInteres() {
		return ivaMoratorioInteres;
	}
	public void setIvaMoratorioInteres(Double ivaMoratorioInteres) {
		this.ivaMoratorioInteres = ivaMoratorioInteres;
	}
	@Column(name="INTERESES_PENA_LIQ_ANTIC")
	public Double getInteresPenaLiqAntic() {
		return interesPenaLiqAntic;
	}
	public void setInteresPenaLiqAntic(Double interesPenaLiqAntic) {
		this.interesPenaLiqAntic = interesPenaLiqAntic;
	}
	@Column(name="INTERES_SALDO_FAVOR")
	public Double getInteresSaldoFavor() {
		return interesSaldoFavor;
	}
	public void setInteresSaldoFavor(Double interesSaldoFavor) {
		this.interesSaldoFavor = interesSaldoFavor;
	}
	@Column(name="RECUPERACION_FALLIDO")
	public Double getRecuperacionFallido() {
		return recuperacionFallido;
	}
	public void setRecuperacionFallido(Double recuperacionFallido) {
		this.recuperacionFallido = recuperacionFallido;
	}
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Column(name="ID_TIPO_CARTERA")
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}
	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}
	@Column(name="INCREMENTO_RENOV_FUNERARIO")
	public Double getIncrementoRenovFunerario() {
		return IncrementoRenovFunerario;
	}
	public void setIncrementoRenovFunerario(Double incrementoRenovFunerario) {
		IncrementoRenovFunerario = incrementoRenovFunerario;
	}
	@Column(name="propietario")
	public String getDescPropietario() {
		return descPropietario;
	}
	public void setDescPropietario(String descPropietario) {
		this.descPropietario = descPropietario;
	}
	@Override
	public String toString() {
		return 
				descPropietario + ","+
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
