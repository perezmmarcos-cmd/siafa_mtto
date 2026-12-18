package finanmadrid.persistencia.pojo;

/**
 * VwProspectosTelefonoId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwProspectosTelefonoId implements java.io.Serializable {

	// Fields

	private ProspectoOperaciones prospectoOperaciones;
	private Telefonos telefonos;


	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Telefonos getTelefonos() {
		return telefonos;
	}

	public void setTelefonos(Telefonos telefonos) {
		this.telefonos = telefonos;
	}

	public VwProspectosTelefonoId(ProspectoOperaciones prospectoOperaciones,
			Telefonos telefonos) {
		super();
		this.prospectoOperaciones = prospectoOperaciones;
		this.telefonos = telefonos;
	}
	
	public VwProspectosTelefonoId() {
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwProspectosTelefonoId))
			return false;
		VwProspectosTelefonoId castOther = (VwProspectosTelefonoId) other;

		return ((this.getProspectoOperaciones() == castOther.getProspectoOperaciones()) || (this
				.getProspectoOperaciones() != null
				&& castOther.getProspectoOperaciones() != null && this.getProspectoOperaciones()
				.equals(castOther.getProspectoOperaciones())))
				&& ((this.getTelefonos() == castOther.getTelefonos()) || (this
						.getTelefonos() != null
						&& castOther.getTelefonos() != null && this
						.getTelefonos().equals(castOther.getTelefonos())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getProspectoOperaciones() == null ? 0 : this.getProspectoOperaciones()
						.hashCode());
		result = 37
				* result
				+ (getTelefonos() == null ? 0 : this.getTelefonos()
						.hashCode());
		return result;
	}

}