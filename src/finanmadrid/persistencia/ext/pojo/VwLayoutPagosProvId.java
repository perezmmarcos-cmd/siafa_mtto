package finanmadrid.persistencia.ext.pojo;


/**
 * VwLayoutPagosProvId entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VwLayoutPagosProvId implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	// Fields

	private String numeroContrato;
	private Long idAccesorioFinanciado;
	private Long idProveedor;
	// Constructors

	/** default constructor */
	public VwLayoutPagosProvId() {
	}

	// Property accessors
	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public VwLayoutPagosProvId(String numeroContrato,
			Long idAccesorioFinanciado, Long idProveedor) {
		super();
		this.numeroContrato = numeroContrato;
		this.idAccesorioFinanciado = idAccesorioFinanciado;
		this.idProveedor = idProveedor;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}	

	public Long getIdAccesorioFinanciado() {
		return this.idAccesorioFinanciado;
	}

	public void setIdAccesorioFinanciado(Long idAccesorioFinanciado) {
		this.idAccesorioFinanciado = idAccesorioFinanciado;
	}

	public Long getIdProveedor() {
		return idProveedor;
	}

	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((idAccesorioFinanciado == null) ? 0 : idAccesorioFinanciado
						.hashCode());
		result = prime * result
				+ ((idProveedor == null) ? 0 : idProveedor.hashCode());
		result = prime * result
				+ ((numeroContrato == null) ? 0 : numeroContrato.hashCode());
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
		VwLayoutPagosProvId other = (VwLayoutPagosProvId) obj;
		if (idAccesorioFinanciado == null) {
			if (other.idAccesorioFinanciado != null)
				return false;
		} else if (!idAccesorioFinanciado.equals(other.idAccesorioFinanciado))
			return false;
		if (idProveedor == null) {
			if (other.idProveedor != null)
				return false;
		} else if (!idProveedor.equals(other.idProveedor))
			return false;
		if (numeroContrato == null) {
			if (other.numeroContrato != null)
				return false;
		} else if (!numeroContrato.equals(other.numeroContrato))
			return false;
		return true;
	}

	
}