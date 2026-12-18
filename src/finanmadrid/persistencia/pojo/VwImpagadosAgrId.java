package finanmadrid.persistencia.pojo;


/**
 * VwImpagadosAgrId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwImpagadosAgrId implements java.io.Serializable {

	// Fields

	private String recibo;
	private Integer idOper;

	// Constructors

	/** default constructor */
	public VwImpagadosAgrId() {
	}



	public String getRecibo() {
		return this.recibo;
	}

	public void setRecibo(String recibo) {
		this.recibo = recibo;
	}


	public Integer getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Integer idOper) {
		this.idOper = idOper;
	}



	public VwImpagadosAgrId(String recibo, Integer idOper) {
		super();
		this.recibo = recibo;
		this.idOper = idOper;
	}



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idOper == null) ? 0 : idOper.hashCode());
		result = prime * result + ((recibo == null) ? 0 : recibo.hashCode());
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
		VwImpagadosAgrId other = (VwImpagadosAgrId) obj;
		if (idOper == null) {
			if (other.idOper != null)
				return false;
		} else if (!idOper.equals(other.idOper))
			return false;
		if (recibo == null) {
			if (other.recibo != null)
				return false;
		} else if (!recibo.equals(other.recibo))
			return false;
		return true;
	}


}