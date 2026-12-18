package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatfTfallidosSubEstatus implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Long idFallidosSubEstatus;
	private Operaciones operaciones;
	private FmatfTCatTiposCartera fmatfTCatTiposCartera;
	private CatStatusOperacion catStatusOperacion;
	private FmatfCatSubEstatus fmatfCatSubEstatusAnterior;
	private FmatfCatSubEstatus fmatfCatSubEstatus;
	private CatPeriodosContables catPeriodosContables;
	private CatProcesos catProcesos;
	private Date fecha;
	private Double sumaTotalInteres;
	private Double sumaTotalCapital;
	private Double montoReserva;

	private  Double capitalVigenteNoExigible;
	private  CatMinimo capitalVigenteNoExigibleIdMinimo;
	
	private  Double capitalVigenteExigible;
	private  CatMinimo capitalVigenteExigibleIdMinimo;

	private  Double capitalVencidoNoExigible;
	private  CatMinimo capitalVencidoNoExigibleIdMinimo;

	private  Double capitalVencidoExigible;
	private  CatMinimo capitalVencidoExigibleIdMinimo;

	private  Double interesVigenteNoExigible;
	private  CatMinimo interesVigenteNoExigibleIdMinimo;

	private  Double interesVigenteExigible;
	private  CatMinimo interesVigenteExigibleIdMinimo;

	private  Double interesVencidoNoExigible;
	private  CatMinimo interesVencidoNoExigibleIdMinimo;

	private  Double interesVencidoExigible;
	private  CatMinimo interesVencidoExigibleIdMinimo;

	private  Double ivaVigenteNoExigible;
	private  CatMinimo ivaVigenteNoExigibleIdMinimo;

	private  Double ivaVigenteExigible;
	private  CatMinimo ivaVigenteExigibleIdMinimo;

	private  Double ivaVencidoNoExigible;
	private  CatMinimo ivaVencidoNoExigibleIdMinimo;

	private  Double ivaVencidoExigible;
	private  CatMinimo ivaVencidoExigibleIdMinimo;

	private  Double comisionInteresDiferidoVigenteNoExigible;
	private  CatMinimo comisionInteresDiferidoVigenteNoExigibleIdMinimo;

	private  Double comisionInteresDiferidoVigenteExigible;
	private  CatMinimo comisionInteresDiferidoVigenteExigibleIdMinimo;

	private  Double comisionInteresDiferidoVencidoNoExigible;
	private  CatMinimo comisionInteresDiferidoVencidoNoExigibleIdMinimo;

	private  Double comisionInteresDiferidoVencidoExigible;
	private  CatMinimo comisionInteresDiferidoVencidoExigibleIdMinimo;

	private  Double comisionIvaDiferidoVigenteNoExigible;
	private  CatMinimo comisionIvaDiferidoVigenteNoExigibleIdMinimo;

	private  Double comisionIvaDiferidoVigenteExigible;
	private  CatMinimo comisionIvaDiferidoVigenteExigibleIdMinimo;

	private  Double comisionIvaDiferidoVencidoNoExigible;
	private  CatMinimo comisionIvaDiferidoVencidoNoExigibleIdMinimo;

	private  Double comisionIvaDiferidoVencidoExigible;
	private  CatMinimo comisionIvaDiferidoVencidoExigibleIdMinimo;

	private  Double eprcProvision;
	private  CatMinimo eprcProvisionIdMinimo;

	private  Double otrosGastosDeTrabajoNoDeducibles;
	private  CatMinimo otrosGastosDeTrabajoNoDeduciblesIdMinimo;
	
	private  Double comisionPorApertura;
	private  CatMinimo comisionPorAperturaIdMinimo;
	
	private  Double ivaPorApertura;
	private  CatMinimo ivaPorAperturaIdMinimo;
	
	private  Double acreedoresComisionPorApertura;
	private  CatMinimo acreedoresComisionPorAperturaIdMinimo;
	
	private  Double acreedoresIvaComisionPorApertura;
	private  CatMinimo acreedoresIvaComisionPorAperturaIdMinimo;

	private  Double pasoAcarteraDeCreditoConRiesgoDeCredito;
	private  CatMinimo pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
	
	private  Double pasoAeprcProvision;
	private  CatMinimo pasoAeprcProvisionIdMinimo;
	
	private  Double pasoBcarteraDeCreditoConRiesgoDeCredito;
	private  CatMinimo pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
	
	private  Double pasoBeprcProvision;
	private  CatMinimo pasoBeprcProvisionIdMinimo;
	
	private  Double totalComisionApertura;
	private  Double totalIvaComisionApertura;
	private  Double ivaIntereses;
	
	private  Double sumaCapitalInteresA;
	private  Double sumaCapitalInteresB;
	private  CatMinimo creditoIncobrableaIdMinimo;
	private  CatMinimo creditoIncobrablebIdMinimo;


	public FmatfTfallidosSubEstatus() {
		super();
	}
	
	
	public FmatfTfallidosSubEstatus(Long idFallidosSubEstatus,
			Operaciones operaciones, FmatfTCatTiposCartera fmatfTCatTiposCartera,
			CatStatusOperacion catStatusOperacion,
			FmatfCatSubEstatus fmatfCatSubEstatusAnterior,
			FmatfCatSubEstatus fmatfCatSubEstatus,
			CatPeriodosContables catPeriodosContables, CatProcesos catProcesos,
			Date fecha, Double capitalVigenteNoExigible,
			CatMinimo capitalVigenteNoExigibleIdMinimo,
			Double capitalVigenteExigible,
			CatMinimo capitalVigenteExigibleIdMinimo,
			Double capitalVencidoNoExigible,
			CatMinimo capitalVencidoNoExigibleIdMinimo,
			Double capitalVencidoExigible,
			CatMinimo capitalVencidoExigibleIdMinimo,
			Double interesVigenteNoExigible,
			CatMinimo interesVigenteNoExigibleIdMinimo,
			Double interesVigenteExigible,
			CatMinimo interesVigenteExigibleIdMinimo,
			Double interesVencidoNoExigible,
			CatMinimo interesVencidoNoExigibleIdMinimo,
			Double interesVencidoExigible,
			CatMinimo interesVencidoExigibleIdMinimo,
			Double ivaVigenteNoExigible,
			CatMinimo ivaVigenteNoExigibleIdMinimo, Double ivaVigenteExigible,
			CatMinimo ivaVigenteExigibleIdMinimo, Double ivaVencidoNoExigible,
			CatMinimo ivaVencidoNoExigibleIdMinimo, Double ivaVencidoExigible,
			CatMinimo ivaVencidoExigibleIdMinimo,
			Double comisionInteresDiferidoVigenteNoExigible,
			CatMinimo comisionInteresDiferidoVigenteNoExigibleIdMinimo,
			Double comisionInteresDiferidoVigenteExigible,
			CatMinimo comisionInteresDiferidoVigenteExigibleIdMinimo,
			Double comisionInteresDiferidoVencidoNoExigible,
			CatMinimo comisionInteresDiferidoVencidoNoExigibleIdMinimo,
			Double comisionInteresDiferidoVencidoExigible,
			CatMinimo comisionInteresDiferidoVencidoExigibleIdMinimo,
			Double comisionIvaDiferidoVigenteNoExigible,
			CatMinimo comisionIvaDiferidoVigenteNoExigibleIdMinimo,
			Double comisionIvaDiferidoVigenteExigible,
			CatMinimo comisionIvaDiferidoVigenteExigibleIdMinimo,
			Double comisionIvaDiferidoVencidoNoExigible,
			CatMinimo comisionIvaDiferidoVencidoNoExigibleIdMinimo,
			Double comisionIvaDiferidoVencidoExigible,
			CatMinimo comisionIvaDiferidoVencidoExigibleIdMinimo,
			Double eprcProvision, CatMinimo eprcProvisionIdMinimo,
			Double otrosGastosDeTrabajoNoDeducibles,
			CatMinimo otrosGastosDeTrabajoNoDeduciblesIdMinimo,
			Double comisionPorApertura, CatMinimo comisionPorAperturaIdMinimo,
			Double ivaPorApertura, CatMinimo ivaPorAperturaIdMinimo,
			Double acreedoresComisionPorApertura,
			CatMinimo acreedoresComisionPorAperturaIdMinimo,
			Double acreedoresIvaComisionPorApertura,
			CatMinimo acreedoresIvaComisionPorAperturaIdMinimo,
			Double pasoAcarteraDeCreditoConRiesgoDeCredito,
			CatMinimo pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo,
			Double pasoAeprcProvision, CatMinimo pasoAeprcProvisionIdMinimo,
			Double pasoBcarteraDeCreditoConRiesgoDeCredito,
			CatMinimo pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo,
			Double pasoBeprcProvision, CatMinimo pasoBeprcProvisionIdMinimo) {
		super();
		this.idFallidosSubEstatus = idFallidosSubEstatus;
		this.operaciones = operaciones;
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
		this.catStatusOperacion = catStatusOperacion;
		this.fmatfCatSubEstatusAnterior = fmatfCatSubEstatusAnterior;
		this.fmatfCatSubEstatus = fmatfCatSubEstatus;
		this.catPeriodosContables = catPeriodosContables;
		this.catProcesos = catProcesos;
		this.fecha = fecha;
		this.capitalVigenteNoExigible = capitalVigenteNoExigible;
		this.capitalVigenteNoExigibleIdMinimo = capitalVigenteNoExigibleIdMinimo;
		this.capitalVigenteExigible = capitalVigenteExigible;
		this.capitalVigenteExigibleIdMinimo = capitalVigenteExigibleIdMinimo;
		this.capitalVencidoNoExigible = capitalVencidoNoExigible;
		this.capitalVencidoNoExigibleIdMinimo = capitalVencidoNoExigibleIdMinimo;
		this.capitalVencidoExigible = capitalVencidoExigible;
		this.capitalVencidoExigibleIdMinimo = capitalVencidoExigibleIdMinimo;
		this.interesVigenteNoExigible = interesVigenteNoExigible;
		this.interesVigenteNoExigibleIdMinimo = interesVigenteNoExigibleIdMinimo;
		this.interesVigenteExigible = interesVigenteExigible;
		this.interesVigenteExigibleIdMinimo = interesVigenteExigibleIdMinimo;
		this.interesVencidoNoExigible = interesVencidoNoExigible;
		this.interesVencidoNoExigibleIdMinimo = interesVencidoNoExigibleIdMinimo;
		this.interesVencidoExigible = interesVencidoExigible;
		this.interesVencidoExigibleIdMinimo = interesVencidoExigibleIdMinimo;
		this.ivaVigenteNoExigible = ivaVigenteNoExigible;
		this.ivaVigenteNoExigibleIdMinimo = ivaVigenteNoExigibleIdMinimo;
		this.ivaVigenteExigible = ivaVigenteExigible;
		this.ivaVigenteExigibleIdMinimo = ivaVigenteExigibleIdMinimo;
		this.ivaVencidoNoExigible = ivaVencidoNoExigible;
		this.ivaVencidoNoExigibleIdMinimo = ivaVencidoNoExigibleIdMinimo;
		this.ivaVencidoExigible = ivaVencidoExigible;
		this.ivaVencidoExigibleIdMinimo = ivaVencidoExigibleIdMinimo;
		this.comisionInteresDiferidoVigenteNoExigible = comisionInteresDiferidoVigenteNoExigible;
		this.comisionInteresDiferidoVigenteNoExigibleIdMinimo = comisionInteresDiferidoVigenteNoExigibleIdMinimo;
		this.comisionInteresDiferidoVigenteExigible = comisionInteresDiferidoVigenteExigible;
		this.comisionInteresDiferidoVigenteExigibleIdMinimo = comisionInteresDiferidoVigenteExigibleIdMinimo;
		this.comisionInteresDiferidoVencidoNoExigible = comisionInteresDiferidoVencidoNoExigible;
		this.comisionInteresDiferidoVencidoNoExigibleIdMinimo = comisionInteresDiferidoVencidoNoExigibleIdMinimo;
		this.comisionInteresDiferidoVencidoExigible = comisionInteresDiferidoVencidoExigible;
		this.comisionInteresDiferidoVencidoExigibleIdMinimo = comisionInteresDiferidoVencidoExigibleIdMinimo;
		this.comisionIvaDiferidoVigenteNoExigible = comisionIvaDiferidoVigenteNoExigible;
		this.comisionIvaDiferidoVigenteNoExigibleIdMinimo = comisionIvaDiferidoVigenteNoExigibleIdMinimo;
		this.comisionIvaDiferidoVigenteExigible = comisionIvaDiferidoVigenteExigible;
		this.comisionIvaDiferidoVigenteExigibleIdMinimo = comisionIvaDiferidoVigenteExigibleIdMinimo;
		this.comisionIvaDiferidoVencidoNoExigible = comisionIvaDiferidoVencidoNoExigible;
		this.comisionIvaDiferidoVencidoNoExigibleIdMinimo = comisionIvaDiferidoVencidoNoExigibleIdMinimo;
		this.comisionIvaDiferidoVencidoExigible = comisionIvaDiferidoVencidoExigible;
		this.comisionIvaDiferidoVencidoExigibleIdMinimo = comisionIvaDiferidoVencidoExigibleIdMinimo;
		this.eprcProvision = eprcProvision;
		this.eprcProvisionIdMinimo = eprcProvisionIdMinimo;
		this.otrosGastosDeTrabajoNoDeducibles = otrosGastosDeTrabajoNoDeducibles;
		this.otrosGastosDeTrabajoNoDeduciblesIdMinimo = otrosGastosDeTrabajoNoDeduciblesIdMinimo;
		this.comisionPorApertura = comisionPorApertura;
		this.comisionPorAperturaIdMinimo = comisionPorAperturaIdMinimo;
		this.ivaPorApertura = ivaPorApertura;
		this.ivaPorAperturaIdMinimo = ivaPorAperturaIdMinimo;
		this.acreedoresComisionPorApertura = acreedoresComisionPorApertura;
		this.acreedoresComisionPorAperturaIdMinimo = acreedoresComisionPorAperturaIdMinimo;
		this.acreedoresIvaComisionPorApertura = acreedoresIvaComisionPorApertura;
		this.acreedoresIvaComisionPorAperturaIdMinimo = acreedoresIvaComisionPorAperturaIdMinimo;
		this.pasoAcarteraDeCreditoConRiesgoDeCredito = pasoAcarteraDeCreditoConRiesgoDeCredito;
		this.pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo = pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
		this.pasoAeprcProvision = pasoAeprcProvision;
		this.pasoAeprcProvisionIdMinimo = pasoAeprcProvisionIdMinimo;
		this.pasoBcarteraDeCreditoConRiesgoDeCredito = pasoBcarteraDeCreditoConRiesgoDeCredito;
		this.pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo = pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
		this.pasoBeprcProvision = pasoBeprcProvision;
		this.pasoBeprcProvisionIdMinimo = pasoBeprcProvisionIdMinimo;
	}


	

	public Double getSumaTotalInteres() {
		return sumaTotalInteres;
	}


	public void setSumaTotalInteres(Double sumaTotalInteres) {
		this.sumaTotalInteres = sumaTotalInteres;
	}


	public Double getSumaTotalCapital() {
		return sumaTotalCapital;
	}


	public void setSumaTotalCapital(Double sumaTotalCapital) {
		this.sumaTotalCapital = sumaTotalCapital;
	}


	public Double getMontoReserva() {
		return montoReserva;
	}


	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}


	public Long getIdFallidosSubEstatus() {
		return idFallidosSubEstatus;
	}


	public void setIdFallidosSubEstatus(Long idFallidosSubEstatus) {
		this.idFallidosSubEstatus = idFallidosSubEstatus;
	}


	public Operaciones getOperaciones() {
		return operaciones;
	}


	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public FmatfTCatTiposCartera getFmatfTCatTiposCartera() {
		return fmatfTCatTiposCartera;
	}


	public void setFmatfTCatTiposCartera(FmatfTCatTiposCartera fmatfTCatTiposCartera) {
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
	}


	public CatStatusOperacion getCatStatusOperacion() {
		return catStatusOperacion;
	}


	public void setCatStatusOperacion(CatStatusOperacion catStatusOperacion) {
		this.catStatusOperacion = catStatusOperacion;
	}


	public FmatfCatSubEstatus getFmatfCatSubEstatusAnterior() {
		return fmatfCatSubEstatusAnterior;
	}


	public void setFmatfCatSubEstatusAnterior(
			FmatfCatSubEstatus fmatfCatSubEstatusAnterior) {
		this.fmatfCatSubEstatusAnterior = fmatfCatSubEstatusAnterior;
	}


	public FmatfCatSubEstatus getFmatfCatSubEstatus() {
		return fmatfCatSubEstatus;
	}


	public void setFmatfCatSubEstatus(FmatfCatSubEstatus fmatfCatSubEstatus) {
		this.fmatfCatSubEstatus = fmatfCatSubEstatus;
	}


	public CatPeriodosContables getCatPeriodosContables() {
		return catPeriodosContables;
	}


	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}


	public CatProcesos getCatProcesos() {
		return catProcesos;
	}


	public void setCatProcesos(CatProcesos catProcesos) {
		this.catProcesos = catProcesos;
	}


	public Date getFecha() {
		return fecha;
	}


	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}


	public Double getCapitalVigenteNoExigible() {
		return capitalVigenteNoExigible;
	}


	public void setCapitalVigenteNoExigible(Double capitalVigenteNoExigible) {
		this.capitalVigenteNoExigible = capitalVigenteNoExigible;
	}


	public CatMinimo getCapitalVigenteNoExigibleIdMinimo() {
		return capitalVigenteNoExigibleIdMinimo;
	}


	public void setCapitalVigenteNoExigibleIdMinimo(
			CatMinimo capitalVigenteNoExigibleIdMinimo) {
		this.capitalVigenteNoExigibleIdMinimo = capitalVigenteNoExigibleIdMinimo;
	}


	public Double getCapitalVigenteExigible() {
		return capitalVigenteExigible;
	}


	public void setCapitalVigenteExigible(Double capitalVigenteExigible) {
		this.capitalVigenteExigible = capitalVigenteExigible;
	}


	public CatMinimo getCapitalVigenteExigibleIdMinimo() {
		return capitalVigenteExigibleIdMinimo;
	}


	public void setCapitalVigenteExigibleIdMinimo(
			CatMinimo capitalVigenteExigibleIdMinimo) {
		this.capitalVigenteExigibleIdMinimo = capitalVigenteExigibleIdMinimo;
	}


	public Double getCapitalVencidoNoExigible() {
		return capitalVencidoNoExigible;
	}


	public void setCapitalVencidoNoExigible(Double capitalVencidoNoExigible) {
		this.capitalVencidoNoExigible = capitalVencidoNoExigible;
	}


	public CatMinimo getCapitalVencidoNoExigibleIdMinimo() {
		return capitalVencidoNoExigibleIdMinimo;
	}


	public void setCapitalVencidoNoExigibleIdMinimo(
			CatMinimo capitalVencidoNoExigibleIdMinimo) {
		this.capitalVencidoNoExigibleIdMinimo = capitalVencidoNoExigibleIdMinimo;
	}


	public Double getCapitalVencidoExigible() {
		return capitalVencidoExigible;
	}


	public void setCapitalVencidoExigible(Double capitalVencidoExigible) {
		this.capitalVencidoExigible = capitalVencidoExigible;
	}


	public CatMinimo getCapitalVencidoExigibleIdMinimo() {
		return capitalVencidoExigibleIdMinimo;
	}


	public void setCapitalVencidoExigibleIdMinimo(
			CatMinimo capitalVencidoExigibleIdMinimo) {
		this.capitalVencidoExigibleIdMinimo = capitalVencidoExigibleIdMinimo;
	}


	public Double getInteresVigenteNoExigible() {
		return interesVigenteNoExigible;
	}


	public void setInteresVigenteNoExigible(Double interesVigenteNoExigible) {
		this.interesVigenteNoExigible = interesVigenteNoExigible;
	}


	public CatMinimo getInteresVigenteNoExigibleIdMinimo() {
		return interesVigenteNoExigibleIdMinimo;
	}


	public void setInteresVigenteNoExigibleIdMinimo(
			CatMinimo interesVigenteNoExigibleIdMinimo) {
		this.interesVigenteNoExigibleIdMinimo = interesVigenteNoExigibleIdMinimo;
	}


	public Double getInteresVigenteExigible() {
		return interesVigenteExigible;
	}


	public void setInteresVigenteExigible(Double interesVigenteExigible) {
		this.interesVigenteExigible = interesVigenteExigible;
	}


	public CatMinimo getInteresVigenteExigibleIdMinimo() {
		return interesVigenteExigibleIdMinimo;
	}


	public void setInteresVigenteExigibleIdMinimo(
			CatMinimo interesVigenteExigibleIdMinimo) {
		this.interesVigenteExigibleIdMinimo = interesVigenteExigibleIdMinimo;
	}


	public Double getInteresVencidoNoExigible() {
		return interesVencidoNoExigible;
	}


	public void setInteresVencidoNoExigible(Double interesVencidoNoExigible) {
		this.interesVencidoNoExigible = interesVencidoNoExigible;
	}


	public CatMinimo getInteresVencidoNoExigibleIdMinimo() {
		return interesVencidoNoExigibleIdMinimo;
	}


	public void setInteresVencidoNoExigibleIdMinimo(
			CatMinimo interesVencidoNoExigibleIdMinimo) {
		this.interesVencidoNoExigibleIdMinimo = interesVencidoNoExigibleIdMinimo;
	}


	public Double getInteresVencidoExigible() {
		return interesVencidoExigible;
	}


	public void setInteresVencidoExigible(Double interesVencidoExigible) {
		this.interesVencidoExigible = interesVencidoExigible;
	}


	public CatMinimo getInteresVencidoExigibleIdMinimo() {
		return interesVencidoExigibleIdMinimo;
	}


	public void setInteresVencidoExigibleIdMinimo(
			CatMinimo interesVencidoExigibleIdMinimo) {
		this.interesVencidoExigibleIdMinimo = interesVencidoExigibleIdMinimo;
	}


	public Double getIvaVigenteNoExigible() {
		return ivaVigenteNoExigible;
	}


	public void setIvaVigenteNoExigible(Double ivaVigenteNoExigible) {
		this.ivaVigenteNoExigible = ivaVigenteNoExigible;
	}


	public CatMinimo getIvaVigenteNoExigibleIdMinimo() {
		return ivaVigenteNoExigibleIdMinimo;
	}


	public void setIvaVigenteNoExigibleIdMinimo(
			CatMinimo ivaVigenteNoExigibleIdMinimo) {
		this.ivaVigenteNoExigibleIdMinimo = ivaVigenteNoExigibleIdMinimo;
	}


	public Double getIvaVigenteExigible() {
		return ivaVigenteExigible;
	}


	public void setIvaVigenteExigible(Double ivaVigenteExigible) {
		this.ivaVigenteExigible = ivaVigenteExigible;
	}


	public CatMinimo getIvaVigenteExigibleIdMinimo() {
		return ivaVigenteExigibleIdMinimo;
	}


	public void setIvaVigenteExigibleIdMinimo(CatMinimo ivaVigenteExigibleIdMinimo) {
		this.ivaVigenteExigibleIdMinimo = ivaVigenteExigibleIdMinimo;
	}


	public Double getIvaVencidoNoExigible() {
		return ivaVencidoNoExigible;
	}


	public void setIvaVencidoNoExigible(Double ivaVencidoNoExigible) {
		this.ivaVencidoNoExigible = ivaVencidoNoExigible;
	}


	public CatMinimo getIvaVencidoNoExigibleIdMinimo() {
		return ivaVencidoNoExigibleIdMinimo;
	}


	public void setIvaVencidoNoExigibleIdMinimo(
			CatMinimo ivaVencidoNoExigibleIdMinimo) {
		this.ivaVencidoNoExigibleIdMinimo = ivaVencidoNoExigibleIdMinimo;
	}


	public Double getIvaVencidoExigible() {
		return ivaVencidoExigible;
	}


	public void setIvaVencidoExigible(Double ivaVencidoExigible) {
		this.ivaVencidoExigible = ivaVencidoExigible;
	}


	public CatMinimo getIvaVencidoExigibleIdMinimo() {
		return ivaVencidoExigibleIdMinimo;
	}


	public void setIvaVencidoExigibleIdMinimo(CatMinimo ivaVencidoExigibleIdMinimo) {
		this.ivaVencidoExigibleIdMinimo = ivaVencidoExigibleIdMinimo;
	}


	public Double getComisionInteresDiferidoVigenteNoExigible() {
		return comisionInteresDiferidoVigenteNoExigible;
	}


	public void setComisionInteresDiferidoVigenteNoExigible(
			Double comisionInteresDiferidoVigenteNoExigible) {
		this.comisionInteresDiferidoVigenteNoExigible = comisionInteresDiferidoVigenteNoExigible;
	}


	public CatMinimo getComisionInteresDiferidoVigenteNoExigibleIdMinimo() {
		return comisionInteresDiferidoVigenteNoExigibleIdMinimo;
	}


	public void setComisionInteresDiferidoVigenteNoExigibleIdMinimo(
			CatMinimo comisionInteresDiferidoVigenteNoExigibleIdMinimo) {
		this.comisionInteresDiferidoVigenteNoExigibleIdMinimo = comisionInteresDiferidoVigenteNoExigibleIdMinimo;
	}


	public Double getComisionInteresDiferidoVigenteExigible() {
		return comisionInteresDiferidoVigenteExigible;
	}


	public void setComisionInteresDiferidoVigenteExigible(
			Double comisionInteresDiferidoVigenteExigible) {
		this.comisionInteresDiferidoVigenteExigible = comisionInteresDiferidoVigenteExigible;
	}


	public CatMinimo getComisionInteresDiferidoVigenteExigibleIdMinimo() {
		return comisionInteresDiferidoVigenteExigibleIdMinimo;
	}


	public void setComisionInteresDiferidoVigenteExigibleIdMinimo(
			CatMinimo comisionInteresDiferidoVigenteExigibleIdMinimo) {
		this.comisionInteresDiferidoVigenteExigibleIdMinimo = comisionInteresDiferidoVigenteExigibleIdMinimo;
	}


	public Double getComisionInteresDiferidoVencidoNoExigible() {
		return comisionInteresDiferidoVencidoNoExigible;
	}


	public void setComisionInteresDiferidoVencidoNoExigible(
			Double comisionInteresDiferidoVencidoNoExigible) {
		this.comisionInteresDiferidoVencidoNoExigible = comisionInteresDiferidoVencidoNoExigible;
	}


	public CatMinimo getComisionInteresDiferidoVencidoNoExigibleIdMinimo() {
		return comisionInteresDiferidoVencidoNoExigibleIdMinimo;
	}


	public void setComisionInteresDiferidoVencidoNoExigibleIdMinimo(
			CatMinimo comisionInteresDiferidoVencidoNoExigibleIdMinimo) {
		this.comisionInteresDiferidoVencidoNoExigibleIdMinimo = comisionInteresDiferidoVencidoNoExigibleIdMinimo;
	}


	public Double getComisionInteresDiferidoVencidoExigible() {
		return comisionInteresDiferidoVencidoExigible;
	}


	public void setComisionInteresDiferidoVencidoExigible(
			Double comisionInteresDiferidoVencidoExigible) {
		this.comisionInteresDiferidoVencidoExigible = comisionInteresDiferidoVencidoExigible;
	}


	public CatMinimo getComisionInteresDiferidoVencidoExigibleIdMinimo() {
		return comisionInteresDiferidoVencidoExigibleIdMinimo;
	}


	public void setComisionInteresDiferidoVencidoExigibleIdMinimo(
			CatMinimo comisionInteresDiferidoVencidoExigibleIdMinimo) {
		this.comisionInteresDiferidoVencidoExigibleIdMinimo = comisionInteresDiferidoVencidoExigibleIdMinimo;
	}


	public Double getComisionIvaDiferidoVigenteNoExigible() {
		return comisionIvaDiferidoVigenteNoExigible;
	}


	public void setComisionIvaDiferidoVigenteNoExigible(
			Double comisionIvaDiferidoVigenteNoExigible) {
		this.comisionIvaDiferidoVigenteNoExigible = comisionIvaDiferidoVigenteNoExigible;
	}


	public CatMinimo getComisionIvaDiferidoVigenteNoExigibleIdMinimo() {
		return comisionIvaDiferidoVigenteNoExigibleIdMinimo;
	}


	public void setComisionIvaDiferidoVigenteNoExigibleIdMinimo(
			CatMinimo comisionIvaDiferidoVigenteNoExigibleIdMinimo) {
		this.comisionIvaDiferidoVigenteNoExigibleIdMinimo = comisionIvaDiferidoVigenteNoExigibleIdMinimo;
	}


	public Double getComisionIvaDiferidoVigenteExigible() {
		return comisionIvaDiferidoVigenteExigible;
	}


	public void setComisionIvaDiferidoVigenteExigible(
			Double comisionIvaDiferidoVigenteExigible) {
		this.comisionIvaDiferidoVigenteExigible = comisionIvaDiferidoVigenteExigible;
	}


	public CatMinimo getComisionIvaDiferidoVigenteExigibleIdMinimo() {
		return comisionIvaDiferidoVigenteExigibleIdMinimo;
	}


	public void setComisionIvaDiferidoVigenteExigibleIdMinimo(
			CatMinimo comisionIvaDiferidoVigenteExigibleIdMinimo) {
		this.comisionIvaDiferidoVigenteExigibleIdMinimo = comisionIvaDiferidoVigenteExigibleIdMinimo;
	}


	public Double getComisionIvaDiferidoVencidoNoExigible() {
		return comisionIvaDiferidoVencidoNoExigible;
	}


	public void setComisionIvaDiferidoVencidoNoExigible(
			Double comisionIvaDiferidoVencidoNoExigible) {
		this.comisionIvaDiferidoVencidoNoExigible = comisionIvaDiferidoVencidoNoExigible;
	}


	public CatMinimo getComisionIvaDiferidoVencidoNoExigibleIdMinimo() {
		return comisionIvaDiferidoVencidoNoExigibleIdMinimo;
	}


	public void setComisionIvaDiferidoVencidoNoExigibleIdMinimo(
			CatMinimo comisionIvaDiferidoVencidoNoExigibleIdMinimo) {
		this.comisionIvaDiferidoVencidoNoExigibleIdMinimo = comisionIvaDiferidoVencidoNoExigibleIdMinimo;
	}


	public Double getComisionIvaDiferidoVencidoExigible() {
		return comisionIvaDiferidoVencidoExigible;
	}


	public void setComisionIvaDiferidoVencidoExigible(
			Double comisionIvaDiferidoVencidoExigible) {
		this.comisionIvaDiferidoVencidoExigible = comisionIvaDiferidoVencidoExigible;
	}


	public CatMinimo getComisionIvaDiferidoVencidoExigibleIdMinimo() {
		return comisionIvaDiferidoVencidoExigibleIdMinimo;
	}


	public void setComisionIvaDiferidoVencidoExigibleIdMinimo(
			CatMinimo comisionIvaDiferidoVencidoExigibleIdMinimo) {
		this.comisionIvaDiferidoVencidoExigibleIdMinimo = comisionIvaDiferidoVencidoExigibleIdMinimo;
	}


	public Double getEprcProvision() {
		return eprcProvision;
	}


	public void setEprcProvision(Double eprcProvision) {
		this.eprcProvision = eprcProvision;
	}


	public CatMinimo getEprcProvisionIdMinimo() {
		return eprcProvisionIdMinimo;
	}


	public void setEprcProvisionIdMinimo(CatMinimo eprcProvisionIdMinimo) {
		this.eprcProvisionIdMinimo = eprcProvisionIdMinimo;
	}


	public Double getOtrosGastosDeTrabajoNoDeducibles() {
		return otrosGastosDeTrabajoNoDeducibles;
	}


	public void setOtrosGastosDeTrabajoNoDeducibles(
			Double otrosGastosDeTrabajoNoDeducibles) {
		this.otrosGastosDeTrabajoNoDeducibles = otrosGastosDeTrabajoNoDeducibles;
	}


	public CatMinimo getOtrosGastosDeTrabajoNoDeduciblesIdMinimo() {
		return otrosGastosDeTrabajoNoDeduciblesIdMinimo;
	}


	public void setOtrosGastosDeTrabajoNoDeduciblesIdMinimo(
			CatMinimo otrosGastosDeTrabajoNoDeduciblesIdMinimo) {
		this.otrosGastosDeTrabajoNoDeduciblesIdMinimo = otrosGastosDeTrabajoNoDeduciblesIdMinimo;
	}


	public Double getComisionPorApertura() {
		return comisionPorApertura;
	}


	public void setComisionPorApertura(Double comisionPorApertura) {
		this.comisionPorApertura = comisionPorApertura;
	}


	public CatMinimo getComisionPorAperturaIdMinimo() {
		return comisionPorAperturaIdMinimo;
	}


	public void setComisionPorAperturaIdMinimo(CatMinimo comisionPorAperturaIdMinimo) {
		this.comisionPorAperturaIdMinimo = comisionPorAperturaIdMinimo;
	}


	public Double getIvaPorApertura() {
		return ivaPorApertura;
	}


	public void setIvaPorApertura(Double ivaPorApertura) {
		this.ivaPorApertura = ivaPorApertura;
	}


	public CatMinimo getIvaPorAperturaIdMinimo() {
		return ivaPorAperturaIdMinimo;
	}


	public void setIvaPorAperturaIdMinimo(CatMinimo ivaPorAperturaIdMinimo) {
		this.ivaPorAperturaIdMinimo = ivaPorAperturaIdMinimo;
	}


	public Double getAcreedoresComisionPorApertura() {
		return acreedoresComisionPorApertura;
	}


	public void setAcreedoresComisionPorApertura(
			Double acreedoresComisionPorApertura) {
		this.acreedoresComisionPorApertura = acreedoresComisionPorApertura;
	}


	public CatMinimo getAcreedoresComisionPorAperturaIdMinimo() {
		return acreedoresComisionPorAperturaIdMinimo;
	}


	public void setAcreedoresComisionPorAperturaIdMinimo(
			CatMinimo acreedoresComisionPorAperturaIdMinimo) {
		this.acreedoresComisionPorAperturaIdMinimo = acreedoresComisionPorAperturaIdMinimo;
	}


	public Double getAcreedoresIvaComisionPorApertura() {
		return acreedoresIvaComisionPorApertura;
	}


	public void setAcreedoresIvaComisionPorApertura(
			Double acreedoresIvaComisionPorApertura) {
		this.acreedoresIvaComisionPorApertura = acreedoresIvaComisionPorApertura;
	}


	public CatMinimo getAcreedoresIvaComisionPorAperturaIdMinimo() {
		return acreedoresIvaComisionPorAperturaIdMinimo;
	}


	public void setAcreedoresIvaComisionPorAperturaIdMinimo(
			CatMinimo acreedoresIvaComisionPorAperturaIdMinimo) {
		this.acreedoresIvaComisionPorAperturaIdMinimo = acreedoresIvaComisionPorAperturaIdMinimo;
	}


	public Double getPasoAcarteraDeCreditoConRiesgoDeCredito() {
		return pasoAcarteraDeCreditoConRiesgoDeCredito;
	}


	public void setPasoAcarteraDeCreditoConRiesgoDeCredito(
			Double pasoAcarteraDeCreditoConRiesgoDeCredito) {
		this.pasoAcarteraDeCreditoConRiesgoDeCredito = pasoAcarteraDeCreditoConRiesgoDeCredito;
	}


	public CatMinimo getPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo() {
		return pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
	}


	public void setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo(
			CatMinimo pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo) {
		this.pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo = pasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
	}


	public Double getPasoAeprcProvision() {
		return pasoAeprcProvision;
	}


	public void setPasoAeprcProvision(Double pasoAeprcProvision) {
		this.pasoAeprcProvision = pasoAeprcProvision;
	}


	public CatMinimo getPasoAeprcProvisionIdMinimo() {
		return pasoAeprcProvisionIdMinimo;
	}


	public void setPasoAeprcProvisionIdMinimo(CatMinimo pasoAeprcProvisionIdMinimo) {
		this.pasoAeprcProvisionIdMinimo = pasoAeprcProvisionIdMinimo;
	}


	public Double getPasoBcarteraDeCreditoConRiesgoDeCredito() {
		return pasoBcarteraDeCreditoConRiesgoDeCredito;
	}


	public void setPasoBcarteraDeCreditoConRiesgoDeCredito(
			Double pasoBcarteraDeCreditoConRiesgoDeCredito) {
		this.pasoBcarteraDeCreditoConRiesgoDeCredito = pasoBcarteraDeCreditoConRiesgoDeCredito;
	}


	public CatMinimo getPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo() {
		return pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
	}


	public void setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo(
			CatMinimo pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo) {
		this.pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo = pasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo;
	}


	public Double getPasoBeprcProvision() {
		return pasoBeprcProvision;
	}


	public void setPasoBeprcProvision(Double pasoBeprcProvision) {
		this.pasoBeprcProvision = pasoBeprcProvision;
	}


	public CatMinimo getPasoBeprcProvisionIdMinimo() {
		return pasoBeprcProvisionIdMinimo;
	}


	public void setPasoBeprcProvisionIdMinimo(CatMinimo pasoBeprcProvisionIdMinimo) {
		this.pasoBeprcProvisionIdMinimo = pasoBeprcProvisionIdMinimo;
	}


	public Double getTotalComisionApertura() {
		return totalComisionApertura;
	}


	public void setTotalComisionApertura(Double totalComisionApertura) {
		this.totalComisionApertura = totalComisionApertura;
	}


	public Double getTotalIvaComisionApertura() {
		return totalIvaComisionApertura;
	}


	public void setTotalIvaComisionApertura(Double totalIvaComisionApertura) {
		this.totalIvaComisionApertura = totalIvaComisionApertura;
	}


	public Double getIvaIntereses() {
		return ivaIntereses;
	}


	public void setIvaIntereses(Double ivaIntereses) {
		this.ivaIntereses = ivaIntereses;
	}


	public Double getSumaCapitalInteresA() {
		return sumaCapitalInteresA;
	}


	public void setSumaCapitalInteresA(Double sumaCapitalInteresA) {
		this.sumaCapitalInteresA = sumaCapitalInteresA;
	}


	public Double getSumaCapitalInteresB() {
		return sumaCapitalInteresB;
	}


	public void setSumaCapitalInteresB(Double sumaCapitalInteresB) {
		this.sumaCapitalInteresB = sumaCapitalInteresB;
	}


	public CatMinimo getCreditoIncobrableaIdMinimo() {
		return creditoIncobrableaIdMinimo;
	}


	public void setCreditoIncobrableaIdMinimo(CatMinimo creditoIncobrableaIdMinimo) {
		this.creditoIncobrableaIdMinimo = creditoIncobrableaIdMinimo;
	}


	public CatMinimo getCreditoIncobrablebIdMinimo() {
		return creditoIncobrablebIdMinimo;
	}


	public void setCreditoIncobrablebIdMinimo(CatMinimo creditoIncobrablebIdMinimo) {
		this.creditoIncobrablebIdMinimo = creditoIncobrablebIdMinimo;
	}
	
	
	
	
}