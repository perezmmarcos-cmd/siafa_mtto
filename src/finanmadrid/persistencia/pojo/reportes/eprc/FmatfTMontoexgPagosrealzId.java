package finanmadrid.persistencia.pojo.reportes.eprc;



/**
 * FmatfTMontoexgPagosrealzId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTMontoexgPagosrealzId  implements java.io.Serializable {


	/**
	* 
	*/
	private static final long serialVersionUID = 2456279867214665845L;
	
	// Fields
	private Long idOper;
	private Long idPeriodo;


    // Constructors

    /** default constructor */
    public FmatfTMontoexgPagosrealzId() {
    }

    
    /** full constructor */
    public FmatfTMontoexgPagosrealzId(Long idOper, Long idPeriodo) {
    	this.idOper = idOper;
        this.idPeriodo = idPeriodo;
    }

   
    // Property accessors


    public Long getIdPeriodo() {
        return this.idPeriodo;
    }
    
    public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public void setIdPeriodo(Long idPeriodo) {
        this.idPeriodo = idPeriodo;
    }
   



   public boolean equals(Object other) {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof FmatfTMontoexgPagosrealzId) ) return false;
		 FmatfTMontoexgPagosrealzId castOther = ( FmatfTMontoexgPagosrealzId ) other; 
         
		 return ( (this.getIdOper()==castOther.getIdOper()) || ( this.getIdOper()!=null && castOther.getIdOper()!=null && this.getIdOper().equals(castOther.getIdOper()) ) )
  && ( (this.getIdPeriodo()==castOther.getIdPeriodo()) || ( this.getIdPeriodo()!=null && castOther.getIdPeriodo()!=null && this.getIdPeriodo().equals(castOther.getIdPeriodo()) ) );
   }
   
   public int hashCode() {
         int result = 17;
         
         result = 37 * result + ( getIdOper() == null ? 0 : this.getIdOper().hashCode() );
         result = 37 * result + ( getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode() );
         return result;
   }   





}