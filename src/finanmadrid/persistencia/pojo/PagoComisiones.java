package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * PagoComisiones entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class PagoComisiones implements java.io.Serializable {

	// Fields

	private Long idPagoComision;
	private CatFormasPago catFormasPago;
	private RelComisionistaOperaciones relComisionistaOperaciones;
	private Double importePago;
	private Date fechaPago;
	private Byte aux;

	// Constructors

	/** default constructor */
	public PagoComisiones() {
	}

	/** minimal constructor */
	public PagoComisiones(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}

	/** full constructor */
	public PagoComisiones(Long idPagoComision, CatFormasPago catFormasPago,
			RelComisionistaOperaciones relComisionistaOperaciones,
			Double importePago, Date fechaPago, Byte aux) {
		this.idPagoComision = idPagoComision;
		this.catFormasPago = catFormasPago;
		this.relComisionistaOperaciones = relComisionistaOperaciones;
		this.importePago = importePago;
		this.fechaPago = fechaPago;
		this.aux = aux;
	}

	// Property accessors

	public Long getIdPagoComision() {
		return this.idPagoComision;
	}

	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}

	public CatFormasPago getCatFormasPago() {
		return this.catFormasPago;
	}

	public void setCatFormasPago(CatFormasPago catFormasPago) {
		this.catFormasPago = catFormasPago;
	}

	public RelComisionistaOperaciones getRelComisionistaOperaciones() {
		return this.relComisionistaOperaciones;
	}

	public void setRelComisionistaOperaciones(
			RelComisionistaOperaciones relComisionistaOperaciones) {
		this.relComisionistaOperaciones = relComisionistaOperaciones;
	}

	public Double getImportePago() {
		return this.importePago;
	}

	public void setImportePago(Double importePago) {
		this.importePago = importePago;
	}

	public Date getFechaPago() {
		return this.fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Byte getAux() {
		return this.aux;
	}

	public void setAux(Byte aux) {
		this.aux = aux;
	}

}