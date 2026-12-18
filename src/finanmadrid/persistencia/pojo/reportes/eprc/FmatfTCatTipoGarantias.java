package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTCatTipoGarantias entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatTipoGarantias  implements java.io.Serializable {


	private static final long serialVersionUID = -8219841911731006304L;

	private Long cveTipoGarantia;
     private String descripcion;
     private Set<FmatfTGarantias> fmatfTGarantiases = new HashSet<FmatfTGarantias>(0);


    // Constructors

    /** default constructor */
    public FmatfTCatTipoGarantias() {
    }

	/** minimal constructor */
    public FmatfTCatTipoGarantias(Long cveTipoGarantia) {
        this.cveTipoGarantia = cveTipoGarantia;
    }
    
    /** full constructor */
    public FmatfTCatTipoGarantias(Long cveTipoGarantia, String descripcion, Set<FmatfTGarantias> fmatfTGarantiases) {
        this.cveTipoGarantia = cveTipoGarantia;
        this.descripcion = descripcion;
        this.fmatfTGarantiases = fmatfTGarantiases;
    }

   
    // Property accessors

    public Long getCveTipoGarantia() {
        return this.cveTipoGarantia;
    }
    
    public void setCveTipoGarantia(Long cveTipoGarantia) {
        this.cveTipoGarantia = cveTipoGarantia;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Set<FmatfTGarantias> getFmatfTGarantiases() {
        return this.fmatfTGarantiases;
    }
    
    public void setFmatfTGarantiases(Set<FmatfTGarantias> fmatfTGarantiases) {
        this.fmatfTGarantiases = fmatfTGarantiases;
    }
   








}