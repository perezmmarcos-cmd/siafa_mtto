package finanmadrid.persistencia.pojo;
// default package



/**
 * FmatfTCruceDictamenes entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCruceDictamenes  implements java.io.Serializable {


    // Fields    

     /**
	 * 
	 */
	private static final long serialVersionUID = 4947718957151270652L;
	private FmatfTCruceDictamenesId id;
     private FmatfTCatNvoDictamen dictamenFinal;


    // Constructors

    /** default constructor */
    public FmatfTCruceDictamenes() {
    }

    
    /** full constructor */
    public FmatfTCruceDictamenes(FmatfTCruceDictamenesId id, FmatfTCatNvoDictamen fmatfTCatNvoDictamenByIdDictamenFinal) {
        this.id = id;
        this.dictamenFinal = fmatfTCatNvoDictamenByIdDictamenFinal;
    }

   
    // Property accessors

    public FmatfTCruceDictamenesId getId() {
        return this.id;
    }
    
    public void setId(FmatfTCruceDictamenesId id) {
        this.id = id;
    }


	public FmatfTCatNvoDictamen getDictamenFinal() {
		return dictamenFinal;
	}


	public void setDictamenFinal(FmatfTCatNvoDictamen dictamenFinal) {
		this.dictamenFinal = dictamenFinal;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((dictamenFinal == null) ? 0 : dictamenFinal.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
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
		FmatfTCruceDictamenes other = (FmatfTCruceDictamenes) obj;
		if (dictamenFinal == null) {
			if (other.dictamenFinal != null)
				return false;
		} else if (!dictamenFinal.equals(other.dictamenFinal))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

}