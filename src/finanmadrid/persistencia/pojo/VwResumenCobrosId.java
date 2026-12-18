package finanmadrid.persistencia.pojo;


/**
 * VwResumenCobrosId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwResumenCobrosId implements java.io.Serializable {

	// Fields
	
	private String numeroContrato;
	private Long numeroRecibo;

	// Constructors

	/** default constructor */
	public VwResumenCobrosId() {
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public VwResumenCobrosId(String numeroContrato, Long numeroRecibo) {
		this.numeroContrato = numeroContrato;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((numeroContrato == null) ? 0 : numeroContrato.hashCode());
		result = prime * result
				+ ((numeroRecibo == null) ? 0 : numeroRecibo.hashCode());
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
		final VwResumenCobrosId other = (VwResumenCobrosId) obj;
		if (numeroContrato == null) {
			if (other.numeroContrato != null)
				return false;
		} else if (!numeroContrato.equals(other.numeroContrato))
			return false;
		if (numeroRecibo == null) {
			if (other.numeroRecibo != null)
				return false;
		} else if (!numeroRecibo.equals(other.numeroRecibo))
			return false;
		return true;
	}

	
}