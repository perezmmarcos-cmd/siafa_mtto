package finanmadrid.persistencia.pojo;

/**
 * CobrosPenalizacionId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CobrosPenalizacionId implements java.io.Serializable {

	// Fields

	private DetCobros detCobros;
	private Penalizaciones penalizaciones;

	// Constructors

	/** default constructor */
	public CobrosPenalizacionId() {
	}

	/** full constructor */
	public CobrosPenalizacionId(DetCobros detCobros,
			Penalizaciones penalizaciones) {
		this.detCobros = detCobros;
		this.penalizaciones = penalizaciones;
	}

	// Property accessors

	public DetCobros getDetCobros() {
		return this.detCobros;
	}

	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}

	public Penalizaciones getPenalizaciones() {
		return this.penalizaciones;
	}

	public void setPenalizaciones(Penalizaciones penalizaciones) {
		this.penalizaciones = penalizaciones;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof CobrosPenalizacionId))
			return false;
		CobrosPenalizacionId castOther = (CobrosPenalizacionId) other;

		return ((this.getDetCobros() == castOther.getDetCobros()) || (this
				.getDetCobros() != null
				&& castOther.getDetCobros() != null && this.getDetCobros()
				.equals(castOther.getDetCobros())))
				&& ((this.getPenalizaciones() == castOther.getPenalizaciones()) || (this
						.getPenalizaciones() != null
						&& castOther.getPenalizaciones() != null && this
						.getPenalizaciones().equals(
								castOther.getPenalizaciones())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getDetCobros() == null ? 0 : this.getDetCobros().hashCode());
		result = 37
				* result
				+ (getPenalizaciones() == null ? 0 : this.getPenalizaciones()
						.hashCode());
		return result;
	}

}