package finanmadrid.persistencia.ext.pojo;

/**
 * VwRecibosDia6Id entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwRecibosDia6Id implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Long numeroRecibo;
	

	// Constructors

	/** default constructor */
	public VwRecibosDia6Id() {
	}

	/** full constructor */
	public VwRecibosDia6Id(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;

	}

	// Property accessors

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idOper == null) ? 0 : idOper.hashCode());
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
		final VwRecibosDia6Id other = (VwRecibosDia6Id) obj;
		if (idOper == null) {
			if (other.idOper != null)
				return false;
		} else if (!idOper.equals(other.idOper))
			return false;
		if (numeroRecibo == null) {
			if (other.numeroRecibo != null)
				return false;
		} else if (!numeroRecibo.equals(other.numeroRecibo))
			return false;
		return true;
	}

	
}