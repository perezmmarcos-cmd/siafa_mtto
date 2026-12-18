package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * ScoringPerfil entity. @author MyEclipse Persistence Tools
 * 
 * @author mpm
 */
public class FmatfTScoringIndividual implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	// Fields
	private Long idScoringIndividual;
	private NvoScoringOperacion scoringOperacion;
	private Fisicas solicitante;
	private Long antiguedadEmpleo;
	private Long antiguedadDomicilio;
	private FmatfTCatNvoDictamen dictamen;
	private CatRoles rol;
	private Double ingresos;
	private Double compromisosBuro;
	private Double capacidadPago;
	private FmatfTCatNvoDictamen dictamenInicial;
	private String mop12;
	private String ctaMasAnt;
	private String tresCtas;
	private String aprobAutom;
	private String mop34567;
	private String riesgoVivo;
	private String mopRech;
	private Integer bcscore;
	private Long numeroControBC;
	private Date fechaRegistroBuro;
	private Integer numConsultas12m;
	private Integer numConsConsumidorFinal;

	// Constructors
	/** default constructor */
	public FmatfTScoringIndividual() {
	}

	/** minimal constructor */
	public FmatfTScoringIndividual(NvoScoringOperacion scoringOperacion,
			Fisicas fisicas) {
		this.scoringOperacion = scoringOperacion;
		this.solicitante = fisicas;
	}

	public FmatfTScoringIndividual(Long idScoringIndividual,
			NvoScoringOperacion scoringOperacion, Fisicas solicitante,
			Long antiguedadEmpleo, Long antiguedadDomicilio,
			FmatfTCatNvoDictamen dictamen, CatRoles rol, Double ingresos,
			Double compromisosBuro, Double capacidadPago,
			FmatfTCatNvoDictamen dictamenInicial, String mop12,
			String ctaMasAnt, String tresCtas, String aprobAutom,
			String mop34567, String riesgoVivo, String mopRech, Integer bcscore) {
		super();
		this.idScoringIndividual = idScoringIndividual;
		this.scoringOperacion = scoringOperacion;
		this.solicitante = solicitante;
		this.antiguedadEmpleo = antiguedadEmpleo;
		this.antiguedadDomicilio = antiguedadDomicilio;
		this.dictamen = dictamen;
		this.rol = rol;
		this.ingresos = ingresos;
		this.compromisosBuro = compromisosBuro;
		this.capacidadPago = capacidadPago;
		this.dictamenInicial = dictamenInicial;
		this.mop12 = mop12;
		this.ctaMasAnt = ctaMasAnt;
		this.tresCtas = tresCtas;
		this.aprobAutom = aprobAutom;
		this.mop34567 = mop34567;
		this.riesgoVivo = riesgoVivo;
		this.mopRech = mopRech;
		this.bcscore = bcscore;
	}

	public Long getIdScoringIndividual() {
		return idScoringIndividual;
	}

	public void setIdScoringIndividual(Long idScoringIndividual) {
		this.idScoringIndividual = idScoringIndividual;
	}

	public NvoScoringOperacion getScoringOperacion() {
		return scoringOperacion;
	}

	public void setScoringOperacion(NvoScoringOperacion scoringOperacion) {
		this.scoringOperacion = scoringOperacion;
	}

	public Fisicas getSolicitante() {
		return solicitante;
	}

	public void setSolicitante(Fisicas solicitante) {
		this.solicitante = solicitante;
	}

	public Long getAntiguedadEmpleo() {
		return antiguedadEmpleo;
	}

	public void setAntiguedadEmpleo(Long antiguedadEmpleo) {
		this.antiguedadEmpleo = antiguedadEmpleo;
	}

	public FmatfTCatNvoDictamen getDictamen() {
		return dictamen;
	}

	public void setDictamen(FmatfTCatNvoDictamen dictamen) {
		this.dictamen = dictamen;
	}

	public CatRoles getRol() {
		return rol;
	}

	public void setRol(CatRoles rol) {
		this.rol = rol;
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

	public Long getAntiguedadDomicilio() {
		return antiguedadDomicilio;
	}

	public void setAntiguedadDomicilio(Long antiguedadDomicilio) {
		this.antiguedadDomicilio = antiguedadDomicilio;
	}

	public FmatfTCatNvoDictamen getDictamenInicial() {
		return dictamenInicial;
	}

	public void setDictamenInicial(FmatfTCatNvoDictamen dictamenInicial) {
		this.dictamenInicial = dictamenInicial;
	}

	public String getMop12() {
		return mop12;
	}

	public void setMop12(String mop12) {
		this.mop12 = mop12;
	}

	public String getCtaMasAnt() {
		return ctaMasAnt;
	}

	public void setCtaMasAnt(String ctaMasAnt) {
		this.ctaMasAnt = ctaMasAnt;
	}

	public String getTresCtas() {
		return tresCtas;
	}

	public void setTresCtas(String tresCtas) {
		this.tresCtas = tresCtas;
	}

	public String getAprobAutom() {
		return aprobAutom;
	}

	public void setAprobAutom(String aprobAutom) {
		this.aprobAutom = aprobAutom;
	}

	public String getMop34567() {
		return mop34567;
	}

	public void setMop34567(String mop34567) {
		this.mop34567 = mop34567;
	}

	public String getRiesgoVivo() {
		return riesgoVivo;
	}

	public void setRiesgoVivo(String riesgoVivo) {
		this.riesgoVivo = riesgoVivo;
	}

	public String getMopRech() {
		return mopRech;
	}

	public void setMopRech(String mopRech) {
		this.mopRech = mopRech;
	}

	public Integer getBcscore() {
		return bcscore;
	}

	public void setBcscore(Integer bcscore) {
		this.bcscore = bcscore;
	}

	public Long getNumeroControBC() {
		return numeroControBC;
	}

	public void setNumeroControBC(Long numeroControBC) {
		this.numeroControBC = numeroControBC;
	}

	public Date getFechaRegistroBuro() {
		return fechaRegistroBuro;
	}

	public void setFechaRegistroBuro(Date fechaRegistroBuro) {
		this.fechaRegistroBuro = fechaRegistroBuro;
	}

	public Integer getNumConsultas12m() {
		return numConsultas12m;
	}

	public void setNumConsultas12m(Integer numConsultas12m) {
		this.numConsultas12m = numConsultas12m;
	}

	public Integer getNumConsConsumidorFinal() {
		return numConsConsumidorFinal;
	}

	public void setNumConsConsumidorFinal(Integer numConsConsumidorFinal) {
		this.numConsConsumidorFinal = numConsConsumidorFinal;
	}

}
