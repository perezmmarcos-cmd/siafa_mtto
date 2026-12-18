package finanmadrid.persistencia.pojo;

/**
 * RelCarteraEmpresaId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelCarteraEmpresaId implements java.io.Serializable {

	// Fields

	private Cartera cartera;
	private EmpresasCartera empresasCartera;

	// Constructors

	/** default constructor */
	public RelCarteraEmpresaId() {
	}

	/** full constructor */
	public RelCarteraEmpresaId(Cartera cartera, EmpresasCartera empresasCartera) {
		this.cartera = cartera;
		this.empresasCartera = empresasCartera;
	}
	
	public RelCarteraEmpresaId(final Short idCartera, final Integer idEmpresaCartera) {
		this.cartera = new Cartera(idCartera);
		this.empresasCartera = new EmpresasCartera(idEmpresaCartera);
	}

	// Property accessors

	public Cartera getCartera() {
		return this.cartera;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public EmpresasCartera getEmpresasCartera() {
		return this.empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof RelCarteraEmpresaId))
			return false;
		RelCarteraEmpresaId castOther = (RelCarteraEmpresaId) other;

		return ((this.getCartera() == castOther.getCartera()) || (this
				.getCartera() != null
				&& castOther.getCartera() != null && this.getCartera().equals(
				castOther.getCartera())))
				&& ((this.getEmpresasCartera() == castOther
						.getEmpresasCartera()) || (this.getEmpresasCartera() != null
						&& castOther.getEmpresasCartera() != null && this
						.getEmpresasCartera().equals(
								castOther.getEmpresasCartera())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getCartera() == null ? 0 : this.getCartera().hashCode());
		result = 37
				* result
				+ (getEmpresasCartera() == null ? 0 : this.getEmpresasCartera()
						.hashCode());
		return result;
	}

}