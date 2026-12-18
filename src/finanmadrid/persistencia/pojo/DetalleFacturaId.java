package finanmadrid.persistencia.pojo;




/**
 * DetalleFacturaId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class DetalleFacturaId implements java.io.Serializable {

	// Fields
	private Long idDetalle;
	private Factura factura;
	// Constructors

	/** default constructor */
	public DetalleFacturaId() {
	}

	/** full constructor */
	public DetalleFacturaId(Long idDetalle, Factura factura) {
		this.idDetalle = idDetalle;
		this.factura = factura;
		
	}

	// Property accessors

	public Long getIdDetalle() {
		return this.idDetalle;
	}

	public void setIdDetalle(Long idDetalle) {
		this.idDetalle = idDetalle;
	}

	public Factura getFactura() {
		return this.factura;
	}

	public void setFactura(Factura factura) {
		this.factura = factura;
	}

	

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof DetalleFacturaId))
			return false;
		DetalleFacturaId castOther = (DetalleFacturaId) other;

		return ((this.getIdDetalle() == castOther.getIdDetalle()) || (this.getIdDetalle() != null && castOther.getIdDetalle() != null && this.getIdDetalle().equals(castOther.getIdDetalle())))
				&& ((this.getFactura() == castOther.getFactura()) || (this.getFactura() != null && castOther.getFactura() != null && this.getFactura().equals(castOther.getFactura())))
				
				;
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdDetalle() == null ? 0 : this.getIdDetalle().hashCode());
		result = 37 * result + (getFactura() == null ? 0 : this.getFactura().hashCode());
		
		return result;
	}

}