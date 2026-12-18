package finanmadrid.persistencia.pojo;



/**
 * Base100BuroId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class Base100BuroId  implements java.io.Serializable {


    // Fields    

     private Long idProsOper;
     private Integer cveProducto;
     private Long idPersona;
     private Short idRol;
     private Short idCredito;


    // Constructors

    /** default constructor */
    public Base100BuroId() {
    }

    
    /** full constructor */
    public Base100BuroId(Long idProsOper, Integer cveProducto, Long idPersona, Short idRol, Short idCredito) {
        this.idProsOper = idProsOper;
        this.cveProducto = cveProducto;
        this.idPersona = idPersona;
        this.idRol = idRol;
        this.idCredito = idCredito;
    }

   
    // Property accessors

    public Long getIdProsOper() {
        return this.idProsOper;
    }
    
    public void setIdProsOper(Long idProsOper) {
        this.idProsOper = idProsOper;
    }

    public Integer getCveProducto() {
        return this.cveProducto;
    }
    
    public void setCveProducto(Integer cveProducto) {
        this.cveProducto = cveProducto;
    }

    public Long getIdPersona() {
        return this.idPersona;
    }
    
    public void setIdPersona(Long idPersona) {
        this.idPersona = idPersona;
    }

    public Short getIdRol() {
        return this.idRol;
    }
    
    public void setIdRol(Short idRol) {
        this.idRol = idRol;
    }

    public Short getIdCredito() {
        return this.idCredito;
    }
    
    public void setIdCredito(Short idCredito) {
        this.idCredito = idCredito;
    }
   



   public boolean equals(Object other) {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof Base100BuroId) ) return false;
		 Base100BuroId castOther = ( Base100BuroId ) other; 
         
		 return ( (this.getIdProsOper()==castOther.getIdProsOper()) || ( this.getIdProsOper()!=null && castOther.getIdProsOper()!=null && this.getIdProsOper().equals(castOther.getIdProsOper()) ) )
 && ( (this.getCveProducto()==castOther.getCveProducto()) || ( this.getCveProducto()!=null && castOther.getCveProducto()!=null && this.getCveProducto().equals(castOther.getCveProducto()) ) )
 && ( (this.getIdPersona()==castOther.getIdPersona()) || ( this.getIdPersona()!=null && castOther.getIdPersona()!=null && this.getIdPersona().equals(castOther.getIdPersona()) ) )
 && ( (this.getIdRol()==castOther.getIdRol()) || ( this.getIdRol()!=null && castOther.getIdRol()!=null && this.getIdRol().equals(castOther.getIdRol()) ) )
 && ( (this.getIdCredito()==castOther.getIdCredito()) || ( this.getIdCredito()!=null && castOther.getIdCredito()!=null && this.getIdCredito().equals(castOther.getIdCredito()) ) );
   }
   
   public int hashCode() {
         int result = 17;
         
         result = 37 * result + ( getIdProsOper() == null ? 0 : this.getIdProsOper().hashCode() );
         result = 37 * result + ( getCveProducto() == null ? 0 : this.getCveProducto().hashCode() );
         result = 37 * result + ( getIdPersona() == null ? 0 : this.getIdPersona().hashCode() );
         result = 37 * result + ( getIdRol() == null ? 0 : this.getIdRol().hashCode() );
         result = 37 * result + ( getIdCredito() == null ? 0 : this.getIdCredito().hashCode() );
         return result;
   }   





}