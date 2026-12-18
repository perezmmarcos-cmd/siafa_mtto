package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;



/**
 * ScoringOperacion entity. @author MyEclipse Persistence Tools
 */
public class ScoringOperacion implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	// Fields    

    private Long idScoring;
    private Fisicas mejorTitular;
    private ProspectoOperaciones prospectoOperaciones;
    private Fisicas mejorAvalista;
    private Byte mejorTitularIndex;
    private Byte mejorAvalistaIndex;
    private Double tipoPrescriptor;
    private Double estadoDestinoPrestamo;
    private Double antiguedadVehiculoFinPlazo;
    private Double ratioFinanciacion;
    private Double puntosOperacion;
    private Double probabilidadFinal;
    private Double mensualidad;
    private CatDictamen dictamenAntesDeBuro;
    private CatDictamen dictamenFinal;
    private String avalistaUtil;
    private CDictamenburo dictamenBuroCredito;
    private Set<ScoringPerfil> scoringPerfils = new HashSet<ScoringPerfil>(0);


   // Constructors

   /** default constructor */
   public ScoringOperacion() {
   }

   /** full constructor */
   

  
   // Property accessors

   public Long getIdScoring() {
       return this.idScoring;
   }
   
   public ScoringOperacion(Long idScoring, Fisicas mejorTitular, ProspectoOperaciones prospectoOperaciones, Fisicas mejorAvalista, Byte mejorTitularIndex, Byte mejorAvalistaIndex,
		Double tipoPrescriptor, Double estadoDestinoPrestamo, Double antiguedadVehiculoFinPlazo, Double ratioFinanciacion, Double puntosOperacion, Double probabilidadFinal,
		CatDictamen dictamenAntesDeBuro, CatDictamen dictamenFinal, String avalistaUtil, CDictamenburo dictamenBuroCredito, Set<ScoringPerfil> scoringPerfils) {
	super();
	this.idScoring = idScoring;
	this.mejorTitular = mejorTitular;
	this.prospectoOperaciones = prospectoOperaciones;
	this.mejorAvalista = mejorAvalista;
	this.mejorTitularIndex = mejorTitularIndex;
	this.mejorAvalistaIndex = mejorAvalistaIndex;
	this.tipoPrescriptor = tipoPrescriptor;
	this.estadoDestinoPrestamo = estadoDestinoPrestamo;
	this.antiguedadVehiculoFinPlazo = antiguedadVehiculoFinPlazo;
	this.ratioFinanciacion = ratioFinanciacion;
	this.puntosOperacion = puntosOperacion;
	this.probabilidadFinal = probabilidadFinal;
	this.dictamenAntesDeBuro = dictamenAntesDeBuro;
	this.dictamenFinal = dictamenFinal;
	this.avalistaUtil = avalistaUtil;
	this.dictamenBuroCredito = dictamenBuroCredito;
	this.scoringPerfils = scoringPerfils;
}
   
   

public ScoringOperacion(Long idScoring, Fisicas mejorTitular, ProspectoOperaciones prospectoOperaciones, Fisicas mejorAvalista, Byte mejorTitularIndex, Byte mejorAvalistaIndex,
		Double tipoPrescriptor, Double estadoDestinoPrestamo, Double antiguedadVehiculoFinPlazo, Double ratioFinanciacion, Double puntosOperacion, Double probabilidadFinal, Double mensualidad,
		CatDictamen dictamenAntesDeBuro, CatDictamen dictamenFinal, String avalistaUtil, CDictamenburo dictamenBuroCredito, Set<ScoringPerfil> scoringPerfils) {
	super();
	this.idScoring = idScoring;
	this.mejorTitular = mejorTitular;
	this.prospectoOperaciones = prospectoOperaciones;
	this.mejorAvalista = mejorAvalista;
	this.mejorTitularIndex = mejorTitularIndex;
	this.mejorAvalistaIndex = mejorAvalistaIndex;
	this.tipoPrescriptor = tipoPrescriptor;
	this.estadoDestinoPrestamo = estadoDestinoPrestamo;
	this.antiguedadVehiculoFinPlazo = antiguedadVehiculoFinPlazo;
	this.ratioFinanciacion = ratioFinanciacion;
	this.puntosOperacion = puntosOperacion;
	this.probabilidadFinal = probabilidadFinal;
	this.mensualidad = mensualidad;
	this.dictamenAntesDeBuro = dictamenAntesDeBuro;
	this.dictamenFinal = dictamenFinal;
	this.avalistaUtil = avalistaUtil;
	this.dictamenBuroCredito = dictamenBuroCredito;
	this.scoringPerfils = scoringPerfils;
}

public void setIdScoring(Long idScoring) {
       this.idScoring = idScoring;
   }

   public Fisicas getMejorTitular() {
       return this.mejorTitular;
   }
   
   public void setMejorTitular(Fisicas mejorTitular) {
       this.mejorTitular = mejorTitular;
   }

   public ProspectoOperaciones getProspectoOperaciones() {
       return this.prospectoOperaciones;
   }
   
   public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
       this.prospectoOperaciones = prospectoOperaciones;
   }

   public Fisicas getmejorAvalista() {
       return this.mejorAvalista;
   }
   
   public void setMejorAvalista(Fisicas mejorAvalista) {
       this.mejorAvalista = mejorAvalista;
   }

   public Byte getMejorTitularIndex() {
       return this.mejorTitularIndex;
   }
   
   public void setMejorTitularIndex(Byte mejorTitularIndex) {
       this.mejorTitularIndex = mejorTitularIndex;
   }

   public Byte getMejorAvalistaIndex() {
       return this.mejorAvalistaIndex;
   }
   
   public void setMejorAvalistaIndex(Byte mejorAvalistaIndex) {
       this.mejorAvalistaIndex = mejorAvalistaIndex;
   }

   public Double getTipoPrescriptor() {
       return this.tipoPrescriptor;
   }
   
   public void setTipoPrescriptor(Double tipoPrescriptor) {
       this.tipoPrescriptor = tipoPrescriptor;
   }

   public Double getEstadoDestinoPrestamo() {
       return this.estadoDestinoPrestamo;
   }
   
   public void setEstadoDestinoPrestamo(Double estadoDestinoPrestamo) {
       this.estadoDestinoPrestamo = estadoDestinoPrestamo;
   }

   public Double getAntiguedadVehiculoFinPlazo() {
       return this.antiguedadVehiculoFinPlazo;
   }
   
   public void setAntiguedadVehiculoFinPlazo(Double antiguedadVehiculoFinPlazo) {
       this.antiguedadVehiculoFinPlazo = antiguedadVehiculoFinPlazo;
   }

   public Double getRatioFinanciacion() {
       return this.ratioFinanciacion;
   }
   
   public void setRatioFinanciacion(Double ratioFinanciacion) {
       this.ratioFinanciacion = ratioFinanciacion;
   }

   public Double getPuntosOperacion() {
       return this.puntosOperacion;
   }
   
   public void setPuntosOperacion(Double puntosOperacion) {
       this.puntosOperacion = puntosOperacion;
   }

   public Double getProbabilidadFinal() {
       return this.probabilidadFinal;
   }
   
   public void setProbabilidadFinal(Double probabilidadFinal) {
       this.probabilidadFinal = probabilidadFinal;
   }

	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public CatDictamen getDictamenAntesDeBuro() {
	return dictamenAntesDeBuro;
	}
	
	public void setDictamenAntesDeBuro(CatDictamen dictamenAntesDeBuro) {
		this.dictamenAntesDeBuro = dictamenAntesDeBuro;
	}
	
	public CatDictamen getDictamenFinal() {
		return dictamenFinal;
	}
	
	public void setDictamenFinal(CatDictamen dictamenFinal) {
		this.dictamenFinal = dictamenFinal;
	}
	
	public String getAvalistaUtil() {
	       return this.avalistaUtil;
   }
   
   public Fisicas getMejorAvalista() {
		return mejorAvalista;
	}

   public void setAvalistaUtil(String avalistaUtil) {
       this.avalistaUtil = avalistaUtil;
   }

   public CDictamenburo getDictamenBuroCredito() {
	return dictamenBuroCredito;
   }

   public void setDictamenBuroCredito(CDictamenburo dictamenBuroCredito) {
	this.dictamenBuroCredito = dictamenBuroCredito;
   }

public Set<ScoringPerfil> getScoringPerfils() {
       return this.scoringPerfils;
   }
   
   public void setScoringPerfils(Set<ScoringPerfil> scoringPerfils) {
       this.scoringPerfils = scoringPerfils;
   }

}
