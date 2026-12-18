package finanmadrid.persistencia.pojo;



/**
 * CatTransaccionesId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatTransaccionesId  implements java.io.Serializable {


    // Fields    

     private Long idTransaccion;
     private Long idProceso;


    // Constructors

    /** default constructor */
    public CatTransaccionesId() {
    }

    
    /** full constructor */
    public CatTransaccionesId(Long idTransaccion, Long idProceso) {
        this.idTransaccion = idTransaccion;
        this.idProceso = idProceso;
    }

   
    // Property accessors

    public Long getIdTransaccion() {
        return this.idTransaccion;
    }
    
    public void setIdTransaccion(Long idTransaccion) {
        this.idTransaccion = idTransaccion;
    }

    public Long getIdProceso() {
        return this.idProceso;
    }
    
    public void setIdProceso(Long idProceso) {
        this.idProceso = idProceso;
    }
   



   public boolean equals(Object other) {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof CatTransaccionesId) ) return false;
		 CatTransaccionesId castOther = ( CatTransaccionesId ) other; 
         
		 return ( (this.getIdTransaccion()==castOther.getIdTransaccion()) || ( this.getIdTransaccion()!=null && castOther.getIdTransaccion()!=null && this.getIdTransaccion().equals(castOther.getIdTransaccion()) ) )
 && ( (this.getIdProceso()==castOther.getIdProceso()) || ( this.getIdProceso()!=null && castOther.getIdProceso()!=null && this.getIdProceso().equals(castOther.getIdProceso()) ) );
   }
   
   public int hashCode() {
         int result = 17;
         
         result = 37 * result + ( getIdTransaccion() == null ? 0 : this.getIdTransaccion().hashCode() );
         result = 37 * result + ( getIdProceso() == null ? 0 : this.getIdProceso().hashCode() );
         return result;
   }   





}