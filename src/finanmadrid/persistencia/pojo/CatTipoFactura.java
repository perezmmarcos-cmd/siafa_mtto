package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatTipoFactura entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatTipoFactura implements java.io.Serializable {

	// Fields

	private Long idTipoFactura;
	private String tipoFactura;
	private Set<Factura> facturas = new HashSet<Factura>(0);

	// Constructors

	/** default constructor */
	public CatTipoFactura() {
	}

	/** minimal constructor */
	public CatTipoFactura(Long idTipoFactura) {
		this.idTipoFactura = idTipoFactura;
	}

	/** full constructor */
	public CatTipoFactura(Long idTipoFactura, String tipoFactura, Set<Factura> facturas) {
		this.idTipoFactura = idTipoFactura;
		this.tipoFactura = tipoFactura;
		this.facturas = facturas;
	}

	// Property accessors

	public Long getIdTipoFactura() {
		return this.idTipoFactura;
	}

	public void setIdTipoFactura(Long idTipoFactura) {
		this.idTipoFactura = idTipoFactura;
	}

	public String getTipoFactura() {
		return this.tipoFactura;
	}

	public void setTipoFactura(String tipoFactura) {
		this.tipoFactura = tipoFactura;
	}

	public Set<Factura> getFacturas() {
		return this.facturas;
	}

	public void setFacturas(Set<Factura> facturas) {
		this.facturas = facturas;
	}

}