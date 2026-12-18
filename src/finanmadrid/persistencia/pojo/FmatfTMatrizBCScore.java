package finanmadrid.persistencia.pojo;
// default package



/**
 * FmatfTMatrizBCScore entity. @author MyEclipse Persistence Tools
 */

public class FmatfTMatrizBCScore  implements java.io.Serializable {


    // Fields    

     /**
	 * 
	 */
	private static final long serialVersionUID = 4947718957151280652L;
	private FmatfTMatrizBCScoreId id;
     private FmatfTCatNvoDictamen dictamenFinal;


    // Constructors

    /** default constructor */
    public FmatfTMatrizBCScore() {
    }

    
    /** full constructor */
    public FmatfTMatrizBCScore(FmatfTMatrizBCScoreId id, FmatfTCatNvoDictamen fmatfTCatNvoDictamenByIdDictamenFinal) {
        this.id = id;
        this.dictamenFinal = fmatfTCatNvoDictamenByIdDictamenFinal;
    }

   
    // Property accessors

    public FmatfTMatrizBCScoreId getId() {
        return this.id;
    }
    
    public void setId(FmatfTMatrizBCScoreId id) {
        this.id = id;
    }


	public FmatfTCatNvoDictamen getDictamenFinal() {
		return dictamenFinal;
	}


	public void setDictamenFinal(FmatfTCatNvoDictamen dictamenFinal) {
		this.dictamenFinal = dictamenFinal;
	}

}