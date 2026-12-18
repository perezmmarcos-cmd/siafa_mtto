package finanmadrid.persistencia.pojo;
// default package



/**
 * FmatfTRelPerfilFacultadId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTRelPerfilFacultadId  implements java.io.Serializable {

    // Fields    

     private CatPerfiles catPerfil;
     
     private FmatftCatFAcultad catFacultad;


    // Constructors

    /** default constructor */
    public FmatfTRelPerfilFacultadId() {
    }

    
    /** full constructor */
    public FmatfTRelPerfilFacultadId(CatPerfiles cvePerfil, FmatftCatFAcultad catFacultad) {
        this.catPerfil = cvePerfil;
        this.catFacultad = catFacultad;
    }

   
    // Property accessors


    public FmatftCatFAcultad getcatFacultad() {
        return this.catFacultad;
    }
    
    public CatPerfiles getCatPerfil() {
		return catPerfil;
	}


	public void setCatPerfil(CatPerfiles catPerfil) {
		this.catPerfil = catPerfil;
	}


	public void setcatFacultad(FmatftCatFAcultad catFacultad) {
        this.catFacultad = catFacultad;
    }
   
   public boolean equals(Object other) {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof FmatfTRelPerfilFacultadId) ) return false;
		 FmatfTRelPerfilFacultadId castOther = ( FmatfTRelPerfilFacultadId ) other; 
         
		 return ( (this.getCatPerfil()==castOther.getCatPerfil()) || ( this.getCatPerfil()!=null && castOther.getCatPerfil()!=null && this.getCatPerfil().equals(castOther.getCatPerfil()) ) )
 && ( (this.getcatFacultad()==castOther.getcatFacultad()) || ( this.getcatFacultad()!=null && castOther.getcatFacultad()!=null && this.getcatFacultad().equals(castOther.getcatFacultad()) ) );
   }
   
   public int hashCode() {
         int result = 17;
         
         result = 37 * result + ( getCatPerfil() == null ? 0 : this.getCatPerfil().hashCode() );
         result = 37 * result + ( getcatFacultad() == null ? 0 : this.getcatFacultad().hashCode() );
         return result;
   }   





}