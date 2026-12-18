package finanmadrid.persistencia.pojo;

import java.math.BigDecimal;
import java.util.Date;

/**
 * FmatfTCarteraXx entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTCarteraXx implements java.io.Serializable {

	// Fields
	private Long idOper;
	private Operaciones operacion;
	private String numeroContrato;
	private Date cierre;
	private Date fechaActivacion;
	private String mesActivacion;
	private String crfc;
	private String titular;
	private String fechaNacimiento;
	private BigDecimal montoFinanciado;
	private Double enganche;
	private String porcentajeEnganche;
	private BigDecimal comisionApertura;
	private String porcentajeComApertura;
	private BigDecimal comisionCedida;
	private String porcentajeComCedida;
	private BigDecimal importeAutoFinanciado;
	private BigDecimal importeSeguroAuto;
	private BigDecimal importeSeguroVida;
	private BigDecimal importeLocalizador;
	private BigDecimal garantiaExtendida;
	private BigDecimal accesorios;
	private BigDecimal otrosGastos;
	private Double mensualidad;
	private BigDecimal capitalNoExigible;
	private BigDecimal interesNoExigible;
	private BigDecimal ivaInteresNoExigible;
	private BigDecimal capitalExigible;
	private BigDecimal interesExigible;
	private BigDecimal ivaInteresExigible;
	private BigDecimal capitalVdoNoExigible;
	private BigDecimal capitalVdoExigible;
	private BigDecimal interesVdoExigible;
	private BigDecimal ivaInteresVdoExigible;
	private BigDecimal cuentaOrden;
	private BigDecimal cuentaOrden2;
	private BigDecimal provisionEspecifica;
	private BigDecimal fondoDeProvision;
	private Date fechaUltimoImp;
	private BigDecimal recibosImpagados;
	private BigDecimal saldoImpagados;
	private String status;
	private String prescriptor;
	private String presRfc;
	private BigDecimal plazo;
	private String tasaAnual;
	private String oficina;
	private String asesor;
	private String prescriptor_1;
	private String agente;
	private BigDecimal importeDudoso;
	private BigDecimal porcAplicable;
	private BigDecimal fondoEspecificoMesAnter;
	private BigDecimal fondoEspecificoMesActual;
	private BigDecimal fondoDife;
	private BigDecimal codigoInsolvencia;
	private String proveedor;
	private String tipoPersona;
	private String cartera;
	
	// Constructors

	/** default constructor */
	public FmatfTCarteraXx() {
	}

	/** minimal constructor */
	public FmatfTCarteraXx(Long idOper, String numeroContrato) {
		this.idOper = idOper;
		this.operacion = new Operaciones(idOper);
		this.numeroContrato = numeroContrato;
	}

	/** full constructor */
	

	// Property accessors

	public Long getIdOper() {
		return this.idOper;
	}

	public FmatfTCarteraXx(Long idOper, Operaciones operacion, String numeroContrato, Date cierre, Date fechaActivacion, String mesActivacion, String crfc, String titular, String fechaNacimiento, BigDecimal montoFinanciado, Double enganche, String porcentajeEnganche, BigDecimal comisionApertura,
			String porcentajeComApertura, BigDecimal comisionCedida, String porcentajeComCedida, BigDecimal importeAutoFinanciado, BigDecimal importeSeguroAuto, BigDecimal importeSeguroVida, BigDecimal importeLocalizador, BigDecimal garantiaExtendida, BigDecimal accesorios, BigDecimal otrosGastos,
			Double mensualidad, BigDecimal capitalNoExigible, BigDecimal interesNoExigible, BigDecimal ivaInteresNoExigible, BigDecimal capitalExigible, BigDecimal interesExigible, BigDecimal ivaInteresExigible, BigDecimal capitalVdoNoExigible, BigDecimal capitalVdoExigible,
			BigDecimal interesVdoExigible, BigDecimal ivaInteresVdoExigible, BigDecimal cuentaOrden, BigDecimal cuentaOrden2, BigDecimal provisionEspecifica, BigDecimal fondoDeProvision, Date fechaUltimoImp, BigDecimal recibosImpagados, BigDecimal saldoImpagados, String status, String prescriptor,
			String presRfc, BigDecimal plazo, String tasaAnual, String oficina, String asesor, String prescriptor_1, String agente, BigDecimal importeDudoso, BigDecimal porcAplicable, BigDecimal fondoEspecificoMesAnter, BigDecimal fondoEspecificoMesActual, BigDecimal fondoDife,
			BigDecimal codigoInsolvencia, String proveedor, String tipoPersona) {
		super();
		this.idOper = idOper;
		this.operacion = operacion;
		this.numeroContrato = numeroContrato;
		this.cierre = cierre;
		this.fechaActivacion = fechaActivacion;
		this.mesActivacion = mesActivacion;
		this.crfc = crfc;
		this.titular = titular;
		this.fechaNacimiento = fechaNacimiento;
		this.montoFinanciado = montoFinanciado;
		this.enganche = enganche;
		this.porcentajeEnganche = porcentajeEnganche;
		this.comisionApertura = comisionApertura;
		this.porcentajeComApertura = porcentajeComApertura;
		this.comisionCedida = comisionCedida;
		this.porcentajeComCedida = porcentajeComCedida;
		this.importeAutoFinanciado = importeAutoFinanciado;
		this.importeSeguroAuto = importeSeguroAuto;
		this.importeSeguroVida = importeSeguroVida;
		this.importeLocalizador = importeLocalizador;
		this.garantiaExtendida = garantiaExtendida;
		this.accesorios = accesorios;
		this.otrosGastos = otrosGastos;
		this.mensualidad = mensualidad;
		this.capitalNoExigible = capitalNoExigible;
		this.interesNoExigible = interesNoExigible;
		this.ivaInteresNoExigible = ivaInteresNoExigible;
		this.capitalExigible = capitalExigible;
		this.interesExigible = interesExigible;
		this.ivaInteresExigible = ivaInteresExigible;
		this.capitalVdoNoExigible = capitalVdoNoExigible;
		this.capitalVdoExigible = capitalVdoExigible;
		this.interesVdoExigible = interesVdoExigible;
		this.ivaInteresVdoExigible = ivaInteresVdoExigible;
		this.cuentaOrden = cuentaOrden;
		this.cuentaOrden2 = cuentaOrden2;
		this.provisionEspecifica = provisionEspecifica;
		this.fondoDeProvision = fondoDeProvision;
		this.fechaUltimoImp = fechaUltimoImp;
		this.recibosImpagados = recibosImpagados;
		this.saldoImpagados = saldoImpagados;
		this.status = status;
		this.prescriptor = prescriptor;
		this.presRfc = presRfc;
		this.plazo = plazo;
		this.tasaAnual = tasaAnual;
		this.oficina = oficina;
		this.asesor = asesor;
		this.prescriptor_1 = prescriptor_1;
		this.agente = agente;
		this.importeDudoso = importeDudoso;
		this.porcAplicable = porcAplicable;
		this.fondoEspecificoMesAnter = fondoEspecificoMesAnter;
		this.fondoEspecificoMesActual = fondoEspecificoMesActual;
		this.fondoDife = fondoDife;
		this.codigoInsolvencia = codigoInsolvencia;
		this.proveedor = proveedor;
		this.tipoPersona = tipoPersona;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Operaciones getOperacion() {
		return operacion;
	}

	public void setOperacion(Operaciones operacion) {
		this.operacion = operacion;
	}

	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Date getCierre() {
		return this.cierre;
	}

	public void setCierre(Date cierre) {
		this.cierre = cierre;
	}

	public Date getFechaActivacion() {
		return this.fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getMesActivacion() {
		return this.mesActivacion;
	}

	public void setMesActivacion(String mesActivacion) {
		this.mesActivacion = mesActivacion;
	}

	public String getCrfc() {
		return this.crfc;
	}

	public void setCrfc(String crfc) {
		this.crfc = crfc;
	}

	public String getTitular() {
		return this.titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getFechaNacimiento() {
		return this.fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public BigDecimal getMontoFinanciado() {
		return this.montoFinanciado;
	}

	public void setMontoFinanciado(BigDecimal montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	public Double getEnganche() {
		return this.enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	public String getPorcentajeEnganche() {
		return this.porcentajeEnganche;
	}

	public void setPorcentajeEnganche(String porcentajeEnganche) {
		this.porcentajeEnganche = porcentajeEnganche;
	}

	public BigDecimal getComisionApertura() {
		return this.comisionApertura;
	}

	public void setComisionApertura(BigDecimal comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public String getPorcentajeComApertura() {
		return this.porcentajeComApertura;
	}

	public void setPorcentajeComApertura(String porcentajeComApertura) {
		this.porcentajeComApertura = porcentajeComApertura;
	}

	public BigDecimal getComisionCedida() {
		return this.comisionCedida;
	}

	public void setComisionCedida(BigDecimal comisionCedida) {
		this.comisionCedida = comisionCedida;
	}

	public String getPorcentajeComCedida() {
		return this.porcentajeComCedida;
	}

	public void setPorcentajeComCedida(String porcentajeComCedida) {
		this.porcentajeComCedida = porcentajeComCedida;
	}

	public BigDecimal getImporteAutoFinanciado() {
		return this.importeAutoFinanciado;
	}

	public void setImporteAutoFinanciado(BigDecimal importeAutoFinanciado) {
		this.importeAutoFinanciado = importeAutoFinanciado;
	}

	public BigDecimal getImporteSeguroAuto() {
		return this.importeSeguroAuto;
	}

	public void setImporteSeguroAuto(BigDecimal importeSeguroAuto) {
		this.importeSeguroAuto = importeSeguroAuto;
	}

	public BigDecimal getImporteSeguroVida() {
		return this.importeSeguroVida;
	}

	public void setImporteSeguroVida(BigDecimal importeSeguroVida) {
		this.importeSeguroVida = importeSeguroVida;
	}

	public BigDecimal getImporteLocalizador() {
		return this.importeLocalizador;
	}

	public void setImporteLocalizador(BigDecimal importeLocalizador) {
		this.importeLocalizador = importeLocalizador;
	}

	public BigDecimal getGarantiaExtendida() {
		return this.garantiaExtendida;
	}

	public void setGarantiaExtendida(BigDecimal garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}

	public BigDecimal getAccesorios() {
		return this.accesorios;
	}

	public void setAccesorios(BigDecimal accesorios) {
		this.accesorios = accesorios;
	}

	public BigDecimal getOtrosGastos() {
		return this.otrosGastos;
	}

	public void setOtrosGastos(BigDecimal otrosGastos) {
		this.otrosGastos = otrosGastos;
	}

	public Double getMensualidad() {
		return this.mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public BigDecimal getCapitalNoExigible() {
		return this.capitalNoExigible;
	}

	public void setCapitalNoExigible(BigDecimal capitalNoExigible) {
		this.capitalNoExigible = capitalNoExigible;
	}

	public BigDecimal getInteresNoExigible() {
		return this.interesNoExigible;
	}

	public void setInteresNoExigible(BigDecimal interesNoExigible) {
		this.interesNoExigible = interesNoExigible;
	}

	public BigDecimal getIvaInteresNoExigible() {
		return this.ivaInteresNoExigible;
	}

	public void setIvaInteresNoExigible(BigDecimal ivaInteresNoExigible) {
		this.ivaInteresNoExigible = ivaInteresNoExigible;
	}

	public BigDecimal getCapitalExigible() {
		return this.capitalExigible;
	}

	public void setCapitalExigible(BigDecimal capitalExigible) {
		this.capitalExigible = capitalExigible;
	}

	public BigDecimal getInteresExigible() {
		return this.interesExigible;
	}

	public void setInteresExigible(BigDecimal interesExigible) {
		this.interesExigible = interesExigible;
	}

	public BigDecimal getIvaInteresExigible() {
		return this.ivaInteresExigible;
	}

	public void setIvaInteresExigible(BigDecimal ivaInteresExigible) {
		this.ivaInteresExigible = ivaInteresExigible;
	}

	public BigDecimal getCapitalVdoNoExigible() {
		return this.capitalVdoNoExigible;
	}

	public void setCapitalVdoNoExigible(BigDecimal capitalVdoNoExigible) {
		this.capitalVdoNoExigible = capitalVdoNoExigible;
	}

	public BigDecimal getCapitalVdoExigible() {
		return this.capitalVdoExigible;
	}

	public void setCapitalVdoExigible(BigDecimal capitalVdoExigible) {
		this.capitalVdoExigible = capitalVdoExigible;
	}

	public BigDecimal getInteresVdoExigible() {
		return this.interesVdoExigible;
	}

	public void setInteresVdoExigible(BigDecimal interesVdoExigible) {
		this.interesVdoExigible = interesVdoExigible;
	}

	public BigDecimal getIvaInteresVdoExigible() {
		return this.ivaInteresVdoExigible;
	}

	public void setIvaInteresVdoExigible(BigDecimal ivaInteresVdoExigible) {
		this.ivaInteresVdoExigible = ivaInteresVdoExigible;
	}

	public BigDecimal getCuentaOrden() {
		return this.cuentaOrden;
	}

	public void setCuentaOrden(BigDecimal cuentaOrden) {
		this.cuentaOrden = cuentaOrden;
	}

	public BigDecimal getCuentaOrden2() {
		return this.cuentaOrden2;
	}

	public void setCuentaOrden2(BigDecimal cuentaOrden2) {
		this.cuentaOrden2 = cuentaOrden2;
	}

	public BigDecimal getProvisionEspecifica() {
		return this.provisionEspecifica;
	}

	public void setProvisionEspecifica(BigDecimal provisionEspecifica) {
		this.provisionEspecifica = provisionEspecifica;
	}

	public BigDecimal getFondoDeProvision() {
		return this.fondoDeProvision;
	}

	public void setFondoDeProvision(BigDecimal fondoDeProvision) {
		this.fondoDeProvision = fondoDeProvision;
	}

	public Date getFechaUltimoImp() {
		return this.fechaUltimoImp;
	}

	public void setFechaUltimoImp(Date fechaUltimoImp) {
		this.fechaUltimoImp = fechaUltimoImp;
	}

	public BigDecimal getRecibosImpagados() {
		return this.recibosImpagados;
	}

	public void setRecibosImpagados(BigDecimal recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	public BigDecimal getSaldoImpagados() {
		return this.saldoImpagados;
	}

	public void setSaldoImpagados(BigDecimal saldoImpagados) {
		this.saldoImpagados = saldoImpagados;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPrescriptor() {
		return this.prescriptor;
	}

	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}

	public String getPresRfc() {
		return this.presRfc;
	}

	public void setPresRfc(String presRfc) {
		this.presRfc = presRfc;
	}

	public BigDecimal getPlazo() {
		return this.plazo;
	}

	public void setPlazo(BigDecimal plazo) {
		this.plazo = plazo;
	}

	public String getTasaAnual() {
		return this.tasaAnual;
	}

	public void setTasaAnual(String tasaAnual) {
		this.tasaAnual = tasaAnual;
	}

	public String getOficina() {
		return this.oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesor() {
		return this.asesor;
	}

	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}

	public String getPrescriptor_1() {
		return this.prescriptor_1;
	}

	public void setPrescriptor_1(String prescriptor_1) {
		this.prescriptor_1 = prescriptor_1;
	}

	public String getAgente() {
		return this.agente;
	}

	public void setAgente(String agente) {
		this.agente = agente;
	}

	public BigDecimal getImporteDudoso() {
		return this.importeDudoso;
	}

	public void setImporteDudoso(BigDecimal importeDudoso) {
		this.importeDudoso = importeDudoso;
	}

	public BigDecimal getPorcAplicable() {
		return this.porcAplicable;
	}

	public void setPorcAplicable(BigDecimal porcAplicable) {
		this.porcAplicable = porcAplicable;
	}

	public BigDecimal getFondoEspecificoMesAnter() {
		return this.fondoEspecificoMesAnter;
	}

	public void setFondoEspecificoMesAnter(BigDecimal fondoEspecificoMesAnter) {
		this.fondoEspecificoMesAnter = fondoEspecificoMesAnter;
	}

	public BigDecimal getFondoEspecificoMesActual() {
		return this.fondoEspecificoMesActual;
	}

	public void setFondoEspecificoMesActual(BigDecimal fondoEspecificoMesActual) {
		this.fondoEspecificoMesActual = fondoEspecificoMesActual;
	}

	public BigDecimal getFondoDife() {
		return this.fondoDife;
	}

	public void setFondoDife(BigDecimal fondoDife) {
		this.fondoDife = fondoDife;
	}

	public BigDecimal getCodigoInsolvencia() {
		return this.codigoInsolvencia;
	}

	public void setCodigoInsolvencia(BigDecimal codigoInsolvencia) {
		this.codigoInsolvencia = codigoInsolvencia;
	}

	public String getProveedor() {
		return this.proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public String getCartera() {
		return this.cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

}