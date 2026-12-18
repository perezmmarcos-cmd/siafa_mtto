package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * ScoringOperacion entity. @author MyEclipse Persistence Tools
 */
public class NvoScoringOperacion implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	// Fields    

    private Long idScoring;
    private ProspectoOperaciones prospectoOperaciones;
    private Fisicas mejorAvalista;
    private FmatfTCatNvoDictamen dictamen;
    private Double mensualidad;
    private Set<FmatfTScoringIndividual> fmatfTScoringIndividuales = new HashSet<FmatfTScoringIndividual>(0);
    
    private Double ingresos;
	private Double compromisosBuro;
	private Double capacidadPago;
	private Date fechaProceso;
    
   // Constructors

   /** default constructor */
   public NvoScoringOperacion() {
   }

   /** full constructor */
   // Property accessors

   public Long getIdScoring() {
       return this.idScoring;
   }



	public NvoScoringOperacion(Long idScoring,
		ProspectoOperaciones prospectoOperaciones, Fisicas mejorAvalista,
		FmatfTCatNvoDictamen dictamen, Double mensualidad,
		Set<FmatfTScoringIndividual> fmatfTScoringIndividuales,
		Double ingresos, Double compromisosBuro, Double capacidadPago) {
	super();
	this.idScoring = idScoring;
	this.prospectoOperaciones = prospectoOperaciones;
	this.mejorAvalista = mejorAvalista;
	this.dictamen = dictamen;
	this.mensualidad = mensualidad;
	this.fmatfTScoringIndividuales = fmatfTScoringIndividuales;
	this.ingresos = ingresos;
	this.compromisosBuro = compromisosBuro;
	this.capacidadPago = capacidadPago;
	this.fechaProceso = new Date();
}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	
	public Fisicas getMejorAvalista() {
		return mejorAvalista;
	}
	
	public void setMejorAvalista(Fisicas mejorAvalista) {
		this.mejorAvalista = mejorAvalista;
	}
	
	public FmatfTCatNvoDictamen getDictamen() {
		return dictamen;
	}
	
	public void setDictamen(FmatfTCatNvoDictamen dictamen) {
		this.dictamen = dictamen;
	}
	
	public Double getMensualidad() {
		return mensualidad;
	}
	
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	
	public void setIdScoring(Long idScoring) {
		this.idScoring = idScoring;
	}

	public Set<FmatfTScoringIndividual> getFmatfTScoringIndividuales() {
		return fmatfTScoringIndividuales;
	}

	public void setFmatfTScoringIndividuales(
			Set<FmatfTScoringIndividual> fmatfTScoringIndividuales) {
		this.fmatfTScoringIndividuales = fmatfTScoringIndividuales;
	}

	public Double getIngresos() {
		return ingresos;
	}

	public void setIngresos(Double ingresos) {
		this.ingresos = ingresos;
	}

	public Double getCompromisosBuro() {
		return compromisosBuro;
	}

	public void setCompromisosBuro(Double compromisosBuro) {
		this.compromisosBuro = compromisosBuro;
	}

	public Double getCapacidadPago() {
		return capacidadPago;
	}

	public void setCapacidadPago(Double capacidadPago) {
		this.capacidadPago = capacidadPago;
	}

	public Date getFechaProceso() {
		return fechaProceso;
	}

	public void setFechaProceso(Date fechaProceso) {
		this.fechaProceso = fechaProceso;
	}


}
