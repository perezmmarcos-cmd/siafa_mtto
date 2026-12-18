package finanmadrid.persistencia.pojo;

import java.math.BigDecimal;
import java.util.Date;

/**
 * VwImpagadosAgr entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwImpagadosAgr implements java.io.Serializable {

	// Fields
	private VwImpagadosAgrId id;
	private String numeroContrato;
	private Short status;
	private String descripcion;
	private Date fechaFirm;
	private String cliente;
	private String calle;
	private String colonia;
	private String codig;
	private String poblacion;
	private String estado;
	private String telefono1;
	private String telefono2;
	private String fechaExigibili;
	private BigDecimal adeudo;
	private BigDecimal interesMoratorio;
	private BigDecimal ivaMoratorios;
	private BigDecimal total;
	private String conductor;
	private String prescriptor;
	private String telPrescriptor1;
	private String telPrescriptor2;
	private String datosPrescriptor;
	private Short anio;
	private String marca;
	private String modelo;
	private String formaPago;
	private String referenciaUni;
	private Integer idProsOper;
	private String cartera;


	public VwImpagadosAgr(VwImpagadosAgrId id, String numeroContrato,
			Short status, String descripcion, Date fechaFirm, String cliente,
			String calle, String colonia, String codig, String poblacion,
			String estado, String telefono1, String telefono2,
			String fechaExigibili, BigDecimal adeudo,
			BigDecimal interesMoratorio, BigDecimal ivaMoratorios,
			BigDecimal total, String conductor, String prescriptor,
			String telPrescriptor1, String telPrescriptor2,
			String datosPrescriptor, Short anio, String marca, String modelo,
			String formaPago, String referenciaUni, Integer idProsOper) {
		super();
		this.id = id;
		this.numeroContrato = numeroContrato;
		this.status = status;
		this.descripcion = descripcion;
		this.fechaFirm = fechaFirm;
		this.cliente = cliente;
		this.calle = calle;
		this.colonia = colonia;
		this.codig = codig;
		this.poblacion = poblacion;
		this.estado = estado;
		this.telefono1 = telefono1;
		this.telefono2 = telefono2;
		this.fechaExigibili = fechaExigibili;
		this.adeudo = adeudo;
		this.interesMoratorio = interesMoratorio;
		this.ivaMoratorios = ivaMoratorios;
		this.total = total;
		this.conductor = conductor;
		this.prescriptor = prescriptor;
		this.telPrescriptor1 = telPrescriptor1;
		this.telPrescriptor2 = telPrescriptor2;
		this.datosPrescriptor = datosPrescriptor;
		this.anio = anio;
		this.marca = marca;
		this.modelo = modelo;
		this.formaPago = formaPago;
		this.referenciaUni = referenciaUni;
		this.idProsOper = idProsOper;
	}

	// Constructors

	/** default constructor */
	public VwImpagadosAgr() {
	}

	/** full constructor */
	public VwImpagadosAgr(VwImpagadosAgrId id) {
		this.id = id;
	}

	// Property accessors

	public VwImpagadosAgrId getId() {
		return this.id;
	}

	public void setId(VwImpagadosAgrId id) {
		this.id = id;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaFirm() {
		return fechaFirm;
	}

	public void setFechaFirm(Date fechaFirm) {
		this.fechaFirm = fechaFirm;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCodig() {
		return codig;
	}

	public void setCodig(String codig) {
		this.codig = codig;
	}

	public String getPoblacion() {
		return poblacion;
	}

	public void setPoblacion(String poblacion) {
		this.poblacion = poblacion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getTelefono1() {
		return telefono1;
	}

	public void setTelefono1(String telefono1) {
		this.telefono1 = telefono1;
	}

	public String getTelefono2() {
		return telefono2;
	}

	public void setTelefono2(String telefono2) {
		this.telefono2 = telefono2;
	}

	public String getFechaExigibili() {
		return fechaExigibili;
	}

	public void setFechaExigibili(String fechaExigibili) {
		this.fechaExigibili = fechaExigibili;
	}

	public BigDecimal getAdeudo() {
		return adeudo;
	}

	public void setAdeudo(BigDecimal adeudo) {
		this.adeudo = adeudo;
	}

	public BigDecimal getInteresMoratorio() {
		return interesMoratorio;
	}

	public void setInteresMoratorio(BigDecimal interesMoratorio) {
		this.interesMoratorio = interesMoratorio;
	}

	public BigDecimal getIvaMoratorios() {
		return ivaMoratorios;
	}

	public void setIvaMoratorios(BigDecimal ivaMoratorios) {
		this.ivaMoratorios = ivaMoratorios;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public String getConductor() {
		return conductor;
	}

	public void setConductor(String conductor) {
		this.conductor = conductor;
	}

	public String getPrescriptor() {
		return prescriptor;
	}

	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}

	public String getTelPrescriptor1() {
		return telPrescriptor1;
	}

	public void setTelPrescriptor1(String telPrescriptor1) {
		this.telPrescriptor1 = telPrescriptor1;
	}

	public String getTelPrescriptor2() {
		return telPrescriptor2;
	}

	public void setTelPrescriptor2(String telPrescriptor2) {
		this.telPrescriptor2 = telPrescriptor2;
	}

	public String getDatosPrescriptor() {
		return datosPrescriptor;
	}

	public void setDatosPrescriptor(String datosPrescriptor) {
		this.datosPrescriptor = datosPrescriptor;
	}

	public Short getAnio() {
		return anio;
	}

	public void setAnio(Short anio) {
		this.anio = anio;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getFormaPago() {
		return formaPago;
	}

	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}

	public String getReferenciaUni() {
		return referenciaUni;
	}

	public void setReferenciaUni(String referenciaUni) {
		this.referenciaUni = referenciaUni;
	}

	public Integer getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Integer idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}


}