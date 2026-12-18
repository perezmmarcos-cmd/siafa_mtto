package finanmadrid.persistencia.ext.pojo;


/**
 * VwCartera entity.
 * 
 * @author MyEclipse Persistence Tools
 */


public class VwCartera implements java.io.Serializable {

	private static final long serialVersionUID = 1243831416226721559L;
	
	private Long 	idOper;	
	private String 	numeroContrato;
	private String 	cierre;
	private String 	fechaActivacion;
	private String 	mesActivacion;
	private String 	crfc;
	private String 	titular;
	private String 	fechaNacimiento;
	private Double 	montoFinanciado;
	private Double 	enganche;
	private String 	porcentajeEnganche;
	private Double 	comisionApertura;
	private String 	porcentajeComApertura;
	private Double 	comisionCedida;
	private String 	porcentajeComCedida;
	private Double 	importeAutoFinanciado;
	private Double 	importeSeguroAuto;
	private Double 	importeSeguroVida;
	private Double 	importeLocalizador;
	private Double 	importeBeneficia;
	private Double 	garantiaEstetica;
	private Double 	garantiaExtendida;
	private Double 	accesorios;
	private Double 	otrosGastos;
	private Double 	mensualidad;
	private Double capitalExigible;
	private Double interesExigible;
	private Double ivaInteresExigible;
	private Double 	capitalNoExigible;
	private Double 	interesNoExigible;
	private Double 	ivaInteresNoExigible;
	private Double 	capitalVdoNoExigible;
	private Double 	capitalVdoExigible;
	private Double 	interesVdoExigible;
	private Long   plazo;
	private Double 	ivaInteresVdoExigible;
	private Double 	cuentaOrden;
	private Double 	cuentaOrden2;
	private Double 	provisionEspecifica;
	private Double 	fondoDeProvision;
	private String 	fechaUltimoImp;
	private Double 	recibosImpagados;
	private Double 	saldoImpagados;
	private String 	Status;
	private String 	prescriptor;
	private String 	presRfc;
	private Double 	Plazo;
	private String 	tasaAnual;
	private String 	oficina;
	private String 	asesor;
	private String 	agente;
	private Double 	importeDudoso;
	private Double 	porcAplicable;
	private Double 	fondoEspecificoMesAnter;
	private Double 	fondoEspecificoMesActual;
	private Double 	fondoDife;
	private Double 	codigoInsolvencia;
	private String 	provedor;
	private String 	tipoPersona;
	private String 	cartera;
	private Double 	plusKey;
	private Double	ceroDeducible;
	private Double	llantaRin;
	private Double asistenciaFuneraria;
	private Double carCover;
	
	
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
	public String getCierre() {
		return cierre;
	}
	public void setCierre(String cierre) {
		this.cierre = cierre;
	}
	public String getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getMesActivacion() {
		return mesActivacion;
	}
	public void setMesActivacion(String mesActivacion) {
		this.mesActivacion = mesActivacion;
	}
	public String getCrfc() {
		return crfc;
	}
	public void setCrfc(String crfc) {
		this.crfc = crfc;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public String getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	public Double getEnganche() {
		return enganche;
	}
	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}
	public String getPorcentajeEnganche() {
		return porcentajeEnganche;
	}
	public void setPorcentajeEnganche(String porcentajeEnganche) {
		this.porcentajeEnganche = porcentajeEnganche;
	}
	public Double getComisionApertura() {
		return comisionApertura;
	}
	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}
	public String getPorcentajeComApertura() {
		return porcentajeComApertura;
	}
	public void setPorcentajeComApertura(String porcentjeComApertura) {
		this.porcentajeComApertura = porcentjeComApertura;
	}
	public Double getComisionCedida() {
		return comisionCedida;
	}
	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}
	public String getPorcentajeComCedida() {
		return porcentajeComCedida;
	}
	public void setPorcentajeComCedida(String porcentajeComCedida) {
		this.porcentajeComCedida = porcentajeComCedida;
	}
	public Double getImporteAutoFinanciado() {
		return importeAutoFinanciado;
	}
	public void setImporteAutoFinanciado(Double importeAutoFinanciado) {
		this.importeAutoFinanciado = importeAutoFinanciado;
	}
	public Double getImporteSeguroAuto() {
		return importeSeguroAuto;
	}
	public void setImporteSeguroAuto(Double importeSeguroAuto) {
		this.importeSeguroAuto = importeSeguroAuto;
	}
	public Double getImporteSeguroVida() {
		return importeSeguroVida;
	}
	public void setImporteSeguroVida(Double importeSeguroVida) {
		this.importeSeguroVida = importeSeguroVida;
	}
	public Double getImporteLocalizador() {
		return importeLocalizador;
	}
	public void setImporteLocalizador(Double importeLocalizador) {
		this.importeLocalizador = importeLocalizador;
	}
	public Double getImporteBeneficia() {
		return importeBeneficia;
	}
	public void setImporteBeneficia(Double importeBeneficia) {
		this.importeBeneficia = importeBeneficia;
	}
	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}
	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}
	public Double getAccesorios() {
		return accesorios;
	}
	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}
	public Double getOtrosGastos() {
		return otrosGastos;
	}
	public void setOtrosGastos(Double otrosGastos) {
		this.otrosGastos = otrosGastos;
	}
	public Double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public Double getCapitalNoExigible() {
		return capitalNoExigible;
	}
	public void setCapitalNoExigible(Double capitalNoExigible) {
		this.capitalNoExigible = capitalNoExigible;
	}
	public Double getInteresNoExigible() {
		return interesNoExigible;
	}
	public void setInteresNoExigible(Double interesNoExigible) {
		this.interesNoExigible = interesNoExigible;
	}
	public Double getIvaInteresNoExigible() {
		return ivaInteresNoExigible;
	}
	public void setIvaInteresNoExigible(Double ivaInteresNoExigible) {
		this.ivaInteresNoExigible = ivaInteresNoExigible;
	}
	public Double getCapitalVdoNoExigible() {
		return capitalVdoNoExigible;
	}
	public void setCapitalVdoNoExigible(Double capitalVdoNoExigible) {
		this.capitalVdoNoExigible = capitalVdoNoExigible;
	}
	public Double getCapitalVdoExigible() {
		return capitalVdoExigible;
	}
	public void setCapitalVdoExigible(Double capitalVdoExigible) {
		this.capitalVdoExigible = capitalVdoExigible;
	}
	public Double getInteresVdoExigible() {
		return interesVdoExigible;
	}
	public void setInteresVdoExigible(Double interesVdoExigible) {
		this.interesVdoExigible = interesVdoExigible;
	}
	public Double getIvaInteresVdoExigible() {
		return ivaInteresVdoExigible;
	}
	public void setIvaInteresVdoExigible(Double ivaInteresVdoExigible) {
		this.ivaInteresVdoExigible = ivaInteresVdoExigible;
	}
	public Double getCuentaOrden() {
		return cuentaOrden;
	}
	public void setCuentaOrden(Double cuentaOrden) {
		this.cuentaOrden = cuentaOrden;
	}
	public Double getCuentaOrden2() {
		return cuentaOrden2;
	}
	public void setCuentaOrden2(Double cuentaOrden2) {
		this.cuentaOrden2 = cuentaOrden2;
	}
	public Double getProvisionEspecifica() {
		return provisionEspecifica;
	}
	public void setProvisionEspecifica(Double provisionEspecifica) {
		this.provisionEspecifica = provisionEspecifica;
	}
	public Double getFondoDeProvision() {
		return fondoDeProvision;
	}
	public void setFondoDeProvision(Double fondoDeProvision) {
		this.fondoDeProvision = fondoDeProvision;
	}
	public String getFechaUltimoImp() {
		return fechaUltimoImp;
	}
	public void setFechaUltimoImp(String fechaUltimoImp) {
		this.fechaUltimoImp = fechaUltimoImp;
	}
	public Double getRecibosImpagados() {
		return recibosImpagados;
	}
	public void setRecibosImpagados(Double recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}
	public Double getSaldoImpagados() {
		return saldoImpagados;
	}
	public void setSaldoImpagados(Double saldoImpagados) {
		this.saldoImpagados = saldoImpagados;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	public String getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}
	public String getPresRfc() {
		return presRfc;
	}
	public void setPresRfc(String presRfc) {
		this.presRfc = presRfc;
	}
	public Double getPlazo() {
		return Plazo;
	}
	public void setPlazo(Double plazo) {
		Plazo = plazo;
	}
	public String getTasaAnual() {
		return tasaAnual;
	}
	public void setTasaAnual(String tasaAnual) {
		this.tasaAnual = tasaAnual;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public String getAsesor() {
		return asesor;
	}
	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}
	public String getAgente() {
		return agente;
	}
	public void setAgente(String agente) {
		this.agente = agente;
	}
	public Double getImporteDudoso() {
		return importeDudoso;
	}
	public void setImporteDudoso(Double importeDudoso) {
		this.importeDudoso = importeDudoso;
	}
	public Double getPorcAplicable() {
		return porcAplicable;
	}
	public void setPorcAplicable(Double porcAplicable) {
		this.porcAplicable = porcAplicable;
	}
	public Double getFondoEspecificoMesAnter() {
		return fondoEspecificoMesAnter;
	}
	public void setFondoEspecificoMesAnter(Double fondoEspecificoMesAnter) {
		this.fondoEspecificoMesAnter = fondoEspecificoMesAnter;
	}
	public Double getFondoEspecificoMesActual() {
		return fondoEspecificoMesActual;
	}
	public void setFondoEspecificoMesActual(Double fondoEspecificoMesActual) {
		this.fondoEspecificoMesActual = fondoEspecificoMesActual;
	}
	public Double getFondoDife() {
		return fondoDife;
	}
	public void setFondoDife(Double fondoDife) {
		this.fondoDife = fondoDife;
	}
	public Double getCodigoInsolvencia() {
		return codigoInsolvencia;
	}
	public void setCodigoInsolvencia(Double codigoInsolvencia) {
		this.codigoInsolvencia = codigoInsolvencia;
	}
	public String getProvedor() {
		return provedor;
	}
	public void setProvedor(String provedor) {
		this.provedor = provedor;
	}

	public Double getCapitalExigible() {
		return capitalExigible;
	}

	public void setCapitalExigible(Double capitalExigible) {
		this.capitalExigible = capitalExigible;
	}

	public Double getInteresExigible() {
		return interesExigible;
	}

	public void setInteresExigible(Double interesExigible) {
		this.interesExigible = interesExigible;
	}

	public Double getIvaInteresExigible() {
		return ivaInteresExigible;
	}

	public void setIvaInteresExigible(Double ivaInteresExigible) {
		this.ivaInteresExigible = ivaInteresExigible;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Double getGarantiaEstetica() {
		return garantiaEstetica;
	}

	public void setGarantiaEstetica(Double garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}

	public Double getPlusKey() {
		return plusKey;
	}

	public void setPlusKey(Double plusKey) {
		this.plusKey = plusKey;
	}

	public Double getCeroDeducible() {
		return ceroDeducible;
	}

	public void setCeroDeducible(Double ceroDeducible) {
		this.ceroDeducible = ceroDeducible;
	}

	public Double getLlantaRin() {
		return llantaRin;
	}

	public void setLlantaRin(Double llantaRin) {
		this.llantaRin = llantaRin;
	}

	public Double getAsistenciaFuneraria() {
		return asistenciaFuneraria;
	}

	public void setAsistenciaFuneraria(Double asistenciaFuneraria) {
		this.asistenciaFuneraria = asistenciaFuneraria;
	}

	public Double getCarCover() {
		return carCover;
	}

	public void setCarCover(Double carCover) {
		this.carCover = carCover;
	}

	

}