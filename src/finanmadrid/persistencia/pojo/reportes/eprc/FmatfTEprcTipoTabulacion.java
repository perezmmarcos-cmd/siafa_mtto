package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTEprcTipoTabulacion entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTEprcTipoTabulacion  implements java.io.Serializable {


    // Fields    

     private Short cveTipoTabulacion;
     private String descripcion;
     private Set<FmatfTEprcTabulador> fmatfTEprcTabuladors = new HashSet<FmatfTEprcTabulador>(0);


    // Constructors

    /** default constructor */
    public FmatfTEprcTipoTabulacion() {
    }

	/** minimal constructor */
    public FmatfTEprcTipoTabulacion(Short cveTipoTabulacion, String descripcion) {
        this.cveTipoTabulacion = cveTipoTabulacion;
        this.descripcion = descripcion;
    }
    
    /** full constructor */
    public FmatfTEprcTipoTabulacion(Short cveTipoTabulacion, String descripcion, Set<FmatfTEprcTabulador> fmatfTEprcTabuladors) {
        this.cveTipoTabulacion = cveTipoTabulacion;
        this.descripcion = descripcion;
        this.fmatfTEprcTabuladors = fmatfTEprcTabuladors;
    }

   
    // Property accessors

    public Short getCveTipoTabulacion() {
        return this.cveTipoTabulacion;
    }
    
    public void setCveTipoTabulacion(Short cveTipoTabulacion) {
        this.cveTipoTabulacion = cveTipoTabulacion;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Set<FmatfTEprcTabulador> getFmatfTEprcTabuladors() {
        return this.fmatfTEprcTabuladors;
    }
    
    public void setFmatfTEprcTabuladors(Set<FmatfTEprcTabulador> fmatfTEprcTabuladors) {
        this.fmatfTEprcTabuladors = fmatfTEprcTabuladors;
    }
   








}