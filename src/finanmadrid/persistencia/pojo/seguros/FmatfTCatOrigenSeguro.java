package finanmadrid.persistencia.pojo.seguros;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTCatOrigenSeguro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatOrigenSeguro  implements java.io.Serializable {


	private static final long serialVersionUID = -4458841789578138267L;
	
	private Long idOrigenSeguro;
    private String descripcion;
    private Set<FmatfTCotizacionSeguro> fmatfTCotizacionSeguros = new HashSet<FmatfTCotizacionSeguro>(0);


    // Constructors

    /** default constructor */
    public FmatfTCatOrigenSeguro() {
    }

    public FmatfTCatOrigenSeguro(Long idOrigenSeguro) {
		super();
		this.idOrigenSeguro = idOrigenSeguro;
	}

	/** full constructor */
    public FmatfTCatOrigenSeguro(String descripcion, Set<FmatfTCotizacionSeguro> fmatfTCotizacionSeguros) {
        this.descripcion = descripcion;
        this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
    }

   
    // Property accessors

    public Long getIdOrigenSeguro() {
        return this.idOrigenSeguro;
    }
    
    public void setIdOrigenSeguro(Long idOrigenSeguro) {
        this.idOrigenSeguro = idOrigenSeguro;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Set<FmatfTCotizacionSeguro> getFmatfTCotizacionSeguros() {
        return this.fmatfTCotizacionSeguros;
    }
    
    public void setFmatfTCotizacionSeguros(Set<FmatfTCotizacionSeguro> fmatfTCotizacionSeguros) {
        this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
    }
   








}