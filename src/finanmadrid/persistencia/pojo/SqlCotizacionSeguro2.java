package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * Objeto utilizado para la identificacion del tipo de financiamiento, plazo y monto  
 * 
 * @author AMARROQUIN
 *
 */
public class SqlCotizacionSeguro2 implements Serializable {

	private static final long serialVersionUID = -4129435262965943887L;

	private Long id;
	private Long idProsOper;
	private Long idCotizacion;
	private Long idCotizacionBroker;
	private Long idTipoSeguro;
	private Long idFormaPago;
	private Long idOrigenSeguro;
	private Long idTipoFinanciamiento;
	private Long idFormaLiquidacion;
	private Long idTipoBroker;
	
	private String aseguradora;
	private String paquete;
	private Date fechaInicioVig;
	private Date fechaFinVig;
	private Double derechoPoliza;
	private Double montoAnual;
	private Double montoTotal;	
	private Date fechaAplicacion;	
	private String poliza;	
	private Long folioCancelacionPoliza;
	private String urlEmision;
	private Double primaNeta;
	private Double iva;
	
	public SqlCotizacionSeguro2() {
		super();
	}

	public SqlCotizacionSeguro2(Long id) {
		super();
		this.id = id;
	}


	public SqlCotizacionSeguro2(Long id, Long idProsOper, Long idCotizacion, Long idCotizacionBroker, Long idTipoSeguro, Long idFormaPago, Long idOrigenSeguro, Long idTipoFinanciamiento,
			Long idFormaLiquidacion, Long idTipoBroker, String aseguradora, String paquete, Date fechaInicioVig, Date fechaFinVig, Double derechoPoliza, Double montoAnual, Double montoTotal,
			Date fechaAplicacion, String poliza, Long folioCancelacionPoliza, String urlEmision) {
		super();
		this.id = id;
		this.idProsOper = idProsOper;
		this.idCotizacion = idCotizacion;
		this.idCotizacionBroker = idCotizacionBroker;
		this.idTipoSeguro = idTipoSeguro;
		this.idFormaPago = idFormaPago;
		this.idOrigenSeguro = idOrigenSeguro;
		this.idTipoFinanciamiento = idTipoFinanciamiento;
		this.idFormaLiquidacion = idFormaLiquidacion;
		this.idTipoBroker = idTipoBroker;
		this.aseguradora = aseguradora;
		this.paquete = paquete;
		this.fechaInicioVig = fechaInicioVig;
		this.fechaFinVig = fechaFinVig;
		this.derechoPoliza = derechoPoliza;
		this.montoAnual = montoAnual;
		this.montoTotal = montoTotal;
		this.fechaAplicacion = fechaAplicacion;
		this.poliza = poliza;
		this.folioCancelacionPoliza = folioCancelacionPoliza;
		this.urlEmision = urlEmision;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public Long getIdCotizacionBroker() {
		return idCotizacionBroker;
	}

	public void setIdCotizacionBroker(Long idCotizacionBroker) {
		this.idCotizacionBroker = idCotizacionBroker;
	}

	public Long getIdTipoSeguro() {
		return idTipoSeguro;
	}

	public void setIdTipoSeguro(Long idTipoSeguro) {
		this.idTipoSeguro = idTipoSeguro;
	}

	public Long getIdFormaPago() {
		return idFormaPago;
	}

	public void setIdFormaPago(Long idFormaPago) {
		this.idFormaPago = idFormaPago;
	}

	public Long getIdOrigenSeguro() {
		return idOrigenSeguro;
	}

	public void setIdOrigenSeguro(Long idOrigenSeguro) {
		this.idOrigenSeguro = idOrigenSeguro;
	}

	public Long getIdTipoFinanciamiento() {
		return idTipoFinanciamiento;
	}

	public void setIdTipoFinanciamiento(Long idTipoFinanciamiento) {
		this.idTipoFinanciamiento = idTipoFinanciamiento;
	}
	
	public Long getIdFormaLiquidacion() {
		return idFormaLiquidacion;
	}

	public void setIdFormaLiquidacion(Long idFormaLiquidacion) {
		this.idFormaLiquidacion = idFormaLiquidacion;
	}

	public Long getIdTipoBroker() {
		return idTipoBroker;
	}

	public void setIdTipoBroker(Long idTipoBroker) {
		this.idTipoBroker = idTipoBroker;
	}

	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	public String getPaquete() {
		return paquete;
	}

	public void setPaquete(String paquete) {
		this.paquete = paquete;
	}

	public Date getFechaInicioVig() {
		return fechaInicioVig;
	}

	public void setFechaInicioVig(Date fechaInicioVig) {
		this.fechaInicioVig = fechaInicioVig;
	}

	public Date getFechaFinVig() {
		return fechaFinVig;
	}

	public void setFechaFinVig(Date fechaFinVig) {
		this.fechaFinVig = fechaFinVig;
	}

	public Double getMontoAnual() {
		return montoAnual;
	}

	public Double getDerechoPoliza() {
		return derechoPoliza;
	}

	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}

	public void setMontoAnual(Double montoAnual) {
		this.montoAnual = montoAnual;
	}

	public Double getMontoTotal() {
		return montoTotal;
	}

	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}

	public Date getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public String getPoliza() {
		return poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public Long getFolioCancelacionPoliza() {
		return folioCancelacionPoliza;
	}

	public void setFolioCancelacionPoliza(Long folioCancelacionPoliza) {
		this.folioCancelacionPoliza = folioCancelacionPoliza;
	}

	public String getUrlEmision() {
		return urlEmision;
	}

	public void setUrlEmision(String urlEmision) {
		this.urlEmision = urlEmision;
	}

	public Double getPrimaNeta() {
		return primaNeta;
	}

	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}
	
}
