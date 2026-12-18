package finanmadrid.persistencia.pojo.seguros;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.CatFormaLiquidacion;
import finanmadrid.persistencia.pojo.FmatfTTipoFinanciamiento;

/**
 * FmatfTCotizacionSeguro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCotizacionSeguro implements java.io.Serializable {

	private static final long serialVersionUID = 6163478726715364091L;
	
	// Fields

	private Long idCotizacionSeguro;
	private FmatfTCatOrigenSeguro fmatfTCatOrigenSeguro;
	private CatFormaLiquidacion catFormaLiquidacion;
	private FmatfTTipoFinanciamiento fmatfTTipoFinanciamiento;
	private FmatfTCatTipoSeguro fmatfTCatTipoSeguro;
	private FmatfTCatAseguradoraBroker fmatfTCatAseguradoraBroker;
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private Long idCotizacionBroker;
	private Date fechaCreacion;
	private String nombrePaquete;
	private Date fechaInicioVigencia;
	private Date fechaFinVigencia;
	private Double montoAnual;
	private Double primaTotal;
	private Double primaNeta;
	private Double iva;
	private Double derechoPoliza;
	private String descripcion;
	private Set<FmatfTPolizaSeguros> fmatfTPolizaSeguroses = new HashSet<FmatfTPolizaSeguros>(0);

	// Constructors

	/** default constructor */
	public FmatfTCotizacionSeguro() {
	}

	public FmatfTCotizacionSeguro(Long idCotizacionSeguro) {
		this.idCotizacionSeguro = idCotizacionSeguro;
	}
	
	
	/** minimal constructor */
	public FmatfTCotizacionSeguro(Long idCotizacionSeguro,
			FmatfTCatOrigenSeguro fmatfTCatOrigenSeguro,
			CatFormaLiquidacion catFormaLiquidacion,
			FmatfTTipoFinanciamiento fmatfTTipoFinanciamiento,
			FmatfTCatTipoSeguro fmatfTCatTipoSeguro,
			FmatfTCatAseguradoraBroker fmatfTCatAseguradoraBroker,
			FmatfTCatTipoBroker fmatfTCatTipoBroker, Date fechaCreacion,
			Date fechaInicioVigencia, Date fechaFinVigencia, Double primaTotal) {
		this.idCotizacionSeguro = idCotizacionSeguro;
		this.fmatfTCatOrigenSeguro = fmatfTCatOrigenSeguro;
		this.catFormaLiquidacion = catFormaLiquidacion;
		this.fmatfTTipoFinanciamiento = fmatfTTipoFinanciamiento;
		this.fmatfTCatTipoSeguro = fmatfTCatTipoSeguro;
		this.fmatfTCatAseguradoraBroker = fmatfTCatAseguradoraBroker;
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
		this.fechaCreacion = fechaCreacion;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.fechaFinVigencia = fechaFinVigencia;
		this.primaTotal = primaTotal;
	}

	/** full constructor */
	public FmatfTCotizacionSeguro(Long idCotizacionSeguro,
			FmatfTCatOrigenSeguro fmatfTCatOrigenSeguro,
			CatFormaLiquidacion catFormaLiquidacion,
			FmatfTTipoFinanciamiento fmatfTTipoFinanciamiento,
			FmatfTCatTipoSeguro fmatfTCatTipoSeguro,
			FmatfTCatAseguradoraBroker fmatfTCatAseguradoraBroker,
			FmatfTCatTipoBroker fmatfTCatTipoBroker, Long idCotizacionBroker,
			Date fechaCreacion, String nombrePaquete, Date fechaInicioVigencia,
			Date fechaFinVigencia, Double montoAnual, Double primaTotal,
			Double primaNeta, Double iva, Double derechoPoliza,
			String descripcion, Set fmatfTPolizaSeguroses) {
		this.idCotizacionSeguro = idCotizacionSeguro;
		this.fmatfTCatOrigenSeguro = fmatfTCatOrigenSeguro;
		this.catFormaLiquidacion = catFormaLiquidacion;
		this.fmatfTTipoFinanciamiento = fmatfTTipoFinanciamiento;
		this.fmatfTCatTipoSeguro = fmatfTCatTipoSeguro;
		this.fmatfTCatAseguradoraBroker = fmatfTCatAseguradoraBroker;
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
		this.idCotizacionBroker = idCotizacionBroker;
		this.fechaCreacion = fechaCreacion;
		this.nombrePaquete = nombrePaquete;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.fechaFinVigencia = fechaFinVigencia;
		this.montoAnual = montoAnual;
		this.primaTotal = primaTotal;
		this.primaNeta = primaNeta;
		this.iva = iva;
		this.derechoPoliza = derechoPoliza;
		this.descripcion = descripcion;
		this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
	}

	// Property accessors

	public Long getIdCotizacionSeguro() {
		return this.idCotizacionSeguro;
	}

	public void setIdCotizacionSeguro(Long idCotizacionSeguro) {
		this.idCotizacionSeguro = idCotizacionSeguro;
	}

	public FmatfTCatOrigenSeguro getFmatfTCatOrigenSeguro() {
		return this.fmatfTCatOrigenSeguro;
	}

	public void setFmatfTCatOrigenSeguro(
			FmatfTCatOrigenSeguro fmatfTCatOrigenSeguro) {
		this.fmatfTCatOrigenSeguro = fmatfTCatOrigenSeguro;
	}

	public CatFormaLiquidacion getCatFormaLiquidacion() {
		return this.catFormaLiquidacion;
	}

	public void setCatFormaLiquidacion(CatFormaLiquidacion catFormaLiquidacion) {
		this.catFormaLiquidacion = catFormaLiquidacion;
	}

	public FmatfTTipoFinanciamiento getFmatfTTipoFinanciamiento() {
		return this.fmatfTTipoFinanciamiento;
	}

	public void setFmatfTTipoFinanciamiento(
			FmatfTTipoFinanciamiento fmatfTTipoFinanciamiento) {
		this.fmatfTTipoFinanciamiento = fmatfTTipoFinanciamiento;
	}

	public FmatfTCatTipoSeguro getFmatfTCatTipoSeguro() {
		return this.fmatfTCatTipoSeguro;
	}

	public void setFmatfTCatTipoSeguro(FmatfTCatTipoSeguro fmatfTCatTipoSeguro) {
		this.fmatfTCatTipoSeguro = fmatfTCatTipoSeguro;
	}

	public FmatfTCatAseguradoraBroker getFmatfTCatAseguradoraBroker() {
		return this.fmatfTCatAseguradoraBroker;
	}

	public void setFmatfTCatAseguradoraBroker(
			FmatfTCatAseguradoraBroker fmatfTCatAseguradoraBroker) {
		this.fmatfTCatAseguradoraBroker = fmatfTCatAseguradoraBroker;
	}

	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return this.fmatfTCatTipoBroker;
	}

	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}

	public Long getIdCotizacionBroker() {
		return this.idCotizacionBroker;
	}

	public void setIdCotizacionBroker(Long idCotizacionBroker) {
		this.idCotizacionBroker = idCotizacionBroker;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getNombrePaquete() {
		return this.nombrePaquete;
	}

	public void setNombrePaquete(String nombrePaquete) {
		this.nombrePaquete = nombrePaquete;
	}

	public Date getFechaInicioVigencia() {
		return this.fechaInicioVigencia;
	}

	public void setFechaInicioVigencia(Date fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}

	public Date getFechaFinVigencia() {
		return this.fechaFinVigencia;
	}

	public void setFechaFinVigencia(Date fechaFinVigencia) {
		this.fechaFinVigencia = fechaFinVigencia;
	}

	public Double getMontoAnual() {
		return this.montoAnual;
	}

	public void setMontoAnual(Double montoAnual) {
		this.montoAnual = montoAnual;
	}

	public Double getPrimaTotal() {
		return this.primaTotal;
	}

	public void setPrimaTotal(Double primaTotal) {
		this.primaTotal = primaTotal;
	}

	public Double getPrimaNeta() {
		return this.primaNeta;
	}

	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}

	public Double getIva() {
		return this.iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getDerechoPoliza() {
		return this.derechoPoliza;
	}

	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTPolizaSeguros> getFmatfTPolizaSeguroses() {
		return this.fmatfTPolizaSeguroses;
	}

	public void setFmatfTPolizaSeguroses(Set<FmatfTPolizaSeguros> fmatfTPolizaSeguroses) {
		this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
	}

}