package finanmadrid.persistencia.pojo;

/**
 * VwProspectosDomicilioId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwProspectosDomicilioId implements java.io.Serializable {

	// Fields

	private ProspectoOperaciones prospectoOperaciones; 
	private Domicilios domicilios;

	// Constructors

	public VwProspectosDomicilioId(ProspectoOperaciones prospectoOperaciones,
			Domicilios domicilios) {
		super();
		this.prospectoOperaciones = prospectoOperaciones;
		this.domicilios = domicilios;
	}


	/** default constructor */
	public VwProspectosDomicilioId() {
	}


	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwProspectosDomicilioId))
			return false;
		VwProspectosDomicilioId castOther = (VwProspectosDomicilioId) other;

		return ((this.getProspectoOperaciones() == castOther.getProspectoOperaciones()) || (this
				.getProspectoOperaciones() != null
				&& castOther.getProspectoOperaciones() != null && this.getProspectoOperaciones()
				.equals(castOther.getProspectoOperaciones())))
				&& ((this.getDomicilios() == castOther.getDomicilios()) || (this
						.getDomicilios() != null
						&& castOther.getDomicilios() != null && this
						.getDomicilios().equals(castOther.getDomicilios())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getProspectoOperaciones() == null ? 0 : this.getProspectoOperaciones()
						.hashCode());
		result = 37
				* result
				+ (getDomicilios() == null ? 0 : this.getDomicilios()
						.hashCode());
		return result;
	}


	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}


	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}


	public Domicilios getDomicilios() {
		return domicilios;
	}


	public void setDomicilios(Domicilios domicilios) {
		this.domicilios = domicilios;
	}

}