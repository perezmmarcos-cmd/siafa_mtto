package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTRptDetFactura entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class FmatfTRptDetFactura implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -8365699154600281708L;
	private FmatfTRptDetFacturaId id;
	private Long idFactura;
	private Long folioFactura;
	private Date fechaExigibilidad;
	private String numeroContrato;
	private Long numeroRecibo;
	private String concepto;
	private Double importe;
	private Double iva;
	private String nombre;
	private Date cobroFactura;
	private String status;

	// Constructors

	/** default constructor */
	public FmatfTRptDetFactura() {
	}

	/** minimal constructor */
	public FmatfTRptDetFactura(FmatfTRptDetFacturaId id, Long idFactura,
			String numeroContrato, String concepto, String status) {
		this.id = id;
		this.idFactura = idFactura;
		this.numeroContrato = numeroContrato;
		this.concepto = concepto;
		this.status = status;
	}

	/** full constructor */
	public FmatfTRptDetFactura(FmatfTRptDetFacturaId id, Long idFactura,
			Long folioFactura, Date fechaExigibilidad, String numeroContrato,
			Long numeroRecibo, String concepto, Double importe, Double iva,
			String nombre, Date cobroFactura, String status) {
		this.id = id;
		this.idFactura = idFactura;
		this.folioFactura = folioFactura;
		this.fechaExigibilidad = fechaExigibilidad;
		this.numeroContrato = numeroContrato;
		this.numeroRecibo = numeroRecibo;
		this.concepto = concepto;
		this.importe = importe;
		this.iva = iva;
		this.nombre = nombre;
		this.cobroFactura = cobroFactura;
		this.status = status;
	}

	// Property accessors

	public FmatfTRptDetFacturaId getId() {
		return this.id;
	}

	public void setId(FmatfTRptDetFacturaId id) {
		this.id = id;
	}

	public Long getIdFactura() {
		return this.idFactura;
	}

	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}

	public Long getFolioFactura() {
		return this.folioFactura;
	}

	public void setFolioFactura(Long folioFactura) {
		this.folioFactura = folioFactura;
	}

	public Date getFechaExigibilidad() {
		return this.fechaExigibilidad;
	}

	public void setFechaExigibilidad(Date fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}

	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public String getConcepto() {
		return this.concepto;
	}

	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Date getCobroFactura() {
		return this.cobroFactura;
	}

	public void setCobroFactura(Date cobroFactura) {
		this.cobroFactura = cobroFactura;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return the importe
	 */
	public Double getImporte() {
		return importe;
	}

	/**
	 * @param importe the importe to set
	 */
	public void setImporte(Double importe) {
		this.importe = importe;
	}

	/**
	 * @return the iva
	 */
	public Double getIva() {
		return iva;
	}

	/**
	 * @param iva the iva to set
	 */
	public void setIva(Double iva) {
		this.iva = iva;
	}

}