package finanmadrid.persistencia.pojo.reportes.eprc;



/**
 * FmatfTEdosFinancierosId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEdosFinancierosId  implements java.io.Serializable {


	private static final long serialVersionUID = -4097716962799741220L;
	
	private Long tipoPersona;
     private Long idPersona;
     private Long idPeriodo;


    // Constructors

    /** default constructor */
    public FmatfTEdosFinancierosId() {
    }

    
    /** full constructor */
    public FmatfTEdosFinancierosId(Long tipoPersona, Long idPersona, Long idPeriodo) {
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
		 if ( !(other instanceof FmatfTEdosFinancierosId) ) return false;
		 FmatfTEdosFinancierosId castOther = ( FmatfTEdosFinancierosId ) other; 
         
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