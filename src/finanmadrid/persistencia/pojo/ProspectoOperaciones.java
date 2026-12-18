package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
/**
 * ProspectoOperaciones entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class ProspectoOperaciones implements java.io.Serializable {

	// Fields
	private Long idProsOper;
	private CatStatusOperacion catStatusOperacion;
	private DatosPerNiveles datosPerNiveles;
	private String rfc;
	private Date fechaEntrada;	
	private Set<ValorDatoBuro> valorDatoBuros = new HashSet<ValorDatoBuro>(0);
	private Set<ScoringBuro> scoringBuros = new HashSet<ScoringBuro>(0);
	private Set<HistoricoBuro> historicoBuros = new HashSet<HistoricoBuro>(0);
	private Set<Prospecto> prospectos = new HashSet<Prospecto>(0);
	private Set<Operaciones> operacioneses = new HashSet<Operaciones>(0);
	private Set<Base100Buro> base100Buros = new HashSet<Base100Buro>(0);
	private Set<AsignaSolPrescriptor> asignaSolPrescriptors = new HashSet<AsignaSolPrescriptor>(0);
	private FmatfTCatTipoPoliza   fmatfTCatTipoPoliza;
	private FmatfTCatStatusFormatopago fmatfTCatStatusFormatopago = new FmatfTCatStatusFormatopago(1L);
	private Date fechaFormatopago;
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private String nombreAseguradora;
	private String nombrePaquete;
	private String urlEmisionPolizaAuto;
	private String urlEmisionPolizaVida;
	private Date fechaTesoreria;
	private FmatfTTipoFinanciamiento fmatfTTipoFinanciamiento;
	private String seguroGratis;
	private Double derechoPoliza;
	// Constructors

	/** default constructor */
	public ProspectoOperaciones() {
	}

	/** minimal constructor */
	public ProspectoOperaciones(final Long idProsOper) {
		this.idProsOper = idProsOper;	
	}
	
	/** minimal constructor */
	public ProspectoOperaciones(Long idProsOper, String rfc, Date fechaEntrada) {
		this.idProsOper = idProsOper;
		this.rfc = rfc;
		this.fechaEntrada = fechaEntrada;
	}

	/** full constructor */
	public ProspectoOperaciones(Long idProsOper,
			CatStatusOperacion catStatusOperacion,
			DatosPerNiveles datosPerNiveles, String rfc, Date fechaEntrada, Set<ValorDatoBuro> valorDatoBuros,
			Set<ScoringBuro> scoringBuros,
			Set<HistoricoBuro> historicoBuros, Set<Prospecto> prospectos, Set<Operaciones> operacioneses,
			Set<Base100Buro> base100Buros, Set<AsignaSolPrescriptor> asignaSolPrescriptors) {
		this.idProsOper = idProsOper;
		this.catStatusOperacion = catStatusOperacion;
		this.datosPerNiveles = datosPerNiveles;
		this.rfc = rfc;
		this.fechaEntrada = fechaEntrada;
		this.valorDatoBuros = valorDatoBuros;
		this.scoringBuros = scoringBuros;
		this.historicoBuros = historicoBuros;
		this.prospectos = prospectos;
		this.operacioneses = operacioneses;
		this.base100Buros = base100Buros;
		this.asignaSolPrescriptors = asignaSolPrescriptors;
	}

	// Property accessors

	public Long getIdProsOper() {
		return this.idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public CatStatusOperacion getCatStatusOperacion() {
		return this.catStatusOperacion;
	}

	public void setCatStatusOperacion(CatStatusOperacion catStatusOperacion) {
		this.catStatusOperacion = catStatusOperacion;
	}

	public DatosPerNiveles getDatosPerNiveles() {
		return this.datosPerNiveles;
	}

	public void setDatosPerNiveles(DatosPerNiveles datosPerNiveles) {
		this.datosPerNiveles = datosPerNiveles;
	}

	public String getRfc() {
		return this.rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public Date getFechaEntrada() {
		return this.fechaEntrada;
	}

	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}


	public Set<ValorDatoBuro> getValorDatoBuros() {
		return this.valorDatoBuros;
	}

	public void setValorDatoBuros(Set<ValorDatoBuro> valorDatoBuros) {
		this.valorDatoBuros = valorDatoBuros;
	}

	public Set<ScoringBuro> getScoringBuros() {
		return this.scoringBuros;
	}

	public void setScoringBuros(Set<ScoringBuro> scoringBuros) {
		this.scoringBuros = scoringBuros;
	}

	public Set<HistoricoBuro> getHistoricoBuros() {
		return this.historicoBuros;
	}

	public void setHistoricoBuros(Set<HistoricoBuro> historicoBuros) {
		this.historicoBuros = historicoBuros;
	}

	public Set<Prospecto> getProspectos() {
		return this.prospectos;
	}

	public void setProspectos(Set<Prospecto> prospectos) {
		this.prospectos = prospectos;
	}

	public Set<Operaciones> getOperacioneses() {
		return this.operacioneses;
	}

	public void setOperacioneses(Set<Operaciones> operacioneses) {
		this.operacioneses = operacioneses;
	}

	public Set<Base100Buro> getBase100Buros() {
		return this.base100Buros;
	}

	public void setBase100Buros(Set<Base100Buro> base100Buros) {
		this.base100Buros = base100Buros;
	}

	public Set<AsignaSolPrescriptor> getAsignaSolPrescriptors() {
		return this.asignaSolPrescriptors;
	}

	public void setAsignaSolPrescriptors(Set<AsignaSolPrescriptor> asignaSolPrescriptors) {
		this.asignaSolPrescriptors = asignaSolPrescriptors;
	}

	public FmatfTCatTipoPoliza getFmatfTCatTipoPoliza() {
		return fmatfTCatTipoPoliza;
	}

	public void setFmatfTCatTipoPoliza(FmatfTCatTipoPoliza fmatfTCatTipoPoliza) {
		this.fmatfTCatTipoPoliza = fmatfTCatTipoPoliza;
	}

	public FmatfTCatStatusFormatopago getFmatfTCatStatusFormatopago() {
		return fmatfTCatStatusFormatopago;
	}

	public void setFmatfTCatStatusFormatopago(
			FmatfTCatStatusFormatopago fmatfTCatStatusFormatopago) {
		this.fmatfTCatStatusFormatopago = fmatfTCatStatusFormatopago;
	}

	public Date getFechaFormatopago() {
		return fechaFormatopago;
	}

	public void setFechaFormatopago(Date fechaFormatopago) {
		this.fechaFormatopago = fechaFormatopago;
	}

	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}

	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}

	public String getNombreAseguradora() {
		return nombreAseguradora;
	}

	public void setNombreAseguradora(String nombreAseguradora) {
		this.nombreAseguradora = nombreAseguradora;
	}

	public String getUrlEmisionPolizaAuto() {
		return urlEmisionPolizaAuto;
	}

	public void setUrlEmisionPolizaAuto(String urlEmisionPolizaAuto) {
		this.urlEmisionPolizaAuto = urlEmisionPolizaAuto;
	}

	public String getUrlEmisionPolizaVida() {
		return urlEmisionPolizaVida;
	}

	public void setUrlEmisionPolizaVida(String urlEmisionPolizaVida) {
		this.urlEmisionPolizaVida = urlEmisionPolizaVida;
	}

	public String getNombrePaquete() {
		return nombrePaquete;
	}

	public void setNombrePaquete(String nombrePaquete) {
		this.nombrePaquete = nombrePaquete;
	}
	
	public Date getFechaTesoreria() {
		return fechaTesoreria;
	}

	public void setFechaTesoreria(Date fechaTesoreria) {
		this.fechaTesoreria = fechaTesoreria;
	}

	public FmatfTTipoFinanciamiento getFmatfTTipoFinanciamiento() {
		return fmatfTTipoFinanciamiento;
	}

	public void setFmatfTTipoFinanciamiento(
			FmatfTTipoFinanciamiento fmatfTTipoFinanciamiento) {
		this.fmatfTTipoFinanciamiento = fmatfTTipoFinanciamiento;
	}

	public String getSeguroGratis() {
		return seguroGratis;
	}

	public void setSeguroGratis(String seguroGratis) {
		this.seguroGratis = seguroGratis;
	}

	public Double getDerechoPoliza() {
		return derechoPoliza;
	}

	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}

}