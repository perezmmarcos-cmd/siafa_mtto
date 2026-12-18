package finanmadrid.persistencia.pojo;
// default package



/**
 * FmatfTMatrizBCScoreId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTMatrizBCScoreId  implements java.io.Serializable {


    // Fields    

     /**
	 * 
	 */
	private static final long serialVersionUID = -2307412099516522078L;
	private FmatfTCatNvoDictamen dictamenBase;
     private Integer puntajeInicial;
     private Integer puntajeFinal;
     private Integer idRol;


    // Constructors

    /** default constructor */
    public FmatfTMatrizBCScoreId() {
    }

    
    /** full constructor */
    public FmatfTMatrizBCScoreId(FmatfTCatNvoDictamen dictamenBase, Integer puntajeInicial, Integer puntajeFinal) {
        this.dictamenBase = dictamenBase;
        this.puntajeInicial = puntajeInicial;
        this.puntajeFinal = puntajeFinal;
    }

   
    // Property accessors


    public Integer getPuntajeInicial() {
        return this.puntajeInicial;
    }
    
    public FmatfTCatNvoDictamen getDictamenBase() {
		return dictamenBase;
	}


	public void setDictamenBase(FmatfTCatNvoDictamen dictamenBase) {
		this.dictamenBase = dictamenBase;
	}


	public void setPuntajeInicial(Integer puntajeInicial) {
        this.puntajeInicial = puntajeInicial;
    }

    public Integer getPuntajeFinal() {
        return this.puntajeFinal;
    }
    
    public void setPuntajeFinal(Integer puntajeFinal) {
        this.puntajeFinal = puntajeFinal;
    }
   
   public Integer getIdRol() {
		return idRol;
	}
	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((dictamenBase == null) ? 0 : dictamenBase.hashCode());
		result = prime * result + ((idRol == null) ? 0 : idRol.hashCode());
		result = prime * result
				+ ((puntajeFinal == null) ? 0 : puntajeFinal.hashCode());
		result = prime * result
				+ ((puntajeInicial == null) ? 0 : puntajeInicial.hashCode());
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
		FmatfTMatrizBCScoreId other = (FmatfTMatrizBCScoreId) obj;
		if (dictamenBase == null) {
			if (other.dictamenBase != null)
				return false;
		} else if (!dictamenBase.equals(other.dictamenBase))
			return false;
		if (idRol == null) {
			if (other.idRol != null)
				return false;
		} else if (!idRol.equals(other.idRol))
			return false;
		if (puntajeFinal == null) {
			if (other.puntajeFinal != null)
				return false;
		} else if (!puntajeFinal.equals(other.puntajeFinal))
			return false;
		if (puntajeInicial == null) {
			if (other.puntajeInicial != null)
				return false;
		} else if (!puntajeInicial.equals(other.puntajeInicial))
			return false;
		return true;
	}
}