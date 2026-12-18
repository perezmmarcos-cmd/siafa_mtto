package finanmadrid.persistencia.pojo;


/**
 * VwEstadoCuenta entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwEstadoCuenta implements java.io.Serializable 
{
	private Long idOper;
	private Operaciones operaciones;
	private VwClientesProspecto vwClientesProspecto;
	private VwProsVehiculoCotizacion vwProsVehiculoCotizacion;
	private VwMontoFinanciado vwMontoFinanciado;
	private Double pagoAmortiza;
	private Double noVence;
	
	public VwEstadoCuenta(Long idOper, Operaciones operaciones,
			VwClientesProspecto vwClientesProspecto,
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion,
			VwMontoFinanciado vwMontoFinanciado, Double pagoAmortiza,
			Double noVence) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.vwClientesProspecto = vwClientesProspecto;
		this.vwProsVehiculoCotizacion = vwProsVehiculoCotizacion;
		this.vwMontoFinanciado = vwMontoFinanciado;
		this.pagoAmortiza = pagoAmortiza;
		this.noVence = noVence;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}
	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}
	public VwProsVehiculoCotizacion getVwProsVehiculoCotizacion() {
		return vwProsVehiculoCotizacion;
	}
	public void setVwProsVehiculoCotizacion(
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion) {
		this.vwProsVehiculoCotizacion = vwProsVehiculoCotizacion;
	}

	public VwMontoFinanciado getVwMontoFinanciado() {
		return vwMontoFinanciado;
	}
	public void setVwMontoFinanciado(VwMontoFinanciado vwMontoFinanciado) {
		this.vwMontoFinanciado = vwMontoFinanciado;
	}

	// Fields
	/*
	private VwEstadoCuentaId id;
	private Long idOper;
	private Date fechaMovimiento;
	private Date fechaExigibilidad;
	private Long numeroRecibo;
	private Double importe;
	private Double amortizacion;
	private Double interes;
	private Double iva;
	private Double moratorio;
	private Double ivaMoratorio;
	private Double principalPendiente;
	private Double principalVencido;
	*/
	// Constructors

	/** default constructor */
	public VwEstadoCuenta() {
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Double getPagoAmortiza() {
		return pagoAmortiza;
	}
	public void setPagoAmortiza(Double pagoAmortiza) {
		this.pagoAmortiza = pagoAmortiza;
	}
	public Double getNoVence() {
		return noVence;
	}
	public void setNoVence(Double noVence) {
		this.noVence = noVence;
	}
}