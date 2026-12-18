package finanmadrid.persistencia.pojo;

import java.math.BigDecimal;

/**
 * DetalleFactura entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class DetalleFactura implements java.io.Serializable {

	// Fields

	private DetalleFacturaId id;
	private Factura factura;
	private Operaciones operacion;
	private Long idOper;
	private Long numRecibo;
//	private BigDecimal intereses;
//	private BigDecimal iva;
//	private BigDecimal idContabilidad;
	private Double intereses;
	private Double iva;
	private Long idContabilidad;	
	private FmatfTCatConceptosFact idConceptoFact;
	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumRecibo() {
		return numRecibo;
	}

	public void setNumRecibo(Long numRecibo) {
		this.numRecibo = numRecibo;
	}

//	public BigDecimal getIntereses() {
//		return intereses;
//	}
//
//	public void setIntereses(BigDecimal intereses) {
//		this.intereses = intereses;
//	}
//
//	public BigDecimal getIva() {
//		return iva;
//	}
//
//	public void setIva(BigDecimal iva) {
//		this.iva = iva;
//	}
//
//	public BigDecimal getIdContabilidad() {
//		return idContabilidad;
//	}
//
//	public void setIdContabilidad(BigDecimal idContabilidad) {
//		this.idContabilidad = idContabilidad;
//	}

	public Double getIntereses() {
		return intereses;
	}

	public void setIntereses(Double intereses) {
		this.intereses = intereses;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Long getIdContabilidad() {
		return idContabilidad;
	}

	public void setIdContabilidad(Long idContabilidad) {
		this.idContabilidad = idContabilidad;
	}	
	
	
	// Constructors

	public Operaciones getOperacion() {
		return operacion;
	}

	public void setOperacion(Operaciones operacion) {
		this.operacion = operacion;
	}

	/** default constructor */
	public DetalleFactura() {
	}

	/** minimal constructor */
	public DetalleFactura(DetalleFacturaId id) {
		this.id = id;
	}

	/** full constructor */
	public DetalleFactura(DetalleFacturaId id, Factura factura) {
		this.id = id;
		this.factura = factura;
	}

	// Property accessors

	public DetalleFacturaId getId() {
		return this.id;
	}

	public void setId(DetalleFacturaId id) {
		this.id = id;
	}

	public Factura getFactura() {
		return this.factura;
	}

	public void setFactura(Factura factura) {
		this.factura = factura;
	}

	public FmatfTCatConceptosFact getIdConceptoFact() {
		return idConceptoFact;
	}

	public void setIdConceptoFact(FmatfTCatConceptosFact idConceptoFact) {
		this.idConceptoFact = idConceptoFact;
	}



}