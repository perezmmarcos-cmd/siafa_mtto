package finanmadrid.persistencia.pojo.seguros;


/**
 * FmatfTCatAseguradoras entity. @author MyEclipse Persistence Tools
 */

public class FmatfTAvisoRenovaciones implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -6969371153929757551L;
	
	private Long idAviso;
	private String contrato;
	private String tipoPoliza;
	private Long idPeriodo;
	private Long tipoAviso;
	private Double montoTotalPrima;
	private String fechaAplicacion;

	// Constructors

	/** default constructor */
	public FmatfTAvisoRenovaciones() {
	}

	/** minimal constructor */
	public FmatfTAvisoRenovaciones(Long idAviso) {
		this.idAviso = idAviso;
	}

	public FmatfTAvisoRenovaciones(Long idAviso, String contrato, String tipoPoliza, Long idPeriodo, Long tipoAviso, Double montoTotalPrima, String fechaAplicacion) {
		super();
		this.idAviso = idAviso;
		this.contrato = contrato;
		this.tipoPoliza = tipoPoliza;
		this.idPeriodo = idPeriodo;
		this.tipoAviso = tipoAviso;
		this.montoTotalPrima = montoTotalPrima;
		this.fechaAplicacion = fechaAplicacion;
	}

	public Long getIdAviso() {
		return idAviso;
	}

	public void setIdAviso(Long idAviso) {
		this.idAviso = idAviso;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getTipoAviso() {
		return tipoAviso;
	}

	public void setTipoAviso(Long tipoAviso) {
		this.tipoAviso = tipoAviso;
	}

	public Double getMontoTotalPrima() {
		return montoTotalPrima;
	}

	public void setMontoTotalPrima(Double montoTotalPrima) {
		this.montoTotalPrima = montoTotalPrima;
	}

	public String getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(String fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	// Property accessors

}