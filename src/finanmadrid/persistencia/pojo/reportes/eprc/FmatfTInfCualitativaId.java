package finanmadrid.persistencia.pojo.reportes.eprc;



/**
 * FmatfTInfCualitativaId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTInfCualitativaId  implements java.io.Serializable {


    // Fields    

     /**
	 * 
	 */
	private static final long serialVersionUID = -5645504110333776380L;
	private Long tipoPersona;
     private Long idPersona;
     private Long idPeriodo;


    // Constructors

    /** default constructor */
    public FmatfTInfCualitativaId() {
    }

    
    /** full constructor */
    public FmatfTInfCualitativaId(Long tipoPersona, Long idPersona, Long idPeriodo) {
        this.tipoPersona = tipoPersona;
        this.idPersona = idPersona;
        this.idPeriodo = idPeriodo;
    }

   
    // Property accessors

    public Long getTipoPersona() {
        return this.tipoPersona;
    }
    
    public void setTipoPersona(Long tipoPersona) {
        this.tipoPersona = tipoPersona;
    }

    public Long getIdPersona() {
        return this.idPersona;
    }
    
    public void setIdPersona(Long idPersona) {
        this.idPersona = idPersona;
    }

    public Long getIdPeriodo() {
        return this.idPeriodo;
    }
    
    public void setIdPeriodo(Long idPeriodo) {
        this.idPeriodo = idPeriodo;
    }
   



   public boolean equals(Object other) {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof FmatfTInfCualitativaId) ) return false;
		 FmatfTInfCualitativaId castOther = ( FmatfTInfCualitativaId ) other; 
         
		 return ( (this.getTipoPersona()==castOther.getTipoPersona()) || ( this.getTipoPersona()!=null && castOther.getTipoPersona()!=null && this.getTipoPersona().equals(castOther.getTipoPersona()) ) )
 && ( (this.getIdPersona()==castOther.getIdPersona()) || ( this.getIdPersona()!=null && castOther.getIdPersona()!=null && this.getIdPersona().equals(castOther.getIdPersona()) ) )
 && ( (this.getIdPeriodo()==castOther.getIdPeriodo()) || ( this.getIdPeriodo()!=null && castOther.getIdPeriodo()!=null && this.getIdPeriodo().equals(castOther.getIdPeriodo()) ) );
   }
   
   public int hashCode() {
         int result = 17;
         
         result = 37 * result + ( getTipoPersona() == null ? 0 : this.getTipoPersona().hashCode() );
         result = 37 * result + ( getIdPersona() == null ? 0 : this.getIdPersona().hashCode() );
         result = 37 * result + ( getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode() );
         return result;
   }   





}