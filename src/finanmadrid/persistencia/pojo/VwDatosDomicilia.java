package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwDatosDomicilia entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwDatosDomicilia implements java.io.Serializable {

	// Fields

	private VwDatosDomiciliaId id;
	private VwClientesProspecto vwClientesProspecto;
	private Cotizaciones cotizaciones;
	private Date fechaExigibilidad;
	private String primaNeta;
	private Double iva;
	private String fechaActual;
	private String referenciaUnica;
	private String contrato;
	private String referencia;
	private String esRia;
	private Long idPropietario;

	// Constructors

	/** default constructor */
	public VwDatosDomicilia() {
	}

	// Property accessors
	public VwDatosDomiciliaId getId() {
		return this.id;
	}

	public void setId(VwDatosDomiciliaId id) {
		this.id = id;
	}
	
	public Date getFechaExigibilidad() {
		return this.fechaExigibilidad;
	}

	public void setFechaExigibilidad(Date fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}

	public String getPrimaNeta() {
		return this.primaNeta;
	}

	public void setPrimaNeta(String primaNeta) {
		this.primaNeta = primaNeta;
	}

	public Double getIva() {
		return this.iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public String getFechaActual() {
		return this.fechaActual;
	}

	public void setFechaActual(String fechaActual) {
		this.fechaActual = fechaActual;
	}

	public String getReferenciaUnica() {
		return this.referenciaUnica;
	}

	public void setReferenciaUnica(String referenciaUnica) {
		this.referenciaUnica = referenciaUnica;
	}

	public String getContrato() {
		return this.contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public VwDatosDomicilia(VwDatosDomiciliaId id,
			VwClientesProspecto vwClientesProspecto, Cotizaciones cotizaciones,
			Date fechaExigibilidad, String primaNeta, Double iva,
			String fechaActual, String referenciaUnica, String contrato,
			String referencia, String esRia) {
		super();
		this.id = id;
		this.vwClientesProspecto = vwClientesProspecto;
		this.cotizaciones = cotizaciones;
		this.fechaExigibilidad = fechaExigibilidad;
		this.primaNeta = primaNeta;
		this.iva = iva;
		this.fechaActual = fechaActual;
		this.referenciaUnica = referenciaUnica;
		this.contrato = contrato;
		this.referencia = referencia;
		this.esRia = esRia;
	}

	public String getReferencia() {
		return this.referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getEsRia() {
		return esRia;
	}

	public void setEsRia(String esRia) {
		this.esRia = esRia;
	}

	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}

	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}

	public Cotizaciones getCotizaciones() {
		return cotizaciones;
	}

	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

}