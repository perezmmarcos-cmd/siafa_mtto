package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTCatClasifEntidades entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatClasifEntidades  implements java.io.Serializable {

	private static final long serialVersionUID = 5864559494420010350L;

     private Long cveClasificacion;
     private String nombre;
     private String criterio;
     private Double limiteSuperiorUdi;
     private Short claveAlfa;
     private Double factorAlfa;
     private Double factorComplementario;
     private Set<FmatfTEprcComercial> fmatfTEprcComercials = new HashSet<FmatfTEprcComercial>(0);


    // Constructors

    /** default constructor */
    public FmatfTCatClasifEntidades() {
    }
    
	public FmatfTCatClasifEntidades(Long cveClasificacion) {
		super();
		this.cveClasificacion = cveClasificacion;
	}

	/** minimal constructor */
    public FmatfTCatClasifEntidades(Long cveClasificacion, String nombre, String criterio) {
        this.cveClasificacion = cveClasificacion;
        this.nombre = nombre;
        this.criterio = criterio;
    }
    
    /** full constructor */
    public FmatfTCatClasifEntidades(Long cveClasificacion, String nombre, String criterio, Double limiteSuperiorUdi, Short claveAlfa, Double factorAlfa, Double factorComplementario, Set<FmatfTEprcComercial> fmatfTEprcComercials) {
        this.cveClasificacion = cveClasificacion;
        this.nombre = nombre;
        this.criterio = criterio;
        this.limiteSuperiorUdi = limiteSuperiorUdi;
        this.claveAlfa = claveAlfa;
        this.factorAlfa = factorAlfa;
        this.factorComplementario = factorComplementario;
        this.fmatfTEprcComercials = fmatfTEprcComercials;
    }

   
    // Property accessors

    public Long getCveClasificacion() {
        return this.cveClasificacion;
    }
    
    public void setCveClasificacion(Long cveClasificacion) {
        this.cveClasificacion = cveClasificacion;
    }

    public String getNombre() {
        return this.nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCriterio() {
        return this.criterio;
    }
    
    public void setCriterio(String criterio) {
        this.criterio = criterio;
    }

    public Double getLimiteSuperiorUdi() {
        return this.limiteSuperiorUdi;
    }
    
    public void setLimiteSuperiorUdi(Double limiteSuperiorUdi) {
        this.limiteSuperiorUdi = limiteSuperiorUdi;
    }

    public Short getClaveAlfa() {
        return this.claveAlfa;
    }
    
    public void setClaveAlfa(Short claveAlfa) {
        this.claveAlfa = claveAlfa;
    }

    public Double getFactorAlfa() {
        return this.factorAlfa;
    }
    
    public void setFactorAlfa(Double factorAlfa) {
        this.factorAlfa = factorAlfa;
    }

    public Double getFactorComplementario() {
        return this.factorComplementario;
    }
    
    public void setFactorComplementario(Double factorComplementario) {
        this.factorComplementario = factorComplementario;
    }

    public Set<FmatfTEprcComercial> getFmatfTEprcComercials() {
        return this.fmatfTEprcComercials;
    }
    
    public void setFmatfTEprcComercials(Set<FmatfTEprcComercial> fmatfTEprcComercials) {
        this.fmatfTEprcComercials = fmatfTEprcComercials;
    }
   








}