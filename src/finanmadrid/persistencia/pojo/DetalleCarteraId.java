package finanmadrid.persistencia.pojo;

/**
 * DetalleCarteraId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class DetalleCarteraId implements java.io.Serializable 
{
	public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }

	private FmatfTHistoricoCartera fmatfTHistoricoCartera;
	private Operaciones operaciones;

	// Constructors

	/** default constructor */
	public DetalleCarteraId() {
	}

	public FmatfTHistoricoCartera getFmatfTHistoricoCartera() {
		return fmatfTHistoricoCartera;
	}

	public void setFmatfTHistoricoCartera(
			FmatfTHistoricoCartera fmatfTHistoricoCartera) {
		this.fmatfTHistoricoCartera = fmatfTHistoricoCartera;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public DetalleCarteraId(FmatfTHistoricoCartera fmatfTHistoricoCartera,
			Operaciones operaciones) {
		super();
		this.fmatfTHistoricoCartera = fmatfTHistoricoCartera;
		this.operaciones = operaciones;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((fmatfTHistoricoCartera == null) ? 0
						: fmatfTHistoricoCartera.hashCode());
		result = prime * result
				+ ((operaciones == null) ? 0 : operaciones.hashCode());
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
		DetalleCarteraId other = (DetalleCarteraId) obj;
		if (fmatfTHistoricoCartera == null) {
			if (other.fmatfTHistoricoCartera != null)
				return false;
		} else if (!fmatfTHistoricoCartera.equals(other.fmatfTHistoricoCartera))
			return false;
		if (operaciones == null) {
			if (other.operaciones != null)
				return false;
		} else if (!operaciones.equals(other.operaciones))
			return false;
		return true;
	}


}