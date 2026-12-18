package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTBitFactura entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTBitFacturaHist implements java.io.Serializable {

	// Fields

	private Long idBitFactura;
	private Long idFactura;
	private String statusFactura;
	private String descripcion;
	private Date fechaEmision;

	// Constructors

	/** default constructor */
	public FmatfTBitFacturaHist() {
	}

	/** minimal constructor */
	public FmatfTBitFacturaHist(Long idBitFactura, String descripcion) {
		this.idBitFactura = idBitFactura;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public FmatfTBitFacturaHist(Long idBitFactura, Long idFactura, String statusFactura, String descripcion, Date fechaEmision) {
		this.idBitFactura = idBitFactura;
		this.idFactura = idFactura;
		this.statusFactura = statusFactura;
		this.descripcion = descripcion;
		this.fechaEmision = fechaEmision;
	}

	// Property accessors

	public Long getIdBitFactura() {
		return this.idBitFactura;
	}

	public void setIdBitFactura(Long idBitFactura) {
		this.idBitFactura = idBitFactura;
	}

	public Long getIdFactura() {
		return this.idFactura;
	}

	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}

	public String getStatusFactura() {
		return this.statusFactura;
	}

	public void setStatusFactura(String statusFactura) {
		this.statusFactura = statusFactura;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaEmision() {
		return this.fechaEmision;
	}

	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}

}