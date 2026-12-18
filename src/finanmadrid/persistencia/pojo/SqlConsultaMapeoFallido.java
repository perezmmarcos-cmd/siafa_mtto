package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.xml.xmlContabilidad.com.xml2cpp.config.LineType;



@SuppressWarnings("serial")
public class SqlConsultaMapeoFallido implements java.io.Serializable{

	private  Long   identificador;

	private  Double capital;
	private  String capitalClabe;

	private  Double interes;
	private  String interesClabe;

	private  Double iva;
	private  String ivaClabe;

	private  Double eprcProvision;
	private  String eprcProvisionClabe;

	private  Double otrosGastosDeTrabajoNoDeducibles;
	private  String otrosGastosDeTrabajoNoDeduciblesClabe;
	
	private  Double comisionPorApertura;
	private  String comisionPorAperturaClabe;
	
	private  Double ivaPorApertura;
	private  String ivaPorAperturaClabe;
	
	private  Double acreedoresComisionPorApertura;
	private  String acreedoresComisionPorAperturaClabe;
	
	private  Double acreedoresIvaComisionPorApertura;
	private  String acreedoresIvaComisionPorAperturaClabe;

	private  Double pasoAcarteraDeCreditoConRiesgoDeCredito;
	private  String pasoAcarteraDeCreditoConRiesgoDeCreditoClabe;
	
	private  Double pasoAeprcProvision;
	private  String pasoAeprcProvisionClabe;
	
//	private  Double pasoBcarteraDeCreditoConRiesgoDeCredito;
//	private  String pasoBcarteraDeCreditoConRiesgoDeCreditoClabe;
//	
//	private  Double pasoBeprcProvision;
//	private  String pasoBeprcProvisionClabe;

	private Long idSubEstatusAnterior;
	private Long idSubEstatusActual;
	
	private String referenciaUnica;
	private String numeroContrato;
	private Date fecha;
	private String periodo;
	
	private  Double sumaCapitalInteresA;
	private  String claveCiBancoCreditoIncobrableA;
	
	private  Double sumaCapitalInteresB;
	private  String claveCiBancoCreditoIncobrableB;
	
	
	public SqlConsultaMapeoFallido() {
		super();
	}
	
	
	public SqlConsultaMapeoFallido(Long identificador, Double capital,
			String capitalClabe, Double interes, String interesClabe,
			Double iva, String ivaClabe, Double eprcProvision,
			String eprcProvisionClabe, Double otrosGastosDeTrabajoNoDeducibles,
			String otrosGastosDeTrabajoNoDeduciblesClabe,
			Double comisionPorApertura, String comisionPorAperturaClabe,
			Double ivaPorApertura, String ivaPorAperturaClabe,
			Double acreedoresComisionPorApertura,
			String acreedoresComisionPorAperturaClabe,
			Double acreedoresIvaComisionPorApertura,
			String acreedoresIvaComisionPorAperturaClabe,
			Double pasoAcarteraDeCreditoConRiesgoDeCredito,
			String pasoAcarteraDeCreditoConRiesgoDeCreditoClabe,
			Double pasoAeprcProvision, String pasoAeprcProvisionClabe
//			Double pasoBcarteraDeCreditoConRiesgoDeCredito,
//			String pasoBcarteraDeCreditoConRiesgoDeCreditoClabe,
//			Double pasoBeprcProvision, String pasoBeprcProvisionClabe
			
			) {
		super();
		this.identificador = identificador;
		this.capital = capital;
		this.capitalClabe = capitalClabe;
		this.interes = interes;
		this.interesClabe = interesClabe;
		this.iva = iva;
		this.ivaClabe = ivaClabe;
		this.eprcProvision = eprcProvision;
		this.eprcProvisionClabe = eprcProvisionClabe;
		this.otrosGastosDeTrabajoNoDeducibles = otrosGastosDeTrabajoNoDeducibles;
		this.otrosGastosDeTrabajoNoDeduciblesClabe = otrosGastosDeTrabajoNoDeduciblesClabe;
		this.comisionPorApertura = comisionPorApertura;
		this.comisionPorAperturaClabe = comisionPorAperturaClabe;
		this.ivaPorApertura = ivaPorApertura;
		this.ivaPorAperturaClabe = ivaPorAperturaClabe;
		this.acreedoresComisionPorApertura = acreedoresComisionPorApertura;
		this.acreedoresComisionPorAperturaClabe = acreedoresComisionPorAperturaClabe;
		this.acreedoresIvaComisionPorApertura = acreedoresIvaComisionPorApertura;
		this.acreedoresIvaComisionPorAperturaClabe = acreedoresIvaComisionPorAperturaClabe;
		this.pasoAcarteraDeCreditoConRiesgoDeCredito = pasoAcarteraDeCreditoConRiesgoDeCredito;
		this.pasoAcarteraDeCreditoConRiesgoDeCreditoClabe = pasoAcarteraDeCreditoConRiesgoDeCreditoClabe;
		this.pasoAeprcProvision = pasoAeprcProvision;
		this.pasoAeprcProvisionClabe = pasoAeprcProvisionClabe;
//		this.pasoBcarteraDeCreditoConRiesgoDeCredito = pasoBcarteraDeCreditoConRiesgoDeCredito;
//		this.pasoBcarteraDeCreditoConRiesgoDeCreditoClabe = pasoBcarteraDeCreditoConRiesgoDeCreditoClabe;
//		this.pasoBeprcProvision = pasoBeprcProvision;
//		this.pasoBeprcProvisionClabe = pasoBeprcProvisionClabe;
	}




	public Long getIdentificador() {
		return identificador;
	}



	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}



	public Double getCapital() {
		return capital;
	}


	public void setCapital(Double capital) {
		this.capital = capital;
	}


	public String getCapitalClabe() {
		return capitalClabe;
	}


	public void setCapitalClabe(String capitalClabe) {
		this.capitalClabe = capitalClabe;
	}


	public Double getInteres() {
		return interes;
	}


	public void setInteres(Double interes) {
		this.interes = interes;
	}


	public String getInteresClabe() {
		return interesClabe;
	}


	public void setInteresClabe(String interesClabe) {
		this.interesClabe = interesClabe;
	}


	public Double getIva() {
		return iva;
	}


	public void setIva(Double iva) {
		this.iva = iva;
	}


	public String getIvaClabe() {
		return ivaClabe;
	}


	public void setIvaClabe(String ivaClabe) {
		this.ivaClabe = ivaClabe;
	}


	public Double getEprcProvision() {
		return eprcProvision;
	}


	public void setEprcProvision(Double eprcProvision) {
		this.eprcProvision = eprcProvision;
	}


	public String getEprcProvisionClabe() {
		return eprcProvisionClabe;
	}


	public void setEprcProvisionClabe(String eprcProvisionClabe) {
		this.eprcProvisionClabe = eprcProvisionClabe;
	}


	public Double getOtrosGastosDeTrabajoNoDeducibles() {
		return otrosGastosDeTrabajoNoDeducibles;
	}


	public void setOtrosGastosDeTrabajoNoDeducibles(
			Double otrosGastosDeTrabajoNoDeducibles) {
		this.otrosGastosDeTrabajoNoDeducibles = otrosGastosDeTrabajoNoDeducibles;
	}


	public String getOtrosGastosDeTrabajoNoDeduciblesClabe() {
		return otrosGastosDeTrabajoNoDeduciblesClabe;
	}


	public void setOtrosGastosDeTrabajoNoDeduciblesClabe(
			String otrosGastosDeTrabajoNoDeduciblesClabe) {
		this.otrosGastosDeTrabajoNoDeduciblesClabe = otrosGastosDeTrabajoNoDeduciblesClabe;
	}


	public Double getComisionPorApertura() {
		return comisionPorApertura;
	}


	public void setComisionPorApertura(Double comisionPorApertura) {
		this.comisionPorApertura = comisionPorApertura;
	}


	public String getComisionPorAperturaClabe() {
		return comisionPorAperturaClabe;
	}


	public void setComisionPorAperturaClabe(String comisionPorAperturaClabe) {
		this.comisionPorAperturaClabe = comisionPorAperturaClabe;
	}


	public Double getIvaPorApertura() {
		return ivaPorApertura;
	}


	public void setIvaPorApertura(Double ivaPorApertura) {
		this.ivaPorApertura = ivaPorApertura;
	}


	public String getIvaPorAperturaClabe() {
		return ivaPorAperturaClabe;
	}


	public void setIvaPorAperturaClabe(String ivaPorAperturaClabe) {
		this.ivaPorAperturaClabe = ivaPorAperturaClabe;
	}


	public Double getAcreedoresComisionPorApertura() {
		return acreedoresComisionPorApertura;
	}


	public void setAcreedoresComisionPorApertura(
			Double acreedoresComisionPorApertura) {
		this.acreedoresComisionPorApertura = acreedoresComisionPorApertura;
	}


	public String getAcreedoresComisionPorAperturaClabe() {
		return acreedoresComisionPorAperturaClabe;
	}


	public void setAcreedoresComisionPorAperturaClabe(
			String acreedoresComisionPorAperturaClabe) {
		this.acreedoresComisionPorAperturaClabe = acreedoresComisionPorAperturaClabe;
	}


	public Double getAcreedoresIvaComisionPorApertura() {
		return acreedoresIvaComisionPorApertura;
	}


	public void setAcreedoresIvaComisionPorApertura(
			Double acreedoresIvaComisionPorApertura) {
		this.acreedoresIvaComisionPorApertura = acreedoresIvaComisionPorApertura;
	}


	public String getAcreedoresIvaComisionPorAperturaClabe() {
		return acreedoresIvaComisionPorAperturaClabe;
	}


	public void setAcreedoresIvaComisionPorAperturaClabe(
			String acreedoresIvaComisionPorAperturaClabe) {
		this.acreedoresIvaComisionPorAperturaClabe = acreedoresIvaComisionPorAperturaClabe;
	}


	public Double getPasoAcarteraDeCreditoConRiesgoDeCredito() {
		return pasoAcarteraDeCreditoConRiesgoDeCredito;
	}


	public void setPasoAcarteraDeCreditoConRiesgoDeCredito(
			Double pasoAcarteraDeCreditoConRiesgoDeCredito) {
		this.pasoAcarteraDeCreditoConRiesgoDeCredito = pasoAcarteraDeCreditoConRiesgoDeCredito;
	}


	public String getPasoAcarteraDeCreditoConRiesgoDeCreditoClabe() {
		return pasoAcarteraDeCreditoConRiesgoDeCreditoClabe;
	}


	public void setPasoAcarteraDeCreditoConRiesgoDeCreditoClabe(
			String pasoAcarteraDeCreditoConRiesgoDeCreditoClabe) {
		this.pasoAcarteraDeCreditoConRiesgoDeCreditoClabe = pasoAcarteraDeCreditoConRiesgoDeCreditoClabe;
	}


	public Double getPasoAeprcProvision() {
		return pasoAeprcProvision;
	}


	public void setPasoAeprcProvision(Double pasoAeprcProvision) {
		this.pasoAeprcProvision = pasoAeprcProvision;
	}

	
	
	public String getPasoAeprcProvisionClabe() {
		return pasoAeprcProvisionClabe;
	}


	public void setPasoAeprcProvisionClabe(String pasoAeprcProvisionClabe) {
		this.pasoAeprcProvisionClabe = pasoAeprcProvisionClabe;
	}


//	public Double getPasoBcarteraDeCreditoConRiesgoDeCredito() {
//		return pasoBcarteraDeCreditoConRiesgoDeCredito;
//	}
//
//
//	public void setPasoBcarteraDeCreditoConRiesgoDeCredito(
//			Double pasoBcarteraDeCreditoConRiesgoDeCredito) {
//		this.pasoBcarteraDeCreditoConRiesgoDeCredito = pasoBcarteraDeCreditoConRiesgoDeCredito;
//	}
//
//
//	public String getPasoBcarteraDeCreditoConRiesgoDeCreditoClabe() {
//		return pasoBcarteraDeCreditoConRiesgoDeCreditoClabe;
//	}
//
//
//	public void setPasoBcarteraDeCreditoConRiesgoDeCreditoClabe(
//			String pasoBcarteraDeCreditoConRiesgoDeCreditoClabe) {
//		this.pasoBcarteraDeCreditoConRiesgoDeCreditoClabe = pasoBcarteraDeCreditoConRiesgoDeCreditoClabe;
//	}
//
//
//	public Double getPasoBeprcProvision() {
//		return pasoBeprcProvision;
//	}
//
//
//	public void setPasoBeprcProvision(Double pasoBeprcProvision) {
//		this.pasoBeprcProvision = pasoBeprcProvision;
//	}
//
//
//	public String getPasoBeprcProvisionClabe() {
//		return pasoBeprcProvisionClabe;
//	}
//
//
//	public void setPasoBeprcProvisionClabe(String pasoBeprcProvisionClabe) {
//		this.pasoBeprcProvisionClabe = pasoBeprcProvisionClabe;
//	}

	
	
	
	
	public Long getIdSubEstatusAnterior() {
		return idSubEstatusAnterior;
	}


	public void setIdSubEstatusAnterior(Long idSubEstatusAnterior) {
		this.idSubEstatusAnterior = idSubEstatusAnterior;
	}


	public Long getIdSubEstatusActual() {
		return idSubEstatusActual;
	}


	public void setIdSubEstatusActual(Long idSubEstatusActual) {
		this.idSubEstatusActual = idSubEstatusActual;
	}

	
	public String getReferenciaUnica() {
		return referenciaUnica;
	}


	public void setReferenciaUnica(String referenciaUnica) {
		this.referenciaUnica = referenciaUnica;
	}
	

	public String getNumeroContrato() {
		return numeroContrato;
	}


	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	

	public Date getFecha() {
		return fecha;
	}


	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	

	public String getPeriodo() {
		return periodo;
	}


	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	

	public Double getSumaCapitalInteresA() {
		return sumaCapitalInteresA;
	}


	public void setSumaCapitalInteresA(Double sumaCapitalInteresA) {
		this.sumaCapitalInteresA = sumaCapitalInteresA;
	}


	public String getClaveCiBancoCreditoIncobrableA() {
		return claveCiBancoCreditoIncobrableA;
	}


	public void setClaveCiBancoCreditoIncobrableA(String claveCiBancoCreditoIncobrableA) {
		this.claveCiBancoCreditoIncobrableA = claveCiBancoCreditoIncobrableA;
	}


	public Double getSumaCapitalInteresB() {
		return sumaCapitalInteresB;
	}


	public void setSumaCapitalInteresB(Double sumaCapitalInteresB) {
		this.sumaCapitalInteresB = sumaCapitalInteresB;
	}


	public String getClaveCiBancoCreditoIncobrableB() {
		return claveCiBancoCreditoIncobrableB;
	}


	public void setClaveCiBancoCreditoIncobrableB(String claveCiBancoCreditoIncobrableB) {
		this.claveCiBancoCreditoIncobrableB = claveCiBancoCreditoIncobrableB;
	}


	public LineType parse2LineType(){
		LineType line= new LineType();
		line.setAccountCode(/*this.getIdCuenta()+*/"");
		line.setAccountingPeriod(/*this.getPeriodo().substring(4,7)+this.getPeriodo().substring(0,4)*/"");
		line.setBaseRate("1");
		line.setDebitCredit(/*this.getNaturaleza()*/"");
		line.setTransactionAmount(""+(double)(this.getCapital()));
		line.setCurrencyCode("MXN");
		line.setTransactionDate(/*this.getFecha().substring(6,8)+this.getFecha().substring(4,6)+this.getFecha().substring(0,4)*/"");
		line.setJournalSource(/*this.getAgente()+""*/"");
		line.setJournalType(""/*+this.getTipoAsiento()*/);
		line.setTransactionReference(""/*+this.getReferencia()*/);
		line.setDescription(""+this.getCapitalClabe());
		line.setAllocationMarker("");
		line.setDueDate("");
		line.setAssetCode("");
		line.setAssetIndicator("");
		line.setAssetSubCode("");
		line.setAnalysisCode1(/*this.numeroContrato*/"");
		line.setAnalysisCode2(/*this.centroCostos*/"");
		line.setAnalysisCode3(/*this.getAgente()*/"");
		line.setAnalysisCode4(/*this.getProveedores()*/"");
		line.setAnalysisCode5("");
		line.setAnalysisCode6("");
		line.setAnalysisCode7("");
		line.setAnalysisCode8("");
		line.setAnalysisCode9("");
		line.setAnalysisCode10("");
		line.setSecondReference("");
		return line;
	}
	
	
}
