package finanmadrid.persistencia.pojo;

/**
 * RelCarteraOperacionesId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class RelCarteraOperacionesId implements java.io.Serializable {

	// Fields

	private RelDetalleCartera relDetalleCartera;
	private EmpresasCartera empresasCartera;

	// Constructors

	/** default constructor */
	public RelCarteraOperacionesId() {
	}

	public RelDetalleCartera getRelDetalleCartera() {
		return relDetalleCartera;
	}

	public void setRelDetalleCartera(RelDetalleCartera relDetalleCartera) {
		this.relDetalleCartera = relDetalleCartera;
	}

	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public RelCarteraOperacionesId(RelDetalleCartera relDetalleCartera,
			EmpresasCartera empresasCartera) {
		super();
		this.relDetalleCartera = relDetalleCartera;
		this.empresasCartera = empresasCartera;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((empresasCartera == null) ? 0 : empresasCartera.hashCode());
		result = prime
				* result
				+ ((relDetalleCartera == null) ? 0 : relDetalleCartera
						.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RelCarteraOperacionesId other = (RelCarteraOperacionesId) obj;
		if (empresasCartera == null) {
			if (other.empresasCartera != null)
				return false;
		} else if (!empresasCartera.equals(other.empresasCartera))
			return false;
		if (relDetalleCartera == null) {
			if (other.relDetalleCartera != null)
				return false;
		} else if (!relDetalleCartera.equals(other.relDetalleCartera))
			return false;
		return true;
	}
}