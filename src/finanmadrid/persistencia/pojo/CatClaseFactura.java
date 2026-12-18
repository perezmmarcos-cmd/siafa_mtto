package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatClaseFactura entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatClaseFactura implements java.io.Serializable {

	// Fields

	private Long idClaseFactura;
	private String claseFactura;
	private Set<Factura> facturas = new HashSet<Factura>(0);

	// Constructors

	/** default constructor */
	public CatClaseFactura() {
	}

	/** minimal constructor */
	public CatClaseFactura(Long idClaseFactura) {
		this.idClaseFactura = idClaseFactura;
	}

	/** full constructor */
	public CatClaseFactura(Long idClaseFactura, String claseFactura, Set<Factura> facturas) {
		this.idClaseFactura = idClaseFactura;
		this.claseFactura = claseFactura;
		this.facturas = facturas;
	}

	// Property accessors

	public Long getIdClaseFactura() {
		return this.idClaseFactura;
	}

	public void setIdClaseFactura(Long idClaseFactura) {
		this.idClaseFactura = idClaseFactura;
	}

	public String getClaseFactura() {
		return this.claseFactura;
	}

	public void setClaseFactura(String claseFactura) {
		this.claseFactura = claseFactura;
	}

	public Set<Factura> getFacturas() {
		return this.facturas;
	}

	public void setFacturas(Set<Factura> facturas) {
		this.facturas = facturas;
	}

}