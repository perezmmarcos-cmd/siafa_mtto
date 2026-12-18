package finanmadrid.persistencia.pojo;

/**
 * FmatfTEstadoCuentaId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEstadoCuentaId implements java.io.Serializable 
{
	private static final long serialVersionUID = 1L;
	private Operaciones operaciones;
	private Long idEstadoCuenta;

	
	public FmatfTEstadoCuentaId() {
		super();
	}

	public FmatfTEstadoCuentaId(Long idOper, Long idEstadoCuenta) {
		super();
		this.operaciones = new Operaciones(idOper);
		this.idEstadoCuenta = idEstadoCuenta;
	}

	
	public FmatfTEstadoCuentaId(Operaciones operaciones, Long idEstadoCuenta) {
		super();
		this.operaciones = operaciones;
		this.idEstadoCuenta = idEstadoCuenta;
	}

	// Constructors

	public Long getIdEstadoCuenta() {
		return this.idEstadoCuenta;
	}

	public void setIdEstadoCuenta(Long idEstadoCuenta) {
		this.idEstadoCuenta = idEstadoCuenta;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((idEstadoCuenta == null) ? 0 : idEstadoCuenta.hashCode());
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
		FmatfTEstadoCuentaId other = (FmatfTEstadoCuentaId) obj;
		if (idEstadoCuenta == null) {
			if (other.idEstadoCuenta != null)
				return false;
		} else if (!idEstadoCuenta.equals(other.idEstadoCuenta))
			return false;
		if (operaciones == null) {
			if (other.operaciones != null)
				return false;
		} else if (!operaciones.equals(other.operaciones))
			return false;
		return true;
	}
}