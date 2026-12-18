package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTCoberturaGarantia entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCoberturaGarantia  implements java.io.Serializable {

	private static final long serialVersionUID = 2945538565142937374L;

	private Long idGarantia;
     private FmatfTGarantias fmatfTGarantias;
     private Double minimo;
     private Double nivelPaReconSobreCob;
     private Double severidadPerdida;
     private Set<FmatfTEprcComercialSp> fmatfTEprcComercialSps = new HashSet<FmatfTEprcComercialSp>(0);


    // Constructors

    /** default constructor */
    public FmatfTCoberturaGarantia() {
    }

	public FmatfTCoberturaGarantia(Long idGarantia) {
		super();
		this.idGarantia = idGarantia;
	}

	/** minimal constructor */
    public FmatfTCoberturaGarantia(Long idGarantia, FmatfTGarantias fmatfTGarantias) {
        this.idGarantia = idGarantia;
        this.fmatfTGarantias = fmatfTGarantias;
    }
    
    /** full constructor */
    public FmatfTCoberturaGarantia(Long idGarantia, FmatfTGarantias fmatfTGarantias, Double minimo, Double nivelPaReconSobreCob, Double severidadPerdida, Set<FmatfTEprcComercialSp> fmatfTEprcComercialSps) {
        this.idGarantia = idGarantia;
        this.fmatfTGarantias = fmatfTGarantias;
        this.minimo = minimo;
        this.nivelPaReconSobreCob = nivelPaReconSobreCob;
        this.severidadPerdida = severidadPerdida;
        this.fmatfTEprcComercialSps = fmatfTEprcComercialSps;
    }

   
    // Property accessors

    public Long getIdGarantia() {
        return this.idGarantia;
    }
    
    public void setIdGarantia(Long idGarantia) {
        this.idGarantia = idGarantia;
    }

    public FmatfTGarantias getFmatfTGarantias() {
        return this.fmatfTGarantias;
    }
    
    public void setFmatfTGarantias(FmatfTGarantias fmatfTGarantias) {
        this.fmatfTGarantias = fmatfTGarantias;
    }

    public Double getMinimo() {
        return this.minimo;
    }
    
    public void setMinimo(Double minimo) {
        this.minimo = minimo;
    }

    public Double getNivelPaReconSobreCob() {
        return this.nivelPaReconSobreCob;
    }
    
    public void setNivelPaReconSobreCob(Double nivelPaReconSobreCob) {
        this.nivelPaReconSobreCob = nivelPaReconSobreCob;
    }

    public Double getSeveridadPerdida() {
        return this.severidadPerdida;
    }
    
    public void setSeveridadPerdida(Double severidadPerdida) {
        this.severidadPerdida = severidadPerdida;
    }

    public Set<FmatfTEprcComercialSp> getFmatfTEprcComercialSps() {
        return this.fmatfTEprcComercialSps;
    }
    
    public void setFmatfTEprcComercialSps(Set<FmatfTEprcComercialSp> fmatfTEprcComercialSps) {
        this.fmatfTEprcComercialSps = fmatfTEprcComercialSps;
    }
   








}