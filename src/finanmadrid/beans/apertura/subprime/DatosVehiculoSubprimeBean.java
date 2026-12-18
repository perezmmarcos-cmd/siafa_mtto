package finanmadrid.beans.apertura.subprime;

public class DatosVehiculoSubprimeBean implements java.io.Serializable {
	private static final long serialVersionUID = -27693981661702077L;
	
	private String idDescripcion;
	private String descripcionCompletaVehiculo;
	private Long   idTipoBroker;//FmatfTCatTipoBroker fmatfTCatTipoBroker
	private String nuevoUsado;
	private Long   cveTipoVehiculo;//CatTipoVehiculo catTipoVehiculo
	private Long   cveUsoVehiculo;//FmatFTCatUsosBroker fmatFTCatUsosBroker
	
	public DatosVehiculoSubprimeBean() {
		super();
	}

	public DatosVehiculoSubprimeBean(String idDescripcion, String descripcionCompletaVehiculo, Long idTipoBroker,
			String nuevoUsado, Long cveTipoVehiculo, Long cveUsoVehiculo) {
		super();
		this.idDescripcion = idDescripcion;
		this.descripcionCompletaVehiculo = descripcionCompletaVehiculo;
		this.idTipoBroker = idTipoBroker;
		this.nuevoUsado = nuevoUsado;
		this.cveTipoVehiculo = cveTipoVehiculo;
		this.cveUsoVehiculo = cveUsoVehiculo;
	}

	public String getIdDescripcion() {
		return idDescripcion;
	}

	public void setIdDescripcion(String idDescripcion) {
		this.idDescripcion = idDescripcion;
	}

	public String getDescripcionCompletaVehiculo() {
		return descripcionCompletaVehiculo;
	}

	public void setDescripcionCompletaVehiculo(String descripcionCompletaVehiculo) {
		this.descripcionCompletaVehiculo = descripcionCompletaVehiculo;
	}

	public Long getIdTipoBroker() {
		return idTipoBroker;
	}

	public void setIdTipoBroker(Long idTipoBroker) {
		this.idTipoBroker = idTipoBroker;
	}

	public String getNuevoUsado() {
		return nuevoUsado;
	}

	public void setNuevoUsado(String nuevoUsado) {
		this.nuevoUsado = nuevoUsado;
	}

	public Long getCveTipoVehiculo() {
		return cveTipoVehiculo;
	}

	public void setCveTipoVehiculo(Long cveTipoVehiculo) {
		this.cveTipoVehiculo = cveTipoVehiculo;
	}

	public Long getCveUsoVehiculo() {
		return cveUsoVehiculo;
	}

	public void setCveUsoVehiculo(Long cveUsoVehiculo) {
		this.cveUsoVehiculo = cveUsoVehiculo;
	}
	
}
