package finanmadrid.persistencia.pojo;
// default package



/**
 * FmatfTCruceDictamenesId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCruceDictamenesId  implements java.io.Serializable {

    // Fields    

     /**
	 * 
	 */
	private static final long serialVersionUID = -6307412099516522078L;

	private FmatfTCatNvoDictamen dictamenTitular;
	private FmatfTCatNvoDictamen dictamenAval;

    // Constructors

    /** default constructor */
    public FmatfTCruceDictamenesId() {
    }

	public FmatfTCruceDictamenesId(FmatfTCatNvoDictamen dictamenTitular,
			FmatfTCatNvoDictamen dictamenAval) {
		super();
		this.dictamenTitular = dictamenTitular;
		this.dictamenAval = dictamenAval;
	}

	public FmatfTCatNvoDictamen getDictamenTitular() {
		return dictamenTitular;
	}

	public void setDictamenTitular(FmatfTCatNvoDictamen dictamenTitular) {
		this.dictamenTitular = dictamenTitular;
	}

	public FmatfTCatNvoDictamen getDictamenAval() {
		return dictamenAval;
	}

	public void setDictamenAval(FmatfTCatNvoDictamen dictamenAval) {
		this.dictamenAval = dictamenAval;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((dictamenAval == null) ? 0 : dictamenAval.hashCode());
		result = prime * result
				+ ((dictamenTitular == null) ? 0 : dictamenTitular.hashCode());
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
		FmatfTCruceDictamenesId other = (FmatfTCruceDictamenesId) obj;
		if (dictamenAval == null) {
			if (other.dictamenAval != null)
				return false;
		} else if (!dictamenAval.equals(other.dictamenAval))
			return false;
		if (dictamenTitular == null) {
			if (other.dictamenTitular != null)
				return false;
		} else if (!dictamenTitular.equals(other.dictamenTitular))
			return false;
		return true;
	}
	
}