package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTGarantias entity. @author MyEclipse Persistence Tools
 */

public class FmatfTGarantias  implements java.io.Serializable {

	private static final long serialVersionUID = 3290970723292018986L;
	
	private Long idGarantia;
     private FmatfTCatTipoGarantias fmatfTCatTipoGarantias;
     private String nombre;
     private Set<FmatfTCoberturaGarantia> fmatfTCoberturaGarantias = new HashSet<FmatfTCoberturaGarantia>(0);


    // Constructors

    /** default constructor */
    public FmatfTGarantias() {
    }

	/** minimal constructor */
    public FmatfTGarantias(Long idGarantia) {
        this.idGarantia = idGarantia;
    }
    
    /** full constructor */
    public FmatfTGarantias(Long idGarantia, FmatfTCatTipoGarantias fmatfTCatTipoGarantias, String nombre, Set<FmatfTCoberturaGarantia> fmatfTCoberturaGarantias) {
        this.idGarantia = idGarantia;
        this.fmatfTCatTipoGarantias = fmatfTCatTipoGarantias;
        this.nombre = nombre;
        this.fmatfTCoberturaGarantias = fmatfTCoberturaGarantias;
    }

   
    // Property accessors

    public Long getIdGarantia() {
        return this.idGarantia;
    }
    
    public void setIdGarantia(Long idGarantia) {
        this.idGarantia = idGarantia;
    }

    public FmatfTCatTipoGarantias getFmatfTCatTipoGarantias() {
        return this.fmatfTCatTipoGarantias;
    }
    
    public void setFmatfTCatTipoGarantias(FmatfTCatTipoGarantias fmatfTCatTipoGarantias) {
        this.fmatfTCatTipoGarantias = fmatfTCatTipoGarantias;
    }

    public String getNombre() {
        return this.nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<FmatfTCoberturaGarantia> getFmatfTCoberturaGarantias() {
        return this.fmatfTCoberturaGarantias;
    }
    
    public void setFmatfTCoberturaGarantias(Set<FmatfTCoberturaGarantia> fmatfTCoberturaGarantias) {
        this.fmatfTCoberturaGarantias = fmatfTCoberturaGarantias;
    }
   








}