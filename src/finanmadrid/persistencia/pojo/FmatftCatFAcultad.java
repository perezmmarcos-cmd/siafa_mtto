package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatftCatFAcultad entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatftCatFAcultad  implements java.io.Serializable {

    // Fields    

     private Long idFacultad;
     private String descripcion;
     private Set<FmatfTRelPerfilFacultad> relPerfilFac=  new HashSet<FmatfTRelPerfilFacultad>(0);


    // Constructors

    /** default constructor */
    public FmatftCatFAcultad() {
    }

    
    /** full constructor */
    public FmatftCatFAcultad(String descripcion, Set<FmatfTRelPerfilFacultad> relPerfilFac) {
        this.descripcion = descripcion;
        this.relPerfilFac = relPerfilFac;
    }

   
    // Property accessors

    public Long getIdFacultad() {
        return this.idFacultad;
    }
    
    public void setIdFacultad(Long idFacultad) {
        this.idFacultad = idFacultad;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


	public Set<FmatfTRelPerfilFacultad> getRelPerfilFac() {
		return relPerfilFac;
	}


	public void setRelPerfilFac(Set<FmatfTRelPerfilFacultad> relPerfilFac) {
		this.relPerfilFac = relPerfilFac;
	}
   








}