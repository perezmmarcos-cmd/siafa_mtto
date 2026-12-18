package finanmadrid.persistencia.pojo.reportes;

public class SqlReporteCobranzaPicosFinMes implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	private Long   identificador;
	private Long   idOper;
	private String numeroContrato;
	private String nombreCompleto;
	private String banco;
	private String tipoAplicacion;
	private Double pendienteTotal;
	private String bucket;
	private String propietario;
	private String fecha;
	
	public SqlReporteCobranzaPicosFinMes() {
	
	}

	
	
	public SqlReporteCobranzaPicosFinMes(Long identificador, Long idOper,
			String numeroContrato, String nombreCompleto, String banco,
			String tipoAplicacion, Double pendienteTotal, String bucket,
			String propietario, String fecha) {
		super();
		this.identificador = identificador;
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.nombreCompleto = nombreCompleto;
		this.banco = banco;
		this.tipoAplicacion = tipoAplicacion;
		this.pendienteTotal = pendienteTotal;
		this.bucket = bucket;
		this.propietario = propietario;
		this.fecha = fecha;
	}



	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public String getTipoAplicacion() {
		return tipoAplicacion;
	}

	public void setTipoAplicacion(String tipoAplicacion) {
		this.tipoAplicacion = tipoAplicacion;
	}

	public Double getPendienteTotal() {
		return pendienteTotal;
	}

	public void setPendienteTotal(Double pendienteTotal) {
		this.pendienteTotal = pendienteTotal;
	}

	public String getBucket() {
		return bucket;
	}

	public void setBucket(String bucket) {
		this.bucket = bucket;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
		
	
}