package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;


/**
 * ScoringPerfil entity. @author MyEclipse Persistence Tools
 * @author amarroqu
 */
public class ScoringPerfil implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idScoringPerfil;
	private ScoringOperacion scoringOperacion;
	private Fisicas solicitante;
	private CatRoles rol;
	private Double edad;
	private Double estadoCivil;
	private Double situacionViviendaActual;
	private Double situacionLaboral;
	private Double antiguedadEmpleo;
	private Double situacionProfesion;
	private Double actividadEconomica;
	private Double ratioCobertura;
	private Double probabilidadPerfil;
	private Double puntosPerfil;
	private Double ingresos;
	private Double compromisosBuro;
	private Double capacidadPago;
	private CatDictamen dictamenPerfil;
	private CatDictamen dictamenAutomatico;
	private CatDictamen dictamenFinal;
	private CatDictamenBalanceCaja dictamenBalanceCaja;
	private Double balanceCaja;
	private CDictamenburo dictamenBuroCredito;
	private Set<ScoringReglas> scoringReglases = new HashSet<ScoringReglas>(0);
	private Set<FmatfTRelScoringIFinanci> relScoringIFinancies = new HashSet<FmatfTRelScoringIFinanci>(0);
	
	
	// Constructors
	/** default constructor */
	public ScoringPerfil() {
	}

	/** minimal constructor */
	public ScoringPerfil(ScoringOperacion scoringOperacion, Fisicas fisicas) {
		this.scoringOperacion = scoringOperacion;
		this.solicitante = fisicas;
	}

	public ScoringPerfil(Long idScoringPerfil, ScoringOperacion scoringOperacion, Fisicas solicitante, CatRoles rol, Double edad, Double estadoCivil, Double situacionViviendaActual,
			Double situacionLaboral, Double antiguedadEmpleo, Double situacionProfesion, Double actividadEconomica, Double ratioCobertura, Double probabilidadPerfil, Double puntosPerfil,
			CatDictamen dictamenPerfil, CatDictamen dictamenFinal, CatDictamenBalanceCaja dictamenBalanceCaja, Double balanceCaja, CDictamenburo dictamenBuroCredito) {
		super();
		this.idScoringPerfil = idScoringPerfil;
		this.scoringOperacion = scoringOperacion;
		this.solicitante = solicitante;
		this.rol = rol;
		this.edad = edad;
		this.estadoCivil = estadoCivil;
		this.situacionViviendaActual = situacionViviendaActual;
		this.situacionLaboral = situacionLaboral;
		this.antiguedadEmpleo = antiguedadEmpleo;
		this.situacionProfesion = situacionProfesion;
		this.actividadEconomica = actividadEconomica;
		this.ratioCobertura = ratioCobertura;
		this.probabilidadPerfil = probabilidadPerfil;
		this.puntosPerfil = puntosPerfil;
		this.dictamenPerfil = dictamenPerfil;
		this.dictamenFinal = dictamenFinal;
		this.dictamenBalanceCaja = dictamenBalanceCaja;
		this.balanceCaja = balanceCaja;
		this.dictamenBuroCredito = dictamenBuroCredito;
	}


	public ScoringPerfil(Long idScoringPerfil, ScoringOperacion scoringOperacion, Fisicas solicitante, CatRoles rol, Double edad, Double estadoCivil, Double situacionViviendaActual,
			Double situacionLaboral, Double antiguedadEmpleo, Double situacionProfesion, Double actividadEconomica, Double ratioCobertura, Double probabilidadPerfil, Double puntosPerfil,
			Double ingresos, Double compromisosBuro, Double capacidadPago, CatDictamen dictamenPerfil, CatDictamen dictamenAutomatico, CatDictamen dictamenFinal,
			CatDictamenBalanceCaja dictamenBalanceCaja, Double balanceCaja, CDictamenburo dictamenBuroCredito, Set<ScoringReglas> scoringReglases) {
		super();
		this.idScoringPerfil = idScoringPerfil;
		this.scoringOperacion = scoringOperacion;
		this.solicitante = solicitante;
		this.rol = rol;
		this.edad = edad;
		this.estadoCivil = estadoCivil;
		this.situacionViviendaActual = situacionViviendaActual;
		this.situacionLaboral = situacionLaboral;
		this.antiguedadEmpleo = antiguedadEmpleo;
		this.situacionProfesion = situacionProfesion;
		this.actividadEconomica = actividadEconomica;
		this.ratioCobertura = ratioCobertura;
		this.probabilidadPerfil = probabilidadPerfil;
		this.puntosPerfil = puntosPerfil;
		this.ingresos = ingresos;
		this.compromisosBuro = compromisosBuro;
		this.capacidadPago = capacidadPago;
		this.dictamenPerfil = dictamenPerfil;
		this.dictamenAutomatico = dictamenAutomatico;
		this.dictamenFinal = dictamenFinal;
		this.dictamenBalanceCaja = dictamenBalanceCaja;
		this.balanceCaja = balanceCaja;
		this.dictamenBuroCredito = dictamenBuroCredito;
		this.scoringReglases = scoringReglases;
	}
	

	public ScoringPerfil(Long idScoringPerfil, ScoringOperacion scoringOperacion, Fisicas solicitante, CatRoles rol, Double edad, Double estadoCivil, Double situacionViviendaActual,
			Double situacionLaboral, Double antiguedadEmpleo, Double situacionProfesion, Double actividadEconomica, Double ratioCobertura, Double probabilidadPerfil, Double puntosPerfil,
			Double ingresos, Double compromisosBuro, Double capacidadPago, CatDictamen dictamenPerfil, CatDictamen dictamenAutomatico, CatDictamen dictamenFinal,
			CatDictamenBalanceCaja dictamenBalanceCaja, Double balanceCaja, CDictamenburo dictamenBuroCredito, Set<ScoringReglas> scoringReglases, Set<FmatfTRelScoringIFinanci> relScoringIFinancies) {
		super();
		this.idScoringPerfil = idScoringPerfil;
		this.scoringOperacion = scoringOperacion;
		this.solicitante = solicitante;
		this.rol = rol;
		this.edad = edad;
		this.estadoCivil = estadoCivil;
		this.situacionViviendaActual = situacionViviendaActual;
		this.situacionLaboral = situacionLaboral;
		this.antiguedadEmpleo = antiguedadEmpleo;
		this.situacionProfesion = situacionProfesion;
		this.actividadEconomica = actividadEconomica;
		this.ratioCobertura = ratioCobertura;
		this.probabilidadPerfil = probabilidadPerfil;
		this.puntosPerfil = puntosPerfil;
		this.ingresos = ingresos;
		this.compromisosBuro = compromisosBuro;
		this.capacidadPago = capacidadPago;
		this.dictamenPerfil = dictamenPerfil;
		this.dictamenAutomatico = dictamenAutomatico;
		this.dictamenFinal = dictamenFinal;
		this.dictamenBalanceCaja = dictamenBalanceCaja;
		this.balanceCaja = balanceCaja;
		this.dictamenBuroCredito = dictamenBuroCredito;
		this.scoringReglases = scoringReglases;
		this.relScoringIFinancies = relScoringIFinancies;
	}

	// Property accessors

	public Long getIdScoringPerfil() {
		return this.idScoringPerfil;
	}
	
	public void setIdScoringPerfil(Long idScoringPerfil) {
		this.idScoringPerfil = idScoringPerfil;
	}

	public ScoringOperacion getScoringOperacion() {
		return this.scoringOperacion;
	}

	public void setScoringOperacion(ScoringOperacion scoringOperacion) {
		this.scoringOperacion = scoringOperacion;
	}

	public Fisicas getSolicitante() {
		return this.solicitante;
	}

	public void setSolicitante(Fisicas solicitante) {
		this.solicitante = solicitante;
	}

	public CatRoles getRol() {
		return rol;
	}

	public void setRol(CatRoles rol) {
		this.rol = rol;
	}

	public Double getEdad() {
		return this.edad;
	}

	public void setEdad(Double edad) {
		this.edad = edad;
	}

	public Double getEstadoCivil() {
		return this.estadoCivil;
	}

	public void setEstadoCivil(Double estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	public Double getSituacionViviendaActual() {
		return this.situacionViviendaActual;
	}

	public void setSituacionViviendaActual(Double situacionViviendaActual) {
		this.situacionViviendaActual = situacionViviendaActual;
	}

	public Double getSituacionLaboral() {
		return this.situacionLaboral;
	}

	public void setSituacionLaboral(Double situacionLaboral) {
		this.situacionLaboral = situacionLaboral;
	}

	public Double getAntiguedadEmpleo() {
		return antiguedadEmpleo;
	}

	public void setAntiguedadEmpleo(Double antiguedadEmpleo) {
		this.antiguedadEmpleo = antiguedadEmpleo;
	}

	public Double getSituacionProfesion() {
		return situacionProfesion;
	}

	public void setSituacionProfesion(Double situacionProfesion) {
		this.situacionProfesion = situacionProfesion;
	}

	public Double getActividadEconomica() {
		return this.actividadEconomica;
	}

	public void setActividadEconomica(Double actividadEconomica) {
		this.actividadEconomica = actividadEconomica;
	}

	public Double getRatioCobertura() {
		return this.ratioCobertura;
	}

	public void setRatioCobertura(Double ratioCobertura) {
		this.ratioCobertura = ratioCobertura;
	}

	public Double getProbabilidadPerfil() {
		return this.probabilidadPerfil;
	}

	public void setProbabilidadPerfil(Double probabilidadPerfil) {
		this.probabilidadPerfil = probabilidadPerfil;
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

	public Double getPuntosPerfil() {
		return this.puntosPerfil;
	}

	public void setPuntosPerfil(Double puntosPerfil) {
		this.puntosPerfil = puntosPerfil;
	}

	public CatDictamen getDictamenPerfil() {
		return dictamenPerfil;
	}

	public void setDictamenPerfil(CatDictamen dictamenPerfil) {
		this.dictamenPerfil = dictamenPerfil;
	}
	
	public CatDictamen getDictamenAutomatico() {
		return dictamenAutomatico;
	}

	public void setDictamenAutomatico(CatDictamen dictamenAutomatico) {
		this.dictamenAutomatico = dictamenAutomatico;
	}

	public CatDictamen getDictamenFinal() {
		return dictamenFinal;
	}

	public void setDictamenFinal(CatDictamen dictamenFinal) {
		this.dictamenFinal = dictamenFinal;
	}

	public CatDictamenBalanceCaja getDictamenBalanceCaja() {
		return dictamenBalanceCaja;
	}

	public void setDictamenBalanceCaja(CatDictamenBalanceCaja dictamenBalanceCaja) {
		this.dictamenBalanceCaja = dictamenBalanceCaja;
	}

	public Double getBalanceCaja() {
		return balanceCaja;
	}

	public void setBalanceCaja(Double balanceCaja) {
		this.balanceCaja = balanceCaja;
	}

	public CDictamenburo getDictamenBuroCredito() {
		return dictamenBuroCredito;
	}

	public void setDictamenBuroCredito(CDictamenburo dictamenBuroCredito) {
		this.dictamenBuroCredito = dictamenBuroCredito;
	}

	public Set<ScoringReglas> getScoringReglases() {
		return scoringReglases;
	}

	public void setScoringReglases(Set<ScoringReglas> scoringReglases) {
		this.scoringReglases = scoringReglases;
	}

	public Set<FmatfTRelScoringIFinanci> getRelScoringIFinancies() {
		return relScoringIFinancies;
	}

	public void setRelScoringIFinancies(Set<FmatfTRelScoringIFinanci> relScoringIFinancies) {
		this.relScoringIFinancies = relScoringIFinancies;
	}
	
}
