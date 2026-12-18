package finanmadrid.persistencia.pojo.reportes.eprc;



/**
 * FmatfTEprcComercialId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEprcCibcoComercialId  implements java.io.Serializable {


    // Fields    

	/**
	 * 
	 */
	private static final long serialVersionUID = -6181643034722135928L;
	private Long idPeriodo;
     private Long idOper;


    // Constructors

    /** default constructor */
    public FmatfTEprcCibcoComercialId() {
    }

    
    /** full constructor */
    public FmatfTEprcCibcoComercialId(Long idPeriodo, Long idOper) {
        this.idPeriodo = idPeriodo;
        this.idOper = idOper;
    }

   
    // Property accessors

    public Long getIdPeriodo() {
        return this.idPeriodo;
    }
    
    public void setIdPeriodo(Long idPeriodo) {
        this.idPeriodo = idPeriodo;
    }

    public Long getIdOper() {
        return this.idOper;
    }
    
    public void setIdOper(Long idOper) {
        this.idOper = idOper;
    }
   



   public boolean equals(Object other) {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof FmatfTEprcCibcoComercialId) ) return false;
		 FmatfTEprcCibcoComercialId castOther = ( FmatfTEprcCibcoComercialId ) other; 
         
		 return ( (this.getIdPeriodo()==castOther.getIdPeriodo()) || ( this.getIdPeriodo()!=null && castOther.getIdPeriodo()!=null && this.getIdPeriodo().equals(castOther.getIdPeriodo()) ) )
 && ( (this.getIdOper()==castOther.getIdOper()) || ( this.getIdOper()!=null && castOther.getIdOper()!=null && this.getIdOper().equals(castOther.getIdOper()) ) );
   }
   
   public int hashCode() {
         int result = 17;
         
         result = 37 * result + ( getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode() );
         result = 37 * result + ( getIdOper() == null ? 0 : this.getIdOper().hashCode() );
         return result;
   }   





}